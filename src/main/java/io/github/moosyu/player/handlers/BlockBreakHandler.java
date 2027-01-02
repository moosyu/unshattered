package io.github.moosyu.player.handlers;

import io.github.moosyu.abilities.*;
import io.github.moosyu.blocks.UnshatteredBlocks;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.data.components.ItemFuel;
import io.github.moosyu.data.components.UnshatteredDataComponents;
import io.github.moosyu.data.drops.BlockBreakData;
import io.github.moosyu.data.regen.RegenClientCache;
import io.github.moosyu.data.regen.RegenPaths;
import io.github.moosyu.data.regen.RegenSavedData;
import io.github.moosyu.data.attachments.PlayerSkillsAttachment;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.UnshatteredDataMaps;
import io.github.moosyu.data.attachments.PlayerStateAttachment;
import io.github.moosyu.player.foraging.handlers.TreeSweepHandler;
import io.github.moosyu.util.*;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import java.util.*;

import static io.github.moosyu.Unshattered.MODID;

// ran just before a player is to break a block
@EventBusSubscriber(modid = MODID)
public class BlockBreakHandler {
    @SubscribeEvent
    public static void onBlockBreak(BreakBlockEvent event) {
        Player player = event.getPlayer();
        Level level = player.level();
        BlockState blockState = event.getState();
        Holder<Block> blockHolder = blockState.typeHolder();
        BlockBreakData blockBreakData = blockHolder.getData(UnshatteredDataMaps.BLOCK_BREAK_DATA);
        BlockPos blockPos = event.getPos();

        // so you can still break stuff normally in creative
        if (player.isCreative() || blockBreakData == null) {
            return;
        }
        event.setCanceled(true);

        // so the block doesnt flash in and out of existence when broken before the server says what's up
        if (level.isClientSide()) {
            Registry<RegenPaths.RegenPath> registry = level.registryAccess().lookupOrThrow(DataPackRegistryHandler.REGEN_PATH_REGISTRY_KEY);
            RegenClientCache.State cached = RegenClientCache.get(blockPos);
            ResourceKey<RegenPaths.RegenPath> regenPathKey = null;
            RegenPaths.RegenPath regenPath = null;
            int currentIndex = -1;

            if (cached != null) {
                RegenPaths.RegenPath cachedPath = registry.getValue(cached.pathIdentifier());

                // the cache can go stale (e.g. the tree system restores blocks without sending a sync packet),
                // so only trust it if it still points at the state we're actually looking at
                if (cachedPath != null
                        && cached.index() >= 0
                        && cached.index() < cachedPath.path().size()
                        && cachedPath.path().get(cached.index()).equals(blockState)) {
                    regenPathKey = cached.pathIdentifier();
                    regenPath = cachedPath;
                    currentIndex = cached.index();
                } else {
                    RegenClientCache.remove(blockPos);
                }
            }

            if (regenPath == null) {
                Identifier regenIdentifier = RegenPaths.getRegenIdentifier(level.registryAccess(), blockState);
                if (regenIdentifier != null) {
                    ResourceKey<RegenPaths.RegenPath> lookedUpKey = ResourceKey.create(DataPackRegistryHandler.REGEN_PATH_REGISTRY_KEY, regenIdentifier);
                    RegenPaths.RegenPath lookedUpPath = registry.getValue(lookedUpKey);
                    if (lookedUpPath != null) {
                        regenPathKey = lookedUpKey;
                        regenPath = lookedUpPath;
                        currentIndex = 0;
                    }
                }
            }

            BlockState predictedBlockstate = null;
            if (regenPath != null) {
                int newIndex = currentIndex + regenPath.stagesIncremented();
                if (newIndex < regenPath.path().size()) {
                    RegenClientCache.put(blockPos, regenPathKey, newIndex);
                    predictedBlockstate = regenPath.path().get(newIndex);
                }
                // if the new index is past the end the server does not advance the block either, so leave it alone
            }

            level.levelEvent(player, LevelEvent.PARTICLES_DESTROY_BLOCK, blockPos, Block.getId(blockState));
            // only show the predicted state when we actually know it, otherwise keep the current block visible
            // until the server tells us what happened instead of flashing bedrock
            level.setBlockAndUpdate(blockPos, predictedBlockstate != null ? predictedBlockstate : blockState);
            UnshatteredUtils.playClientsideSound(player, blockState.getSoundType(level, blockPos, player).getBreakSound(), SoundSource.BLOCKS, 1.5f);
            return;
        }

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        PlayerSkillsAttachment.Skill skill = blockBreakData.skill();

        if (skill == PlayerSkillsAttachment.Skill.MINING) {
            // just assuming the mainhand item is the mining tool, i hope this doesnt bite me later on but drills only apply attributes in mainhand so we'll see how it goes
            ItemStack itemStack = player.getMainHandItem();

            AbilityEvent abilityEvent = new AbilityEvent.BlockBreak(player, blockState, itemStack, 1);
            try (AbilityScope scope = AbilityScope.open(serverPlayer, AbilityTriggerType.PLAYER_ATTEMPT_CONSUME_FUEL, abilityEvent)) {
                ItemFuel itemFuel = itemStack.get(UnshatteredDataComponents.FUEL.get());

                if (itemFuel != null && !scope.results.get(AbilityResult.CANCEL_EVENT)) {
                    itemStack.set(UnshatteredDataComponents.FUEL.get(), new ItemFuel(itemFuel.maxFuel(), Math.max(0, itemFuel.currentFuel() - 1)));
                }
            }

            try (AbilityScope _ = AbilityScope.open(serverPlayer, AbilityTriggerType.PLAYER_BREAK_MINING_BLOCK, abilityEvent)) {
                UnshatteredUtils.addBlockBrokenResultToInventory(blockHolder, player, UnshatteredAttributeValue.MINING_FORTUNE);

                ServerLevel serverLevel = (ServerLevel) level;
                serverLevel.getDataStorage().computeIfAbsent(RegenSavedData.ID).breakRegeneratingBlock(blockPos, serverLevel, player);
            }
        } else if (skill == PlayerSkillsAttachment.Skill.FARMING) {
            UnshatteredUtils.addBlockBrokenResultToInventory(blockHolder, player, UnshatteredAttributeValue.FARMING_FORTUNE);

            ServerLevel serverLevel = (ServerLevel) level;
            serverLevel.getDataStorage().computeIfAbsent(RegenSavedData.ID).breakRegeneratingBlock(blockPos, serverLevel, player);

            BlockPos blockAbovePos = blockPos.above();
            BlockState blockStateAbove = level.getBlockState(blockPos.above());
            if (blockStateAbove.is(UnshatteredBlocks.BREAKABLE_SUGARCANE_BLOCK) || blockStateAbove.is(UnshatteredBlocks.BREAKABLE_CACTUS_BLOCK)) {
                onBlockBreak(new BreakBlockEvent(level, blockAbovePos, blockStateAbove, player));
            }
        } else if (skill == PlayerSkillsAttachment.Skill.FORAGING) {
            if (blockState.is(BlockTags.FLOWERS)) {
                UnshatteredUtils.addBlockBrokenResultToInventory(blockHolder, player, UnshatteredAttributeValue.FORAGING_FORTUNE);
            } else {
                TreeSweepHandler.trySweep(player.level(), blockPos, player);
            }
        }

        serverPlayer.getStats().increment(player, Stats.BLOCK_MINED.get(blockHolder.value()), 1);
    }

