package io.github.moosyu.entities.handlers;

import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.entities.model.PresentModel;
import io.github.moosyu.entities.renderer.*;
import io.github.moosyu.items.UnshatteredItems;
import io.github.moosyu.items.armours.models.WitchHatModel;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.CreeperRenderer;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.jspecify.annotations.NonNull;

import static io.github.moosyu.Unshattered.MODID;

@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class EntityRenderersHandler {
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(UnshatteredEntities.GRAVEYARD_ZOMBIE_VILLAGER.get(), GraveyardZombieVillagerRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.HOMING_BEE.get(), HomingBeeRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.JOTRAELINE_GREATFORGE.get(), NPCEntityRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.WOOL_WEAVER.get(), context -> new NPCEntityRenderer(context, true));
        event.registerEntityRenderer(UnshatteredEntities.FORGER.get(), NPCEntityRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.BUBU.get(), NPCEntityRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.JENNY.get(), context -> new NPCEntityRenderer(context, true));
        event.registerEntityRenderer(UnshatteredEntities.SNEAKY_CREEPER.get(), CreeperRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.LAPIS_ZOMBIE.get(), LapisZombieRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.SLIME_CHILD.get(), context ->  new UnshatteredSlimeRenderer(context, 2, UnshatteredUtils.getUnshatteredIdentifier("textures/entity/mobs/emerald_slime.png")));
        event.registerEntityRenderer(UnshatteredEntities.EMERALD_SLIME.get(), context ->  new UnshatteredSlimeRenderer(context, 3, UnshatteredUtils.getUnshatteredIdentifier("textures/entity/mobs/emerald_slime.png")));
        event.registerEntityRenderer(UnshatteredEntities.MASSIVE_EMERALD_SLIME.get(), context ->  new UnshatteredSlimeRenderer(context, 8, UnshatteredUtils.getUnshatteredIdentifier("textures/entity/mobs/emerald_slime.png")));
        event.registerEntityRenderer(UnshatteredEntities.RHYS.get(), NPCEntityRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.SKELETON_MINER.get(), SkeletonMinerRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.REDSTONE_PIGMAN.get(), RedstonePigmanRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.SEA_WALKER.get(), SeaWalkerRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.OASIS_SHEEP.get(), OasisSheepRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.OASIS_RABBIT.get(), OasisRabbitRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.FROZEN_STEVE.get(), FrozenSteveRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.PRESENT.get(), PresentRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.EINARY.get(), NPCEntityRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.GRINCH.get(), GrinchRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.FROSTY.get(), FrostyRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.YETI_TOSSED_TERRAIN_GROUP.get(), YetiTossedTerrainGroupRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.YETI.get(), YetiRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.GROUND_INDICATOR.get(), GroundIndicatorRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.YETI_TOSSED_TERRAIN.get(), YetiTossedTerrainRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.FALLING_ICICLE.get(), FallingIcicleRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.SEA_WITCH.get(), SeaWitchRenderer::new);
        event.registerEntityRenderer(UnshatteredEntities.SEA_SPIRIT.get(), SeaSpiritBottleRenderer::new);
    }

    @SubscribeEvent
    public static void registerEntityLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(PresentModel.LAYER_LOCATION, PresentModel::createBodyLayer);
        event.registerLayerDefinition(WitchHatModel.LAYER_LOCATION, WitchHatModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {
            @Override
            public @NonNull WitchHatModel getHumanoidArmorModel(@NonNull ItemStack itemStack, EquipmentClientInfo.@NonNull LayerType type, @NonNull Model original) {
                return new WitchHatModel(Minecraft.getInstance().getEntityModels().bakeLayer(WitchHatModel.LAYER_LOCATION));
            }
        }, UnshatteredItems.WITCH_HAT.get());
    }
}
