package io.github.moosyu.data.regen;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.Unshattered;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.packets.BlockBreakSyncPacket;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.Registry;
import net.minecraft.core.UUIDUtil;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.network.PacketDistributor;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static io.github.moosyu.data.regen.RegenPaths.RegenPath;

public final class RegenSavedData extends SavedData {
    public final Map<GlobalPos, RegenState> regenQueue;

    public RegenSavedData() {
        regenQueue = new HashMap<>();
    }

    public RegenSavedData(Map<GlobalPos, RegenState> regenQueue) {
        this.regenQueue = new HashMap<>(regenQueue);
    }

    private static Registry<RegenPath> regenPathRegistry(ServerLevel level) {
        return level.registryAccess().lookupOrThrow(DataPackRegistryHandler.REGEN_PATH_REGISTRY_KEY);
    }

    /**
     * attempt to destroy a block
     * @param blockPos global position of block being broken
     * @param level serverlevel of block being broken
     */
    public void breakRegeneratingBlock(BlockPos blockPos, ServerLevel level, Player brokenBy) {
        GlobalPos globalPos = GlobalPos.of(level.dimension(), blockPos);
        Registry<RegenPath> registry = regenPathRegistry(level);

        if (regenQueue.containsKey(globalPos)) {
            RegenState state = regenQueue.get(globalPos);
            RegenPath regenPath = registry.getValue(state.regenPathIdentifier());
            if (regenPath == null) {
                return;
            }

            int newRegenPathIndex = state.regenPathIndex + regenPath.stagesIncremented();

            if (newRegenPathIndex < regenPath.path().size()) {
                level.setBlockAndUpdate(globalPos.pos(), regenPath.path().get(newRegenPathIndex));
                regenQueue.put(globalPos, new RegenState(state.regenPathIdentifier(), newRegenPathIndex, regenPath.regenTicks(), brokenBy.getUUID()));
                setDirty();
                PacketDistributor.sendToPlayersTrackingChunk(level, ChunkPos.containing(blockPos), new BlockBreakSyncPacket(blockPos, state.regenPathIdentifier, newRegenPathIndex));
            }
        } else {
            BlockState blockState = level.getBlockState(globalPos.pos());
            Identifier regenerationIdentifier = RegenPaths.getRegenIdentifier(level.registryAccess(), blockState);
            if (regenerationIdentifier != null) {
                ResourceKey<RegenPath> regenPathKey = ResourceKey.create(DataPackRegistryHandler.REGEN_PATH_REGISTRY_KEY, regenerationIdentifier);
                RegenPath regenPath = registry.getValue(regenPathKey);
                if (regenPath == null) {
                    Unshattered.LOGGER.error("missing regen path for {}", regenPathKey.identifier().getPath());
                    return;
                }

                level.setBlockAndUpdate(globalPos.pos(), regenPath.path().get(regenPath.stagesIncremented()));
                regenQueue.put(globalPos, new RegenState(regenPathKey, regenPath.stagesIncremented(), regenPath.regenTicks(), brokenBy.getUUID()));
                setDirty();
                PacketDistributor.sendToPlayersTrackingChunk(level, ChunkPos.containing(blockPos), new BlockBreakSyncPacket(blockPos, regenPathKey, regenPath.stagesIncremented()));
            }
        }
    }