    // to stop players from attempting to break blocks
    @SubscribeEvent
    public static void modifyBreakSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();
        Level level = player.level();
        Optional<BlockPos> blockPos = event.getPosition();

        if (blockPos.isEmpty()) {
            event.setNewSpeed(0.0f);
            return;
        }

        BlockState blockState = level.getBlockState(blockPos.get());
        Holder<Block> block = blockState.typeHolder();
        BlockBreakData blockBreakData = block.getData(UnshatteredDataMaps.BLOCK_BREAK_DATA);

        if (blockBreakData == null || !hasBreakingPowerRequirement(player, block)) {
            event.setNewSpeed(0.0f);
            return;
        }

        ItemStack itemStack = player.getMainHandItem();
        PlayerSkillsAttachment.Skill skill = blockBreakData.skill();
        float speed = 0.0f;
        boolean wrongTool = false;

        if (skill == PlayerSkillsAttachment.Skill.MINING) {
            ItemFuel itemFuel = itemStack.get(UnshatteredDataComponents.FUEL.get());
            if (!itemStack.is(ItemTags.PICKAXES)) {
                wrongTool = true;
            } else if (itemFuel == null || itemFuel.currentFuel() > 0) {
                speed = (float) player.getAttributeValue(UnshatteredAttributeValue.MINING_SPEED.holder);
            }
        } else if (skill == PlayerSkillsAttachment.Skill.FARMING) {
            if (itemStack.is(ItemTags.HOES)) {
                speed = 100.0f;
            } else {
                wrongTool = true;
            }
        } else if (skill == PlayerSkillsAttachment.Skill.FORAGING) {
            ItemAttributeModifiers itemAttributeModifiers = itemStack.get(DataComponents.ATTRIBUTE_MODIFIERS);
            boolean hasBreakingPowerModifier = itemAttributeModifiers != null && itemAttributeModifiers.modifiers().stream()
                    .anyMatch(entry -> entry.attribute().equals(UnshatteredAttributeValue.BREAKING_POWER.holder));

            if (itemStack.is(ItemTags.AXES) || !hasBreakingPowerModifier) {
                double sweep = player.getAttributeValue(UnshatteredAttributeValue.SWEEP.holder);
                speed = (float) (1 + (127 * sweep) / 119 - (sweep * sweep) / 3570);
            } else {
                wrongTool = true;
            }
        }

