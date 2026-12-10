package io.github.moosyu.items;

import com.google.common.collect.ImmutableSet;
import io.github.moosyu.abilities.UnshatteredAbilities;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.blocks.UnshatteredBlocks;
import io.github.moosyu.data.components.ItemCharges;
import io.github.moosyu.entities.decoration.present.PresentTypes;
import io.github.moosyu.items.armours.KrampusHelmet;
import io.github.moosyu.items.armours.SkeletonHat;
import io.github.moosyu.items.armours.SnowmanMask;
import io.github.moosyu.items.armours.WitchHat;
import io.github.moosyu.items.attachments.*;
import io.github.moosyu.items.attachments.hooks.CommonHook;
import io.github.moosyu.items.talismans.*;
import io.github.moosyu.items.tools.UnshatteredMiningToolBase;
import io.github.moosyu.items.tools.axes.PlainsLockedFortuneAxe;
import io.github.moosyu.items.tools.axes.UnshatteredAxeTool;
import io.github.moosyu.items.tools.drills.DrillItem;
import io.github.moosyu.items.tools.pickaxes.*;
import io.github.moosyu.items.tools.rods.UnshatteredLavaFishingRod;
import io.github.moosyu.items.tools.rods.UnshatteredWaterFishingRod;
import io.github.moosyu.items.weapons.axes.AxeWeapon;
import io.github.moosyu.items.weapons.daggers.DaggerItem;
import io.github.moosyu.items.weapons.daggers.EmeraldDagger;
import io.github.moosyu.items.weapons.shortbows.ArtisanalShortbow;
import io.github.moosyu.items.weapons.swords.*;
import io.github.moosyu.data.components.UnshatteredDataComponents;
import io.github.moosyu.items.weapons.wands.FrostyArm;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static io.github.moosyu.Unshattered.MODID;
import static io.github.moosyu.blocks.UnshatteredBlocks.*;

