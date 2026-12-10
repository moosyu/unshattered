package io.github.moosyu.items.armours;

import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.items.UnshatteredArmourMaterials;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.Equippable;

public class WitchHat extends Item {
    public WitchHat(Properties properties) {
        super(properties.stacksTo(1)
                .component(DataComponents.EQUIPPABLE,
                        Equippable.builder(EquipmentSlot.HEAD)
                                .setEquipSound(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ARMOR_EQUIP_LEATHER.value()))
                                .setAsset(UnshatteredArmourMaterials.WITCH_HAT_KEY)
                                .build()
                ).attributes(ItemAttributeModifiers.builder()
                        .add(UnshatteredAttributeValue.MAX_HEALTH.holder,
                                new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("witch_hat_health"),
                                        9,
                                        AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.HEAD
                        ).add(UnshatteredAttributeValue.MANA.holder,
                                new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("witch_hat_mana"),
                                        17,
                                        AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.HEAD
                        ).add(UnshatteredAttributeValue.MANA_REGEN.holder,
                                new AttributeModifier(UnshatteredUtils.getUnshatteredIdentifier("witch_hat_mana_regen"),
                                        2,
                                        AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.HEAD
                        ).build()
                )
        );
    }
}