        event.setNewSpeed(speed);

        if (wrongTool && !level.isClientSide()) {
            PlayerStateAttachment playerStateAttachment = player.getData(UnshatteredAttachments.PLAYER_STATE);
            if (!playerStateAttachment.isFailedMessageFired()) {
                player.sendSystemMessage(Component.translatable("breaking_power.messages.unshattered.wrong_tool").withColor(UnshatteredUtils.RED));
                playerStateAttachment.setFailedMessageFired(true);
                player.syncData(UnshatteredAttachments.PLAYER_STATE);
            }
        }
    }

    /**
     * check if a player can break a given block based on their breaking power, sending a message if not
     * @param player player breaking the block
     * @param block block attempting to be broken
     * @return whether the block can be broken by the player
     */
    private static boolean hasBreakingPowerRequirement(Player player, Holder<Block> block) {
        int requiredBreakingPower = Objects.requireNonNullElse(block.getData(UnshatteredDataMaps.BLOCK_BREAKING_POWER_DATA), 0);
        int playerBreakingPower = (int) player.getAttributeValue(UnshatteredAttributeValue.BREAKING_POWER.holder);
        if (playerBreakingPower >= requiredBreakingPower) {
            return true;
        } else if (!player.level().isClientSide()) {
            PlayerStateAttachment playerStateAttachment = player.getData(UnshatteredAttachments.PLAYER_STATE);
            if (!playerStateAttachment.isFailedMessageFired()) {
                player.sendSystemMessage(
                        Component.translatable(player.getItemInHand(InteractionHand.MAIN_HAND).isEmpty() ? "breaking_power.messages.unshattered.hand" : "breaking_power.messages.unshattered.tool").withColor(UnshatteredUtils.RED)
                                .append(Component.translatable("breaking_power.messages.unshattered.generic_breaking_power_requirment_start"))
                                .append(Component.literal(requiredBreakingPower + UnshatteredAttributeValue.BREAKING_POWER.symbol).withColor(UnshatteredAttributeValue.BREAKING_POWER.colour))
                                .append(Component.translatable("breaking_power.messages.unshattered.generic_breaking_power_requirment_end"))
                                .append(".")
                );
            }
            playerStateAttachment.setFailedMessageFired(true);
            player.syncData(UnshatteredAttachments.PLAYER_STATE);
        }

        return false;
    }
}