package io.github.moosyu.data.datagen;

import io.github.moosyu.data.ItemCount;
import io.github.moosyu.data.NpcData;
import io.github.moosyu.data.VendorItem;
import io.github.moosyu.data.attachments.PlayerSkillsAttachment;
import io.github.moosyu.blocks.UnshatteredBlocks;
import io.github.moosyu.data.attachments.PlayerPowderAttachment;
import io.github.moosyu.data.drops.*;
import io.github.moosyu.player.fishing.FishingCondition;
import io.github.moosyu.player.fishing.FishingWeightEntry;
import io.github.moosyu.data.regions.Region;
import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.entities.decoration.present.PresentTypes;
import io.github.moosyu.items.ItemRange;
import io.github.moosyu.items.ItemType;
import io.github.moosyu.items.UnshatteredItems;
import io.github.moosyu.items.UnshatteredRarity;
import io.github.moosyu.player.foraging.TreeType;
import io.github.moosyu.spawning.EntitySpawnPoint;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jspecify.annotations.NonNull;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import static io.github.moosyu.data.UnshatteredDataMaps.*;

public class UnshatteredDataMapProvider extends DataMapProvider {
    public UnshatteredDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.@NonNull Provider provider) {
        final Builder<BlockBreakData, Block> BLOCK_BREAK_BUILDER = builder(BLOCK_BREAK_DATA);

        setBaseData(Items.END_STONE, ItemType.MATERIAL, 2);
        setBaseData(Items.DIAMOND, ItemType.MATERIAL, 8);
        setBaseData(Items.COBBLESTONE, ItemType.MATERIAL, 1);
        setBaseData(Items.IRON_HELMET, ItemType.HELMET, 2);
        setBaseData(Items.IRON_CHESTPLATE, ItemType.CHESTPLATE, 3);
        setBaseData(Items.IRON_LEGGINGS, ItemType.LEGGINGS, 3);
        setBaseData(Items.IRON_BOOTS, ItemType.BOOTS, 2);
        setBaseData(Items.DIAMOND_HELMET, ItemType.HELMET, UnshatteredRarity.UNCOMMON, 3);
        setBaseData(Items.DIAMOND_CHESTPLATE, ItemType.CHESTPLATE, UnshatteredRarity.UNCOMMON, 5);
        setBaseData(Items.DIAMOND_LEGGINGS, ItemType.LEGGINGS, UnshatteredRarity.UNCOMMON, 4);
        setBaseData(Items.DIAMOND_BOOTS, ItemType.BOOTS, UnshatteredRarity.UNCOMMON, 3);
        setBaseData(Items.GOLD_INGOT, ItemType.MATERIAL, 4);
        setBaseData(Items.GOLD_BLOCK, ItemType.MATERIAL, 27);
        setBaseData(Items.DIAMOND, ItemType.MATERIAL, 8);
        setBaseData(Items.DIAMOND_BLOCK, ItemType.MATERIAL, 72);
        setBaseData(Items.EMERALD, ItemType.MATERIAL, 4);
        setBaseData(Items.EMERALD_BLOCK, ItemType.MATERIAL, 36);
        setBaseData(Items.IRON_INGOT, ItemType.MATERIAL, 2);
        setBaseData(Items.IRON_BLOCK, ItemType.MATERIAL, 18);
        setBaseData(Items.COAL, ItemType.MATERIAL, 2);
        setBaseData(Items.COAL_BLOCK, ItemType.MATERIAL, 18);
        setBaseData(Items.LAPIS_LAZULI, ItemType.MATERIAL, 1);
        setBaseData(Items.LAPIS_BLOCK, ItemType.MATERIAL, 9);
        setBaseData(Items.REDSTONE, ItemType.MATERIAL, 1);
        setBaseData(Items.REDSTONE_BLOCK, ItemType.MATERIAL, 9);
        setBaseData(Items.OAK_LOG, ItemType.MATERIAL, 2);
        setBaseData(Items.BIRCH_LOG, ItemType.MATERIAL, 2);
        setBaseData(Items.SPRUCE_LOG, ItemType.MATERIAL, 2);
        setBaseData(Items.JUNGLE_LOG, ItemType.MATERIAL, 2);
        setBaseData(Items.ACACIA_LOG, ItemType.MATERIAL, 2);
        setBaseData(Items.DARK_OAK_LOG, ItemType.MATERIAL, 2);
        setBaseData(Items.ENCHANTED_BOOK, ItemType.ENCHANTED_BOOK, UnshatteredRarity.RARE, 0);
        setBaseData(Items.POISONOUS_POTATO, ItemType.MATERIAL, 10);
        setBaseData(Items.BONE, ItemType.MATERIAL, 2);
        setBaseData(Items.FLINT, ItemType.MATERIAL, 4);
        setBaseData(Items.STRING, ItemType.MATERIAL, 3);
        setBaseData(Items.CLAY_BALL, ItemType.MATERIAL, 3);
        setBaseData(Items.INK_SAC, ItemType.MATERIAL, 2);
        setBaseData(Items.LILY_PAD, ItemType.MATERIAL, 10);
        setBaseData(Items.PRISMARINE_SHARD, ItemType.MATERIAL, 5);
        setBaseData(Items.PRISMARINE_CRYSTALS, ItemType.MATERIAL, 5);
        setBaseData(Items.PUFFERFISH, ItemType.MATERIAL, 15);
        setBaseData(Items.COD, ItemType.MATERIAL, 6);
        setBaseData(Items.SALMON, ItemType.MATERIAL, 10);
        setBaseData(Items.SPONGE, ItemType.MATERIAL, 50);
        setBaseData(Items.TROPICAL_FISH, ItemType.MATERIAL, 20);
        setBaseData(Items.HONEYCOMB, ItemType.MATERIAL, 100);
        setBaseData(Items.ICE, ItemType.MATERIAL, 1);
        setBaseData(Items.WOODEN_PICKAXE, ItemType.PICKAXE, 1);
        setBaseData(Items.GOLDEN_PICKAXE, ItemType.PICKAXE, 6);
        setBaseData(Items.STONE_PICKAXE, ItemType.PICKAXE, 2);
        setBaseData(Items.IRON_PICKAXE, ItemType.PICKAXE, 4);
        setBaseData(Items.DIAMOND_PICKAXE, ItemType.PICKAXE, UnshatteredRarity.UNCOMMON, 12);
        setBaseData(Items.WOODEN_SWORD, ItemType.SWORD, 1);
        setBaseData(Items.STONE_SWORD, ItemType.SWORD, 1);
        setBaseData(Items.IRON_SWORD, ItemType.SWORD, 3);
        setBaseData(Items.GOLDEN_SWORD, ItemType.SWORD, 4);
        setBaseData(Items.DIAMOND_SWORD, ItemType.SWORD, UnshatteredRarity.UNCOMMON, 8);
        setBaseData(Items.BOW, ItemType.BOW, 3);
        setBaseData(Items.CROSSBOW, ItemType.CROSSBOW, UnshatteredRarity.UNCOMMON, 100);
        setBaseData(Items.POPPY, ItemType.FUEL, UnshatteredRarity.COMMON, 2);
        setBaseData(Items.DANDELION, ItemType.FUEL, UnshatteredRarity.COMMON, 2);
        setBaseData(UnshatteredItems.ENCHANTED_WHEAT, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 960);
        setBaseData(UnshatteredItems.ENCHANTED_CARROT, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 480);
        setBaseData(UnshatteredItems.ENCHANTED_POTATO, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 480);
        setBaseData(UnshatteredItems.ROOKIE_HOE, ItemType.HOE, UnshatteredRarity.COMMON, 3);
        setBaseData(Items.MELON_SLICE, ItemType.MATERIAL, UnshatteredRarity.COMMON, 2);
        setBaseData(UnshatteredItems.ENCHANTED_MELON_SLICE, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 320);
        setBaseData(UnshatteredItems.ENCHANTED_MELON, ItemType.MATERIAL, UnshatteredRarity.RARE, 51200);
        setBaseData(Items.SUGAR_CANE, ItemType.MATERIAL, UnshatteredRarity.COMMON, 4);
        setBaseData(UnshatteredItems.ENCHANTED_SUGAR, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 640);
        setBaseData(UnshatteredItems.ENCHANTED_SUGAR_CANE, ItemType.MATERIAL, UnshatteredRarity.RARE, 102400);
        setBaseData(Items.PUMPKIN, ItemType.MATERIAL, UnshatteredRarity.COMMON, 10);
        setBaseData(UnshatteredItems.ENCHANTED_PUMPKIN, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 1600);
        setBaseData(Items.COCOA_BEANS, ItemType.MATERIAL, UnshatteredRarity.COMMON, 3);
        setBaseData(UnshatteredItems.ENCHANTED_COCOA_BEANS, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 480);
        setBaseData(UnshatteredItems.ENCHANTED_COOKIE, ItemType.MATERIAL, UnshatteredRarity.RARE, 76800);
        setBaseData(Items.RED_MUSHROOM, ItemType.MATERIAL, UnshatteredRarity.COMMON, 10);
        setBaseData(Items.BROWN_MUSHROOM, ItemType.MATERIAL, UnshatteredRarity.COMMON, 10);
        setBaseData(UnshatteredItems.ENCHANTED_RED_MUSHROOM, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 1600);
        setBaseData(UnshatteredItems.ENCHANTED_BROWN_MUSHROOM, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 1600);
        setBaseData(UnshatteredItems.ENCHANTED_RED_MUSHROOM_BLOCK, ItemType.MATERIAL, UnshatteredRarity.RARE, 256000);
        setBaseData(UnshatteredItems.ENCHANTED_BROWN_MUSHROOM_BLOCK, ItemType.MATERIAL, UnshatteredRarity.RARE, 256000);
        setBaseData(Items.SAND, ItemType.MATERIAL, UnshatteredRarity.COMMON, 2);
        setBaseData(UnshatteredItems.ENCHANTED_SAND, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 320);
        setBaseData(Items.CACTUS, ItemType.MATERIAL, UnshatteredRarity.COMMON, 4);
        setBaseData(UnshatteredItems.ENCHANTED_CACTUS_GREEN, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 640);
        setBaseData(UnshatteredItems.ENCHANTED_CACTUS, ItemType.MATERIAL, UnshatteredRarity.RARE, 102400);
        setBaseData(UnshatteredItems.ENCHANTED_BAKED_POTATO, ItemType.MATERIAL, UnshatteredRarity.RARE, 76800);
        setBaseData(UnshatteredItems.ENCHANTED_HAY_BALE, ItemType.MATERIAL, UnshatteredRarity.RARE, 153600);
        setBaseData(UnshatteredItems.ENCHANTED_GOLDEN_CARROT, ItemType.MATERIAL, UnshatteredRarity.RARE, 61440);
        setBaseData(UnshatteredItems.POLISHED_PUMPKIN, ItemType.MATERIAL, UnshatteredRarity.RARE, 256000);
        setBaseData(UnshatteredItems.STRETCHING_STICK, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 2000);
        setBaseData(UnshatteredItems.FIGSTONE, ItemType.MATERIAL, UnshatteredRarity.RARE, 204800);
        setBaseData(UnshatteredItems.PLASMA, ItemType.MATERIAL, UnshatteredRarity.RARE, 20000);
        setBaseData(UnshatteredItems.BEJEWELED_HANDLE, ItemType.MATERIAL, UnshatteredRarity.RARE, 10000);
        setBaseData(UnshatteredItems.BAT_ARTIFACT, ItemType.TALISMAN, UnshatteredRarity.EPIC, 35000);
        setBaseData(UnshatteredItems.GREEN_CANDY, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 500);
        setBaseData(UnshatteredItems.PURPLE_CANDY, ItemType.MATERIAL, UnshatteredRarity.EPIC, 5000);
        setBaseData(UnshatteredItems.LAPIS_HELMET, ItemType.HELMET, UnshatteredRarity.UNCOMMON, 1000);
        setBaseData(UnshatteredItems.LAPIS_CHESTPLATE, ItemType.CHESTPLATE, UnshatteredRarity.UNCOMMON, 1000);
        setBaseData(UnshatteredItems.LAPIS_LEGGINGS, ItemType.LEGGINGS, UnshatteredRarity.UNCOMMON, 1000);
        setBaseData(UnshatteredItems.LAPIS_BOOTS, ItemType.BOOTS, UnshatteredRarity.UNCOMMON, 1000);
        setBaseData(UnshatteredItems.ENCHANTED_GUNPOWDER, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 640);
        setBaseData(UnshatteredItems.ENCHANTED_SLIME_BALL, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 800);
        setBaseData(UnshatteredItems.ENCHANTED_SLIME_BLOCK, ItemType.MATERIAL, UnshatteredRarity.RARE, 128000);
        setBaseData(UnshatteredItems.BEGINNER_AGRONOMY_SACK, ItemType.SACK, UnshatteredRarity.COMMON, 100);
        setBaseData(UnshatteredItems.MINER_HELMET, ItemType.HELMET, UnshatteredRarity.RARE, 1500);
        setBaseData(UnshatteredItems.MINER_CHESTPLATE, ItemType.CHESTPLATE, UnshatteredRarity.RARE, 1500);
        setBaseData(UnshatteredItems.MINER_LEGGINGS, ItemType.LEGGINGS, UnshatteredRarity.RARE, 1500);
        setBaseData(UnshatteredItems.MINER_BOOTS, ItemType.BOOTS, UnshatteredRarity.RARE, 1500);
        setBaseData(UnshatteredItems.REDSTONE_SWORD, ItemType.BOOTS, UnshatteredRarity.RARE, 1250);
        setBaseData(UnshatteredItems.STARTER_MAGMA_ROD, ItemType.FISHING_ROD, UnshatteredRarity.UNCOMMON, 1250);
        setBaseData(UnshatteredItems.COMMON_HOOK, ItemType.HOOK, UnshatteredRarity.COMMON, 1000);
        setBaseData(UnshatteredItems.SPEEDY_LINE, ItemType.LINE, UnshatteredRarity.UNCOMMON, 10000);
        setBaseData(UnshatteredItems.PRISMARINE_SINKER, ItemType.SINKER, UnshatteredRarity.COMMON, 50);
        setBaseData(UnshatteredItems.ENCHANTED_RAW_MUTTON, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 800);
        setBaseData(UnshatteredItems.ENCHANTED_COOKED_MUTTON, ItemType.MATERIAL, UnshatteredRarity.RARE, 128000);
        setBaseData(UnshatteredItems.ENCHANTED_RAW_RABBIT, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 640);
        setBaseData(UnshatteredItems.ENCHANTED_COOKED_RABBIT, ItemType.MATERIAL, UnshatteredRarity.RARE, 102400);
        setBaseData(UnshatteredItems.KRAMPUS_HELMET, ItemType.HELMET, UnshatteredRarity.EPIC, 2000000);
        setBaseData(UnshatteredItems.WHITE_PRESENT, ItemType.MATERIAL, UnshatteredRarity.COMMON, 1000);
        setBaseData(UnshatteredItems.GREEN_PRESENT, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 2000);
        setBaseData(UnshatteredItems.RED_PRESENT, ItemType.MATERIAL, UnshatteredRarity.RARE, 5000);
        setBaseData(UnshatteredItems.GOLDEN_PRESENT, ItemType.MATERIAL, UnshatteredRarity.LEGENDARY, 2000000);
        setBaseData(UnshatteredItems.WINTER_SACK, ItemType.SACK, UnshatteredRarity.RARE, 500);
        setBaseData(UnshatteredItems.ENCHANTED_SNOW_BLOCK, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 600);
        setBaseData(UnshatteredItems.SNOWMAN_MASK, ItemType.MATERIAL, UnshatteredRarity.RARE, 1500000);
        setBaseData(UnshatteredItems.WHITE_PRESENT_SNOW_GLOBE, ItemType.TALISMAN, UnshatteredRarity.COMMON, 10000);
        setBaseData(UnshatteredItems.GREEN_PRESENT_SNOW_GLOBE, ItemType.TALISMAN, UnshatteredRarity.UNCOMMON, 20000);
        setBaseData(UnshatteredItems.BLUE_PRESENT_SNOW_GLOBE, ItemType.TALISMAN, UnshatteredRarity.RARE, 30000);
        setBaseData(UnshatteredItems.PURPLE_PRESENT_SNOW_GLOBE, ItemType.TALISMAN, UnshatteredRarity.EPIC, 40000);
        setBaseData(UnshatteredItems.GOLDEN_PRESENT_SNOW_GLOBE, ItemType.TALISMAN, UnshatteredRarity.LEGENDARY, 50000);
        setBaseData(UnshatteredItems.NORTH_STAR, ItemType.MATERIAL, UnshatteredRarity.SPECIAL, 1000);
        setBaseData(UnshatteredItems.FESTIVE_SINKER, ItemType.SINKER, UnshatteredRarity.RARE, 1000);
        setBaseData(UnshatteredItems.FROSTY_ARM, ItemType.WAND, UnshatteredRarity.RARE, 25000);
        setBaseData(UnshatteredItems.HILT_OF_TRUE_ICE, ItemType.MATERIAL, UnshatteredRarity.LEGENDARY, 100000);
        setBaseData(UnshatteredItems.YETI_SWORD, ItemType.SWORD, UnshatteredRarity.LEGENDARY, 1000000);
        setBaseData(UnshatteredItems.WITCH_HAT, ItemType.HELMET, UnshatteredRarity.RARE, 1000);
        setBaseData(UnshatteredItems.ENCHANTED_GLOWSTONE, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 320);
        setBaseData(UnshatteredItems.ENCHANTED_GLOWSTONE_BLOCK, ItemType.MATERIAL, UnshatteredRarity.RARE, 51200);
        setBaseData(Items.COPPER_INGOT, ItemType.MATERIAL, UnshatteredRarity.COMMON, 1);
        setBaseData(UnshatteredItems.ENCHANTED_COPPER_INGOT, ItemType.MATERIAL, UnshatteredRarity.UNCOMMON, 160);
        setBaseData(UnshatteredItems.ENCHANTED_COPPER_BLOCK, ItemType.MATERIAL, UnshatteredRarity.RARE, 25600);
        setBaseData(Items.GLOWSTONE_DUST, ItemType.MATERIAL, UnshatteredRarity.COMMON, 2);
        setBaseData(Items.GLOWSTONE, ItemType.MATERIAL, UnshatteredRarity.COMMON, 18);
        setBaseData(Items.SNOW_BLOCK, ItemType.MATERIAL, UnshatteredRarity.COMMON, 4);
        setBaseData(UnshatteredItems.SAND_CAKED_BONE, ItemType.MATERIAL, UnshatteredRarity.COMMON, 15);
        setBaseData(UnshatteredItems.OASIS_TALISMAN, ItemType.TALISMAN, UnshatteredRarity.UNCOMMON, 250);
        setBaseData(UnshatteredItems.SNOWSUIT_HELMET, ItemType.HELMET, UnshatteredRarity.EPIC, 4000);
        setBaseData(UnshatteredItems.SNOWSUIT_CHESTPLATE, ItemType.CHESTPLATE, UnshatteredRarity.EPIC, 4000);
        setBaseData(UnshatteredItems.SNOWSUIT_LEGGINGS, ItemType.LEGGINGS, UnshatteredRarity.EPIC, 4000);
        setBaseData(UnshatteredItems.SNOWSUIT_BOOTS, ItemType.BOOTS, UnshatteredRarity.EPIC, 4000);

        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_FIG_LOG_BLOCK, new ItemRange(UnshatteredItems.FIG_LOG.get()), PlayerSkillsAttachment.Skill.FORAGING, 15);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_STONE_BLOCK, new ItemRange(Items.COBBLESTONE), PlayerSkillsAttachment.Skill.MINING, 1);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK, new ItemRange(Items.COBBLESTONE), PlayerSkillsAttachment.Skill.MINING, 1);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_COAL_ORE_BLOCK, new ItemRange(Items.COAL), PlayerSkillsAttachment.Skill.MINING, 4);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_IRON_ORE_BLOCK, new ItemRange(Items.IRON_INGOT), PlayerSkillsAttachment.Skill.MINING, 5);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_COPPER_ORE_BLOCK, new ItemRange(Items.COPPER_INGOT, 2, 5), PlayerSkillsAttachment.Skill.MINING, 5);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_GOLD_ORE_BLOCK, new ItemRange(Items.GOLD_INGOT), PlayerSkillsAttachment.Skill.MINING, 6);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_REDSTONE_ORE_BLOCK, new ItemRange(Items.REDSTONE, 4, 5), PlayerSkillsAttachment.Skill.MINING, 7);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_EMERALD_ORE_BLOCK, new ItemRange(Items.EMERALD), PlayerSkillsAttachment.Skill.MINING, 9);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_DIAMOND_ORE_BLOCK, new ItemRange(Items.DIAMOND), PlayerSkillsAttachment.Skill.MINING, 10);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_LAPIS_ORE_BLOCK, new ItemRange(Items.LAPIS_LAZULI, 4, 9), PlayerSkillsAttachment.Skill.MINING, 7);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.PURE_DIAMOND_BLOCK, new ItemRange(Items.DIAMOND, 8, 10), PlayerSkillsAttachment.Skill.MINING, 20);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_OBSIDIAN_BLOCK, new ItemRange(Items.OBSIDIAN), PlayerSkillsAttachment.Skill.MINING, 20);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_OAK_LOG_BLOCK, new ItemRange(Items.OAK_LOG), PlayerSkillsAttachment.Skill.FORAGING, 6);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_BIRCH_LOG_BLOCK, new ItemRange(Items.BIRCH_LOG), PlayerSkillsAttachment.Skill.FORAGING, 6);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_SPRUCE_LOG_BLOCK, new ItemRange(Items.SPRUCE_LOG), PlayerSkillsAttachment.Skill.FORAGING, 6);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_JUNGLE_LOG_BLOCK, new ItemRange(Items.JUNGLE_LOG), PlayerSkillsAttachment.Skill.FORAGING, 6);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_ACACIA_LOG_BLOCK, new ItemRange(Items.ACACIA_LOG), PlayerSkillsAttachment.Skill.FORAGING, 6);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_DARK_OAK_LOG_BLOCK, new ItemRange(Items.DARK_OAK_LOG), PlayerSkillsAttachment.Skill.FORAGING, 6);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_ICE_BLOCK, new ItemRange(Items.ICE), PlayerSkillsAttachment.Skill.MINING, 0.5f);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_TITANIUM_BLOCK, new ItemRange(UnshatteredItems.TITANIUM.get(), 2), PlayerSkillsAttachment.Skill.MINING, 100);
        createSimpleBlockDropData(BLOCK_BREAK_BUILDER, UnshatteredBlocks.BREAKABLE_SAND_BLOCK, new ItemRange(Items.SAND), PlayerSkillsAttachment.Skill.MINING, 3);

        builder(BLOCK_BREAK_DATA)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_COBBLED_MITHRIL_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.MINING, 25, List.of(new DropData(new ItemRange(UnshatteredItems.MITHRIL.get())),
                                new DropData(new ItemRange(Items.COBBLESTONE, 1, 3)),
                                new DropData(PlayerPowderAttachment.Type.MITHRIL_POWDER, 2))
                        ), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_SOFT_MITHRIL_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.MINING,
                                35,
                                List.of(new DropData(new ItemRange(UnshatteredItems.MITHRIL.get(), 2, 4)),
                                        new DropData(PlayerPowderAttachment.Type.MITHRIL_POWDER, 1)
                                )
                        ), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_HARD_MITHRIL_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.MINING, 45, List.of(new DropData(new ItemRange(UnshatteredItems.MITHRIL.get(), 2, 5)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_MITHRIL.get()), 0.01f),
                                new DropData(PlayerPowderAttachment.Type.MITHRIL_POWDER, 2))
                        ), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_POTATO_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 8, List.of(new DropData(new ItemRange(Items.POTATO, 2, 5)),
                                new DropData(new ItemRange(Items.POISONOUS_POTATO), 0.02f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_POTATO.get(), 1, 2), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_POTATO.get(), 10, 16), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_BAKED_POTATO.get()), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.GIANT_POTATO.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 23, List.of(new DropData(new ItemRange(Items.POTATO, 9, 11)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_POTATO.get(), 4, 7), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_POTATO.get(), 16, 24), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_BAKED_POTATO.get(), 1, 2), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_WHEAT_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 8, List.of(new DropData(new ItemRange(Items.WHEAT, 1, 2)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_WHEAT.get(), 2, 3), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_WHEAT.get(), 5, 9), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_HAY_BALE.get()), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_CARROT_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 8, List.of(new DropData(new ItemRange(Items.CARROT, 2, 5)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_CARROT.get(), 1, 2), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_CARROT.get(), 10, 14), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_GOLDEN_CARROT.get()), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.GIANT_CARROT.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 19, List.of(new DropData(new ItemRange(Items.CARROT, 6, 9)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_CARROT.get(), 4, 9), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_CARROT.get(), 15, 19), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_GOLDEN_CARROT.get(), 2, 3), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_SUGARCANE_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 4, List.of(new DropData(new ItemRange(Items.SUGAR_CANE)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_SUGAR.get(), 1, 2), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_SUGAR.get(), 6, 9), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_SUGAR_CANE.get()), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_RED_MUSHROOM.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 12, List.of(new DropData(new ItemRange(Items.RED_MUSHROOM)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_RED_MUSHROOM.get(), 1, 3), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_RED_MUSHROOM.get(), 7, 8), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_RED_MUSHROOM_BLOCK.get()), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_BROWN_MUSHROOM.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 12, List.of(new DropData(new ItemRange(Items.BROWN_MUSHROOM)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_BROWN_MUSHROOM.get(), 1, 3), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_BROWN_MUSHROOM.get(), 7, 8), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_BROWN_MUSHROOM_BLOCK.get()), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_RED_MUSHROOM_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 18, List.of(new DropData(new ItemRange(Items.RED_MUSHROOM, 3, 5)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_RED_MUSHROOM.get(), 3, 5), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_RED_MUSHROOM.get(), 10, 14), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_RED_MUSHROOM_BLOCK.get(), 1, 3), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_BROWN_MUSHROOM_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 18, List.of(new DropData(new ItemRange(Items.BROWN_MUSHROOM, 3, 5)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_BROWN_MUSHROOM.get(), 3, 5), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_BROWN_MUSHROOM.get(), 10, 14), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_BROWN_MUSHROOM_BLOCK.get(), 1, 3), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_COCOA_BEAN_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 8, List.of(new DropData(new ItemRange(Items.COCOA_BEANS, 3, 4)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_COCOA_BEANS.get(), 6, 9), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_COCOA_BEANS.get(), 14, 18), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_COOKIE.get(), 3, 6), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_MELON_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 8, List.of(new DropData(new ItemRange(Items.MELON_SLICE, 3, 7)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_MELON_SLICE.get(), 5, 10), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_MELON_SLICE.get(), 17, 23), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_MELON.get(), 1, 3), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_PUMPKIN_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 9, List.of(new DropData(new ItemRange(Items.PUMPKIN)),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_PUMPKIN.get(), 4, 6), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_PUMPKIN.get(), 12, 17), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.POLISHED_PUMPKIN.get(), 1, 2), 0.00001f)
                        )), false
                ).add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_CACTUS_BLOCK.get()),
                        createBlockBreakData(PlayerSkillsAttachment.Skill.FARMING, 4, List.of(new DropData(new ItemRange(Items.CACTUS)),
                                new DropData(new ItemRange(Items.CACTUS_FLOWER), 0.1f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_CACTUS_GREEN.get(), 5, 8), 0.001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_CACTUS_GREEN.get(), 11, 16), 0.0001f),
                                new DropData(new ItemRange(UnshatteredItems.ENCHANTED_CACTUS.get(), 1, 2), 0.00001f)
                        )), false
                );

        builder(FISHABLE_ITEMS_EXP_DATA)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.COD), 0.5f, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.SALMON), 0.7f, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.PUFFERFISH), 1.0f, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.TROPICAL_FISH), 2.0f, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.PRISMARINE_SHARD), 0.5f, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.PRISMARINE_CRYSTALS), 0.5f, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.CLAY_BALL), 0.1f, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.SPONGE), 4.0f, false);

        builder(FISHABLE_MOBS_EXP_DATA)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.SQUID), 25.0f, false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.GLOW_SQUID), 90.0f, false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.SEA_WALKER.get()), 30.0f, false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.OASIS_SHEEP.get()), 40.0f, false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.OASIS_RABBIT.get()), 40.0f, false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.FROZEN_STEVE.get()), 25.0f, false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.GRINCH.get()), 300.0f, false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.FROSTY.get()), 200.0f, false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.YETI.get()), 1000.0f, false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.SEA_WITCH.get()), 350.0f, false);

        builder(COMBATABLE_MOBS_LOOT_DATA)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.ZOMBIE),
                        List.of(new MobItemDropData(Items.ROTTEN_FLESH, false),
                                new MobItemDropData(Items.POISONOUS_POTATO, 0.02f, true),
                                new MobItemDropData(Items.POTATO, 0.01f, true),
                                new MobItemDropData(Items.CARROT, 0.01f, true),
                                new MobItemDropData(Items.IRON_SWORD, 0.001f, true),
                                new MobItemDropData(1, 8),
                                new MobItemDropData(6.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.SKELETON),
                        List.of(new MobItemDropData(Items.BONE, 1, 2, 1.0f, false),
                                new MobItemDropData(Items.CROSSBOW, 1, 0.001f, true)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.SLIME),
                        List.of(new MobItemDropData(Items.SLIME_BALL, false)), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.SPIDER),
                        List.of(new MobItemDropData(Items.STRING, false),
                                new MobItemDropData(Items.SPIDER_EYE, 0.5f, false),
                                new MobItemDropData(1, 8),
                                new MobItemDropData(8.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.CAVE_SPIDER),
                        List.of(new MobItemDropData(Items.STRING, false),
                                new MobItemDropData(Items.SPIDER_EYE, 0.5f, false),
                                new MobItemDropData(1, 8),
                                new MobItemDropData(8.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.WITCH),
                        List.of(new MobItemDropData(Items.GUNPOWDER, 0.5f, false),
                                new MobItemDropData(Items.GLOWSTONE_DUST, 0.5f, false),
                                new MobItemDropData(Items.GLASS_BOTTLE, 1, 2, 0.2f, false),
                                new MobItemDropData(1),
                                new MobItemDropData(15.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.ENDERMAN),
                        List.of(new MobItemDropData(Items.ENDER_PEARL, false),
                                new MobItemDropData(2, 12),
                                new MobItemDropData(15.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.BAT),
                        List.of(new MobItemDropData(UnshatteredItems.BAT_TALISMAN.get(), 0.01f, true),
                                new MobItemDropData(100),
                                new MobItemDropData(33.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.CREEPER),
                        List.of(new MobItemDropData(Items.GUNPOWDER, false),
                                new MobItemDropData(2),
                                new MobItemDropData(8.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.BLAZE),
                        List.of(new MobItemDropData(Items.BLAZE_ROD, false),
                                new MobItemDropData(3),
                                new MobItemDropData(10.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.SQUID),
                        List.of(new MobItemDropData(Items.INK_SAC, 1, 2, 1.0f, false),
                                new MobItemDropData(Items.LILY_PAD, false),
                                new MobItemDropData(5),
                                new MobItemDropData(75.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.GLOW_SQUID),
                        List.of(new MobItemDropData(Items.INK_SAC, 3, 6, 1.0f, false),
                                new MobItemDropData(Items.LILY_PAD, false),
                                new MobItemDropData(UnshatteredItems.GLOW_SQUID_BOOTS.get(), 0.08f, true),
                                new MobItemDropData(5),
                                new MobItemDropData(36.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.SHEEP),
                        List.of(new MobItemDropData(Items.MUTTON, 1, 2, 1.0f, false),
                                new MobItemDropData(Items.WHITE_WOOL, false),
                                new MobItemDropData(3.0f, PlayerSkillsAttachment.Skill.FARMING)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.COW),
                        List.of(new MobItemDropData(Items.BEEF, false),
                                new MobItemDropData(Items.LEATHER, false),
                                new MobItemDropData(3.0f, PlayerSkillsAttachment.Skill.FARMING)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.CHICKEN),
                        List.of(new MobItemDropData(Items.FEATHER, false),
                                new MobItemDropData(Items.CHICKEN, false),
                                new MobItemDropData(2.0f, PlayerSkillsAttachment.Skill.FARMING)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.RABBIT),
                        List.of(new MobItemDropData(Items.RABBIT, false),
                                new MobItemDropData(Items.RABBIT_HIDE, 0.7f, false),
                                new MobItemDropData(Items.RABBIT_FOOT, 0.7f, false),
                                new MobItemDropData(5.0f, PlayerSkillsAttachment.Skill.FARMING)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.PIG),
                        List.of(new MobItemDropData(Items.PORKCHOP, false),
                                new MobItemDropData(3.0f, PlayerSkillsAttachment.Skill.FARMING)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.MOOSHROOM),
                        List.of(new MobItemDropData(Items.BEEF, false),
                                new MobItemDropData(Items.RED_MUSHROOM, 1, 4, 1.0f, false),
                                new MobItemDropData(Items.LEATHER, false),
                                new MobItemDropData(5.0f, PlayerSkillsAttachment.Skill.FARMING)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.ENDERMITE),
                        List.of(new MobItemDropData(Items.END_STONE, 1, 2, 1.0f, false),
                                new MobItemDropData(10),
                                new MobItemDropData(20.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.SNEAKY_CREEPER.get()),
                        List.of(new MobItemDropData(Items.GUNPOWDER, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_GUNPOWDER, 0.005f, true),
                                new MobItemDropData(1),
                                new MobItemDropData(7.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.LAPIS_ZOMBIE.get()),
                        List.of(new MobItemDropData(Items.ROTTEN_FLESH, 1, 2, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.LAPIS_HELMET, 0.01f, true),
                                new MobItemDropData(UnshatteredItems.LAPIS_CHESTPLATE, 0.01f, true),
                                new MobItemDropData(UnshatteredItems.LAPIS_LEGGINGS, 0.01f, true),
                                new MobItemDropData(UnshatteredItems.LAPIS_BOOTS, 0.01f, true),
                                new MobItemDropData(5),
                                new MobItemDropData(9.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.SLIME_CHILD.get()),
                        List.of(new MobItemDropData(Items.SLIME_BALL, false),
                                new MobItemDropData(1),
                                new MobItemDropData(6.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.EMERALD_SLIME.get()),
                        List.of(new MobItemDropData(Items.SLIME_BALL, 1, 3, 1.0f, false),
                                new MobItemDropData(Items.SLIME_BALL, 1, 0.5f, false),
                                new MobItemDropData(3),
                                new MobItemDropData(8.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.MASSIVE_EMERALD_SLIME.get()),
                        List.of(new MobItemDropData(Items.SLIME_BALL, 5, 10, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_SLIME_BALL, 0.01f, true),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_SLIME_BLOCK, 0.0001f, true),
                                new MobItemDropData(5),
                                new MobItemDropData(24.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.SKELETON_MINER.get()),
                        List.of(new MobItemDropData(Items.BONE, 1, 2, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.MINER_HELMET, 0.01f, true),
                                new MobItemDropData(UnshatteredItems.MINER_CHESTPLATE, 0.01f, true),
                                new MobItemDropData(UnshatteredItems.MINER_LEGGINGS, 0.01f, true),
                                new MobItemDropData(UnshatteredItems.MINER_BOOTS, 0.01f, true),
                                new MobItemDropData(4),
                                new MobItemDropData(16.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.REDSTONE_PIGMAN.get()),
                        List.of(new MobItemDropData(Items.REDSTONE, 1, 5, 1.0f, false),
                                new MobItemDropData(Items.REDSTONE, 2, 4, 0.5f, false),
                                new MobItemDropData(UnshatteredItems.REDSTONE_SWORD, 0.01f, true),
                                new MobItemDropData(12),
                                new MobItemDropData(20.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.SEA_WALKER.get()),
                        List.of(new MobItemDropData(Items.ROTTEN_FLESH, 5, 1.0f, false),
                                new MobItemDropData(Items.ROTTEN_FLESH, 2, 0.5f, false),
                                new MobItemDropData(Items.ROTTEN_FLESH, 1, 0.25f, false),
                                new MobItemDropData(Items.COD, 2, 3, 1.0f, false),
                                new MobItemDropData(Items.COD, 1, 4, 1.0f, false),
                                new MobItemDropData(1),
                                new MobItemDropData(10.0f)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.OASIS_SHEEP.get()),
                        List.of(new MobItemDropData(Items.MUTTON, 1, 1.0f, false),
                                new MobItemDropData(Items.WHITE_WOOL, 1, 1.0f, false),
                                new MobItemDropData(Items.LILY_PAD, 1, 1.0f, false),
                                new MobItemDropData(Items.LILY_PAD, 1, 0.5f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_RAW_MUTTON, 10, 15, 0.05f, true),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_COOKED_MUTTON, 1, 0.001f, true),
                                new MobItemDropData(4),
                                new MobItemDropData(15.0f, PlayerSkillsAttachment.Skill.FARMING)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.OASIS_RABBIT.get()),
                        List.of(new MobItemDropData(Items.LILY_PAD, 1, 1.0f, false),
                                new MobItemDropData(Items.LILY_PAD, 1, 0.5f, false),
                                new MobItemDropData(Items.RABBIT, 1, 1.0f, false),
                                new MobItemDropData(Items.RABBIT_FOOT, 1, 0.7f, false),
                                new MobItemDropData(Items.RABBIT_HIDE, 1, 0.7f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_RAW_RABBIT, 10, 15, 0.05f, true),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_COOKED_RABBIT, 1, 0.001f, true),
                                new MobItemDropData(4),
                                new MobItemDropData(15.0f, PlayerSkillsAttachment.Skill.FARMING)
                        ), false)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.FROZEN_STEVE.get()),
                        List.of(new MobItemDropData(Items.ICE, 2, 4, 1.0f, false),
                                new MobItemDropData(Items.LILY_PAD, 1, 0.5f, false),
                                new MobItemDropData(Items.RABBIT, 1, 1.0f, false),
                                new MobItemDropData(1),
                                new MobItemDropData(15.0f)
                        ), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.GRINCH.get()),
                        List.of(new MobItemDropData(Items.ICE, 32, 64, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.WHITE_PRESENT, 1, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.GREEN_PRESENT, 1, 0.5f, false),
                                new MobItemDropData(UnshatteredItems.RED_PRESENT, 1, 0.1f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_PACKED_ICE, 1, 0.05f, true),
                                new MobItemDropData(30),
                                new MobItemDropData(30.0f)
                        ), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.FROSTY.get()),
                        List.of(new MobItemDropData(Items.ICE, 8, 16, 1.0f, false),
                                new MobItemDropData(Items.SNOW_BLOCK, 4, 8, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_SNOW_BLOCK, 8, 14, 0.01f, true),
                                new MobItemDropData(UnshatteredItems.WHITE_PRESENT, 1, 4, 1f, false),
                                new MobItemDropData(UnshatteredItems.GREEN_PRESENT, 1, 0.25f, false),
                                new MobItemDropData(UnshatteredItems.RED_PRESENT, 1, 0.1f, false),
                                new MobItemDropData(UnshatteredItems.FROSTY_ARM, 1, 0.01f, true),
                                new MobItemDropData(150),
                                new MobItemDropData(30.0f)
                        ), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.YETI.get()),
                        List.of(new MobItemDropData(UnshatteredItems.ENCHANTED_ICE, 8, 16, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_SNOW_BLOCK, 14, 24, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.WHITE_PRESENT, 1, 4, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.GREEN_PRESENT, 1, 2, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.RED_PRESENT, 1, 2, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_PACKED_ICE, 1, 0.5f, false),
                                new MobItemDropData(UnshatteredItems.HILT_OF_TRUE_ICE, 1, 0.05f, true),
                                new MobItemDropData(2000),
                                new MobItemDropData(500.0f)
                        ), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.SEA_WITCH.get()),
                        List.of(new MobItemDropData(Items.COD, 1, 4, 1.0f, false),
                                new MobItemDropData(Items.GLOWSTONE_DUST, 3, 9, 1.0f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_GLOWSTONE, 1, 2, 0.5f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_GLOWSTONE_BLOCK, 0.01f, false),
                                new MobItemDropData(Items.REDSTONE, 3, 9, 1.0f, true),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_REDSTONE, 1, 2, 0.5f, false),
                                new MobItemDropData(UnshatteredItems.ENCHANTED_REDSTONE_BLOCK, 0.01f, true),
                                new MobItemDropData(UnshatteredItems.WITCH_HAT, 0.05f, true),
                                new MobItemDropData(35),
                                new MobItemDropData(50.0f)
                        ), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.CAMEL),
                        List.of(new MobItemDropData(UnshatteredItems.SAND_CAKED_BONE, 1, 0.1f, false),
                                new MobItemDropData(5),
                                new MobItemDropData(15.0f, PlayerSkillsAttachment.Skill.FARMING)
                        ), false
                );

        builder(BLOCK_BREAKING_POWER_DATA)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get()), 1, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_STONE_BLOCK.get()), 1, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_COAL_ORE_BLOCK.get()), 1, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_IRON_ORE_BLOCK.get()), 2, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_COPPER_ORE_BLOCK.get()), 1, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_GOLD_ORE_BLOCK.get()), 3, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_REDSTONE_ORE_BLOCK.get()), 3, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_EMERALD_ORE_BLOCK.get()), 3, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_DIAMOND_ORE_BLOCK.get()), 3, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.PURE_DIAMOND_BLOCK.get()), 3, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_OBSIDIAN_BLOCK.get()), 4, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_COBBLED_MITHRIL_BLOCK.get()), 3, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_SOFT_MITHRIL_BLOCK.get()), 4, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_HARD_MITHRIL_BLOCK.get()), 4, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_FIG_LOG_BLOCK.get()), 2, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.BREAKABLE_TITANIUM_BLOCK.get()), 5, false);

        builder(FISHING_ITEM_WEIGHT_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(Items.COD), new FishingWeightEntry(100000f, FishingCondition.WATER), false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.SALMON), new FishingWeightEntry(75000f, FishingCondition.WATER), false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.PUFFERFISH), new FishingWeightEntry(60000f, FishingCondition.WATER), false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.TROPICAL_FISH), new FishingWeightEntry(55000f, FishingCondition.WATER), false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.PRISMARINE_SHARD), new FishingWeightEntry(45000f, FishingCondition.WATER), false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.PRISMARINE_CRYSTALS), new FishingWeightEntry(45000f, FishingCondition.WATER), false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.CLAY_BALL), new FishingWeightEntry(45000f, FishingCondition.WATER), false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.SPONGE), new FishingWeightEntry(35000f, FishingCondition.WATER), false);

        builder(FISHING_MOB_WEIGHT_DATA)
                .add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.SQUID),
                        new FishingWeightEntry(1200, FishingCondition.WATER), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityType.GLOW_SQUID),
                        new FishingWeightEntry(1100, 1, FishingCondition.NIGHT, FishingCondition.WATER), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.SEA_WALKER.get()),
                        new FishingWeightEntry(700, FishingCondition.WATER), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.OASIS_SHEEP.get()),
                        new FishingWeightEntry(900, FishingCondition.WATER, FishingCondition.IN_OASIS), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.OASIS_RABBIT.get()),
                        new FishingWeightEntry(900, FishingCondition.WATER, FishingCondition.IN_OASIS), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.FROZEN_STEVE.get()),
                        new FishingWeightEntry(5000, FishingCondition.WATER, FishingCondition.IN_JERRY_WORKSHOP), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.GRINCH.get()),
                        new FishingWeightEntry(1500, 7, FishingCondition.WATER, FishingCondition.IN_JERRY_WORKSHOP), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.FROSTY.get()),
                        new FishingWeightEntry(2875, 5, FishingCondition.WATER, FishingCondition.IN_JERRY_WORKSHOP), false
                ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.YETI.get()),
                        new FishingWeightEntry(100, 20, FishingCondition.WATER, FishingCondition.IN_JERRY_WORKSHOP), false
                );

        builder(ITEM_RARITY_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MERCENARY_AXE.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TREECAPITATOR.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SPRUCE_AXE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SERIOUSLY_DAMAGED_AXE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DECENT_AXE.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIG_HEW.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIGSTONE_SPLITTER.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_HELMET.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_CHESTPLATE.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_LEGGINGS.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_BOOTS.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BAT_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CENTURY_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CHILL_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CLUNK_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DIAMOND_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DUST_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.EGG_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.EON_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FLAKE_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.EXPERIMENT_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FOSSIL_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GABAGOOL_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GIFT_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HERRING_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.NOPE_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.OOPS_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PARTY_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ROCK_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SHRIMP_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SKELETON_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SPOOK_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.STEW_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SWAMP_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOOP_THE_FISH.get()), UnshatteredRarity.SPECIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_FIG_LOG.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BEDROCK.get()), UnshatteredRarity.LEGENDARY, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CAKE_SOUL.get()), UnshatteredRarity.MYTHIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CHALLENGING_ROD.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FISHING_ROD.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIG_LOG.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_ROTTEN_FLESH.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOMBIE_HEART.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOLDEN_POWDER.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_GOLD_INGOT.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_GOLD_BLOCK.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DIAMOND.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DIAMOND_BLOCK.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_EMERALD.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_EMERALD_BLOCK.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_IRON.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_IRON_BLOCK.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COAL.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COAL_BLOCK.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_LAPIS.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_LAPIS_BLOCK.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_REDSTONE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_REDSTONE_BLOCK.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HEALING_TISSUE.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ROGUE_SWORD.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SQUIRE_SWORD.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.UNDEAD_SWORD.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOMBIE_SWORD.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BROKEN_MITHRIL_PICKAXE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BANDAGED_MITHRIL_PICKAXE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_PICKAXE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.RUSTED_TITANIUM_PICKAXE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_PICKAXE.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LAPIS_PICKAXE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ORNATE_ZOMBIE_SWORD.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FLORID_ZOMBIE_SWORD.get()), UnshatteredRarity.LEGENDARY, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.RUSTY_CLEAVER.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOLDEN_CLEAVER.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SUPER_CLEAVER.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HYPER_CLEAVER.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GIANT_CLEAVER.get()), UnshatteredRarity.LEGENDARY, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BAT_TALISMAN.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.IRON_DAGGER.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.EMERALD_DAGGER.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.COINS_TALISMAN.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GLOW_SQUID_BOOTS.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_MITHRIL.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_OAK_LOG.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BIRCH_LOG.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_SPRUCE_LOG.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_JUNGLE_LOG.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_ACACIA_LOG.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DARK_OAK_LOG.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_POISONOUS_POTATO.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BONE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BONE_BLOCK.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SKELETON_HAT.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COBBLESTONE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_FLINT.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_STRING.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_OBSIDIAN.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_CLAY_BALL.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_CLAY_BLOCK.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_INK_SAC.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_LILY_PAD.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PRISMARINE_SHARD.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PRISMARINE_CRYSTALS.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PUFFERFISH.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COD.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COOKED_COD.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_SALMON.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COOKED_SALMON.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_SPONGE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_WET_SPONGE.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_TROPICAL_FISH.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_RAW_PORK_CHOP.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_HONEYCOMB.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_ICE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PACKED_ICE.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_TITANIUM.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_DRILL_SX_R226.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_DRILL_SX_R326.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X355.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X455.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X555.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X655.get()), UnshatteredRarity.LEGENDARY, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BLAZE_POWDER.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BLAZE_ROD.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_WOOL.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_PLATED_DRILL_ENGINE.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FRIED_GOBLIN_EGG.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.REFINED_MITHRIL.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TREASURITE.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.REFINED_DIAMOND.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GLACITE_JEWEL.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FUEL_CANISTER.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOLDEN_PLATE.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.REFINED_TITANIUM.get()), UnshatteredRarity.LEGENDARY, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_PLATE.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DRILL_MOTOR.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOBLIN_EGG.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BLOOD_CHALICE.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_INFUSED_FUEL_TANK.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.OIL_BARREL.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.WOODEN_AXE), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.STONE_AXE), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.IRON_AXE), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.GOLDEN_AXE), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.DIAMOND_AXE), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DWARF_TURTLE_SHELL.get()), UnshatteredRarity.EPIC, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIRE_TALISMAN.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HASTE_RING.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HONEYCOMB_RING.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.INFINITE_QUIVER.get()), UnshatteredRarity.RARE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PIGGY_BANK_TALISMAN.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.RAINBOW_YARN_TALISMAN.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PROMISING_AXE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ARTISANAL_SHORTBOW.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOMBIE_PICKAXE.get()), UnshatteredRarity.COMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PROMISING_PICKAXE.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_POPPY.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DANDELION.get()), UnshatteredRarity.UNCOMMON, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BIOFUEL.get()), UnshatteredRarity.RARE, false);

        builder(ITEM_SELL_VALUE_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TREECAPITATOR.get()), 10000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SPRUCE_AXE.get()), 480, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_HELMET.get()), 2, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_CHESTPLATE.get()), 4, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_LEGGINGS.get()), 3, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_BOOTS.get()), 2, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CHALLENGING_ROD.get()), 5000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FISHING_ROD.get()), 2, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIG_LOG.get()), 8, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_ROTTEN_FLESH.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOMBIE_HEART.get()), 123000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOLDEN_POWDER.get()), 10000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_GOLD_INGOT.get()), 480, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_GOLD_BLOCK.get()), 76800, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DIAMOND.get()), 1280, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DIAMOND_BLOCK.get()), 204800, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_EMERALD.get()), 640, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_EMERALD_BLOCK.get()), 102400, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_IRON_BLOCK.get()), 51200, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COAL.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COAL_BLOCK.get()), 25600, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_LAPIS.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_LAPIS_BLOCK.get()), 25600, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_REDSTONE.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_REDSTONE_BLOCK.get()), 25600, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HEALING_TISSUE.get()), 5000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SQUIRE_SWORD.get()), 2500, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOMBIE_SWORD.get()), 300000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LAPIS_PICKAXE.get()), 256, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ORNATE_ZOMBIE_SWORD.get()), 600000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FLORID_ZOMBIE_SWORD.get()), 2000000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GLOW_SQUID_BOOTS.get()), 15, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL.get()), 9, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_MITHRIL.get()), 1440, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_OAK_LOG.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BIRCH_LOG.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_SPRUCE_LOG.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_JUNGLE_LOG.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_ACACIA_LOG.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DARK_OAK_LOG.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_POISONOUS_POTATO.get()), 1600, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BONE.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BONE_BLOCK.get()), 51200, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COBBLESTONE.get()), 160, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_FLINT.get()), 640, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_STRING.get()), 576, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_OBSIDIAN.get()), 1440, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_CLAY_BALL.get()), 480, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_CLAY_BLOCK.get()), 76800, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_INK_SAC.get()), 160, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_LILY_PAD.get()), 1600, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PRISMARINE_SHARD.get()), 400, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PRISMARINE_CRYSTALS.get()), 400, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PUFFERFISH.get()), 2400, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COD.get()), 960, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COOKED_COD.get()), 150000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_SALMON.get()), 1600, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COOKED_SALMON.get()), 256000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_SPONGE.get()), 2000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_WET_SPONGE.get()), 80000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_TROPICAL_FISH.get()), 3200, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_RAW_PORK_CHOP.get()), 800, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_HONEYCOMB.get()), 16000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_ICE.get()), 80, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PACKED_ICE.get()), 12800, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM.get()), 20, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_TITANIUM.get()), 3200, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DWARF_TURTLE_SHELL.get()), 250000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PIGGY_BANK_TALISMAN.get()), 80000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HONEYCOMB_RING.get()), 150000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HASTE_RING.get()), 80000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BLOOD_CHALICE.get()), 100000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.INFINITE_QUIVER.get()), 10000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ARTISANAL_SHORTBOW.get()), 100, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOMBIE_PICKAXE.get()), 3, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PROMISING_PICKAXE.get()), 10, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PROMISING_AXE.get()), 10, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIRE_TALISMAN.get()), 6480, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_DRILL_SX_R226.get()), 500000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_DRILL_SX_R326.get()), 1000000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X355.get()), 1000000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X455.get()), 4000000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X555.get()), 8000000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X655.get()), 16000000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.OIL_BARREL.get()), 1000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOBLIN_EGG.get()), 421, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DRILL_MOTOR.get()), 5884, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_PLATE.get()), 10108, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.REFINED_TITANIUM.get()), 51200, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOLDEN_PLATE.get()), 3068, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FUEL_CANISTER.get()), 510, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GLACITE_JEWEL.get()), 2000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.REFINED_DIAMOND.get()), 816000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TREASURITE.get()), 5000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.REFINED_MITHRIL.get()), 204800, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FRIED_GOBLIN_EGG.get()), 20840, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_PLATED_DRILL_ENGINE.get()), 45500, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_WOOL.get()), 320, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_INFUSED_FUEL_TANK.get()), 35300, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BLAZE_ROD.get()), 230400, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BLAZE_POWDER.get()), 1440, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ROGUE_SWORD.get()), 3, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.UNDEAD_SWORD.get()), 5, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BAT_TALISMAN.get()), 10000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SKELETON_HAT.get()), 8, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.WOODEN_AXE), 1, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.STONE_AXE), 2, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.IRON_AXE), 4, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.GOLDEN_AXE), 6, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.DIAMOND_AXE), 12, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.COINS_TALISMAN.get()), 70, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SUPER_CLEAVER.get()), 20000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HYPER_CLEAVER.get()), 100000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.RUSTY_CLEAVER.get()), 8, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOLDEN_CLEAVER.get()), 80, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GIANT_CLEAVER.get()), 200000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.RUSTED_TITANIUM_PICKAXE.get()), 2500, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_PICKAXE.get()), 100000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BROKEN_MITHRIL_PICKAXE.get()), 500, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BANDAGED_MITHRIL_PICKAXE.get()), 5000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_PICKAXE.get()), 50000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DANDELION.get()), 160, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_POPPY.get()), 576, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BIOFUEL.get()), 10000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.WHEAT), 6, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.CARROT), 3, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.POTATO), 3, false);

        builder(ITEM_TYPE_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MERCENARY_AXE.get()), ItemType.BATTLE_AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TREECAPITATOR.get()), ItemType.AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SPRUCE_AXE.get()), ItemType.AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SERIOUSLY_DAMAGED_AXE.get()), ItemType.AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DECENT_AXE.get()), ItemType.AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIG_HEW.get()), ItemType.AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIGSTONE_SPLITTER.get()), ItemType.AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_HELMET.get()), ItemType.HELMET, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_CHESTPLATE.get()), ItemType.CHESTPLATE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_LEGGINGS.get()), ItemType.LEGGINGS, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LEAFLET_BOOTS.get()), ItemType.BOOTS, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BAT_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CENTURY_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CHILL_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CLUNK_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DIAMOND_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DUST_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.EGG_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.EON_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FLAKE_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.EXPERIMENT_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FOSSIL_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GABAGOOL_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GIFT_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HERRING_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.NOPE_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.OOPS_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PARTY_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ROCK_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SHRIMP_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SKELETON_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SPOOK_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.STEW_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SWAMP_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOOP_THE_FISH.get()), ItemType.FISH, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_FIG_LOG.get()), ItemType.LOG, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BEDROCK.get()), ItemType.ITEM, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CAKE_SOUL.get()), ItemType.ITEM, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.CHALLENGING_ROD.get()), ItemType.FISHING_ROD, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FISHING_ROD.get()), ItemType.FISHING_ROD, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIG_LOG.get()), ItemType.LOG, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_ROTTEN_FLESH.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOMBIE_HEART.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOLDEN_POWDER.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_GOLD_INGOT.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_GOLD_BLOCK.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DIAMOND.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DIAMOND_BLOCK.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_EMERALD.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_EMERALD_BLOCK.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_IRON.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_IRON_BLOCK.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COAL.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COAL_BLOCK.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_LAPIS.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_LAPIS_BLOCK.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_REDSTONE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_REDSTONE_BLOCK.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HEALING_TISSUE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ROGUE_SWORD.get()), ItemType.SWORD, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SQUIRE_SWORD.get()), ItemType.SWORD, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.UNDEAD_SWORD.get()), ItemType.SWORD, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOMBIE_SWORD.get()), ItemType.SWORD, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BROKEN_MITHRIL_PICKAXE.get()), ItemType.PICKAXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BANDAGED_MITHRIL_PICKAXE.get()), ItemType.PICKAXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_PICKAXE.get()), ItemType.PICKAXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.RUSTED_TITANIUM_PICKAXE.get()), ItemType.PICKAXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_PICKAXE.get()), ItemType.PICKAXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.LAPIS_PICKAXE.get()), ItemType.PICKAXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ORNATE_ZOMBIE_SWORD.get()), ItemType.SWORD, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FLORID_ZOMBIE_SWORD.get()), ItemType.SWORD, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.RUSTY_CLEAVER.get()), ItemType.CLEAVER, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOLDEN_CLEAVER.get()), ItemType.CLEAVER, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SUPER_CLEAVER.get()), ItemType.CLEAVER, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HYPER_CLEAVER.get()), ItemType.CLEAVER, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GIANT_CLEAVER.get()), ItemType.CLEAVER, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BAT_TALISMAN.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.IRON_DAGGER.get()), ItemType.DAGGER, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.EMERALD_DAGGER.get()), ItemType.DAGGER, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GLOW_SQUID_BOOTS.get()), ItemType.BOOTS, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_MITHRIL.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_OAK_LOG.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BIRCH_LOG.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_SPRUCE_LOG.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_JUNGLE_LOG.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_ACACIA_LOG.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DARK_OAK_LOG.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_POISONOUS_POTATO.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BONE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BONE_BLOCK.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.SKELETON_HAT.get()), ItemType.HELMET, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COBBLESTONE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_FLINT.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_STRING.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_OBSIDIAN.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_CLAY_BALL.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_CLAY_BLOCK.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_INK_SAC.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_LILY_PAD.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PRISMARINE_SHARD.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PRISMARINE_CRYSTALS.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PUFFERFISH.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COD.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COOKED_COD.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_SALMON.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_COOKED_SALMON.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_SPONGE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_WET_SPONGE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_TROPICAL_FISH.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_RAW_PORK_CHOP.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_HONEYCOMB.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_ICE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_PACKED_ICE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_TITANIUM.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.RAINBOW_YARN_TALISMAN.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DWARF_TURTLE_SHELL.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PIGGY_BANK_TALISMAN.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HONEYCOMB_RING.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.HASTE_RING.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BLOOD_CHALICE.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.INFINITE_QUIVER.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ARTISANAL_SHORTBOW.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ZOMBIE_PICKAXE.get()), ItemType.PICKAXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PROMISING_PICKAXE.get()), ItemType.PICKAXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.PROMISING_AXE.get()), ItemType.AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FIRE_TALISMAN.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_DRILL_SX_R226.get()), ItemType.DRILL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_DRILL_SX_R326.get()), ItemType.DRILL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X355.get()), ItemType.DRILL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X455.get()), ItemType.DRILL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X555.get()), ItemType.DRILL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TITANIUM_DRILL_DR_X655.get()), ItemType.DRILL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BLAZE_POWDER.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_BLAZE_ROD.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_INFUSED_FUEL_TANK.get()), ItemType.FUEL_TANK, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_WOOL.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_PLATED_DRILL_ENGINE.get()), ItemType.DRILL_ENGINE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FRIED_GOBLIN_EGG.get()), ItemType.UPGRADE_MODULE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.REFINED_MITHRIL.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.TREASURITE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.REFINED_DIAMOND.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GLACITE_JEWEL.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.FUEL_CANISTER.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOLDEN_PLATE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.REFINED_TITANIUM.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.MITHRIL_PLATE.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.DRILL_MOTOR.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOBLIN_EGG.get()), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.OIL_BARREL.get()), ItemType.FUEL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.WOODEN_AXE), ItemType.BATTLE_AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.STONE_AXE), ItemType.BATTLE_AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.IRON_AXE), ItemType.BATTLE_AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.GOLDEN_AXE), ItemType.BATTLE_AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.DIAMOND_AXE), ItemType.BATTLE_AXE, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.COINS_TALISMAN.get()), ItemType.TALISMAN, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_POPPY.get()), ItemType.FUEL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DANDELION.get()), ItemType.FUEL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BIOFUEL.get()), ItemType.FUEL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.WHEAT), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.CARROT), ItemType.MATERIAL, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.POTATO), ItemType.MATERIAL, false);

        for (Item wool : UnshatteredUtils.WOOL_TYPES) {
            setBaseData(wool, ItemType.MATERIAL, 2);
        }

        builder(ITEM_FUEL_VALUE_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(Items.POPPY), 2, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(Items.DANDELION), 2, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_DANDELION.get()), 360, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.ENCHANTED_POPPY.get()), 1024, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.GOBLIN_EGG.get()), 2000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.OIL_BARREL.get()), 10000, false)
                .add(BuiltInRegistries.ITEM.wrapAsHolder(UnshatteredItems.BIOFUEL.get()), 12000, false);

        builder(VENDOR_SHOP_DATA).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.WOOL_WEAVER.get()),
                Arrays.stream(UnshatteredUtils.WOOL_TYPES).map(item -> new VendorItem(item, true, 32)).toList(),
                false
        ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.BUBU.get()),
                List.of(new VendorItem(UnshatteredItems.BROKEN_MITHRIL_PICKAXE, false, 10000),
                        new VendorItem(UnshatteredItems.RUSTED_TITANIUM_PICKAXE, false, 50000),
                        new VendorItem(UnshatteredItems.BIOFUEL, true, 20000)
                ), false
        ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.JENNY.get()),
                List.of(new VendorItem(Items.WHEAT, 8),
                        new VendorItem(Items.CARROT, 6),
                        new VendorItem(Items.POTATO, 6),
                        new VendorItem(Items.MELON_SLICE, 4),
                        new VendorItem(Items.SUGAR_CANE, 10),
                        new VendorItem(Items.PUMPKIN, 25),
                        new VendorItem(Items.COCOA_BEANS, 5),
                        new VendorItem(Items.RED_MUSHROOM, 25),
                        new VendorItem(Items.BROWN_MUSHROOM, 25),
                        new VendorItem(Items.SAND, 4),
                        new VendorItem(Items.CACTUS, 15),
                        new VendorItem(UnshatteredItems.ROOKIE_HOE, false, 10),
                        new VendorItem(UnshatteredItems.BEGINNER_AGRONOMY_SACK, false, 250)
                ), false
        ).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(UnshatteredEntities.EINARY.get()),
                List.of(new VendorItem(UnshatteredItems.WHITE_PRESENT_SNOW_GLOBE, false, new ItemCount(UnshatteredItems.NORTH_STAR, 20)),
                        new VendorItem(UnshatteredItems.GREEN_PRESENT_SNOW_GLOBE, false, new ItemCount(UnshatteredItems.WHITE_PRESENT_SNOW_GLOBE, 1), new ItemCount(UnshatteredItems.NORTH_STAR, 40)),
                        new VendorItem(UnshatteredItems.BLUE_PRESENT_SNOW_GLOBE, false, new ItemCount(UnshatteredItems.GREEN_PRESENT_SNOW_GLOBE, 1), new ItemCount(UnshatteredItems.NORTH_STAR, 60)),
                        new VendorItem(UnshatteredItems.PURPLE_PRESENT_SNOW_GLOBE, false, new ItemCount(UnshatteredItems.BLUE_PRESENT_SNOW_GLOBE, 1), new ItemCount(UnshatteredItems.NORTH_STAR, 80)),
                        new VendorItem(UnshatteredItems.GOLDEN_PRESENT_SNOW_GLOBE, false, new ItemCount(UnshatteredItems.PURPLE_PRESENT_SNOW_GLOBE, 1), new ItemCount(UnshatteredItems.NORTH_STAR, 100))
                ), false
        );

        createEntityNPCData(UnshatteredEntities.BUBU.get(), "bubu", UnshatteredUtils.PURPLE);
        createEntityNPCData(UnshatteredEntities.FORGER.get(), "forger", UnshatteredUtils.CYAN);
        createEntityNPCData(UnshatteredEntities.JENNY.get(), "jenny", UnshatteredUtils.WHITE);
        createEntityNPCData(UnshatteredEntities.JOTRAELINE_GREATFORGE.get(), "jotraeline_greatforge", UnshatteredUtils.DARK_GREEN);
        createEntityNPCData(UnshatteredEntities.WOOL_WEAVER.get(), "wool_weaver", UnshatteredUtils.WHITE);
        createEntityNPCData(UnshatteredEntities.RHYS.get(), "rhys", UnshatteredUtils.WHITE);
        createEntityNPCData(UnshatteredEntities.EINARY.get(), "einary", UnshatteredUtils.RED);

        createBlockNPCData(UnshatteredBlocks.ROCK_TALKABLE_BLOCK.get(), 0xFFFFFFFF);

        createPresentData(PresentTypes.WHITE, concatWeightedData(
                new WeightedDropData[] {
                        new WeightedDropData(new ItemReward(new ItemRange(UnshatteredItems.NORTH_STAR, 5)), 2000),
                        new WeightedDropData(new CoinReward(1000, 10000), 2000),
                        new WeightedDropData(new ItemReward(UnshatteredItems.GIFT_THE_FISH), 4),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_HELMET), 2),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_CHESTPLATE), 2),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_LEGGINGS), 2),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_BOOTS), 2)
                },
                allSkillExperience(500, 1000).toArray(WeightedDropData[]::new),
                allSkillExperience(1000, 200).toArray(WeightedDropData[]::new)
        ));

        createPresentData(PresentTypes.GREEN, concatWeightedData(
                new WeightedDropData[] {
                        new WeightedDropData(new ItemReward(new ItemRange(UnshatteredItems.NORTH_STAR, 10)), 2000),
                        new WeightedDropData(new CoinReward(2000, 20000), 2000),
                        new WeightedDropData(new ItemReward(UnshatteredItems.WINTER_SACK), 50),
                        new WeightedDropData(new ItemReward(UnshatteredItems.GIFT_THE_FISH), 5),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_HELMET), 4),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_CHESTPLATE), 6),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_LEGGINGS), 6),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_BOOTS), 4),
                        new WeightedDropData(new ItemReward(UnshatteredItems.GOLDEN_PRESENT), 2),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWMAN_MASK), 1)
                },
                allSkillExperience(1000, 1500).toArray(WeightedDropData[]::new),
                allSkillExperience(2000, 500).toArray(WeightedDropData[]::new),
                allSkillExperience(3000, 100).toArray(WeightedDropData[]::new)
        ));

        createPresentData(PresentTypes.RED, concatWeightedData(
                new WeightedDropData[] {
                        new WeightedDropData(new ItemReward(new ItemRange(UnshatteredItems.NORTH_STAR, 15)), 2000),
                        new WeightedDropData(new CoinReward(5000, 20000), 2000),
                        new WeightedDropData(new CoinReward(20000, 100000), 750),
                        new WeightedDropData(new CoinReward(500000, 1000000), 20),
                        new WeightedDropData(new ItemReward(UnshatteredItems.WINTER_SACK), 70),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_HELMET), 25),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_CHESTPLATE), 25),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_LEGGINGS), 25),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWSUIT_BOOTS), 25),
                        new WeightedDropData(new ItemReward(UnshatteredItems.GIFT_THE_FISH), 6),
                        new WeightedDropData(new ItemReward(UnshatteredItems.GOLDEN_PRESENT), 5),
                        new WeightedDropData(new ItemReward(UnshatteredItems.KRAMPUS_HELMET), 4),
                        new WeightedDropData(new ItemReward(UnshatteredItems.SNOWMAN_MASK), 3)
                },
                allSkillExperience(2000, 1500).toArray(WeightedDropData[]::new),
                allSkillExperience(3000, 500).toArray(WeightedDropData[]::new),
                allSkillExperience(5000, 100).toArray(WeightedDropData[]::new)
        ));

        builder(TREE_TYPE_DATA).add(BlockTags.OAK_LOGS, TreeType.OAK, false)
                .add(BlockTags.BIRCH_LOGS, TreeType.BIRCH, false)
                .add(BlockTags.SPRUCE_LOGS, TreeType.SPRUCE, false)
                .add(BuiltInRegistries.BLOCK.wrapAsHolder(UnshatteredBlocks.FIG_LOG_BLOCK.get()), TreeType.FIG, false);
    }

    private void createSimpleBlockDropData(DataMapProvider.Builder<BlockBreakData, Block> builder, DeferredBlock<Block> block, ItemRange itemRange, PlayerSkillsAttachment.Skill skill, float expAmount) {
        builder.add(block, createBlockBreakData(skill, expAmount, List.of(new DropData(itemRange, 1.0f))), false);
    }

    private BlockBreakData createBlockBreakData(PlayerSkillsAttachment.Skill skill, float expAmount, List<DropData> dropData) {
        List<DropData> allDrops = new ArrayList<>(dropData);
        allDrops.add(new DropData(new ExperienceReward(skill, expAmount), 1.0f));

        return new BlockBreakData(List.copyOf(allDrops));
    }

    private void setBaseData(ItemLike item, ItemType itemType, UnshatteredRarity rarity, int sellValue) {
        builder(ITEM_TYPE_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(item.asItem()), itemType, false);
        builder(ITEM_RARITY_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(item.asItem()), rarity, false);
        builder(ITEM_SELL_VALUE_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(item.asItem()), sellValue, false);
    }

    private void setBaseData(Item item, ItemType itemType, int sellValue) {
        builder(ITEM_TYPE_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(item), itemType, false);
        builder(ITEM_RARITY_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(item), UnshatteredRarity.COMMON, false);
        builder(ITEM_SELL_VALUE_DATA).add(BuiltInRegistries.ITEM.wrapAsHolder(item), sellValue, false);
    }

    private void createEntityNPCData(EntityType<?> entityType, String name, int colour) {
        builder(ENTITY_NPC_DATA).add(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(entityType), new NpcData(UnshatteredUtils.getUnshatteredIdentifier("entity/npcs/" + name), colour), false);
    }

    private void createBlockNPCData(Block block, int colour) {
        builder(BLOCK_NPC_DATA).add(BuiltInRegistries.BLOCK.wrapAsHolder(block), colour, false);
    }

    @SafeVarargs
    private void createMobSpawnData(ResourceKey<Region> region, EntityType<?> entityType, int x, int y, int z, Map.Entry<EquipmentSlot, ItemLike>... equipment) {
        Map<EquipmentSlot, Holder<Item>> equipmentMap = new HashMap<>();
        for (Map.Entry<EquipmentSlot, ItemLike> entry : equipment) {
            equipmentMap.put(entry.getKey(), BuiltInRegistries.ITEM.wrapAsHolder(entry.getValue().asItem()));
        }

        builder(MOB_SPAWN_DATA).add(region, new EntitySpawnPoint(entityType, new BlockPos(x, y, z), equipmentMap), false);
    }

    public void createPresentData(DeferredHolder<PresentTypes.PresentType, PresentTypes.PresentType> presentType, WeightedDropData... dropData) {
        builder(PRESENT_DATA).add(presentType, Arrays.stream(dropData).toList(), false);
    }

    private static Stream<WeightedDropData> allSkillExperience(int amount, int weight) {
        return Arrays.stream(PlayerSkillsAttachment.Skill.values()).map(skill -> new WeightedDropData(new ExperienceReward(skill, amount), weight));
    }

    private static WeightedDropData[] concatWeightedData(WeightedDropData[]... arrays) {
        return Arrays.stream(arrays).flatMap(Arrays::stream).toArray(WeightedDropData[]::new);
    }
}
