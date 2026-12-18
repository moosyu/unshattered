package io.github.moosyu.data;

import com.mojang.serialization.Codec;
import io.github.moosyu.data.drops.BlockBreakData;
import io.github.moosyu.data.drops.MobItemDropData;
import io.github.moosyu.data.drops.WeightedDropData;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.player.fishing.FishingWeightEntry;
import io.github.moosyu.data.regions.Region;
import io.github.moosyu.entities.decoration.present.PresentTypes;
import io.github.moosyu.items.ItemType;
import io.github.moosyu.items.UnshatteredRarity;
import io.github.moosyu.player.foraging.TreeType;
import io.github.moosyu.spawning.EntitySpawnPoint;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.datamaps.DataMapType;

import java.util.List;

public final class UnshatteredDataMaps {
    public static final DataMapType<Block, BlockBreakData> BLOCK_BREAK_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("block_break_data"),
            Registries.BLOCK,
            BlockBreakData.CODEC
    ).synced(BlockBreakData.CODEC, true).build();

    public static final DataMapType<Item, Float> FISHABLE_ITEMS_EXP_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("fishable_items_exp_data"),
            Registries.ITEM,
            Codec.FLOAT
    ).build();

    public static final DataMapType<EntityType<?>, Float> FISHABLE_MOBS_EXP_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("fishable_mobs_exp_data"),
            Registries.ENTITY_TYPE,
            Codec.FLOAT
    ).build();

    public static final DataMapType<EntityType<?>, List<MobItemDropData>> COMBATABLE_MOBS_LOOT_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("combatable_mobs_exp_data"),
            Registries.ENTITY_TYPE,
            MobItemDropData.CODEC.listOf()
    ).build();

    public static final DataMapType<Block, Integer> BLOCK_BREAKING_POWER_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("block_breaking_power_data"),
            Registries.BLOCK,
            Codec.INT
    ).synced(Codec.INT, true).build();

    public static final DataMapType<Item, FishingWeightEntry> FISHING_ITEM_WEIGHT_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("fishing_item_weight_data"),
            Registries.ITEM,
            FishingWeightEntry.CODEC
    ).build();

    public static final DataMapType<EntityType<?>, FishingWeightEntry> FISHING_MOB_WEIGHT_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("fishing_mob_weight_data"),
            Registries.ENTITY_TYPE,
            FishingWeightEntry.CODEC
    ).build();

    public static final DataMapType<Item, UnshatteredRarity> ITEM_RARITY_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("item_rarity_data"),
            Registries.ITEM,
            UnshatteredRarity.CODEC
    ).synced(UnshatteredRarity.CODEC, true).build();

    public static final DataMapType<Item, ItemType> ITEM_TYPE_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("item_type_data"),
            Registries.ITEM,
            ItemType.CODEC
    ).synced(ItemType.CODEC, true).build();

    public static final DataMapType<Item, Integer> ITEM_SELL_VALUE_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("item_sell_value_data"),
            Registries.ITEM,
            Codec.INT
    ).synced(Codec.INT, true).build();

    public static final DataMapType<Item, Integer> ITEM_FUEL_VALUE_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("item_fuel_value_data"),
            Registries.ITEM,
            Codec.INT
    ).synced(Codec.INT, true).build();

    public static final DataMapType<EntityType<?>, List<VendorItem>> VENDOR_SHOP_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("vendor_shop_data"),
            Registries.ENTITY_TYPE,
            VendorItem.CODEC.listOf()
    ).synced(VendorItem.CODEC.listOf(), true).build();

    public static final DataMapType<EntityType<?>, NpcData> ENTITY_NPC_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("entity_npc_data"),
            Registries.ENTITY_TYPE,
            NpcData.CODEC
    ).synced(NpcData.CODEC, true).build();

    public static final DataMapType<Block, Integer> BLOCK_NPC_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("block_name_colour_data"),
            Registries.BLOCK,
            Codec.INT
    ).synced(Codec.INT, true).build();

    public static final DataMapType<Region, EntitySpawnPoint> MOB_SPAWN_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("mob_spawn_data"),
            DataPackRegistryHandler.REGION_REGISTRY_KEY,
            EntitySpawnPoint.CODEC
    ).build();

    public static final DataMapType<PresentTypes.PresentType, List<WeightedDropData>> PRESENT_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("present_data"),
            PresentTypes.PRESENT_KEY,
            WeightedDropData.CODEC.listOf()
    ).build();

    public static final DataMapType<Block, TreeType> TREE_TYPE_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("tree_type_data"),
            Registries.BLOCK,
            TreeType.CODEC
    ).build();

    public static final DataMapType<Block, TreeType> SKILL_TREES_DATA = DataMapType.builder(
            UnshatteredUtils.getUnshatteredIdentifier("skill_trees_data"),
            Registries.BLOCK,
            TreeType.CODEC
    ).build();

}
