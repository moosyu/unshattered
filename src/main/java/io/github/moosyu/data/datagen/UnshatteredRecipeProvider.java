package io.github.moosyu.data.datagen;

import io.github.moosyu.data.recipes.ForgeRecipeBuilder;
import io.github.moosyu.data.recipes.UnshatteredRecipeBookCategories;
import io.github.moosyu.items.UnshatteredItems;
import io.github.moosyu.data.recipes.SizedItemRecipeBuilder;
import io.github.moosyu.data.recipes.SizedShapedRecipePattern;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import org.jspecify.annotations.NonNull;

import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;

public class UnshatteredRecipeProvider extends RecipeProvider {
    final HolderLookup.Provider provider;
    protected UnshatteredRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
        super(provider, output);

        this.provider = provider;
    }

    @Override
    protected void buildRecipes() {
        HolderGetter<Item> items = registries.lookupOrThrow(Registries.ITEM);

        createEnchantedItemWithBlocksRecipe(Items.GOLD_INGOT, Items.GOLD_BLOCK, UnshatteredItems.ENCHANTED_GOLD_INGOT.get(), getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_GOLD_INGOT, UnshatteredItems.ENCHANTED_GOLD_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_GOLD_INGOT), has(UnshatteredItems.ENCHANTED_GOLD_INGOT));
        createEnchantedItemWithBlocksRecipe(Items.DIAMOND, Items.DIAMOND_BLOCK, UnshatteredItems.ENCHANTED_DIAMOND.get(), getHasName(Items.DIAMOND), has(Items.DIAMOND));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_DIAMOND, UnshatteredItems.ENCHANTED_DIAMOND_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_DIAMOND), has(UnshatteredItems.ENCHANTED_DIAMOND));
        createEnchantedItemWithBlocksRecipe(Items.EMERALD, Items.EMERALD_BLOCK, UnshatteredItems.ENCHANTED_EMERALD.get(), getHasName(Items.EMERALD), has(Items.EMERALD));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_EMERALD, UnshatteredItems.ENCHANTED_EMERALD_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_EMERALD), has(UnshatteredItems.ENCHANTED_EMERALD));
        createEnchantedItemWithBlocksRecipe(Items.IRON_INGOT, Items.IRON_BLOCK, UnshatteredItems.ENCHANTED_IRON.get(), getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_IRON, UnshatteredItems.ENCHANTED_IRON_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_IRON), has(UnshatteredItems.ENCHANTED_IRON));
        createEnchantedItemWithBlocksRecipe(Items.COAL, Items.COAL_BLOCK, UnshatteredItems.ENCHANTED_COAL.get(), getHasName(Items.COAL), has(Items.COAL));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_COAL, UnshatteredItems.ENCHANTED_COAL_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_COAL), has(UnshatteredItems.ENCHANTED_COAL));
        createEnchantedItemWithBlocksRecipe(Items.LAPIS_ORE, Items.LAPIS_BLOCK, UnshatteredItems.ENCHANTED_LAPIS.get(), getHasName(Items.LAPIS_ORE), has(Items.LAPIS_ORE));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_LAPIS, UnshatteredItems.ENCHANTED_LAPIS_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_LAPIS), has(UnshatteredItems.ENCHANTED_LAPIS));
        createEnchantedItemWithBlocksRecipe(Items.REDSTONE, Items.REDSTONE_BLOCK, UnshatteredItems.ENCHANTED_REDSTONE.get(), getHasName(Items.REDSTONE), has(Items.REDSTONE));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_REDSTONE, UnshatteredItems.ENCHANTED_REDSTONE_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_REDSTONE), has(UnshatteredItems.ENCHANTED_REDSTONE));
        createEnchantedItemRecipe(Items.OAK_LOG, UnshatteredItems.ENCHANTED_OAK_LOG.get(), getHasName(Items.OAK_LOG), has(Items.OAK_LOG));
        createEnchantedItemRecipe(Items.BIRCH_LOG, UnshatteredItems.ENCHANTED_BIRCH_LOG.get(), getHasName(Items.BIRCH_LOG), has(Items.BIRCH_LOG));
        createEnchantedItemRecipe(Items.SPRUCE_LOG, UnshatteredItems.ENCHANTED_SPRUCE_LOG.get(), getHasName(Items.SPRUCE_LOG), has(Items.SPRUCE_LOG));
        createEnchantedItemRecipe(Items.JUNGLE_LOG, UnshatteredItems.ENCHANTED_JUNGLE_LOG.get(), getHasName(Items.JUNGLE_LOG), has(Items.JUNGLE_LOG));
        createEnchantedItemRecipe(Items.ACACIA_LOG, UnshatteredItems.ENCHANTED_ACACIA_LOG.get(), getHasName(Items.ACACIA_LOG), has(Items.ACACIA_LOG));
        createEnchantedItemRecipe(Items.DARK_OAK_LOG, UnshatteredItems.ENCHANTED_DARK_OAK_LOG.get(), getHasName(Items.DARK_OAK_LOG), has(Items.DARK_OAK_LOG));
        createEnchantedItemRecipe(UnshatteredItems.MITHRIL, UnshatteredItems.ENCHANTED_MITHRIL.get(), getHasName(UnshatteredItems.MITHRIL), has(UnshatteredItems.MITHRIL));
        createEnchantedItemRecipe(Items.POISONOUS_POTATO, UnshatteredItems.ENCHANTED_POISONOUS_POTATO.get(), getHasName(Items.POISONOUS_POTATO), has(Items.POISONOUS_POTATO));
        createEnchantedItemRecipe(Items.BONE, UnshatteredItems.ENCHANTED_BONE.get(), getHasName(Items.BONE), has(Items.BONE));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_BONE, UnshatteredItems.ENCHANTED_BONE_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_BONE), has(UnshatteredItems.ENCHANTED_BONE));
        createEnchantedItemRecipe(Items.STRING, UnshatteredItems.ENCHANTED_STRING.get(), getHasName(Items.STRING), has(Items.STRING));
        createEnchantedItemRecipe(Items.FLINT, UnshatteredItems.ENCHANTED_FLINT.get(), getHasName(Items.FLINT), has(Items.FLINT));
        createEnchantedItemRecipe(Items.COBBLESTONE, UnshatteredItems.ENCHANTED_COBBLESTONE.get(), getHasName(Items.COBBLESTONE), has(Items.COBBLESTONE));
        createEnchantedItemWithBlocksRecipe(Items.CLAY_BALL, 32, 32, Items.CLAY, UnshatteredItems.ENCHANTED_CLAY_BALL.get(), 1, 4, getHasName(Items.CLAY), has(Items.CLAY));
        createEnchantedItemRecipe(Items.INK_SAC, 16, UnshatteredItems.ENCHANTED_INK_SAC.get(), getHasName(Items.INK_SAC), has(Items.INK_SAC));
        createEnchantedItemRecipe(Items.PRISMARINE_SHARD, UnshatteredItems.ENCHANTED_PRISMARINE_SHARD.get(), getHasName(Items.PRISMARINE_SHARD), has(Items.PRISMARINE_SHARD));
        createEnchantedItemRecipe(Items.PRISMARINE_CRYSTALS, 16, UnshatteredItems.ENCHANTED_PRISMARINE_CRYSTALS.get(), getHasName(Items.PRISMARINE_CRYSTALS), has(Items.PRISMARINE_CRYSTALS));
        createEnchantedItemRecipe(Items.PUFFERFISH, UnshatteredItems.ENCHANTED_PUFFERFISH.get(), getHasName(Items.PUFFERFISH), has(Items.PUFFERFISH));
        createEnchantedItemRecipe(Items.COD, UnshatteredItems.ENCHANTED_COD.get(), getHasName(Items.COD), has(Items.COD));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_COD, UnshatteredItems.ENCHANTED_COOKED_COD.get(), getHasName(Items.COD), has(Items.COD));
        createEnchantedItemRecipe(Items.SALMON, UnshatteredItems.ENCHANTED_SALMON.get(), getHasName(Items.SALMON), has(Items.SALMON));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_SALMON, UnshatteredItems.ENCHANTED_COOKED_SALMON.get(), getHasName(Items.SALMON), has(Items.SALMON));
        createEnchantedItemRecipe(Items.TROPICAL_FISH, UnshatteredItems.ENCHANTED_TROPICAL_FISH.get(), getHasName(Items.TROPICAL_FISH), has(Items.TROPICAL_FISH));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_CLAY_BALL, UnshatteredItems.ENCHANTED_CLAY_BLOCK.get(), getHasName(Items.CLAY), has(Items.CLAY));
        createEnchantedItemRecipe(Items.SPONGE, 8, UnshatteredItems.ENCHANTED_SPONGE.get(), getHasName(Items.SPONGE), has(Items.SPONGE));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_SPONGE.get(), 8, UnshatteredItems.ENCHANTED_WET_SPONGE.get(), getHasName(Items.SPONGE), has(Items.SPONGE));
        createEnchantedItemRecipe(Items.PORKCHOP, UnshatteredItems.ENCHANTED_RAW_PORK_CHOP.get(), getHasName(Items.PORKCHOP), has(Items.PORKCHOP));
        createEnchantedItemRecipe(Items.HONEYCOMB, UnshatteredItems.ENCHANTED_HONEYCOMB.get(), getHasName(Items.HONEYCOMB), has(Items.HONEYCOMB));
        createEnchantedItemRecipe(Items.ICE, UnshatteredItems.ENCHANTED_ICE.get(), getHasName(Items.ICE), has(Items.ICE));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_ICE.get(), UnshatteredItems.ENCHANTED_PACKED_ICE.get(), getHasName(UnshatteredItems.ENCHANTED_ICE.get()), has(UnshatteredItems.ENCHANTED_ICE.get()));
        createEnchantedItemRecipe(UnshatteredItems.TITANIUM.get(), UnshatteredItems.ENCHANTED_TITANIUM.get(), getHasName(UnshatteredItems.TITANIUM), has(UnshatteredItems.TITANIUM));

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.ZOMBIE_HEART.get()), RecipeCategory.COMBAT)
                .pattern("AAA", "A A", "AAA")
                .define('A', SizedIngredient.of(UnshatteredItems.ENCHANTED_ROTTEN_FLESH, 32))
                .unlockedBy(getHasName(UnshatteredItems.ENCHANTED_ROTTEN_FLESH), has(UnshatteredItems.ENCHANTED_ROTTEN_FLESH))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, UnshatteredItems.ZOMBIE_SWORD)
                .pattern("A")
                .pattern("A")
                .pattern("B")
                .define('A', UnshatteredItems.ZOMBIE_HEART)
                .define('B', Items.STICK)
                .unlockedBy(getHasName(UnshatteredItems.ZOMBIE_HEART), has(UnshatteredItems.ZOMBIE_HEART))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, UnshatteredItems.ORNATE_ZOMBIE_SWORD)
                .pattern("A")
                .pattern("B")
                .pattern("C")
                .define('A', UnshatteredItems.ENCHANTED_GOLD_BLOCK)
                .define('B', UnshatteredItems.GOLDEN_POWDER)
                .define('C', Items.STICK)
                .unlockedBy(getHasName(UnshatteredItems.GOLDEN_POWDER), has(UnshatteredItems.GOLDEN_POWDER))
                .save(output);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.FLORID_ZOMBIE_SWORD.get()), RecipeCategory.COMBAT)
                .pattern("A", "A", "C")
                .define('A', SizedIngredient.of(UnshatteredItems.HEALING_TISSUE, 24))
                .define('C', singleSizedIngredient(Items.STICK))
                .unlockedBy(getHasName(UnshatteredItems.HEALING_TISSUE), has(UnshatteredItems.HEALING_TISSUE))
                .save(output);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.COINS_TALISMAN.get()), RecipeCategory.TOOLS)
                .pattern(" A ", "ABA", " A ")
                .define('A', SizedIngredient.of(Items.EMERALD, 5))
                .define('B', SizedIngredient.of(Items.GOLD_INGOT, 5))
                .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, UnshatteredItems.SKELETON_HAT)
                .pattern("BBB")
                .pattern("B B")
                .pattern("BBB")
                .define('B', Items.BONE)
                .unlockedBy(getHasName(Items.BONE), has(Items.BONE))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, UnshatteredItems.EMERALD_DAGGER)
                .pattern("E")
                .pattern("S")
                .define('E', UnshatteredItems.ENCHANTED_EMERALD_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(UnshatteredItems.ENCHANTED_EMERALD), has(UnshatteredItems.ENCHANTED_EMERALD))
                .save(output);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.SPRUCE_AXE.get()), RecipeCategory.TOOLS)
                .pattern(" WW", " SW", " S ")
                .define('W', SizedIngredient.of(Items.SPRUCE_LOG, 32))
                .define('S', singleSizedIngredient(Items.STICK))
                .unlockedBy(getHasName(Items.SPRUCE_LOG), has(Items.SPRUCE_LOG))
                .save(output);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.TREECAPITATOR.get()), RecipeCategory.TOOLS)
                .pattern("OOO", "OSO", "OOO")
                .define('O', SizedIngredient.of(UnshatteredItems.ENCHANTED_OBSIDIAN, 8))
                .define('S', singleSizedIngredient(UnshatteredItems.SPRUCE_AXE))
                .unlockedBy(getHasName(UnshatteredItems.ENCHANTED_OBSIDIAN), has(UnshatteredItems.ENCHANTED_OBSIDIAN))
                .save(output);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.PIGGY_BANK_TALISMAN.get()), RecipeCategory.MISC)
                .pattern("PPP", "PCP", "PPP")
                .define('P', SizedIngredient.of(UnshatteredItems.ENCHANTED_RAW_PORK_CHOP, 20))
                .define('C', singleSizedIngredient(Items.CHEST))
                .unlockedBy(getHasName(Items.PORKCHOP), has(Items.PORKCHOP))
                .save(output);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.HASTE_RING.get()), RecipeCategory.MISC)
                .pattern("CCC", "C C", "CCC")
                .define('C', SizedIngredient.of(UnshatteredItems.ENCHANTED_COBBLESTONE, 64))
                .unlockedBy(getHasName(UnshatteredItems.ENCHANTED_COBBLESTONE), has(UnshatteredItems.ENCHANTED_COBBLESTONE))
                .save(output);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.HONEYCOMB_RING.get()), RecipeCategory.MISC)
                .pattern("CCC", "C C", "CCC")
                .define('C', singleSizedIngredient(UnshatteredItems.ENCHANTED_HONEYCOMB))
                .unlockedBy(getHasName(UnshatteredItems.ENCHANTED_HONEYCOMB), has(UnshatteredItems.ENCHANTED_HONEYCOMB))
                .save(output);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.LAPIS_PICKAXE.get()), RecipeCategory.TOOLS)
                .pattern("LLL", "LIL", "LLL")
                .define('L', SizedIngredient.of(Items.LAPIS_LAZULI, 64))
                .define('I', singleSizedIngredient(Items.IRON_PICKAXE))
                .unlockedBy(getHasName(Items.LAPIS_LAZULI), has(Items.LAPIS_LAZULI))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, UnshatteredItems.PROMISING_PICKAXE)
                .pattern("III")
                .pattern(" S ")
                .pattern(" S ")
                .define('I', Items.IRON_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, UnshatteredItems.ZOMBIE_PICKAXE)
                .pattern("RRR")
                .pattern(" S ")
                .pattern(" S ")
                .define('R', Items.ROTTEN_FLESH)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(Items.ROTTEN_FLESH), has(Items.ROTTEN_FLESH))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, UnshatteredItems.PROMISING_AXE)
                .pattern("II ")
                .pattern("IS ")
                .pattern(" S ")
                .define('I', Items.IRON_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(output);

        createEnchantedItemRecipe(Items.BLAZE_ROD, UnshatteredItems.ENCHANTED_BLAZE_POWDER.get(), getHasName(Items.BLAZE_ROD), has(Items.BLAZE_ROD));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_BLAZE_POWDER, UnshatteredItems.ENCHANTED_BLAZE_ROD.get(), getHasName(UnshatteredItems.ENCHANTED_BLAZE_POWDER), has(UnshatteredItems.ENCHANTED_BLAZE_POWDER));

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.FIRE_TALISMAN.get()), RecipeCategory.MISC)
                .pattern("GGG", "GBG", "GGG")
                .define('B', SizedIngredient.of(UnshatteredItems.ENCHANTED_BLAZE_POWDER, 8))
                .define('G', singleSizedIngredient(UnshatteredItems.ENCHANTED_GOLD_INGOT))
                .unlockedBy(getHasName(UnshatteredItems.ENCHANTED_BLAZE_POWDER), has(UnshatteredItems.ENCHANTED_BLAZE_POWDER))
                .save(output);

        for (int i = 0; i < UnshatteredUtils.WOOL_TYPES.length; i++) {
            Item ingredient = UnshatteredUtils.WOOL_TYPES[i];

            new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.ENCHANTED_WOOL.get()), RecipeCategory.MISC)
                    .pattern("WWW", "WW ", "   ")
                    .define('W', SizedIngredient.of(ingredient, 32))
                    .unlockedBy(getHasName(ingredient), has(ingredient))
                    .save(output, createRecipeResourceKey(UnshatteredItems.ENCHANTED_WOOL.get(), "_" + ingredient.getDescriptionId()));

            new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.ENCHANTED_WOOL.get()), RecipeCategory.MISC)
                    .pattern(" W ", "WWW", " W ")
                    .define('W', SizedIngredient.of(ingredient, 32))
                    .unlockedBy(getHasName(ingredient), has(ingredient))
                    .save(output, createRecipeResourceKey(UnshatteredItems.ENCHANTED_WOOL.get(), "_" + BuiltInRegistries.ITEM.getKey(ingredient).getPath() + "_2"));
        }

        createSimpleEnchantedBook(Enchantments.EFFICIENCY, 1, getHasName(UnshatteredItems.ENCHANTED_COBBLESTONE), has(UnshatteredItems.ENCHANTED_COBBLESTONE), UnshatteredItems.ENCHANTED_COBBLESTONE, 64);
        createSimpleEnchantedBook(Enchantments.SMITE, 1, getHasName(UnshatteredItems.ENCHANTED_ROTTEN_FLESH), has(UnshatteredItems.ENCHANTED_ROTTEN_FLESH), UnshatteredItems.ENCHANTED_ROTTEN_FLESH, 32);
        createSimpleEnchantedBook(Enchantments.SHARPNESS, 1, getHasName(UnshatteredItems.ENCHANTED_FLINT), has(UnshatteredItems.ENCHANTED_FLINT), UnshatteredItems.ENCHANTED_FLINT, 64);
        createSimpleEnchantedBook(Enchantments.BANE_OF_ARTHROPODS, 1, getHasName(UnshatteredItems.ENCHANTED_STRING), has(UnshatteredItems.ENCHANTED_STRING), UnshatteredItems.ENCHANTED_STRING, 32);
        createSimpleEnchantedBook(Enchantments.PROTECTION, 1, getHasName(UnshatteredItems.ENCHANTED_IRON_BLOCK), has(UnshatteredItems.ENCHANTED_IRON_BLOCK), UnshatteredItems.ENCHANTED_IRON_BLOCK, 1);

        createEnchantedItemRecipe(Items.POPPY, UnshatteredItems.ENCHANTED_POPPY.get(), getHasName(Items.POPPY), has(Items.POPPY));
        createEnchantedItemRecipe(Items.DANDELION, UnshatteredItems.ENCHANTED_DANDELION.get(), getHasName(Items.DANDELION), has(Items.DANDELION));

        ForgeRecipeBuilder.create(UnshatteredItems.REFINED_MITHRIL, UnshatteredRecipeBookCategories.REFINING, 10800)
                .define(UnshatteredItems.ENCHANTED_MITHRIL, 160)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.FUEL_CANISTER, UnshatteredRecipeBookCategories.FORGING, 18000)
                .define(UnshatteredItems.ENCHANTED_COAL_BLOCK, 2)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.REFINED_DIAMOND, UnshatteredRecipeBookCategories.REFINING, 14400)
                .define(UnshatteredItems.ENCHANTED_DIAMOND_BLOCK, 2)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.GOLDEN_PLATE, UnshatteredRecipeBookCategories.FORGING, 10800)
                .define(UnshatteredItems.REFINED_DIAMOND)
                .define(UnshatteredItems.ENCHANTED_GOLD_BLOCK, 2)
                .define(UnshatteredItems.GLACITE_JEWEL, 5)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.REFINED_TITANIUM, UnshatteredRecipeBookCategories.REFINING, 43200)
                .define(UnshatteredItems.ENCHANTED_TITANIUM, 160)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.DRILL_MOTOR, UnshatteredRecipeBookCategories.FORGING, 54000)
                .define(UnshatteredItems.TREASURITE, 10)
                .define(UnshatteredItems.ENCHANTED_IRON_BLOCK)
                .define(UnshatteredItems.ENCHANTED_REDSTONE_BLOCK, 3)
                .define(UnshatteredItems.GOLDEN_PLATE)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.MITHRIL_DRILL_SX_R226, UnshatteredRecipeBookCategories.TOOLS, 14400)
                .define(UnshatteredItems.FUEL_CANISTER)
                .define(UnshatteredItems.REFINED_MITHRIL, 3)
                .define(UnshatteredItems.DRILL_MOTOR)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.MITHRIL_DRILL_SX_R326, UnshatteredRecipeBookCategories.TOOLS, 30)
                .defineBase(UnshatteredItems.MITHRIL_DRILL_SX_R226)
                .define(UnshatteredItems.GOLDEN_PLATE)
                .define(UnshatteredItems.MITHRIL_PLATE)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.MITHRIL_PLATE, UnshatteredRecipeBookCategories.FORGING, 32400)
                .define(UnshatteredItems.REFINED_TITANIUM)
                .define(UnshatteredItems.REFINED_MITHRIL, 5)
                .define(UnshatteredItems.GOLDEN_PLATE)
                .define(UnshatteredItems.ENCHANTED_IRON_BLOCK)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.MITHRIL_INFUSED_FUEL_TANK, UnshatteredRecipeBookCategories.DRILL_PARTS, 43200)
                .define(UnshatteredItems.REFINED_DIAMOND, 5)
                .define(UnshatteredItems.REFINED_MITHRIL, 10)
                .define(UnshatteredItems.FUEL_CANISTER, 5)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.MITHRIL_PLATED_DRILL_ENGINE, UnshatteredRecipeBookCategories.DRILL_PARTS, 43200)
                .define(UnshatteredItems.DRILL_MOTOR, 2)
                .define(UnshatteredItems.MITHRIL_PLATE)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.FRIED_GOBLIN_EGG, UnshatteredRecipeBookCategories.DRILL_PARTS, 32400)
                .define(UnshatteredItems.FRIED_GOBLIN_EGG, 96)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.TITANIUM_DRILL_DR_X355, UnshatteredRecipeBookCategories.TOOLS, 32400)
                .define(UnshatteredItems.REFINED_TITANIUM, 8)
                .define(UnshatteredItems.REFINED_MITHRIL, 8)
                .define(UnshatteredItems.DRILL_MOTOR)
                .define(UnshatteredItems.FUEL_CANISTER)
                .define(UnshatteredItems.GOLDEN_PLATE, 6)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.TITANIUM_DRILL_DR_X455, UnshatteredRecipeBookCategories.TOOLS, 32400)
                .defineBase(UnshatteredItems.TITANIUM_DRILL_DR_X355)
                .define(UnshatteredItems.REFINED_DIAMOND, 10)
                .define(UnshatteredItems.REFINED_TITANIUM, 12)
                .define(UnshatteredItems.MITHRIL_PLATE, 5)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.TITANIUM_DRILL_DR_X555, UnshatteredRecipeBookCategories.TOOLS, 32400)
                .defineBase(UnshatteredItems.TITANIUM_DRILL_DR_X455)
                .define(UnshatteredItems.REFINED_DIAMOND, 20)
                .define(UnshatteredItems.REFINED_TITANIUM, 16)
                .define(UnshatteredItems.ENCHANTED_IRON_BLOCK, 2)
                .define(UnshatteredItems.MITHRIL_PLATE, 10)
                .define(UnshatteredItems.PLASMA, 20)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.BANDAGED_MITHRIL_PICKAXE, UnshatteredRecipeBookCategories.TOOLS, 3600)
                .defineBase(UnshatteredItems.BROKEN_MITHRIL_PICKAXE)
                .define(UnshatteredItems.ENCHANTED_MITHRIL, 2)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.MITHRIL_PICKAXE, UnshatteredRecipeBookCategories.TOOLS, 3600)
                .defineBase(UnshatteredItems.BANDAGED_MITHRIL_PICKAXE)
                .define(UnshatteredItems.ENCHANTED_MITHRIL, 64)
                .define(UnshatteredItems.ENCHANTED_GOLD_INGOT, 32)
                .define(UnshatteredItems.BEJEWELED_HANDLE)
                .save(output);

        ForgeRecipeBuilder.create(UnshatteredItems.TITANIUM_PICKAXE, UnshatteredRecipeBookCategories.TOOLS, 7200)
                .defineBase(UnshatteredItems.RUSTED_TITANIUM_PICKAXE)
                .define(UnshatteredItems.ENCHANTED_TITANIUM, 4)
                .define(UnshatteredItems.BEJEWELED_HANDLE)
                .save(output);

        createEnchantedItemRecipe(Items.WHEAT, UnshatteredItems.ENCHANTED_WHEAT, getHasName(Items.WHEAT), has(Items.WHEAT));
        createEnchantedItemRecipe(Items.CARROT, UnshatteredItems.ENCHANTED_CARROT, getHasName(Items.CARROT), has(Items.CARROT));
        createEnchantedItemRecipe(Items.POTATO, UnshatteredItems.ENCHANTED_POTATO, getHasName(Items.POTATO), has(Items.POTATO));
        createEnchantedItemRecipe(Items.MELON_SLICE, UnshatteredItems.ENCHANTED_MELON_SLICE, getHasName(Items.MELON_SLICE), has(Items.MELON_SLICE));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_MELON_SLICE, UnshatteredItems.ENCHANTED_MELON);
        createEnchantedItemRecipe(Items.SUGAR_CANE, UnshatteredItems.ENCHANTED_SUGAR);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_SUGAR, UnshatteredItems.ENCHANTED_SUGAR_CANE);
        createEnchantedItemRecipe(Items.PUMPKIN, UnshatteredItems.ENCHANTED_PUMPKIN);
        createEnchantedItemRecipe(Items.COCOA_BEANS, UnshatteredItems.ENCHANTED_COCOA_BEANS);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_COCOA_BEANS, UnshatteredItems.ENCHANTED_COOKIE);
        createEnchantedItemRecipe(Items.RED_MUSHROOM, UnshatteredItems.ENCHANTED_RED_MUSHROOM);
        createEnchantedItemRecipe(Items.BROWN_MUSHROOM, UnshatteredItems.ENCHANTED_BROWN_MUSHROOM);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_RED_MUSHROOM, UnshatteredItems.ENCHANTED_RED_MUSHROOM_BLOCK);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_BROWN_MUSHROOM, UnshatteredItems.ENCHANTED_BROWN_MUSHROOM_BLOCK);
        createEnchantedItemRecipe(Items.SAND, UnshatteredItems.ENCHANTED_SAND);
        createEnchantedItemRecipe(Items.CACTUS, UnshatteredItems.ENCHANTED_CACTUS_GREEN);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_CACTUS_GREEN, UnshatteredItems.ENCHANTED_CACTUS);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_POTATO, UnshatteredItems.ENCHANTED_BAKED_POTATO);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_WHEAT, UnshatteredItems.ENCHANTED_HAY_BALE);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_CARROT, UnshatteredItems.ENCHANTED_GOLDEN_CARROT);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_PUMPKIN, UnshatteredItems.POLISHED_PUMPKIN);
        createEnchantedItemRecipe(Items.GUNPOWDER, UnshatteredItems.ENCHANTED_GUNPOWDER);
        createEnchantedItemRecipe(Items.SLIME_BALL, UnshatteredItems.ENCHANTED_SLIME_BALL);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_SLIME_BALL, UnshatteredItems.ENCHANTED_SLIME_BLOCK);
        createEnchantedItemRecipe(Items.MUTTON, UnshatteredItems.ENCHANTED_RAW_MUTTON);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_RAW_MUTTON, UnshatteredItems.ENCHANTED_COOKED_MUTTON);
        createEnchantedItemRecipe(Items.RABBIT, UnshatteredItems.ENCHANTED_RAW_RABBIT);
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_RAW_RABBIT, UnshatteredItems.ENCHANTED_COOKED_RABBIT);
        createEnchantedItemRecipe(Items.SNOW_BLOCK, UnshatteredItems.ENCHANTED_SNOW_BLOCK);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.FIG_HEW), RecipeCategory.MISC)
                .pattern("FF ", "SF ", "S  ")
                .define('F', SizedIngredient.of(UnshatteredItems.ENCHANTED_FIG_LOG, 10))
                .define('S', SizedIngredient.of(UnshatteredItems.STRETCHING_STICK, 4))
                .unlockedBy(getHasName(UnshatteredItems.FIG_LOG), has(UnshatteredItems.FIG_LOG))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, UnshatteredItems.FIGSTONE_SPLITTER)
                .pattern("FF ")
                .pattern("HF ")
                .pattern("F  ")
                .define('F', UnshatteredItems.FIGSTONE)
                .define('H', UnshatteredItems.FIG_HEW)
                .unlockedBy(getHasName(UnshatteredItems.FIG_HEW), has(UnshatteredItems.FIG_HEW))
                .save(output);

        new SizedItemRecipeBuilder(new ItemStackTemplate(UnshatteredItems.YETI_SWORD.get()), RecipeCategory.COMBAT)
                .pattern("PIP", "PIP", "PHP")
                .define('P', SizedIngredient.of(UnshatteredItems.ENCHANTED_PACKED_ICE, 64))
                .define('I', SizedIngredient.of(UnshatteredItems.ENCHANTED_IRON_BLOCK, 16))
                .define('H', singleSizedIngredient(UnshatteredItems.HILT_OF_TRUE_ICE))
                .unlockedBy(getHasName(UnshatteredItems.HILT_OF_TRUE_ICE), has(UnshatteredItems.HILT_OF_TRUE_ICE))
                .save(output);

        createEnchantedItemWithBlocksRecipe(Items.GLOWSTONE_DUST, Items.GLOWSTONE, UnshatteredItems.ENCHANTED_GLOWSTONE.get(), getHasName(Items.GLOWSTONE_DUST), has(Items.GLOWSTONE_DUST));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_GLOWSTONE, UnshatteredItems.ENCHANTED_GLOWSTONE_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_GLOWSTONE), has(UnshatteredItems.ENCHANTED_GLOWSTONE));
        createEnchantedItemWithBlocksRecipe(Items.COPPER_INGOT, Items.COPPER_BLOCK, UnshatteredItems.ENCHANTED_COPPER_INGOT.get(), getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT));
        createEnchantedItemRecipe(UnshatteredItems.ENCHANTED_COPPER_INGOT, UnshatteredItems.ENCHANTED_COPPER_BLOCK.get(), getHasName(UnshatteredItems.ENCHANTED_COPPER_INGOT), has(UnshatteredItems.ENCHANTED_COPPER_INGOT));

    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider provider, @NonNull RecipeOutput output) {
            return new UnshatteredRecipeProvider(provider, output);
        }

        @Override
        public @NonNull String getName() {
            return "Unshattered Recipe Provider";
        }
    }

    private void createRecipe(Item result, RecipeCategory category, String unlockedById, Criterion<?> criterion, SizedIngredient... ingredients) {
        createRecipe(new ItemStackTemplate(result), 1, createRecipeResourceKey(result), category, unlockedById, criterion, ingredients);
    }

    private void createRecipe(Item result, int amount, RecipeCategory category, String unlockedById, Criterion<?> criterion, SizedIngredient... ingredients) {
        createRecipe(new ItemStackTemplate(result), amount, createRecipeResourceKey(result), category, unlockedById, criterion, ingredients);
    }

    private void createRecipe(ItemStackTemplate itemStackTemplate, int resultAmount, ResourceKey<Recipe<?>> key, RecipeCategory category, String unlockedById, Criterion<?> criterion, SizedIngredient... ingredients) {
        if (ingredients.length == 0 || ingredients.length > 9) {
            throw new IllegalArgumentException("count must be between 1 and 9");
        }

        SizedItemRecipeBuilder builder = new SizedItemRecipeBuilder(itemStackTemplate.withCount(resultAmount), category);
        int width = Math.min(ingredients.length, 3);
        int height = (int) Math.ceil(ingredients.length / (double) width);
        char[] symbols = "ABCDEFGHI".toCharArray();
        StringBuilder[] rows = new StringBuilder[height];
        HashMap<SizedIngredient, Character> recipeEntries = new HashMap<>();

        for (int row = 0; row < height; row++) {
            rows[row] = new StringBuilder();
        }

        for (int i = 0; i < ingredients.length; i++) {
            char symbol = symbols[i];
            if (recipeEntries.containsKey(ingredients[i])) {
                rows[i / width].append(recipeEntries.get(ingredients[i]));
            } else {
                builder.define(symbol, ingredients[i]);
                rows[i / width].append(symbol);
                recipeEntries.put(ingredients[i], symbol);
            }
        }

        for (StringBuilder row : rows) {
            while (row.length() < width) {
                row.append(SizedShapedRecipePattern.EMPTY_SLOT);
            }
        }

        builder.pattern(Arrays.stream(rows).map(StringBuilder::toString).toArray(String[]::new));
        builder.unlockedBy(unlockedById, criterion);
        builder.save(output, key);
    }

    public static ResourceKey<Recipe<?>> createRecipeResourceKey(ItemLike result) {
        return ResourceKey.create(Registries.RECIPE, UnshatteredUtils.getUnshatteredIdentifier(BuiltInRegistries.ITEM.getKey(result.asItem()).getPath() + "_recipe"));
    }

    public static ResourceKey<Recipe<?>> createRecipeResourceKey(ItemLike result, String suffix) {
        return ResourceKey.create(Registries.RECIPE, UnshatteredUtils.getUnshatteredIdentifier(BuiltInRegistries.ITEM.getKey(result.asItem()).getPath() + "_recipe" + suffix));
    }

    private void createEnchantedItemRecipe(ItemLike ingredient, ItemLike result, String unlockedById, Criterion<?> criterion) {
        createEnchantedItemRecipe(ingredient, 32, result.asItem(), unlockedById, criterion);
    }

    /**
     * create enchanted item recipe with recipe unlocking when the ingredient is collected
     */
    private void createEnchantedItemRecipe(ItemLike ingredient, ItemLike result) {
        createEnchantedItemRecipe(ingredient, 32, result.asItem(), getHasName(ingredient), has(ingredient));
    }

    private void createEnchantedItemRecipe(ItemLike ingredient, int itemIngredientAmount, Item result, String unlockedById, Criterion<?> criterion) {
        SizedIngredient[] ingredients = new SizedIngredient[5];
        Arrays.fill(ingredients, SizedIngredient.of(ingredient, itemIngredientAmount));
        createRecipe(result, RecipeCategory.MISC, unlockedById, criterion, ingredients);

        SizedItemRecipeBuilder builder = new SizedItemRecipeBuilder(new ItemStackTemplate(result), RecipeCategory.MISC);
        builder.pattern(" A ", "AAA", " A ")
                .define('A', SizedIngredient.of(ingredient, itemIngredientAmount))
                .unlockedBy(unlockedById, criterion)
                .save(output, createRecipeResourceKey(result, "_2"));
    }

    private void createEnchantedItemWithBlocksRecipe(ItemLike itemIngredient, int itemIngredientAmount, int blockIngredientAmount, ItemLike blockIngredient, Item result, String unlockedById, Criterion<?> criterion) {
        createEnchantedItemWithBlocksRecipe(itemIngredient, itemIngredientAmount, blockIngredientAmount, blockIngredient, result, 1, 9, unlockedById, criterion);
    }

    private void createEnchantedItemWithBlocksRecipe(ItemLike itemIngredient, ItemLike blockIngredient, Item result, String unlockedById, Criterion<?> criterion) {
        createEnchantedItemWithBlocksRecipe(itemIngredient, 32, 32, blockIngredient, result, 1, 9, unlockedById, criterion);
    }

    /**
     * creates a basic enchanted item recipe including block variants which create 9
     * @param itemIngredient the ingredient that makes up the enchanted item's single outputs
     * @param blockIngredient the block used to create 9 of the enchanted item
     * @param result the item that's crafted
     */
    private void createEnchantedItemWithBlocksRecipe(ItemLike itemIngredient, int itemIngredientAmount, int blockIngredientAmount, ItemLike blockIngredient, Item result, int itemAmountCreated, int blockAmountCreated, String unlockedById, Criterion<?> criterion) {
        SizedIngredient[] ingredients = new SizedIngredient[5];
        Arrays.fill(ingredients, SizedIngredient.of(itemIngredient, itemIngredientAmount));
        createRecipe(result, itemAmountCreated, RecipeCategory.MISC, unlockedById, criterion, ingredients);

        SizedItemRecipeBuilder builderItem = new SizedItemRecipeBuilder(new ItemStackTemplate(result).withCount(itemAmountCreated), RecipeCategory.MISC);
        builderItem.pattern(" A ", "AAA", " A ")
                .define('A', SizedIngredient.of(itemIngredient, itemIngredientAmount))
                .unlockedBy(unlockedById, criterion)
                .save(output, createRecipeResourceKey(result, "_2"));

        Arrays.fill(ingredients, SizedIngredient.of(blockIngredient, itemIngredientAmount));
        createRecipe(new ItemStackTemplate(result),
                blockAmountCreated,
                createRecipeResourceKey(result, "_3"),
                RecipeCategory.MISC,
                unlockedById,
                criterion,
                ingredients
        );

        SizedItemRecipeBuilder builderBlock = new SizedItemRecipeBuilder(new ItemStackTemplate(result).withCount(blockAmountCreated), RecipeCategory.MISC);
        builderBlock.pattern(" A ", "AAA", " A ")
                .define('A', SizedIngredient.of(blockIngredient, blockIngredientAmount))
                .unlockedBy(unlockedById, criterion)
                .save(output, createRecipeResourceKey(result, "_4"));
    }

    private void createSimpleEnchantedBook(ResourceKey<Enchantment> enchantment, int level, String unlockedById, Criterion<?> criterion, ItemLike ingredient, int amount) {
        ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        mutable.set(provider.holderOrThrow(enchantment), level);
        ItemEnchantments enchantments = mutable.toImmutable();

        createRecipe(new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(Items.ENCHANTED_BOOK), 1, DataComponentPatch.builder().set(DataComponents.STORED_ENCHANTMENTS, enchantments).build()),
                1,
                ResourceKey.create(Registries.RECIPE, UnshatteredUtils.getUnshatteredIdentifier(UnshatteredUtils.convertToSnakeCase(enchantments.keySet().iterator().next().value().description().getString() + "_recipe"))),
                RecipeCategory.MISC,
                unlockedById,
                criterion,
                singleSizedIngredient(Items.BOOK),
                SizedIngredient.of(ingredient, amount)
        );
    }

    private SizedIngredient singleSizedIngredient(ItemLike item) {
        return SizedIngredient.of(item, 1);
    }
}