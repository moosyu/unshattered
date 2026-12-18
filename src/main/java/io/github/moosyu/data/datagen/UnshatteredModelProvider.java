package io.github.moosyu.data.datagen;

import com.mojang.math.Transformation;
import io.github.moosyu.blocks.BreakableTitaniumBlock;
import io.github.moosyu.blocks.UnshatteredBlocks;
import io.github.moosyu.items.UnshatteredItems;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.client.renderer.item.SpecialModelWrapper;
import net.minecraft.client.renderer.item.properties.conditional.FishingRodCast;
import net.minecraft.client.renderer.special.SkullSpecialRenderer;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

import static io.github.moosyu.Unshattered.MODID;

public class UnshatteredModelProvider extends ModelProvider {
    public UnshatteredModelProvider(PackOutput output) {
        super(output, MODID);
    }

    private static final ModelTemplate DRILL = new ModelTemplate(
            Optional.of(UnshatteredUtils.getUnshatteredIdentifier("item/drill")),
            Optional.empty(),
            TextureSlot.LAYER0
    );

    @Override
    protected void registerModels(@NonNull BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(UnshatteredItems.MERCENARY_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ROGUE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.TREECAPITATOR.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SPRUCE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SERIOUSLY_DAMAGED_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.DECENT_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FIG_HEW.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FIGSTONE_SPLITTER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SQUIRE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.UNDEAD_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ZOMBIE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ORNATE_ZOMBIE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FLORID_ZOMBIE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.IRON_DAGGER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.EMERALD_DAGGER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GOLDEN_CLEAVER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SUPER_CLEAVER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.HYPER_CLEAVER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GIANT_CLEAVER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.RUSTY_CLEAVER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.LEAFLET_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.LEAFLET_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.LEAFLET_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.LEAFLET_BOOTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GLOW_SQUID_BOOTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.BAT_TALISMAN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.BAT_THE_FISH.get(), Items.COOKED_COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.CENTURY_THE_FISH.get(), Items.TROPICAL_FISH, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.CHILL_THE_FISH.get(), Items.COOKED_COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.CLUNK_THE_FISH.get(), Items.COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.DIAMOND_THE_FISH.get(), Items.COOKED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.DUST_THE_FISH.get(), Items.COOKED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.EGG_THE_FISH.get(), Items.COOKED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.EON_THE_FISH.get(), Items.COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FLAKE_THE_FISH.get(), Items.COOKED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.EXPERIMENT_THE_FISH.get(), Items.PUFFERFISH, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FOSSIL_THE_FISH.get(), Items.COOKED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GABAGOOL_THE_FISH.get(), Items.SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GIFT_THE_FISH.get(), Items.PUFFERFISH, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.HERRING_THE_FISH.get(), Items.SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.NOPE_THE_FISH.get(), Items.SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.OOPS_THE_FISH.get(), Items.TROPICAL_FISH, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.PARTY_THE_FISH.get(), Items.TROPICAL_FISH, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ROCK_THE_FISH.get(), Items.COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SHRIMP_THE_FISH.get(), Items.COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SKELETON_THE_FISH.get(), Items.COOKED_COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SPOOK_THE_FISH.get(), Items.SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.STEW_THE_FISH.get(), Items.COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SWAMP_THE_FISH.get(), Items.COOKED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ZOOP_THE_FISH.get(), Items.SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.CAKE_SOUL.get(), Items.PINK_DYE, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_ROTTEN_FLESH.get(), Items.ROTTEN_FLESH, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ZOMBIE_HEART.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GOLDEN_POWDER.get(), Items.GLOWSTONE_DUST, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_GOLD_INGOT.get(), Items.GOLD_INGOT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_DIAMOND.get(), Items.DIAMOND, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_EMERALD.get(), Items.EMERALD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_IRON.get(), Items.IRON_INGOT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_COAL.get(), Items.COAL, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_LAPIS.get(), Items.LAPIS_LAZULI, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_REDSTONE.get(), Items.REDSTONE, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_POISONOUS_POTATO.get(), Items.POISONOUS_POTATO, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_BONE.get(), Items.BONE, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.COINS_TALISMAN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.BROKEN_MITHRIL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.BANDAGED_MITHRIL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.MITHRIL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.MITHRIL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_MITHRIL.get(), ModelTemplates.createItem(UnshatteredItems.MITHRIL.getRegisteredName()));
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_FLINT.get(), Items.FLINT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_STRING.get(), Items.STRING, ModelTemplates.FLAT_ITEM);
        itemModels.itemModelOutput.accept(UnshatteredItems.SKELETON_HAT.get(), new SpecialModelWrapper.Unbaked(
                Identifier.withDefaultNamespace("item/template_skull"),
                Optional.of(new Transformation(new Vector3f(0.5f, 0.0f, 0.5f),
                        new Quaternionf(1.0f, 0.0f, 0.0f, -0.0f),
                        new Vector3f(1.0f, 1.0f, 1.0f),
                        new Quaternionf(0.0f, 0.0f, 0.0f, 1.0f)
                )),
                new SkullSpecialRenderer.Unbaked(
                        SkullBlock.Types.SKELETON,
                        Optional.empty(),
                        0.0f
                )
        ));
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_CLAY_BALL.get(), Items.CLAY_BALL, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_INK_SAC.get(), Items.INK_SAC, ModelTemplates.FLAT_ITEM);
        itemModels.itemModelOutput.accept(UnshatteredItems.ENCHANTED_LILY_PAD.get(),
                ItemModelUtils.tintedModel(
                        Identifier.withDefaultNamespace("item/lily_pad"),
                        ItemModelUtils.constantTint(0xFF71CC9C)
                )
        );
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_PRISMARINE_SHARD.get(), Items.PRISMARINE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_PRISMARINE_CRYSTALS.get(), Items.PRISMARINE_CRYSTALS, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_PUFFERFISH.get(), Items.PUFFERFISH, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_COD.get(), Items.COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_COOKED_COD.get(), Items.COOKED_COD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_SALMON.get(), Items.SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_COOKED_SALMON.get(), Items.COOKED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_TROPICAL_FISH.get(), Items.TROPICAL_FISH, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.RAINBOW_YARN_TALISMAN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.DWARF_TURTLE_SHELL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.PIGGY_BANK_TALISMAN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_RAW_PORK_CHOP.get(), Items.PORKCHOP, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.HONEYCOMB_RING.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.HASTE_RING.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.BLOOD_CHALICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.INFINITE_QUIVER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_HONEYCOMB.get(), Items.HONEYCOMB, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ARTISANAL_SHORTBOW.get(), ModelTemplates.BOW);
        itemModels.generateFlatItem(UnshatteredItems.TITANIUM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_TITANIUM.get(), UnshatteredItems.TITANIUM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.RUSTED_TITANIUM_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.TITANIUM_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.LAPIS_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ZOMBIE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.PROMISING_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.PROMISING_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_BLAZE_POWDER.get(), Items.BLAZE_POWDER, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_BLAZE_ROD.get(), Items.BLAZE_ROD, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FIRE_TALISMAN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.MITHRIL_DRILL_SX_R226.get(), DRILL);
        itemModels.generateFlatItem(UnshatteredItems.MITHRIL_DRILL_SX_R326.get(), DRILL);
        itemModels.generateFlatItem(UnshatteredItems.TITANIUM_DRILL_DR_X355.get(), DRILL);
        itemModels.generateFlatItem(UnshatteredItems.TITANIUM_DRILL_DR_X455.get(), DRILL);
        itemModels.generateFlatItem(UnshatteredItems.TITANIUM_DRILL_DR_X555.get(), DRILL);
        itemModels.generateFlatItem(UnshatteredItems.TITANIUM_DRILL_DR_X655.get(), DRILL);
        itemModels.generateFlatItem(UnshatteredItems.MITHRIL_INFUSED_FUEL_TANK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.MITHRIL_PLATED_DRILL_ENGINE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FRIED_GOBLIN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.REFINED_MITHRIL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.TREASURITE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GLACITE_JEWEL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.REFINED_DIAMOND.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FUEL_CANISTER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GOLDEN_PLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.REFINED_TITANIUM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.MITHRIL_PLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.DRILL_MOTOR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GOBLIN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.OIL_BARREL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.BIOFUEL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_WHEAT.get(), Items.WHEAT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_POTATO.get(), Items.POTATO, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_CARROT.get(), Items.CARROT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ROOKIE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_MELON_SLICE.get(), Items.MELON_SLICE, ModelTemplates.FLAT_ITEM);
        copyColumnBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_MELON.get(), Blocks.MELON);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_SUGAR.get(), Items.SUGAR, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_SUGAR_CANE.get(), Items.SUGAR_CANE, ModelTemplates.FLAT_ITEM);
        copyColumnBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_PUMPKIN.get(), Blocks.PUMPKIN);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_COCOA_BEANS.get(), Items.COCOA_BEANS, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_COOKIE.get(), Items.COOKIE, ModelTemplates.FLAT_ITEM);
        copyFlatBlockTextureItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_RED_MUSHROOM.get(), Blocks.RED_MUSHROOM);
        copyFlatBlockTextureItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_BROWN_MUSHROOM.get(), Blocks.BROWN_MUSHROOM);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_RED_MUSHROOM_BLOCK.get(), Blocks.RED_MUSHROOM_BLOCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_BROWN_MUSHROOM_BLOCK.get(), Blocks.BROWN_MUSHROOM_BLOCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_SAND.get(), Blocks.SAND);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_CACTUS_GREEN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.itemModelOutput.accept(UnshatteredItems.ENCHANTED_CACTUS.get(),
                ItemModelUtils.plainModel(ModelTemplates.CUBE_BOTTOM_TOP.extend()
                        .element(elementBuilder -> elementBuilder.from(0, 0, 0).to(16, 16, 16)
                                .face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(0, 0, 16, 16).texture(TextureSlot.BOTTOM).cullface(Direction.DOWN))
                                .face(Direction.UP,   faceBuilder -> faceBuilder.uvs(0, 0, 16, 16).texture(TextureSlot.TOP).cullface(Direction.UP)))
                        .element(elementBuilder -> elementBuilder.from(0, 0, 1).to(16, 16, 15)
                                .face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(0, 0, 16, 16).texture(TextureSlot.SIDE))
                                .face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(0, 0, 16, 16).texture(TextureSlot.SIDE)))
                        .element(elementBuilder -> elementBuilder.from(1, 0, 0).to(15, 16, 16)
                                .face(Direction.WEST, faceBuilder -> faceBuilder.uvs(0, 0, 16, 16).texture(TextureSlot.SIDE))
                                .face(Direction.EAST, faceBuilder -> faceBuilder.uvs(0, 0, 16, 16).texture(TextureSlot.SIDE)))
                        .build()
                        .create(UnshatteredUtils.getUnshatteredIdentifier("block/" + BuiltInRegistries.ITEM.getKey(UnshatteredItems.ENCHANTED_CACTUS.get()).getPath()),
                                TextureMapping.cubeBottomTop(Blocks.CACTUS),
                                blockModels.modelOutput
                        )
                )
        );

        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_GOLD_BLOCK.get(), Blocks.GOLD_BLOCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_DIAMOND_BLOCK.get(), Blocks.DIAMOND_BLOCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_EMERALD_BLOCK.get(), Blocks.EMERALD_BLOCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_IRON_BLOCK.get(), Blocks.IRON_BLOCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_COAL_BLOCK.get(), Blocks.COAL_BLOCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_LAPIS_BLOCK.get(), Blocks.LAPIS_BLOCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_REDSTONE_BLOCK.get(), Blocks.REDSTONE_BLOCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_COBBLESTONE.get(), Blocks.COBBLESTONE);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_OBSIDIAN.get(), Blocks.OBSIDIAN);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_CLAY_BLOCK.get(), Blocks.CLAY);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_SPONGE.get(), Blocks.SPONGE);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_WET_SPONGE.get(), Blocks.WET_SPONGE);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.BEDROCK.get(), Blocks.BEDROCK);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_ICE.get(), Blocks.ICE);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_PACKED_ICE.get(), Blocks.PACKED_ICE);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_WOOL.get(), Blocks.WHITE_WOOL);
        copyFlatBlockTextureItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_DANDELION.get(), Blocks.DANDELION);
        copyFlatBlockTextureItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_POPPY.get(), Blocks.POPPY);

        itemModels.generateFlatItem(UnshatteredItems.HEALING_TISSUE.get(), ModelTemplates.FLAT_ITEM);
        createFishingRod(itemModels, UnshatteredItems.CHALLENGING_ROD);
        copyColumnBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_FIG_LOG.get(), UnshatteredBlocks.FIG_LOG_BLOCK.get());
        copyColumnBlockItemModelNoSideSuffix(itemModels, blockModels, UnshatteredItems.ENCHANTED_OAK_LOG.get(), Blocks.OAK_LOG);
        copyColumnBlockItemModelNoSideSuffix(itemModels, blockModels, UnshatteredItems.ENCHANTED_BIRCH_LOG.get(), Blocks.BIRCH_LOG);
        copyColumnBlockItemModelNoSideSuffix(itemModels, blockModels, UnshatteredItems.ENCHANTED_SPRUCE_LOG.get(), Blocks.SPRUCE_LOG);
        copyColumnBlockItemModelNoSideSuffix(itemModels, blockModels, UnshatteredItems.ENCHANTED_JUNGLE_LOG.get(), Blocks.JUNGLE_LOG);
        copyColumnBlockItemModelNoSideSuffix(itemModels, blockModels, UnshatteredItems.ENCHANTED_ACACIA_LOG.get(), Blocks.ACACIA_LOG);
        copyColumnBlockItemModelNoSideSuffix(itemModels, blockModels, UnshatteredItems.ENCHANTED_DARK_OAK_LOG.get(), Blocks.DARK_OAK_LOG);
        copyColumnBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_BONE_BLOCK.get(), Blocks.BONE_BLOCK);

        createFishingRod(itemModels, UnshatteredItems.FISHING_ROD.get(), Items.FISHING_ROD);

        blockModels.createRotatedPillarWithHorizontalVariant(UnshatteredBlocks.FIG_LOG_BLOCK.get(), TexturedModel.COLUMN, TexturedModel.COLUMN_HORIZONTAL);

        blockModels.blockStateOutput.accept(BlockModelGenerators.createAxisAlignedPillarBlock(UnshatteredBlocks.BREAKABLE_FIG_LOG_BLOCK.get(),
                BlockModelGenerators.plainVariant(ModelTemplates.CUBE_COLUMN.create(UnshatteredBlocks.BREAKABLE_FIG_LOG_BLOCK.get(),
                        TextureMapping.column(UnshatteredBlocks.FIG_LOG_BLOCK.get()),
                        blockModels.modelOutput)
                ))
        );

        blockModels.blockStateOutput.accept(BlockModelGenerators.createAxisAlignedPillarBlock(UnshatteredBlocks.BREAKABLE_OAK_LOG_BLOCK.get(),
                BlockModelGenerators.plainVariant(ModelTemplates.CUBE_COLUMN.create(UnshatteredBlocks.BREAKABLE_OAK_LOG_BLOCK.get(),
                        createColumnNoSideSuffix(Blocks.OAK_LOG),
                        blockModels.modelOutput)
                ))
        );

        blockModels.blockStateOutput.accept(BlockModelGenerators.createAxisAlignedPillarBlock(UnshatteredBlocks.BREAKABLE_BIRCH_LOG_BLOCK.get(),
                BlockModelGenerators.plainVariant(ModelTemplates.CUBE_COLUMN.create(UnshatteredBlocks.BREAKABLE_BIRCH_LOG_BLOCK.get(),
                        createColumnNoSideSuffix(Blocks.BIRCH_LOG),
                        blockModels.modelOutput)
                ))
        );

        blockModels.blockStateOutput.accept(BlockModelGenerators.createAxisAlignedPillarBlock(UnshatteredBlocks.BREAKABLE_SPRUCE_LOG_BLOCK.get(),
                BlockModelGenerators.plainVariant(ModelTemplates.CUBE_COLUMN.create(UnshatteredBlocks.BREAKABLE_SPRUCE_LOG_BLOCK.get(),
                        createColumnNoSideSuffix(Blocks.SPRUCE_LOG),
                        blockModels.modelOutput)
                ))
        );

        blockModels.blockStateOutput.accept(BlockModelGenerators.createAxisAlignedPillarBlock(UnshatteredBlocks.BREAKABLE_JUNGLE_LOG_BLOCK.get(),
                BlockModelGenerators.plainVariant(ModelTemplates.CUBE_COLUMN.create(UnshatteredBlocks.BREAKABLE_JUNGLE_LOG_BLOCK.get(),
                        createColumnNoSideSuffix(Blocks.JUNGLE_LOG),
                        blockModels.modelOutput)
                ))
        );

        blockModels.blockStateOutput.accept(BlockModelGenerators.createAxisAlignedPillarBlock(UnshatteredBlocks.BREAKABLE_ACACIA_LOG_BLOCK.get(),
                BlockModelGenerators.plainVariant(ModelTemplates.CUBE_COLUMN.create(UnshatteredBlocks.BREAKABLE_ACACIA_LOG_BLOCK.get(),
                        createColumnNoSideSuffix(Blocks.ACACIA_LOG),
                        blockModels.modelOutput)
                ))
        );

        blockModels.blockStateOutput.accept(BlockModelGenerators.createAxisAlignedPillarBlock(UnshatteredBlocks.BREAKABLE_DARK_OAK_LOG_BLOCK.get(),
                BlockModelGenerators.plainVariant(ModelTemplates.CUBE_COLUMN.create(UnshatteredBlocks.BREAKABLE_DARK_OAK_LOG_BLOCK.get(),
                        createColumnNoSideSuffix(Blocks.DARK_OAK_LOG),
                        blockModels.modelOutput)
                ))
        );

        blockModels.blockStateOutput.accept(MultiVariantGenerator
                .dispatch(UnshatteredBlocks.ROCK_TALKABLE_BLOCK.get(), BlockModelGenerators.variant(new Variant(UnshatteredUtils.getUnshatteredIdentifier("block/rock_talkable"))))
                .with(PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
                        .select(Direction.SOUTH, BlockModelGenerators.NOP)
                        .select(Direction.WEST,  BlockModelGenerators.Y_ROT_90)
                        .select(Direction.NORTH, BlockModelGenerators.Y_ROT_180)
                        .select(Direction.EAST,  BlockModelGenerators.Y_ROT_270)
                )
        );

        copyCropBlock(blockModels, UnshatteredBlocks.BREAKABLE_WHEAT_BLOCK.get(), Blocks.WHEAT, "_stage7");
        copyCropBlock(blockModels, UnshatteredBlocks.BREAKABLE_CARROT_BLOCK.get(), Blocks.CARROTS, "_stage3");
        copyCropBlock(blockModels, UnshatteredBlocks.BREAKABLE_POTATO_BLOCK.get(), Blocks.POTATOES, "_stage3");

        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_STONE_BLOCK.get(), Blocks.STONE);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(), Blocks.COBBLESTONE);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_COAL_ORE_BLOCK.get(), Blocks.COAL_ORE);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_IRON_ORE_BLOCK.get(), Blocks.IRON_ORE);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_COPPER_ORE_BLOCK.get(), Blocks.COPPER_ORE);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_GOLD_ORE_BLOCK.get(), Blocks.GOLD_ORE);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_REDSTONE_ORE_BLOCK.get(), Blocks.REDSTONE_ORE);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_EMERALD_ORE_BLOCK.get(), Blocks.EMERALD_ORE);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_DIAMOND_ORE_BLOCK.get(), Blocks.DIAMOND_ORE);
        copyCubeBlock(blockModels, UnshatteredBlocks.PURE_DIAMOND_BLOCK.get(), Blocks.DIAMOND_BLOCK);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_OBSIDIAN_BLOCK.get(), Blocks.OBSIDIAN);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_LAPIS_ORE_BLOCK.get(), Blocks.LAPIS_ORE);
        copyCubeBlock(blockModels, UnshatteredBlocks.BREAKABLE_ICE_BLOCK.get(), Blocks.ICE);

        blockModels.createTrivialCube(UnshatteredBlocks.BREAKABLE_COBBLED_MITHRIL_BLOCK.get());
        blockModels.createTrivialCube(UnshatteredBlocks.BREAKABLE_SOFT_MITHRIL_BLOCK.get());
        blockModels.createTrivialCube(UnshatteredBlocks.BREAKABLE_HARD_MITHRIL_BLOCK.get());

        MultiVariant titaniumVariant = BlockModelGenerators.plainVariant(TexturedModel.CUBE.create(UnshatteredBlocks.BREAKABLE_TITANIUM_BLOCK.get(), blockModels.modelOutput));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(UnshatteredBlocks.BREAKABLE_TITANIUM_BLOCK.get())
                .with(PropertyDispatch.initial(BreakableTitaniumBlock.ORIGIN)
                        .select(BreakableTitaniumBlock.MithrilOrigin.SOFT, titaniumVariant)
                        .select(BreakableTitaniumBlock.MithrilOrigin.HARD, titaniumVariant)
                        .select(BreakableTitaniumBlock.MithrilOrigin.COBBLED, titaniumVariant)
                )
        );

        blockModels.createCrossBlock(UnshatteredBlocks.BREAKABLE_SUGARCANE_BLOCK.get(), BlockModelGenerators.PlantType.TINTED, TextureMapping.cross(Blocks.SUGAR_CANE));
        blockModels.createCrossBlock(UnshatteredBlocks.BREAKABLE_RED_MUSHROOM.get(), BlockModelGenerators.PlantType.NOT_TINTED, TextureMapping.cross(Blocks.RED_MUSHROOM));
        blockModels.createCrossBlock(UnshatteredBlocks.BREAKABLE_BROWN_MUSHROOM.get(), BlockModelGenerators.PlantType.NOT_TINTED, TextureMapping.cross(Blocks.BROWN_MUSHROOM));
        blockModels.createTrivialBlock(UnshatteredBlocks.BREAKABLE_MELON_BLOCK.get(), TexturedModel.createDefault(_ -> TextureMapping.column(Blocks.MELON), ModelTemplates.CUBE_COLUMN));
        blockModels.createTrivialBlock(UnshatteredBlocks.BREAKABLE_PUMPKIN_BLOCK.get(), TexturedModel.createDefault(_ -> TextureMapping.column(Blocks.PUMPKIN), ModelTemplates.CUBE_COLUMN));
        blockModels.createTrivialBlock(UnshatteredBlocks.BREAKABLE_RED_MUSHROOM_BLOCK.get(), TexturedModel.createDefault(_ -> TextureMapping.cube(Blocks.RED_MUSHROOM_BLOCK), ModelTemplates.CUBE_ALL));
        blockModels.createTrivialBlock(UnshatteredBlocks.BREAKABLE_BROWN_MUSHROOM_BLOCK.get(), TexturedModel.createDefault(_ -> TextureMapping.cube(Blocks.BROWN_MUSHROOM_BLOCK), ModelTemplates.CUBE_ALL));
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(UnshatteredBlocks.BREAKABLE_CACTUS_BLOCK.get(), BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(Blocks.CACTUS))));
        blockModels.registerSimpleItemModel(UnshatteredBlocks.BREAKABLE_CACTUS_BLOCK.get(), ModelLocationUtils.getModelLocation(Blocks.CACTUS));
        blockModels.createTrivialBlock(UnshatteredBlocks.BREAKABLE_SAND_BLOCK.get(), TexturedModel.createDefault(_ -> TextureMapping.cube(Blocks.SAND), ModelTemplates.CUBE_ALL));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(
                        UnshatteredBlocks.BREAKABLE_COCOA_BEAN_BLOCK.get(),
                        BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(Blocks.COCOA, "_stage2")))
                .with(PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
                        .select(Direction.SOUTH, BlockModelGenerators.NOP)
                        .select(Direction.WEST, BlockModelGenerators.Y_ROT_90)
                        .select(Direction.NORTH, BlockModelGenerators.Y_ROT_180)
                        .select(Direction.EAST, BlockModelGenerators.Y_ROT_270))
        );

        itemModels.generateFlatItem(UnshatteredItems.BREAKABLE_COCOA_BEAN.get(), Items.COCOA_BEANS, ModelTemplates.FLAT_ITEM);
        blockModels.createTrivialCube(UnshatteredBlocks.GIANT_POTATO.get());
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_BAKED_POTATO.get(), Items.BAKED_POTATO, ModelTemplates.FLAT_ITEM);
        copyColumnBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_HAY_BALE.get(), Blocks.HAY_BLOCK);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_GOLDEN_CARROT.get(), Items.GOLDEN_CARROT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.POLISHED_PUMPKIN.get(), ModelTemplates.FLAT_ITEM);
        blockModels.createTrivialBlock(UnshatteredBlocks.GIANT_CARROT.get(), TexturedModel.CUBE_TOP_BOTTOM);
        itemModels.generateFlatItem(UnshatteredItems.STRETCHING_STICK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FIGSTONE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.PLASMA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.BEJEWELED_HANDLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.BAT_ARTIFACT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GREEN_CANDY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.PURPLE_CANDY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.LAPIS_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.LAPIS_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.LAPIS_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.LAPIS_BOOTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_GUNPOWDER.get(), Items.GUNPOWDER, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_SLIME_BALL.get(), Items.SLIME_BALL, ModelTemplates.FLAT_ITEM);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_SLIME_BLOCK.get(), Blocks.SLIME_BLOCK);
        itemModels.generateFlatItem(UnshatteredItems.BEGINNER_AGRONOMY_SACK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.MINER_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.MINER_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.MINER_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.MINER_BOOTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.REDSTONE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        createFishingRod(itemModels, UnshatteredItems.STARTER_MAGMA_ROD);
        itemModels.generateFlatItem(UnshatteredItems.COMMON_HOOK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SPEEDY_LINE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.PRISMARINE_SINKER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_RAW_MUTTON.get(), Items.MUTTON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_COOKED_MUTTON.get(), Items.COOKED_MUTTON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_RAW_RABBIT.get(), Items.RABBIT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_COOKED_RABBIT.get(), Items.COOKED_RABBIT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.WHITE_PRESENT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GREEN_PRESENT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.RED_PRESENT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.KRAMPUS_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GOLDEN_PRESENT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.WINTER_SACK.get(), ModelTemplates.FLAT_ITEM);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_SNOW_BLOCK.get(), Blocks.SNOW);

        blockModels.blockStateOutput.accept(MultiVariantGenerator
                .dispatch(UnshatteredBlocks.TACKLEBOX_BLOCK.get(), BlockModelGenerators.variant(new Variant(UnshatteredUtils.getUnshatteredIdentifier("block/tackle_box"))))
                .with(PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
                        .select(Direction.SOUTH, BlockModelGenerators.NOP)
                        .select(Direction.WEST,  BlockModelGenerators.Y_ROT_90)
                        .select(Direction.NORTH, BlockModelGenerators.Y_ROT_180)
                        .select(Direction.EAST,  BlockModelGenerators.Y_ROT_270)
                )
        );

        blockModels.registerSimpleItemModel(
                UnshatteredBlocks.TACKLEBOX_BLOCK.get(),
                UnshatteredUtils.getUnshatteredIdentifier("block/tackle_box")
        );

        itemModels.generateFlatItem(UnshatteredItems.SNOWMAN_MASK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.WHITE_PRESENT_SNOW_GLOBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GREEN_PRESENT_SNOW_GLOBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.BLUE_PRESENT_SNOW_GLOBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.PURPLE_PRESENT_SNOW_GLOBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.GOLDEN_PRESENT_SNOW_GLOBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.NORTH_STAR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FESTIVE_SINKER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.FROSTY_ARM.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.HILT_OF_TRUE_ICE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.YETI_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_GLOWSTONE.get(), Items.GLOWSTONE_DUST, ModelTemplates.FLAT_ITEM);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_GLOWSTONE_BLOCK.get(), Blocks.GLOWSTONE);
        itemModels.generateFlatItem(UnshatteredItems.WITCH_HAT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.ENCHANTED_COPPER_INGOT.get(), Items.COPPER_INGOT, ModelTemplates.FLAT_ITEM);
        copyCubeBlockItemModel(itemModels, blockModels, UnshatteredItems.ENCHANTED_COPPER_BLOCK.get(), Blocks.COPPER_BLOCK);
        itemModels.generateFlatItem(UnshatteredItems.SAND_CAKED_BONE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.OASIS_TALISMAN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SNOWSUIT_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SNOWSUIT_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SNOWSUIT_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UnshatteredItems.SNOWSUIT_BOOTS.get(), ModelTemplates.FLAT_ITEM);
    }

    private void createFishingRod(ItemModelGenerators itemModels, Item fishingRod, Item textureDonor) {
        Identifier normal = ModelTemplates.FLAT_HANDHELD_ROD_ITEM.create(
                ModelLocationUtils.getModelLocation(textureDonor),
                TextureMapping.layer0(TextureMapping.getItemTexture(textureDonor)),
                itemModels.modelOutput
        );

        Identifier cast = ModelTemplates.FLAT_HANDHELD_ROD_ITEM.create(
                ModelLocationUtils.getModelLocation(textureDonor, "_cast"),
                TextureMapping.layer0(TextureMapping.getItemTexture(textureDonor, "_cast")),
                itemModels.modelOutput
        );

        itemModels.itemModelOutput.accept(fishingRod,
                ItemModelUtils.conditional(new FishingRodCast(),
                        ItemModelUtils.plainModel(cast),
                        ItemModelUtils.plainModel(normal)
                )
        );
    }

    private void createFishingRod(ItemModelGenerators itemModels, ItemLike fishingRod) {
        createFishingRod(itemModels, fishingRod.asItem(), fishingRod.asItem());
    }

    /**
     * creates a breakable block model that's based on a vanilla block with a texture that's the same on all sides
     * @param blockModels block models
     * @param breakableBlock the breakable block
     * @param blockTexture the block being used for the texture
     */
    private void copyCubeBlock(BlockModelGenerators blockModels, Block breakableBlock, Block blockTexture) {
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(breakableBlock,
                BlockModelGenerators.plainVariant(ModelTemplates.CUBE_ALL.create(breakableBlock,
                        TextureMapping.cube(blockTexture),
                        blockModels.modelOutput)
                ))
        );
    }

    /**
     * give an item a texture of a cube block (same on all sides) without actually having a block variant of it
     * @param itemModels item models
     * @param blockModels block models
     * @param blockItem the item being textured
     * @param blockTexture the block to be used for the texture
     */
    private void copyCubeBlockItemModel(ItemModelGenerators itemModels, BlockModelGenerators blockModels, Item blockItem, Block blockTexture) {
        itemModels.itemModelOutput.accept(blockItem,
                ItemModelUtils.plainModel(ModelTemplates.CUBE_ALL.create(UnshatteredUtils.getUnshatteredIdentifier("block/" + BuiltInRegistries.ITEM.getKey(blockItem).getPath()),
                        TextureMapping.cube(blockTexture),
                        blockModels.modelOutput
                ))
        );
    }

    /**
     * gives an item the flattened version of a block (like a flower)
     */
    private void copyFlatBlockTextureItemModel(ItemModelGenerators itemModels, BlockModelGenerators blockModels, Item item, Block textureBlock) {
        Identifier modelId = ModelTemplates.FLAT_ITEM.create(
                ModelLocationUtils.getModelLocation(item),
                TextureMapping.layer0(textureBlock),
                blockModels.modelOutput
        );
        itemModels.itemModelOutput.accept(item, ItemModelUtils.plainModel(modelId));
    }

    /**
     * give an item a texture of a column block (different sides and top) without actually having a block variant of it
     * @param itemModels item models
     * @param blockModels block models
     * @param blockItem the item being textured
     * @param blockTexture the block to be used for the texture
     */
    private void copyColumnBlockItemModel(ItemModelGenerators itemModels, BlockModelGenerators blockModels, Item blockItem, Block blockTexture) {
        itemModels.itemModelOutput.accept(blockItem,
                ItemModelUtils.plainModel(ModelTemplates.CUBE_COLUMN.create(UnshatteredUtils.getUnshatteredIdentifier("block/" + BuiltInRegistries.ITEM.getKey(blockItem).getPath()),
                        TextureMapping.column(blockTexture),
                        blockModels.modelOutput)
                )
        );
    }

    /**
     * give an item a texture of a column block (different sides and top) without actually having a block variant of it.
     * specifically for vanilla logs because for some reason their textures dont have the _side suffix.
     * @param itemModels item models
     * @param blockModels block models
     * @param blockItem the item being textured
     * @param blockTexture the block to be used for the texture
     */
    private void copyColumnBlockItemModelNoSideSuffix(ItemModelGenerators itemModels, BlockModelGenerators blockModels, Item blockItem, Block blockTexture) {
        itemModels.itemModelOutput.accept(blockItem,
                ItemModelUtils.plainModel(ModelTemplates.CUBE_COLUMN.create(UnshatteredUtils.getUnshatteredIdentifier("block/" + BuiltInRegistries.ITEM.getKey(blockItem).getPath()),
                        createColumnNoSideSuffix(blockTexture),
                        blockModels.modelOutput)
                )
        );
    }

    /**
     * copies a vanilla crop's texture
     * @param newBlock the breakable block copying the vanilla texture
     * @param vanillaBlock the vanilla crop having its texture taken
     * @param suffix for a blockstate (which most vanilla crops have). final stage would generally be _stage7
     */
    private void copyCropBlock(BlockModelGenerators blockModels, Block newBlock, Block vanillaBlock, String suffix) {
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(
                newBlock,
                BlockModelGenerators.plainVariant(ModelTemplates.CROP.create(
                        newBlock,
                        TextureMapping.crop(TextureMapping.getBlockTexture(vanillaBlock, suffix)),
                        blockModels.modelOutput
                ))
        ));
    }

    private TextureMapping createColumnNoSideSuffix(Block blockTexture) {
        return new TextureMapping().put(TextureSlot.SIDE, TextureMapping.getBlockTexture(blockTexture)).put(TextureSlot.END, TextureMapping.getBlockTexture(blockTexture, "_top"));
    }
}
