package io.github.moosyu.player.foraging;

import com.mojang.serialization.Codec;
import io.github.moosyu.Unshattered;
import io.github.moosyu.data.datagen.UnshatteredBlockTagsProvider;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.packets.ClientsidePlayerSoundEffectPacket;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jspecify.annotations.Nullable;

import java.util.*;

public class TreeProgressSavedData extends SavedData {
    public static final Codec<TreeProgressSavedData> CODEC = Codec.unboundedMap(Identifier.CODEC, TreeProgress.CODEC).xmap(TreeProgressSavedData::fromMap, data -> data.modifiedTrees);
    public static final int TREE_REGEN_TIME = 400;
    // ticks since last break before regen starts for trees that passed their progressed blocks broken threshold
    public static final int TREE_PROGRESSED_REGEN_TIME = 100;

    // needs to be a map lest the codec breaks because unbounded map just produces a map
    public final Map<Identifier, TreeProgress> modifiedTrees = new HashMap<>();

    private static TreeProgressSavedData fromMap(Map<Identifier, TreeProgress> map) {
        TreeProgressSavedData data = new TreeProgressSavedData();
        data.modifiedTrees.putAll(map);
        return data;
    }

    public static TreeProgressSavedData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(ID);
    }

    public boolean isLocked(Identifier treeId) {
        TreeProgress progress = modifiedTrees.get(treeId);
        return progress != null && progress.isLocked();
    }

    /**
     * breaks a block of a tree unless the tree is felling or regenerating
     * @return whether the block was broken
     */
    public boolean tryBreakTreeBlock(ServerLevel level, Identifier treeId, TreeDefinition.Entry entry, Player player) {
        TreeProgress progress = modifiedTrees.get(treeId);
        if (progress != null && progress.isLocked()) {
            return false;
        }

        breakTreeBlock(level, treeId, entry, player);
        return true;
    }

    private void breakTreeBlock(ServerLevel level, Identifier treeId, TreeDefinition.Entry entry, @Nullable Player player) {
        BlockState state = entry.blockState();
        boolean isLog = state.is(BlockTags.LOGS);
        boolean isFoliage = state.is(UnshatteredBlockTagsProvider.FOLIAGE);

        if (!isLog && !isFoliage) {
            Unshattered.LOGGER.error("tried to add a non log/foliage piece of tree state to tree progress data ({})", state);
            return;
        }

        TreeDefinition treeDefinition = level.registryAccess().lookupOrThrow(DataPackRegistryHandler.TREE_REGISTRY_KEY).getValue(treeId);

        if (treeDefinition == null) {
            Unshattered.LOGGER.error("tried to lookup invalid tree definition using identifier {}", treeId);
            return;
        }

        TreeProgress progress = modifiedTrees.computeIfAbsent(treeId,
                _ -> new TreeProgress(treeDefinition.maxLogs(), treeDefinition.treeType())
        );

        if (isLog) {
            progress.addLog(entry, level);

            if (player != null) {
                UUID uuid = player.getUUID();
                int blocksBroken = progress.interactedPlayers.getOrDefault(uuid, 0);

                progress.interactedPlayers.put(uuid, blocksBroken + 1);
            }

            if (progress.state == TreeProgress.State.BREAKABLE && progress.reachedThreshold()) {
                // lock the tree and let the rest of it fall apart on its own
                progress.progressed = true;
                progress.state = TreeProgress.State.FELLING;

                for (Map.Entry<UUID, Integer> interactedEntry : progress.interactedPlayers.entrySet()) {
                    if (level.getEntity(interactedEntry.getKey()) instanceof ServerPlayer interactedPlayer) {
                        PacketDistributor.sendToPlayer(interactedPlayer, new ClientsidePlayerSoundEffectPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.CREAKING_DEATH), 0.7f));

                    }
                }
            } else {
                progress.addFoliage(entry, level);
            }

            level.setBlockAndUpdate(entry.blockPos(), Blocks.AIR.defaultBlockState());
            setDirty();
        }
    }

    /**
     * advances a modified tree by one tick
     * @return true if the tree finished regenerating and its entry can be removed from the map
     */
    public boolean tickTree(ServerLevel level, Identifier treeId, TreeProgress progress) {
        long timeSinceLastBreakTick = level.getGameTime() - progress.lastBreakTick;

        switch (progress.state) {
            case BREAKABLE -> {
                if (progress.reachedThreshold()) {
                    // defensive: a tree loaded from an older save may already be past its threshold
                    progress.progressed = true;
                    progress.state = TreeProgress.State.FELLING;
                    setDirty();
                } else if (timeSinceLastBreakTick > TREE_REGEN_TIME) {
                    // trees that were never broken far enough wait the slow timer before they start regenerating
                    progress.state = TreeProgress.State.REGENERATING;
                    setDirty();
                    return regenerateNextBlock(level, progress);
                }
            }
            case FELLING -> {
                if (!fellNextBlock(level, treeId)) {
                    progress.state = TreeProgress.State.REGENERATING;

                    setDirty();
                }
            }
            case REGENERATING -> {
                long requiredRegenTicks = progress.reachedThreshold()
                        ? TREE_PROGRESSED_REGEN_TIME
                        : TREE_REGEN_TIME;

                if (timeSinceLastBreakTick > requiredRegenTicks) {
                    return regenerateNextBlock(level, progress);
                }
            }
        }

        return false;
    }

    /**
     * breaks one of the tree's remaining blocks, logs before foliage
     * @return whether a block was broken
     */
    private boolean fellNextBlock(ServerLevel level, Identifier treeId) {
        TreeDefinition definition = level.registryAccess().lookupOrThrow(DataPackRegistryHandler.TREE_REGISTRY_KEY).getValue(treeId);
        if (definition == null) {
            return false;
        }

        TreeDefinition.Entry nextLog = null;
        TreeDefinition.Entry nextFoliage = null;

        for (Map.Entry<BlockPos, BlockState> definitionEntry : definition.data().entrySet()) {
            BlockPos pos = definitionEntry.getKey();
            BlockState definedState = definitionEntry.getValue();

            if (!level.isLoaded(pos) || !level.getBlockState(pos).is(definedState.getBlock())) {
                continue;
            }

            if (definedState.is(BlockTags.LOGS)) {
                nextLog = new TreeDefinition.Entry(pos, definedState);
                break;
            } else if (nextFoliage == null) {
                nextFoliage = new TreeDefinition.Entry(pos, definedState);
            }
        }

        TreeDefinition.Entry next = nextLog != null ? nextLog : nextFoliage;
        if (next == null) {
            return false;
        }

        breakTreeBlock(level, treeId, next, null);
        return true;
    }

    /**
     * restores the next broken block, logs before foliage
     * @return true if the tree finished regenerating and its entry can be removed from the map
     */
    private boolean regenerateNextBlock(ServerLevel level, TreeProgress progress) {
        boolean placed = progress.brokenLogs.isEmpty()
                ? placeNext(level, progress.brokenFoliage)
                : placeNext(level, progress.brokenLogs);

        if (placed) {
            setDirty();
        }

        return progress.isEmpty();
    }

    /**
     * @return if a placement attempt was made
     */
    private static boolean placeNext(ServerLevel level, Queue<TreeDefinition.Entry> queue) {
        TreeDefinition.Entry peekedEntry = queue.peek();
        if (peekedEntry == null || !level.getEntitiesOfClass(Player.class, new AABB(peekedEntry.blockPos())).isEmpty()) {
            return false;
        }

        // walk past entries in unloaded chunks rather than letting one of them stall the whole queue
        Iterator<TreeDefinition.Entry> iterator = queue.iterator();
        while (iterator.hasNext()) {
            TreeDefinition.Entry next = iterator.next();
            BlockPos pos = next.blockPos();

            if (!level.isLoaded(pos)) {
                continue;
            }

            iterator.remove();

            BlockState current = level.getBlockState(pos);
            if (current.isAir() || current.canBeReplaced()) {
                level.setBlockAndUpdate(pos, next.blockState());
            }

            return true;
        }

        return false;
    }

    public static final SavedDataType<TreeProgressSavedData> ID = new SavedDataType<>(UnshatteredUtils.getUnshatteredIdentifier("tree_progress"), TreeProgressSavedData::new, CODEC, null);
}