    /**
     * regenerates a block in the regen queue
     * <p>
     * does not remove the entry from {@link #regenQueue} itself, so callers iterating the queue can remove it safely
     * @param globalPos the global position of the block being regenerated
     * @param level server level
     * @return true if the block finished regenerating and its entry can be removed from the queue
     */
    public boolean regenerateBlock(GlobalPos globalPos, ServerLevel level) {
        if (!regenQueue.containsKey(globalPos)) {
            return false;
        }

        BlockPos blockPos = globalPos.pos();
        RegenState regenState = regenQueue.get(globalPos);
        int newRegenPathIndex = regenState.regenPathIndex - 1;
        RegenPath regenPath = regenPathRegistry(level).getValue(regenState.regenPathIdentifier());

        if (regenPath == null || !level.getEntitiesOfClass(Player.class, new AABB(blockPos)).isEmpty() || (regenPath.regenCondition().isPresent() && !regenPath.regenCondition().get().test(level, blockPos))) {
            return false;
        }

        level.setBlockAndUpdate(blockPos, newRegenPathIndex == 0 ? regenPath.rollRestoredState(level, regenState) : regenPath.path().get(newRegenPathIndex));
        if (newRegenPathIndex == 0) {
            PacketDistributor.sendToPlayersTrackingChunk(level,
                    ChunkPos.containing(blockPos),
                    new BlockBreakSyncPacket(blockPos, regenState.regenPathIdentifier(), 0)
            );
        } else {
            regenQueue.put(globalPos, new RegenState(regenState.regenPathIdentifier(), newRegenPathIndex, regenPath.regenTicks(), regenState.brokenBy));
            PacketDistributor.sendToPlayersTrackingChunk(level,
                    ChunkPos.containing(blockPos),
                    new BlockBreakSyncPacket(blockPos, regenState.regenPathIdentifier(), newRegenPathIndex));
        }

        setDirty();
        return newRegenPathIndex == 0;
    }

    /**
     * purposefully doesnt include setDirty for performance
     * @param blockPos the position of the regenerating block
     * @return true if the block needs to be regenerated
     */
    public boolean tickBlock(GlobalPos blockPos) {
        if (regenQueue.containsKey(blockPos)) {
            regenQueue.get(blockPos).decrementTicks();
            return regenQueue.get(blockPos).ticksRemaining <= 0;
        }

        return false;
    }

    public static final Codec<Map<GlobalPos, RegenState>> REGEN_QUEUE_CODEC = Codec.pair(
            GlobalPos.CODEC.fieldOf("pos").codec(),
            RegenState.CODEC.fieldOf("blockState").codec()
    ).listOf().xmap(list -> {
                Map<GlobalPos, RegenState> map = new HashMap<>();
                for (Pair<GlobalPos, RegenState> pair : list) {
                    map.put(pair.getFirst(), pair.getSecond());
                }
                return map;
            }, map -> map.entrySet().stream()
                    .map(entry -> Pair.of(entry.getKey(), entry.getValue()))
                    .toList()
    );

    public static final SavedDataType<RegenSavedData> ID = new SavedDataType<>(
            UnshatteredUtils.getUnshatteredIdentifier("regen_data"),
            RegenSavedData::new,
            RecordCodecBuilder.create(instance -> instance.group(
                    REGEN_QUEUE_CODEC.fieldOf("regen_queue").forGetter(data -> data.regenQueue)
            ).apply(instance, RegenSavedData::new))
    );

    public static final class RegenState {
        private final ResourceKey<RegenPath> regenPathIdentifier;
        private final int regenPathIndex;
        @Nullable private final UUID brokenBy;
        private int ticksRemaining;

        public RegenState(ResourceKey<RegenPath> regenPathIdentifier, int regenPathIndex, int ticksRemaining, @Nullable UUID brokenBy) {
            this.regenPathIdentifier = regenPathIdentifier;
            this.regenPathIndex = regenPathIndex;
            this.ticksRemaining = ticksRemaining;
            this.brokenBy = brokenBy;
        }

        public ResourceKey<RegenPath> regenPathIdentifier() {
            return regenPathIdentifier;
        }

        public int regenPathIndex() {
            return regenPathIndex;
        }

        public int ticksRemaining() {
            return ticksRemaining;
        }

        public void decrementTicks() {
            ticksRemaining--;
        }

        public Optional<UUID> getBrokenByUUID () {
            return Optional.ofNullable(brokenBy);
        }

        public static final Codec<RegenState> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        ResourceKey.codec(DataPackRegistryHandler.REGEN_PATH_REGISTRY_KEY).fieldOf("regen_path_identifier").forGetter(RegenState::regenPathIdentifier),
                        Codec.INT.fieldOf("regen_path_index").forGetter(RegenState::regenPathIndex),
                        Codec.INT.fieldOf("ticks_remaining").forGetter(RegenState::ticksRemaining),
                        UUIDUtil.CODEC.optionalFieldOf("broken_by_uuid").forGetter(RegenState::getBrokenByUUID)
                ).apply(instance, (regenPathResourceKey, index, ticks, brokenBy) -> new RegenState(regenPathResourceKey, index, ticks, brokenBy.orElse(null)))
        );
    }
}