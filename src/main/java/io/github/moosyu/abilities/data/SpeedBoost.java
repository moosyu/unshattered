package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class SpeedBoost extends ActiveAbility {
    private static final double SPEED_BOOST_AMOUNT = 0.05;
    private List<UnshatteredUtils.AttributeGroup> bonuses;

    public SpeedBoost() {
        super(new ItemAbility(10, 100, 600));
    }

    @Override
    public void onActivate(AbilityCall call, boolean refreshing) {
        applyBonuses(call);
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        if (bonuses == null) {
            bonuses = List.of(new UnshatteredUtils.AttributeGroup(
                    Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(id(), SPEED_BOOST_AMOUNT, AttributeModifier.Operation.ADD_VALUE)
            ));
        }
        return bonuses;
    }
}