public class UnshatteredItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<AxeWeapon> MERCENARY_AXE = ITEMS.registerItem("mercenary_axe", props -> new AxeWeapon(props
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("mercenary_axe_damage"), 8, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.STRENGTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("mercenary_axe_strength"), 5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("mercenary_axe_attack_speed"), -3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()
            )
    ));

    public static final DeferredItem<PlainsLockedFortuneAxe> TREECAPITATOR = ITEMS.registerItem("treecapitator", props -> new PlainsLockedFortuneAxe(props,
            50,
            5,
            UnshatteredAbilities.TREECAPITATOR_PARK_ENTHUSIAST
    ));

    public static final DeferredItem<PlainsLockedFortuneAxe> SPRUCE_AXE = ITEMS.registerItem("spruce_axe", props -> new PlainsLockedFortuneAxe(props,
            25,
            2,
            UnshatteredAbilities.SPRUCE_AXE_PARK_ENTHUSIAST
    ));

    public static final DeferredItem<UnshatteredAxeTool> SERIOUSLY_DAMAGED_AXE = ITEMS.registerItem("seriously_damaged_axe", props -> new UnshatteredAxeTool(props
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.SWEEP.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("seriously_damaged_axe_sweep"), 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.FORAGING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("seriously_damaged_axe_foraging_fortune"), 3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.BREAKING_POWER.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("seriously_damaged_axe_breaking_power"), 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()),
            6.0f
    ));

    public static final DeferredItem<UnshatteredAxeTool> DECENT_AXE = ITEMS.registerItem("decent_axe", props -> new UnshatteredAxeTool(props
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.SWEEP.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("decent_axe_sweep"), 3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.FORAGING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("decent_axe_foraging_fortune"), 5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.BREAKING_POWER.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("decent_axe_breaking_power"), 2, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()),
            8.0f
    ));

    public static final DeferredItem<UnshatteredAxeTool> FIG_HEW = ITEMS.registerItem("fig_hew", props -> new UnshatteredAxeTool(props
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.SWEEP.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("fig_hew_sweep"), 6, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.FORAGING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("fig_hew_foraging_fortune"), 12, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.BREAKING_POWER.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("fig_hew_breaking_power"), 3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()),
            10.0f
    ));

    public static final DeferredItem<UnshatteredAxeTool> FIGSTONE_SPLITTER = ITEMS.registerItem("figstone_splitter", props -> new UnshatteredAxeTool(props
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.SWEEP.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("figstone_splitter_sweep"), 15, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.FORAGING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("figstone_splitter_foraging_fortune"), 20, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.BREAKING_POWER.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("figstone_splitter_breaking_power"), 4, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()),
            12.0f
    ));

    public static final DeferredItem<Item> LEAFLET_HELMET = createSimpleArmourPiece("leaflet_helmet",
            UnshatteredArmourMaterials.LEAFLET_MATERIAL,
            ArmorType.HELMET,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.MAX_HEALTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("leaflet_helmet_health"), 3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.HEAD)
                    .add(UnshatteredAttributeValue.FORAGING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("leaflet_helmet_foraging_fortune"), 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.HEAD)
                    .build()
    );

    public static final DeferredItem<Item> LEAFLET_CHESTPLATE = createSimpleArmourPiece("leaflet_chestplate",
            UnshatteredArmourMaterials.LEAFLET_MATERIAL,
            ArmorType.CHESTPLATE,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.MAX_HEALTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("leaflet_chestplate_health"), 6, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.CHEST)
                    .add(UnshatteredAttributeValue.FORAGING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("leaflet_chestplate_foraging_fortune"), 2, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.CHEST)
                    .build()
    );

    public static final DeferredItem<Item> LEAFLET_LEGGINGS = createSimpleArmourPiece("leaflet_leggings",
            UnshatteredArmourMaterials.LEAFLET_MATERIAL,
            ArmorType.LEGGINGS,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.MAX_HEALTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("leaflet_leggings_health"), 4, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.LEGS)
                    .add(UnshatteredAttributeValue.FORAGING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("leaflet_leggings_foraging_fortune"), 2, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.LEGS)
                    .build()
    );

    public static final DeferredItem<Item> LEAFLET_BOOTS = createSimpleArmourPiece("leaflet_boots",
            UnshatteredArmourMaterials.LEAFLET_MATERIAL,
            ArmorType.BOOTS,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.MAX_HEALTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("leaflet_boots_health"), 3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
                    .add(UnshatteredAttributeValue.FORAGING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("leaflet_boots_foraging_fortune"), 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
                    .build()
    );

    public static final DeferredItem<EnchantedItem> BAT_THE_FISH = ITEMS.registerItem("bat_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> CENTURY_THE_FISH = ITEMS.registerItem("century_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> CHILL_THE_FISH = ITEMS.registerItem("chill_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> CLUNK_THE_FISH = ITEMS.registerItem("clunk_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> DIAMOND_THE_FISH = ITEMS.registerItem("diamond_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> DUST_THE_FISH = ITEMS.registerItem("dust_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> EGG_THE_FISH = ITEMS.registerItem("egg_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> EON_THE_FISH = ITEMS.registerItem("eon_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> FLAKE_THE_FISH = ITEMS.registerItem("flake_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> EXPERIMENT_THE_FISH = ITEMS.registerItem("experiment_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> FOSSIL_THE_FISH = ITEMS.registerItem("fossil_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> GABAGOOL_THE_FISH = ITEMS.registerItem("gabagool_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> GIFT_THE_FISH = ITEMS.registerItem("gift_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> HERRING_THE_FISH = ITEMS.registerItem("herring_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> NOPE_THE_FISH = ITEMS.registerItem("nope_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> OOPS_THE_FISH = ITEMS.registerItem("oops_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> PARTY_THE_FISH = ITEMS.registerItem("party_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> ROCK_THE_FISH = ITEMS.registerItem("rock_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> SHRIMP_THE_FISH = ITEMS.registerItem("shrimp_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> SKELETON_THE_FISH = ITEMS.registerItem("skeleton_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> SPOOK_THE_FISH = ITEMS.registerItem("spook_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> STEW_THE_FISH = ITEMS.registerItem("stew_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> SWAMP_THE_FISH = ITEMS.registerItem("swamp_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> ZOOP_THE_FISH = ITEMS.registerItem("zoop_the_fish", props -> new EnchantedItem(props
            .stacksTo(1)
    ));

    public static final DeferredItem<EnchantedItem> ENCHANTED_FIG_LOG = ITEMS.registerItem("enchanted_fig_log", EnchantedItem::new);

    public static final DeferredItem<Item> BEDROCK = ITEMS.registerItem("bedrock", props -> new Item(props
            .stacksTo(1)
    ));

    public static final DeferredItem<Item> CAKE_SOUL = ITEMS.registerItem("cake_soul", props -> new Item(props
            .stacksTo(1)
    ));

    public static final DeferredItem<UnshatteredWaterFishingRod> CHALLENGING_ROD = ITEMS.registerItem("challenging_rod", props -> new UnshatteredWaterFishingRod(props
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("challenging_rod_damage"), 8, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.STRENGTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("challenging_rod_strength"), 6, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.FISHING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("challenging_rod_fishing_fortune"), 4, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.FISHING_SPEED.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("challenging_rod_fishing_speed"), 9, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()
            )
    ));

    public static final DeferredItem<UnshatteredWaterFishingRod> FISHING_ROD = ITEMS.registerItem("fishing_rod", props -> new UnshatteredWaterFishingRod(props
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("fishing_rod_damage"), 5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.STRENGTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("fishing_rod_strength"), 5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()
            )
    ));

    public static final DeferredItem<BlockItem> FIG_LOG = ITEMS.registerItem("fig_log", props -> new BlockItem(FIG_LOG_BLOCK.get(), props));

    public static final DeferredItem<EnchantedItem> ENCHANTED_ROTTEN_FLESH = ITEMS.registerItem("enchanted_rotten_flesh", EnchantedItem::new);

    public static final DeferredItem<Item> ZOMBIE_HEART = ITEMS.registerItem("zombie_heart", props -> new Item(props.stacksTo(1)));

    public static final DeferredItem<EnchantedItem> GOLDEN_POWDER = ITEMS.registerItem("golden_powder", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_GOLD_INGOT = ITEMS.registerItem("enchanted_gold_ingot", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_GOLD_BLOCK = ITEMS.registerItem("enchanted_gold_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_DIAMOND = ITEMS.registerItem("enchanted_diamond", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_DIAMOND_BLOCK = ITEMS.registerItem("enchanted_diamond_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_EMERALD = ITEMS.registerItem("enchanted_emerald", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_EMERALD_BLOCK = ITEMS.registerItem("enchanted_emerald_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_IRON = ITEMS.registerItem("enchanted_iron", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_IRON_BLOCK = ITEMS.registerItem("enchanted_iron_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COAL = ITEMS.registerItem("enchanted_coal", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COAL_BLOCK = ITEMS.registerItem("enchanted_coal_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_LAPIS = ITEMS.registerItem("enchanted_lapis", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_LAPIS_BLOCK = ITEMS.registerItem("enchanted_lapis_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_REDSTONE = ITEMS.registerItem("enchanted_redstone", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_REDSTONE_BLOCK = ITEMS.registerItem("enchanted_redstone_block", EnchantedItem::new);

    public static final DeferredItem<Item> HEALING_TISSUE = ITEMS.registerItem("healing_tissue", Item::new);

    public static final DeferredItem<BlockItem> BREAKABLE_FIG_LOG = ITEMS.registerSimpleBlockItem(BREAKABLE_FIG_LOG_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_STONE = ITEMS.registerSimpleBlockItem(BREAKABLE_STONE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_COAL_ORE = ITEMS.registerSimpleBlockItem(BREAKABLE_COAL_ORE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_WHEAT = ITEMS.registerSimpleBlockItem(BREAKABLE_WHEAT_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_COBBLESTONE = ITEMS.registerSimpleBlockItem(BREAKABLE_COBBLESTONE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_IRON_ORE = ITEMS.registerSimpleBlockItem(BREAKABLE_IRON_ORE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_COPPER_ORE = ITEMS.registerSimpleBlockItem(BREAKABLE_COPPER_ORE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_GOLD_ORE = ITEMS.registerSimpleBlockItem(BREAKABLE_GOLD_ORE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_REDSTONE_ORE = ITEMS.registerSimpleBlockItem(BREAKABLE_REDSTONE_ORE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_EMERALD_ORE = ITEMS.registerSimpleBlockItem(BREAKABLE_EMERALD_ORE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_DIAMOND_ORE = ITEMS.registerSimpleBlockItem(BREAKABLE_DIAMOND_ORE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> PURE_DIAMOND = ITEMS.registerSimpleBlockItem(PURE_DIAMOND_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_OBSIDIAN = ITEMS.registerSimpleBlockItem(BREAKABLE_OBSIDIAN_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_LAPIS_ORE = ITEMS.registerSimpleBlockItem(BREAKABLE_LAPIS_ORE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_ICE = ITEMS.registerSimpleBlockItem(BREAKABLE_ICE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_CARROT = ITEMS.registerSimpleBlockItem(BREAKABLE_CARROT_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_POTATO = ITEMS.registerSimpleBlockItem(BREAKABLE_POTATO_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_MELON = ITEMS.registerSimpleBlockItem(BREAKABLE_MELON_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_SUGAR_CANE = ITEMS.registerSimpleBlockItem(BREAKABLE_SUGARCANE_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_CACTUS = ITEMS.registerSimpleBlockItem(BREAKABLE_CACTUS_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_SAND = ITEMS.registerSimpleBlockItem(BREAKABLE_SAND_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_BROWN_MUSHROOM_BLOCK = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.BREAKABLE_BROWN_MUSHROOM_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_RED_MUSHROOM_BLOCK = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.BREAKABLE_RED_MUSHROOM_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_BROWN_MUSHROOM = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.BREAKABLE_BROWN_MUSHROOM.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_RED_MUSHROOM = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.BREAKABLE_RED_MUSHROOM.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_COCOA_BEAN = ITEMS.registerSimpleBlockItem(BREAKABLE_COCOA_BEAN_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> BREAKABLE_PUMPKIN = ITEMS.registerSimpleBlockItem(BREAKABLE_PUMPKIN_BLOCK.getDelegate());
    public static final DeferredItem<BlockItem> GIANT_POTATO = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.GIANT_POTATO.getDelegate());
    public static final DeferredItem<BlockItem> GIANT_CARROT = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.GIANT_CARROT.getDelegate());

    public static final DeferredItem<Item> ROGUE_SWORD = ITEMS.registerItem("rogue_sword", RogueSword::new);

    public static final DeferredItem<Item> SQUIRE_SWORD = ITEMS.registerItem("squire_sword", props -> new Item(props
            .stacksTo(1)
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("squire_sword_damage"), 6, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.STRENGTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("squire_sword_strength"), 2, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("squire_sword_attack_speed"), -3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()
            )
    ));

    public static final DeferredItem<Item> UNDEAD_SWORD = ITEMS.registerItem("undead_sword", props -> new BaseAbilityItem(
            props.attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("undead_sword_damage"), 6, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("undead_sword_attack_speed"), -2.4f, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()
            ),
            UnshatteredAbilities.MINDBLOWING)
    );

    public static final DeferredItem<ZombieSwordBase> ZOMBIE_SWORD = ITEMS.registerItem("zombie_sword",
            props -> new ZombieSwordBase(props.component(UnshatteredDataComponents.CHARGES.get(), new ItemCharges(4, 300)),
                    "zombie_sword",
                    28,
                    12,
                    20,
                    UnshatteredAbilities.ZOMBIE_SWORD_INSTANT_HEAL
            )
    );

    public static final DeferredItem<Item> BROKEN_MITHRIL_PICKAXE = ITEMS.registerItem("broken_mithril_pickaxe",
            props -> new MithriPickaxeBase(props, 13, 2, "broken_mithril_pickaxe", UnshatteredAbilities.BROKEN_MITHRIL_PICKAXE_MITHRIL_MINER)
    );

    public static final DeferredItem<Item> BANDAGED_MITHRIL_PICKAXE = ITEMS.registerItem("bandaged_mithril_pickaxe",
            props -> new MithriPickaxeBase(props, 15, 4, "bandaged_mithril_pickaxe", UnshatteredAbilities.BANDAGED_MITHRIL_PICKAXE_MITHRIL_MINER)
    );

    public static final DeferredItem<Item> MITHRIL_PICKAXE = ITEMS.registerItem("mithril_pickaxe",
            props -> new MithriPickaxeBase(props, 17, 7, "mithril_pickaxe", UnshatteredAbilities.MITHRIL_PICKAXE_MITHRIL_MINER)
    );

    public static final DeferredItem<Item> RUSTED_TITANIUM_PICKAXE = ITEMS.registerItem("rusted_titanium_pickaxe",
            props -> new TitaniumPickaxeBase(props, "rusted_titanium_pickaxe", 15, UnshatteredAbilities.RUSTED_TITANIUM_PICKAXE_TITANIUM_FANATIC)
    );

    public static final DeferredItem<Item> TITANIUM_PICKAXE = ITEMS.registerItem("titanium_pickaxe",
            props -> new TitaniumPickaxeBase(props, "titanium_pickaxe", 20,  UnshatteredAbilities.TITANIUM_PICKAXE_TITANIUM_FANATIC)
    );

    public static final DeferredItem<Item> LAPIS_PICKAXE = ITEMS.registerItem("lapis_pickaxe",
            props -> new UnshatteredMiningToolBase(props.stacksTo(1)
                    .attributes(ItemAttributeModifiers.builder()
                            .add(UnshatteredAttributeValue.DAMAGE.holder,
                                    new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_pickaxe_damage"),
                                            3,
                                            AttributeModifier.Operation.ADD_VALUE
                                    ), EquipmentSlotGroup.MAINHAND
                            ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                                    new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_pickaxe_mining_speed"),
                                            10,
                                            AttributeModifier.Operation.ADD_VALUE
                                    ), EquipmentSlotGroup.MAINHAND
                            ).add(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                                    new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_pickaxe_mining_fortune"),
                                            4,
                                            AttributeModifier.Operation.ADD_VALUE
                                    ), EquipmentSlotGroup.MAINHAND
                            ).add(UnshatteredAttributeValue.BREAKING_POWER.holder,
                                    new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_pickaxe_breaking_power"),
                                            3,
                                            AttributeModifier.Operation.ADD_VALUE
                                    ), EquipmentSlotGroup.MAINHAND
                            ).add(Attributes.ATTACK_SPEED,
                                    new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_pickaxe_attack_speed"),
                                            -2.8,
                                            AttributeModifier.Operation.ADD_VALUE
                                    ), EquipmentSlotGroup.MAINHAND
                            ).build()
                    )
           )
    );

    public static final DeferredItem<ZombieSwordBase> ORNATE_ZOMBIE_SWORD = ITEMS.registerItem("ornate_zombie_sword",
            props -> new ZombieSwordBase(props.component(UnshatteredDataComponents.CHARGES.get(), new ItemCharges(5, 300)),
                    "ornate_zombie_sword",
                    35,
                    15,
                    25,
                    UnshatteredAbilities.ORNATE_ZOMBIE_SWORD_INSTANT_HEAL
            )
    );

    public static final DeferredItem<ZombieSwordBase> FLORID_ZOMBIE_SWORD = ITEMS.registerItem("florid_zombie_sword",
            props -> new ZombieSwordBase(props.component(UnshatteredDataComponents.CHARGES.get(), new ItemCharges(5, 300)),
                    "florid_zombie_sword",
                    42,
                    20,
                    30,
                    UnshatteredAbilities.FLORID_ZOMBIE_SWORD_INSTANT_HEAL
            )
    );

    public static final DeferredItem<Item> RUSTY_CLEAVER = ITEMS.registerItem("rusty_cleaver", props -> new BaseAbilityItem(
            props.attributes(ItemAttributeModifiers.builder()
                    .add(
                            UnshatteredAttributeValue.DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("rusty_cleaver_damage"), 4, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(
                            Attributes.ATTACK_SPEED,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("rusty_cleaver_sword_attack_speed"), -3.0f, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).build()
            ),
            UnshatteredAbilities.RUSTY_CLEAVER_CLEAVE
    ));
    public static final DeferredItem<Item> GOLDEN_CLEAVER = ITEMS.registerItem("golden_cleaver", props -> new BaseAbilityItem(
            props.attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("golden_cleaver_damage"), 7, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.STRENGTH.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("golden_cleaver_strength"), 3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("golden_cleaver_sword_attack_speed"), -3.0f, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).build()
            ),
            UnshatteredAbilities.GOLDEN_CLEAVER_CLEAVE
    ));
    public static final DeferredItem<Item> SUPER_CLEAVER = ITEMS.registerItem("super_cleaver", props -> new BaseAbilityItem(
            props.attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("super_cleaver_damage"), 8, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.STRENGTH.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("super_cleaver_strength"), 9, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.CRITICAL_DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("super_cleaver_crit_damage"), 5, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("super_cleaver_sword_attack_speed"), -3.0f, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).build()
            ),
            UnshatteredAbilities.SUPER_CLEAVER_CLEAVE
    ));
    public static final DeferredItem<Item> HYPER_CLEAVER = ITEMS.registerItem("hyper_cleaver", props -> new BaseAbilityItem(
            props.attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("hyper_cleaver_damage"), 15, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.STRENGTH.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("hyper_cleaver_strength"), 19, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.CRITICAL_DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("hyper_cleaver_crit_damage"), 8, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("hyper_cleaver_sword_attack_speed"), -3.0f, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).build()
            ),
            UnshatteredAbilities.HYPER_CLEAVER_CLEAVE
    ));
    public static final DeferredItem<Item> GIANT_CLEAVER = ITEMS.registerItem("giant_cleaver", props -> new BaseAbilityItem(
            props.attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("giant_cleaver_damage"), 41, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.STRENGTH.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("giant_cleaver_strength"), 34, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.CRITICAL_DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("giant_cleaver_crit_damage"), 16, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("florid_zombie_sword_attack_speed"), -3.0f, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).build()
            ),
            UnshatteredAbilities.GIANT_CLEAVER_CLEAVE
    ));
    public static final DeferredItem<BatTalismanBase> BAT_TALISMAN = ITEMS.registerItem("bat_talisman", props -> new BatTalismanBase(props, UnshatteredAbilities.BAT_TALISMAN_LIFESTEAL));

    public static final DeferredItem<DaggerItem> IRON_DAGGER = ITEMS.registerItem("iron_dagger", props -> new DaggerItem(props
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("iron_dagger_damage"), 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.FEROCITY.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("iron_dagger_ferocity"), 25, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("iron_dagger_attack_speed"), 8, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()
            )
    ));

    public static final DeferredItem<DaggerItem> EMERALD_DAGGER = ITEMS.registerItem("emerald_dagger", EmeraldDagger::new);

    public static final DeferredItem<Item> COINS_TALISMAN = ITEMS.registerItem("coins_talisman", props -> new BaseAbilityItem(props, UnshatteredAbilities.ACCRUAL));

    public static final DeferredItem<Item> GLOW_SQUID_BOOTS = createSimpleArmourPiece("glow_squid_boots",
            UnshatteredArmourMaterials.GLOW_SQUID_BOOTS_MATERIAL,
            ArmorType.BOOTS,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.FISHING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("squid_boots_fishing_fortune"), 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
                    .add(UnshatteredAttributeValue.MAX_HEALTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("squid_boots_health"), 12, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
                    .build()
    );

    public static final DeferredItem<BlockItem> ROCK_TALKABLE_BLOCK = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.ROCK_TALKABLE_BLOCK.getDelegate());

    public static final DeferredItem<BlockItem> BREAKABLE_SOFT_MITHRIL_BLOCK = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.BREAKABLE_SOFT_MITHRIL_BLOCK.getDelegate());

    public static final DeferredItem<BlockItem> BREAKABLE_HARD_MITHRIL_BLOCK = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.BREAKABLE_HARD_MITHRIL_BLOCK.getDelegate());

    public static final DeferredItem<BlockItem> BREAKABLE_COBBLED_MITHRIL_BLOCK = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.BREAKABLE_COBBLED_MITHRIL_BLOCK.getDelegate());

    public static final DeferredItem<BlockItem> BREAKABLE_TITANIUM = ITEMS.registerSimpleBlockItem(UnshatteredBlocks.BREAKABLE_TITANIUM_BLOCK.getDelegate());

    public static final DeferredItem<Item> MITHRIL = ITEMS.registerItem("mithril", Item::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_MITHRIL = ITEMS.registerItem("enchanted_mithril", EnchantedItem::new);

    public static final DeferredItem<BlockItem> BREAKABLE_OAK_LOG = ITEMS.registerSimpleBlockItem(BREAKABLE_OAK_LOG_BLOCK.getDelegate());

    public static final DeferredItem<EnchantedItem> ENCHANTED_OAK_LOG = ITEMS.registerItem("enchanted_oak_log", EnchantedItem::new);

    public static final DeferredItem<BlockItem> BREAKABLE_BIRCH_LOG = ITEMS.registerSimpleBlockItem(BREAKABLE_BIRCH_LOG_BLOCK.getDelegate());

    public static final DeferredItem<EnchantedItem> ENCHANTED_BIRCH_LOG = ITEMS.registerItem("enchanted_birch_log", EnchantedItem::new);

    public static final DeferredItem<BlockItem> BREAKABLE_SPRUCE_LOG = ITEMS.registerSimpleBlockItem(BREAKABLE_SPRUCE_LOG_BLOCK.getDelegate());

    public static final DeferredItem<EnchantedItem> ENCHANTED_SPRUCE_LOG = ITEMS.registerItem("enchanted_spruce_log", EnchantedItem::new);

    public static final DeferredItem<BlockItem> BREAKABLE_JUNGLE_LOG = ITEMS.registerSimpleBlockItem(BREAKABLE_JUNGLE_LOG_BLOCK.getDelegate());

    public static final DeferredItem<EnchantedItem> ENCHANTED_JUNGLE_LOG = ITEMS.registerItem("enchanted_jungle_log", EnchantedItem::new);

    public static final DeferredItem<BlockItem> BREAKABLE_ACACIA_LOG = ITEMS.registerSimpleBlockItem(BREAKABLE_ACACIA_LOG_BLOCK.getDelegate());

    public static final DeferredItem<EnchantedItem> ENCHANTED_ACACIA_LOG = ITEMS.registerItem("enchanted_acacia_log", EnchantedItem::new);

    public static final DeferredItem<BlockItem> BREAKABLE_DARK_OAK_LOG = ITEMS.registerSimpleBlockItem(BREAKABLE_DARK_OAK_LOG_BLOCK.getDelegate());

    public static final DeferredItem<EnchantedItem> ENCHANTED_DARK_OAK_LOG = ITEMS.registerItem("enchanted_dark_oak_log", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_POISONOUS_POTATO = ITEMS.registerItem("enchanted_poisonous_potato", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_BONE = ITEMS.registerItem("enchanted_bone", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_BONE_BLOCK = ITEMS.registerItem("enchanted_bone_block", EnchantedItem::new);

    public static final DeferredItem<Item> SKELETON_HAT = ITEMS.registerItem("skeleton_hat", SkeletonHat::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COBBLESTONE = ITEMS.registerItem("enchanted_cobblestone", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_FLINT = ITEMS.registerItem("enchanted_flint", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_STRING = ITEMS.registerItem("enchanted_string", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_OBSIDIAN = ITEMS.registerItem("enchanted_obsidian", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_CLAY_BALL = ITEMS.registerItem("enchanted_clay_ball", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_CLAY_BLOCK = ITEMS.registerItem("enchanted_clay_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_INK_SAC = ITEMS.registerItem("enchanted_ink_sac", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_LILY_PAD = ITEMS.registerItem("enchanted_lily_pad", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_PRISMARINE_SHARD = ITEMS.registerItem("enchanted_prismarine_shard", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_PRISMARINE_CRYSTALS = ITEMS.registerItem("enchanted_prismarine_crystals", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_PUFFERFISH = ITEMS.registerItem("enchanted_pufferfish", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COD = ITEMS.registerItem("enchanted_cod", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COOKED_COD = ITEMS.registerItem("enchanted_cooked_cod", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_SALMON = ITEMS.registerItem("enchanted_salmon", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COOKED_SALMON = ITEMS.registerItem("enchanted_cooked_salmon", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_SPONGE = ITEMS.registerItem("enchanted_sponge", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_WET_SPONGE = ITEMS.registerItem("enchanted_wet_sponge", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_TROPICAL_FISH = ITEMS.registerItem("enchanted_tropical_fish", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_RAW_PORK_CHOP = ITEMS.registerItem("enchanted_raw_pork_chop", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_HONEYCOMB = ITEMS.registerItem("enchanted_honeycomb", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_ICE = ITEMS.registerItem("enchanted_ice", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_PACKED_ICE = ITEMS.registerItem("enchanted_packed_ice", EnchantedItem::new);

    public static final DeferredItem<Item> TITANIUM = ITEMS.registerItem("titanium", Item::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_TITANIUM = ITEMS.registerItem("enchanted_titanium", EnchantedItem::new);

    public static final DeferredItem<Item> RAINBOW_YARN_TALISMAN = ITEMS.registerItem("rainbow_yarn_talisman", props -> new BaseAbilityItem(props, UnshatteredAbilities.WOOLEN_BARRIER));

    public static final DeferredItem<Item> DWARF_TURTLE_SHELL = ITEMS.registerItem("dwarf_turtle_shell", props -> new BaseAbilityItem(props, UnshatteredAbilities.STABILITY));

    public static final DeferredItem<Item> PIGGY_BANK_TALISMAN = ITEMS.registerItem("piggy_bank", props -> new BaseAbilityItem(props, UnshatteredAbilities.SAVING_GRACE));

    public static final DeferredItem<Item> HONEYCOMB_RING = ITEMS.registerItem("honeycomb_ring", props -> new BaseAbilityItem(props, UnshatteredAbilities.APIAN_AEGIS));

    public static final DeferredItem<Item> HASTE_RING = ITEMS.registerItem("haste_ring", props -> new BaseAbilityItem(props, UnshatteredAbilities.HEAVY_STRIKE));

    public static final DeferredItem<Item> BLOOD_CHALICE = ITEMS.registerItem("blood_chalice", props -> new BaseAbilityItem(props, UnshatteredAbilities.PAIN_TO_POWER));

    public static final DeferredItem<Item> INFINITE_QUIVER = ITEMS.registerItem("infinite_quiver", props -> new BaseAbilityItem(props, UnshatteredAbilities.BOTTOMLESS));

    public static final DeferredItem<Item> ARTISANAL_SHORTBOW = ITEMS.registerItem("artisanal_shortbow", ArtisanalShortbow::new);

    public static final DeferredItem<Item> ZOMBIE_PICKAXE = ITEMS.registerItem("zombie_pickaxe", ZombiePickaxe::new);

    public static final DeferredItem<Item> PROMISING_PICKAXE = ITEMS.registerItem("promising_pickaxe", props -> new BaseAbilityItem(props.attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("promising_pickaxe_damage"), 2, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("promising_pickaxe_mining_speed"), 3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.BREAKING_POWER.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("promising_pickaxe_breaking_power"), 3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("promising_pickaxe_attack_speed"), -2.8, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).build()
            ).component(UnshatteredDataComponents.INCREMENTS_STORED.get(), 0),
            UnshatteredAbilities.PROMISING_PICKAXE_INCREMENTAL)
    );

    public static final DeferredItem<Item> PROMISING_AXE = ITEMS.registerItem("promising_axe", props -> new BaseAbilityItem(props.attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("promising_axe_damage"), 2, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.SWEEP.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("promising_axe_sweep"), 1, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(UnshatteredAttributeValue.BREAKING_POWER.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("promising_axe_breaking_power"), 2, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("promising_axe_attack_speed"), -3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                    ).build()
            ).component(UnshatteredDataComponents.INCREMENTS_STORED.get(), 0),
            UnshatteredAbilities.PROMISING_AXE_INCREMENTAL)
    );

    public static final DeferredItem<Item> FIRE_TALISMAN = ITEMS.registerItem("fire_talisman", props -> new BaseAbilityItem(props, UnshatteredAbilities.BLAZEBORN));

    public static final DeferredItem<Item> MITHRIL_DRILL_SX_R226 = ITEMS.registerItem("mithril_drill_sx_r226", props -> new DrillItem(props,
            7,
            64,
            13,
            5,
            "mithril_drill_sx_r226",
            20)
    );

    public static final DeferredItem<Item> MITHRIL_DRILL_SX_R326 = ITEMS.registerItem("mithril_drill_sx_r326", props -> new DrillItem(props,
            10,
            80,
            15,
            6,
            "mithril_drill_sx_r326",
            40)
    );

    public static final DeferredItem<Item> TITANIUM_DRILL_DR_X355 = ITEMS.registerItem("titanium_drill_dr_x355", props ->
            new DrillItem(props,
                    10,
                    90,
                    18,
                    7,
                    "titanium_drill_dr_x355",
                    0
            )
    );

    public static final DeferredItem<Item> TITANIUM_DRILL_DR_X455 = ITEMS.registerItem("titanium_drill_dr_x455", props ->
            new DrillItem(props,
                    10,
                    110,
                    23,
                    8,
                    "titanium_drill_dr_x455",
                    0
            )
    );

    public static final DeferredItem<Item> TITANIUM_DRILL_DR_X555 = ITEMS.registerItem("titanium_drill_dr_x555", props ->
            new DrillItem(props,
                    10,
                    140,
                    30,
                    9,
                    "titanium_drill_dr_x555",
                    0
            )
    );

    public static final DeferredItem<Item> TITANIUM_DRILL_DR_X655 = ITEMS.registerItem("titanium_drill_dr_x655", props ->
            new DrillItem(props,
                    10,
                    180,
                    40,
                    9,
                    "titanium_drill_dr_x655",
                    0
            )
    );

    public static final DeferredItem<EnchantedItem> ENCHANTED_BLAZE_POWDER = ITEMS.registerItem("enchanted_blaze_powder", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_BLAZE_ROD = ITEMS.registerItem("enchanted_blaze_rod", EnchantedItem::new);

    public static final DeferredItem<Item> MITHRIL_INFUSED_FUEL_TANK = ITEMS.registerItem("mithril_infused_fuel_tank", props -> new FuelAttachmentItem(props,10000, UnshatteredAbilities.MITHRIL_INFUSED_FUEL_TANK_DECREASE_MINING_ABILITY_COOLDOWN));

    public static final DeferredItem<EnchantedItem> ENCHANTED_WOOL = ITEMS.registerItem("enchanted_wool", EnchantedItem::new);

    public static final DeferredItem<Item> MITHRIL_PLATED_DRILL_ENGINE = ITEMS.registerItem("mithril_plated_drill_engine", props -> new DrillEngineAttachment(props,UnshatteredAbilities.MITHRIL_PLATED_DRILL_ENGINE_UBERCHARGED));

    public static final DeferredItem<FriedGoblinEggAttachment> FRIED_GOBLIN_EGG = ITEMS.registerItem("fried_goblin_egg", props -> new FriedGoblinEggAttachment(props, UnshatteredAbilities.FRUGAL));

    public static final DeferredItem<Item> REFINED_MITHRIL = ITEMS.registerItem("refined_mithril", Item::new);

    public static final DeferredItem<Item> TREASURITE = ITEMS.registerItem("treasurite", Item::new);

    public static final DeferredItem<Item> REFINED_DIAMOND = ITEMS.registerItem("refined_diamond", Item::new);

    public static final DeferredItem<Item> GLACITE_JEWEL = ITEMS.registerItem("glacite_jewel", Item::new);

    public static final DeferredItem<Item> FUEL_CANISTER = ITEMS.registerItem("fuel_canister", Item::new);

    public static final DeferredItem<Item> GOLDEN_PLATE = ITEMS.registerItem("golden_plate", Item::new);

    public static final DeferredItem<Item> REFINED_TITANIUM = ITEMS.registerItem("refined_titanium", Item::new);

    public static final DeferredItem<Item> MITHRIL_PLATE = ITEMS.registerItem("mithril_plate", Item::new);

    public static final DeferredItem<Item> DRILL_MOTOR = ITEMS.registerItem("drill_motor", props -> new Item(props.stacksTo(1)));

    public static final DeferredItem<Item> GOBLIN_EGG = ITEMS.registerItem("goblin_egg", Item::new);

    public static final DeferredItem<Item> OIL_BARREL = ITEMS.registerItem("oil_barrel", Item::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_POPPY = ITEMS.registerItem("enchanted_poppy", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_DANDELION = ITEMS.registerItem("enchanted_dandelion", EnchantedItem::new);

    public static final DeferredItem<Item> BIOFUEL = ITEMS.registerItem("biofuel", Item::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_WHEAT = ITEMS.registerItem("enchanted_wheat", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_CARROT = ITEMS.registerItem("enchanted_carrot", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_POTATO = ITEMS.registerItem("enchanted_potato", EnchantedItem::new);

    public static final DeferredItem<Item> ROOKIE_HOE = ITEMS.registerItem("rookie_hoe", props -> new Item(props.stacksTo(1)
            .attributes(ItemAttributeModifiers.builder().add(Attributes.ATTACK_SPEED,
                    new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("rooke_hoe_attack_speed"), -2.0f, AttributeModifier.Operation.ADD_VALUE),
                    EquipmentSlotGroup.MAINHAND
            ).add(UnshatteredAttributeValue.FARMING_FORTUNE.holder,
                    new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("rooke_hoe_farming_fortune"), 5.0f, AttributeModifier.Operation.ADD_VALUE),
                    EquipmentSlotGroup.MAINHAND
            ).build()))
    );

    public static final DeferredItem<EnchantedItem> ENCHANTED_MELON_SLICE = ITEMS.registerItem("enchanted_melon_slice", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_MELON = ITEMS.registerItem("enchanted_melon", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_SUGAR = ITEMS.registerItem("enchanted_sugar", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_SUGAR_CANE = ITEMS.registerItem("enchanted_sugar_cane", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_PUMPKIN = ITEMS.registerItem("enchanted_pumpkin", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COCOA_BEANS = ITEMS.registerItem("enchanted_cocoa_beans", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COOKIE = ITEMS.registerItem("enchanted_cookie", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_RED_MUSHROOM = ITEMS.registerItem("enchanted_red_mushroom", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_BROWN_MUSHROOM = ITEMS.registerItem("enchanted_brown_mushroom", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_RED_MUSHROOM_BLOCK = ITEMS.registerItem("enchanted_red_mushroom_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_BROWN_MUSHROOM_BLOCK = ITEMS.registerItem("enchanted_brown_mushroom_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_SAND = ITEMS.registerItem("enchanted_sand", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_CACTUS_GREEN = ITEMS.registerItem("enchanted_cactus_green", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_CACTUS = ITEMS.registerItem("enchanted_cactus", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_BAKED_POTATO = ITEMS.registerItem("enchanted_baked_potato", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_HAY_BALE = ITEMS.registerItem("enchanted_hay_bale", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_GOLDEN_CARROT = ITEMS.registerItem("enchanted_golden_carrot", EnchantedItem::new);

    public static final DeferredItem<Item> POLISHED_PUMPKIN = ITEMS.registerItem("polished_pumpkin", Item::new);

    public static final DeferredItem<Item> STRETCHING_STICK = ITEMS.registerItem("stretching_stick", Item::new);

    public static final DeferredItem<Item> FIGSTONE = ITEMS.registerItem("figstone", Item::new);

    public static final DeferredItem<Item> PLASMA = ITEMS.registerItem("plasma", Item::new);

    public static final DeferredItem<Item> BEJEWELED_HANDLE = ITEMS.registerItem("bejeweled_handle", Item::new);

    public static final DeferredItem<BatTalismanBase> BAT_ARTIFACT = ITEMS.registerItem("bat_artifact", props -> new BatTalismanBase(props, UnshatteredAbilities.BAT_ARTIFACT_LIFESTEAL));

    public static final DeferredItem<Item> GREEN_CANDY = ITEMS.registerItem("green_candy", Item::new);

    public static final DeferredItem<Item> PURPLE_CANDY = ITEMS.registerItem("purple_candy", Item::new);

    public static final DeferredItem<Item> LAPIS_HELMET = createSimpleArmourPiece("lapis_helmet",
            UnshatteredArmourMaterials.LAPIS_ARMOUR_MATERIAL,
            ArmorType.HELMET,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_helmet_defence"), 4, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_helmet_mining_speed"), 3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).add(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_helmet_mining_fortune"), 1, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).add(UnshatteredAttributeValue.MINING_WISDOM.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_helmet_mining_wisdom"), 10, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).build()
    );

    public static final DeferredItem<Item> LAPIS_CHESTPLATE = createSimpleArmourPiece("lapis_chestplate",
            UnshatteredArmourMaterials.LAPIS_ARMOUR_MATERIAL,
            ArmorType.CHESTPLATE,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_chestplate_defence"), 7, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_chestplate_mining_speed"), 3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).add(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_chestplate_mining_fortune"), 2, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).add(UnshatteredAttributeValue.MINING_WISDOM.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_chestplate_mining_wisdom"), 10, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).build()
    );

    public static final DeferredItem<Item> LAPIS_LEGGINGS = createSimpleArmourPiece("lapis_leggings",
            UnshatteredArmourMaterials.LAPIS_ARMOUR_MATERIAL,
            ArmorType.LEGGINGS,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_leggings_defence"), 6, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_leggings_mining_speed"), 3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    )
                    .add(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_leggings_mining_fortune"), 1, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    ).add(UnshatteredAttributeValue.MINING_WISDOM.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_leggings_mining_wisdom"), 10, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    ).build()
    );

    public static final DeferredItem<Item> LAPIS_BOOTS = createSimpleArmourPiece("lapis_boots",
            UnshatteredArmourMaterials.LAPIS_ARMOUR_MATERIAL,
            ArmorType.BOOTS,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_boots_defence"), 3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_boots_mining_speed"), 3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).add(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_boots_mining_fortune"), 1, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).add(UnshatteredAttributeValue.MINING_WISDOM.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("lapis_boots_mining_wisdom"), 10, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).build()
    );

    public static final DeferredItem<EnchantedItem> ENCHANTED_GUNPOWDER = ITEMS.registerItem("enchanted_gunpowder", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_SLIME_BALL = ITEMS.registerItem("enchanted_slime_ball", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_SLIME_BLOCK = ITEMS.registerItem("enchanted_slime_block", EnchantedItem::new);

    public static final DeferredItem<SackItem> BEGINNER_AGRONOMY_SACK = ITEMS.registerItem("beginner_agronomy_sack", props -> new SackItem(props,
            ImmutableSet.of(
                    Items.BROWN_MUSHROOM,
                    Items.CACTUS,
                    Items.CACTUS_FLOWER,
                    Items.CARROT,
                    Items.COCOA_BEANS,
                    Items.MELON_SLICE,
                    Items.NETHER_WART,
                    Items.POISONOUS_POTATO,
                    Items.POTATO,
                    Items.PUMPKIN,
                    Items.RED_MUSHROOM,
                    Items.WHEAT_SEEDS,
                    Items.WHEAT,
                    Items.SUGAR_CANE
            ),
            SackItem.BEGINNER_SACK_SIZE)
    );

    public static final DeferredItem<Item> MINER_HELMET = createSimpleArmourPiece("miner_helmet",
            UnshatteredArmourMaterials.MINER_ARMOUR_MATERIAL,
            ArmorType.HELMET,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_helmet_defence"), 5, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_helmet_mining_speed"), 5, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).add(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_helmet_mining_fortune"), 1, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).build()
    );

    public static final DeferredItem<Item> MINER_CHESTPLATE = createSimpleArmourPiece("miner_chestplate",
            UnshatteredArmourMaterials.MINER_ARMOUR_MATERIAL,
            ArmorType.CHESTPLATE,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_chestplate_defence"), 8, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_chestplate_mining_speed"), 5, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).add(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_chestplate_mining_fortune"), 2, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).build()
    );

    public static final DeferredItem<Item> MINER_LEGGINGS = createSimpleArmourPiece("miner_leggings",
            UnshatteredArmourMaterials.MINER_ARMOUR_MATERIAL,
            ArmorType.LEGGINGS,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_leggings_defence"), 7, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_leggings_mining_speed"), 5, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    )
                    .add(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_leggings_mining_fortune"), 1, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    ).build()
    );

    public static final DeferredItem<Item> MINER_BOOTS = createSimpleArmourPiece("miner_boots",
            UnshatteredArmourMaterials.MINER_ARMOUR_MATERIAL,
            ArmorType.BOOTS,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_boots_defence"), 4, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).add(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_boots_mining_speed"), 5, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).add(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("miner_boots_mining_fortune"), 1, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).build()
    );

    public static final DeferredItem<Item> REDSTONE_SWORD = ITEMS.registerItem("redstone_sword", props -> new Item(props
            .stacksTo(1)
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("redstone_sword_damage"), 9, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.STRENGTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("redstone_sword_strength"), 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("redstone_sword_attack_speed"), -2.4, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()
            )
    ));

    public static final DeferredItem<UnshatteredLavaFishingRod> STARTER_MAGMA_ROD = ITEMS.registerItem("starter_magma_rod", props -> new UnshatteredLavaFishingRod(props
            .attributes(ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DAMAGE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("starter_magma_rod_damage"), 25, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.STRENGTH.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("starter_magma_rod_strength"), 20, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.FISHING_SPEED.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("starter_magma_rod_fishing_speed"), 11, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(UnshatteredAttributeValue.FISHING_FORTUNE.holder, new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("starter_magma_rod_fishing_fortune"), 5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build()
            )
    ));

    public static final DeferredItem<CommonHook> COMMON_HOOK = ITEMS.registerItem("common_hook", CommonHook::new);

    public static final DeferredItem<Item> SPEEDY_LINE = ITEMS.registerItem("speedy_line", props -> new BaseAbilityItem(props,
            UnshatteredAbilities.SPEEDY_LINE_BONUS
    ));

    public static final DeferredItem<Item> PRISMARINE_SINKER = ITEMS.registerItem("prismarine_sinker", props -> new BaseAbilityItem(props,
            UnshatteredAbilities.MOSKSTRAUMEN
    ));

    public static final DeferredItem<BlockItem> TACKLEBOX = ITEMS.registerSimpleBlockItem(TACKLEBOX_BLOCK.getDelegate());

    public static final DeferredItem<EnchantedItem> ENCHANTED_RAW_MUTTON = ITEMS.registerItem("enchanted_raw_mutton", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COOKED_MUTTON = ITEMS.registerItem("enchanted_cooked_mutton", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_RAW_RABBIT = ITEMS.registerItem("enchanted_raw_rabbit", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COOKED_RABBIT = ITEMS.registerItem("enchanted_cooked_rabbit", EnchantedItem::new);

    public static final DeferredItem<PresentItem> WHITE_PRESENT = ITEMS.registerItem("white_present", props -> new PresentItem(props, PresentTypes.WHITE));

    public static final DeferredItem<PresentItem> GREEN_PRESENT = ITEMS.registerItem("green_present", props -> new PresentItem(props,  PresentTypes.GREEN));

    public static final DeferredItem<PresentItem> RED_PRESENT = ITEMS.registerItem("red_present", props -> new PresentItem(props,  PresentTypes.RED));

    public static final DeferredItem<Item> KRAMPUS_HELMET = ITEMS.registerItem("krampus_helmet", KrampusHelmet::new);

    public static final DeferredItem<Item> GOLDEN_PRESENT = ITEMS.registerItem("golden_present", Item::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_SNOW_BLOCK = ITEMS.registerItem("enchanted_snow_block", EnchantedItem::new);

    public static final DeferredItem<SackItem> WINTER_SACK = ITEMS.registerItem("winter_sack", props -> new SackItem(props,
            ImmutableSet.of(
                    UnshatteredItems.WHITE_PRESENT.get(),
                    UnshatteredItems.GREEN_PRESENT.get(),
                    UnshatteredItems.RED_PRESENT.get(),
                    Items.SNOWBALL,
                    Items.SNOW_BLOCK,
                    UnshatteredItems.ENCHANTED_SNOW_BLOCK.get(),
                    Items.ICE,
                    UnshatteredItems.ENCHANTED_ICE.get(),
                    UnshatteredItems.ENCHANTED_PACKED_ICE.get()
            ),
            SackItem.LARGE_SACK_SIZE)
    );

    public static final DeferredItem<Item> SNOWMAN_MASK = ITEMS.registerItem("snowman_mask", SnowmanMask::new);

    public static final DeferredItem<Item> WHITE_PRESENT_SNOW_GLOBE = ITEMS.registerItem("white_present_snow_globe", props -> new PresentSnowGlobeBase(props, UnshatteredAbilities.FEELIN_FESTIVE_WHITE_SNOW_GLOBE));

    public static final DeferredItem<Item> GREEN_PRESENT_SNOW_GLOBE = ITEMS.registerItem("green_present_snow_globe", props -> new PresentSnowGlobeBase(props, UnshatteredAbilities.FEELIN_FESTIVE_GREEN_SNOW_GLOBE));

    public static final DeferredItem<Item> BLUE_PRESENT_SNOW_GLOBE = ITEMS.registerItem("blue_present_snow_globe", props -> new PresentSnowGlobeBase(props, UnshatteredAbilities.FEELIN_FESTIVE_BLUE_SNOW_GLOBE));

    public static final DeferredItem<Item> PURPLE_PRESENT_SNOW_GLOBE = ITEMS.registerItem("purple_present_snow_globe", props -> new PresentSnowGlobeBase(props, UnshatteredAbilities.FEELIN_FESTIVE_PURPLE_SNOW_GLOBE));

    public static final DeferredItem<Item> GOLDEN_PRESENT_SNOW_GLOBE = ITEMS.registerItem("golden_present_snow_globe", props -> new PresentSnowGlobeBase(props, UnshatteredAbilities.FEELIN_FESTIVE_GOLDEN_SNOW_GLOBE));

    public static final DeferredItem<Item> NORTH_STAR = ITEMS.registerItem("north_star", Item::new);

    public static final DeferredItem<Item> FESTIVE_SINKER = ITEMS.registerItem("festive_sinker",props -> new BaseAbilityItem(props,
            UnshatteredAbilities.MIRACLE
    ));

    public static final DeferredItem<Item> FROSTY_ARM = ITEMS.registerItem("frosty_arm", FrostyArm::new);

    public static final DeferredItem<Item> HILT_OF_TRUE_ICE = ITEMS.registerItem("hilt_of_true_ice", props -> new Item(props.stacksTo(1)));

    public static final DeferredItem<Item> YETI_SWORD = ITEMS.registerItem("yeti_sword", YetiSword::new);

    public static final DeferredItem<Item> WITCH_HAT = ITEMS.registerItem("witch_hat", WitchHat::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_GLOWSTONE = ITEMS.registerItem("enchanted_glowstone", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_GLOWSTONE_BLOCK = ITEMS.registerItem("enchanted_glowstone_block", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COPPER_INGOT = ITEMS.registerItem("enchanted_copper_ingot", EnchantedItem::new);

    public static final DeferredItem<EnchantedItem> ENCHANTED_COPPER_BLOCK = ITEMS.registerItem("enchanted_copper_block", EnchantedItem::new);

    public static final DeferredItem<Item> SAND_CAKED_BONE = ITEMS.registerItem("sand_caked_bone", Item::new);

    public static final DeferredItem<Item> OASIS_TALISMAN = ITEMS.registerItem("oasis_talisman", props -> new BaseAbilityItem(props, UnshatteredAbilities.REFRESHING));

    public static final DeferredItem<Item> SNOWSUIT_HELMET = createSimpleArmourPiece("snowsuit_helmet",
            UnshatteredArmourMaterials.SNOWSUIT_ARMOUR_MATERIAL,
            ArmorType.HELMET,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_helmet_defence"), 16, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).add(UnshatteredAttributeValue.FISHING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_helmet_fishing_speed"), 5, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).add(UnshatteredAttributeValue.FISHING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_helmet_fishing_fortune"), 2, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).add(UnshatteredAttributeValue.COLD_RESISTANCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_helmet_cold_resistance"), 19, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD
                    ).build()
    );

    public static final DeferredItem<Item> SNOWSUIT_CHESTPLATE = createSimpleArmourPiece("snowsuit_chestplate",
            UnshatteredArmourMaterials.SNOWSUIT_ARMOUR_MATERIAL,
            ArmorType.CHESTPLATE,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_chestplate_defence"), 22, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).add(UnshatteredAttributeValue.FISHING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_chestplate_fishing_speed"), 7, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).add(UnshatteredAttributeValue.FISHING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_chestplate_fishing_fortune"), 4, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).add(UnshatteredAttributeValue.COLD_RESISTANCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_chestplate_cold_resistance"), 22, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST
                    ).build()
    );

    public static final DeferredItem<Item> SNOWSUIT_LEGGINGS = createSimpleArmourPiece("snowsuit_leggings",
            UnshatteredArmourMaterials.SNOWSUIT_ARMOUR_MATERIAL,
            ArmorType.LEGGINGS,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_leggings_defence"), 20, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    ).add(UnshatteredAttributeValue.FISHING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_leggings_fishing_speed"), 6, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    ).add(UnshatteredAttributeValue.FISHING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_leggings_fishing_fortune"), 3, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    ).add(UnshatteredAttributeValue.COLD_RESISTANCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_leggings_cold_resistance"), 21, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS
                    ).build()
    );

    public static final DeferredItem<Item> SNOWSUIT_BOOTS = createSimpleArmourPiece("snowsuit_boots",
            UnshatteredArmourMaterials.SNOWSUIT_ARMOUR_MATERIAL,
            ArmorType.BOOTS,
            ItemAttributeModifiers.builder()
                    .add(UnshatteredAttributeValue.DEFENCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_boots_defence"), 15, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).add(UnshatteredAttributeValue.FISHING_SPEED.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_boots_fishing_speed"), 4, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).add(UnshatteredAttributeValue.FISHING_FORTUNE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_boots_fishing_fortune"), 2, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).add(UnshatteredAttributeValue.COLD_RESISTANCE.holder,
                            new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("snowsuit_boots_cold_resistance"), 18, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET
                    ).build()
    );

    private static DeferredItem<Item> createSimpleArmourPiece(String name, UnshatteredArmourMaterials.UnshatteredArmourMaterial material, ArmorType type, ItemAttributeModifiers attributeModifiers) {
        return ITEMS.registerItem(name, props -> new Item(props
                .stacksTo(1)
                .component(DataComponents.EQUIPPABLE, Equippable.builder(type.getSlot())
                        .setEquipSound(material.equipSound())
                        .setAsset(material.assetId())
                        .build()
                )
                .attributes(attributeModifiers)
        ));
    }
}