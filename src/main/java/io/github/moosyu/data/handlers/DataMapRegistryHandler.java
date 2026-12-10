package io.github.moosyu.data.handlers;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

import static io.github.moosyu.Unshattered.MODID;
import static io.github.moosyu.data.UnshatteredDataMaps.*;

@EventBusSubscriber(modid = MODID)
public class DataMapRegistryHandler {
    @SubscribeEvent
    public static void registerDataMapTypes(RegisterDataMapTypesEvent event) {
        event.register(BLOCK_BREAK_DATA);
        event.register(FISHABLE_ITEMS_EXP_DATA);
        event.register(FISHABLE_MOBS_EXP_DATA);
        event.register(COMBATABLE_MOBS_LOOT_DATA);
        event.register(BLOCK_BREAKING_POWER_DATA);
        event.register(FISHING_ITEM_WEIGHT_DATA);
        event.register(FISHING_MOB_WEIGHT_DATA);
        event.register(ITEM_RARITY_DATA);
        event.register(ITEM_TYPE_DATA);
        event.register(ITEM_SELL_VALUE_DATA);
        event.register(ITEM_FUEL_VALUE_DATA);
        event.register(VENDOR_SHOP_DATA);
        event.register(ENTITY_NPC_DATA);
        event.register(BLOCK_NPC_DATA);
        event.register(MOB_SPAWN_DATA);
        event.register(PRESENT_DATA);
        event.register(TREE_TYPE_DATA);
    }
}
