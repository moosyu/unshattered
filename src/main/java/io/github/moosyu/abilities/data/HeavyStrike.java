package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

public class HeavyStrike extends Ability {
    private List<UnshatteredUtils.AttributeGroup> bonuses;
    private double lastBonus = Double.NaN;

    public HeavyStrike() {
        super(new ItemAbility(), AbilityTriggerType.ONGOING);
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        AttributeInstance strength = call.player().getAttribute(UnshatteredAttributeValue.STRENGTH.holder);
        double bonus = strength == null ? 0 : Math.floor(strength.getValue() / 20) * 4;

        if (bonuses == null || bonus != lastBonus) {
            lastBonus = bonus;
            bonuses = List.of(new UnshatteredUtils.AttributeGroup(
                    UnshatteredAttributeValue.MINING_SPEED.holder,
                    new AttributeModifier(id(), bonus, AttributeModifier.Operation.ADD_VALUE)
            ));
        }

        return bonuses;
    }
}