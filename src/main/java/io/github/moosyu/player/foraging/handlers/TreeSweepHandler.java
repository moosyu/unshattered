package io.github.moosyu.player.foraging.handlers;

import io.github.moosyu.abilities.*;
import io.github.moosyu.data.attachments.PlayerSkillsAttachment;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.UnshatteredDataMaps;
import io.github.moosyu.data.drops.BlockBreakData;
import io.github.moosyu.data.regen.RegenSavedData;
import io.github.moosyu.util.UnshatteredUtils;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.*;

import static io.github.moosyu.Unshattered.MODID;
import static io.github.moosyu.data.attachments.UnshatteredAttachments.PLAYER_SKILLS;

// shouldnt need to check if serverside as this will being run from BlockBreakHandler which already had that check
@EventBusSubscriber(modid = MODID)
public class TreeSweepHandler {
    private static final int BREAK_COOLDOWN_MAX = 2;
    private static final List<TreeBreakInstance> ACTIVE_BREAKS = new ArrayList<>();
    private record BreakTask(Level level, BlockPos pos, Player player, BlockState state) {}

    private static class TreeBreakInstance {
        private final List<BreakTask> tasks;
        private final BlockState startState;
        private int listPos = 0;
        private int cooldown = BREAK_COOLDOWN_MAX;

        public TreeBreakInstance(List<BreakTask> tasks, BlockState startState) {
            this.tasks = tasks;
            this.startState = startState;
        }

        private boolean tick() {
            if (listPos >= tasks.size()) {
                finish();
                return true;
            }

            if (cooldown > 0) {
                cooldown--;
                return false;
            }

            BreakTask current = tasks.get(listPos);
            Level level = current.level();
            BlockPos pos = current.pos();

            if (!level.isEmptyBlock(pos)) {
                ServerLevel serverLevel = (ServerLevel) level;
                serverLevel.getDataStorage().computeIfAbsent(RegenSavedData.ID).destroyRegeneratingBlock(pos, serverLevel, current.player);
            }

            listPos++;
            cooldown = BREAK_COOLDOWN_MAX;

            return false;
        }

        private void finish() {
            // unless something has gone horribly wrong the "player" value in tasks should be the same in every index
            Player player = tasks.getFirst().player();

            if (!(player instanceof ServerPlayer serverPlayer)) {
                return;
            }

            AbilityEvent event = new AbilityEvent.BlockBreak(player, startState, player.getMainHandItem(), tasks.size());

            try (AbilityScope _ = AbilityScope.open(serverPlayer, AbilityTriggerType.TREE_BREAK_INSTANCE_FINISH, event);
                 AbilityScope _ = AbilityScope.open(serverPlayer, AbilityTriggerType.PLAYER_BREAK_SWEEP_BLOCK, event)) {
                PlayerSkillsAttachment skills = player.getData(PLAYER_SKILLS.get());
                float expReward = 0.0f;

                for (BreakTask current : tasks) {
                    UnshatteredUtils.addBlockBrokenResultToInventory(current.state().typeHolder(), player, UnshatteredAttributeValue.FORAGING_FORTUNE);

                    BlockBreakData blockBreakData = current.state().getData(UnshatteredDataMaps.BLOCK_BREAK_DATA);
                    if (blockBreakData != null) {
                        expReward += blockBreakData.expAmount();
                    }
                }

                skills.addExp(PlayerSkillsAttachment.Skill.FORAGING, expReward, player);
                player.syncData(PLAYER_SKILLS);
            }
        }
    }

    public static void trySweep(Level level, BlockPos startPos, Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        PlayerSkillsAttachment skills = player.getData(PLAYER_SKILLS.get());
        BlockState startBlock = level.getBlockState(startPos);
        ItemStack tool = player.getMainHandItem();

        // removing the initial block (as the vanilla block break is cancelled)
        ServerLevel serverLevel = (ServerLevel) level;
        serverLevel.getDataStorage().computeIfAbsent(RegenSavedData.ID).destroyRegeneratingBlock(startPos, serverLevel, player);

        int sweep = (int) player.getAttributeValue(UnshatteredAttributeValue.SWEEP.holder);
        if (sweep <= 0) {
            AbilityEvent event = new AbilityEvent.BlockBreak(player, startBlock, tool, 1);

            try (AbilityScope _ = AbilityScope.open(serverPlayer, AbilityTriggerType.PLAYER_BREAK_SWEEP_BLOCK, event)) {
                BlockBreakData blockBreakData = startBlock.getData(UnshatteredDataMaps.BLOCK_BREAK_DATA);

                if (blockBreakData != null && blockBreakData.expAmount() > 0.0f) {
                    skills.addExp(PlayerSkillsAttachment.Skill.FORAGING, blockBreakData.expAmount(), player);
                    player.syncData(PLAYER_SKILLS);
                }

                UnshatteredUtils.addBlockBrokenResultToInventory(startBlock.typeHolder(), player, UnshatteredAttributeValue.FORAGING_FORTUNE);
            }

            return;
        }

        Queue<BreakTask> result = breakConnectedLogs(level, startPos, player, sweep);
        result.add(new BreakTask(level, startPos, player, startBlock));
        ACTIVE_BREAKS.add(new TreeBreakInstance(new ArrayList<>(result), startBlock));
    }

    private static Queue<BreakTask> breakConnectedLogs(Level level, BlockPos startPos, Player player, int sweep) {
        Queue<BreakTask> toBreak = new ArrayDeque<>();
        Queue<Long> queue = new LinkedList<>();
        LongOpenHashSet visited = new LongOpenHashSet();
        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();

        queue.add(startPos.asLong());
        visited.add(startPos.asLong());

        while (!queue.isEmpty()) {
            long currentLong = queue.poll();
            BlockPos currentPos = BlockPos.of(currentLong);

            // this 3d business is messed up, looping through 26 is pretty slow so that's why im getting all wacky and wild
            // by using mutablePos and LongOpenHashSet (longs are primatives so faster). still not fast but not the worst thing ever
            // also future me don't change this to 0 -> < 2, i know it looks weird but it needs to be this way for MutableBlockPos#set
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    for (int z = -1; z <= 1; z++) {
                        if (x == 0 && y == 0 && z == 0) {
                            continue;
                        }

                        mutablePos.set(currentPos.getX() + x,currentPos.getY() + y,currentPos.getZ() + z);
                        long neighborLong = mutablePos.asLong();

                        if (!visited.contains(neighborLong)) {
                            visited.add(neighborLong);
                            BlockState state = level.getBlockState(mutablePos);
                            if (state.is(BlockTags.LOGS)) {
                                if (toBreak.size() >= sweep || toBreak.size() >= 35)
                                    return toBreak;
                                queue.add(neighborLong);
                                toBreak.add(new BreakTask(level, mutablePos.immutable(), player, state));
                            }
                        }
                    }
                }
            }
        }

        return toBreak;
    }

    @SubscribeEvent
    private static void onServerTickEvent(ServerTickEvent.Post event) {
        // so multiplayer doesnt get all wild and wacky with everyone having the same queue
        Iterator<TreeBreakInstance> iterator = ACTIVE_BREAKS.iterator();

        while (iterator.hasNext()) {
            TreeBreakInstance instance = iterator.next();
            boolean finished = instance.tick();

            if (finished) {
                iterator.remove();
            }
        }
    }
}