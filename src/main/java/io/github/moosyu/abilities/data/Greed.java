package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

public class Greed extends Ability {
    private static final double SCALE = 0.5;
    private static final double EXPONENT = 0.25;

    private List<UnshatteredUtils.AttributeGroup> bonuses;
    private double lastAmount = Double.NaN;

    public Greed() {
        super(new ItemAbility(), AbilityTriggerType.ONGOING);
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        double coins = call.player().getData(UnshatteredAttachments.PLAYER_CURRENCY.get()).getCoins();
        double amount = SCALE * Math.pow(coins, EXPONENT);

        if (bonuses == null || amount != lastAmount) {
            lastAmount = amount;
            bonuses = List.of(new UnshatteredUtils.AttributeGroup(UnshatteredAttributeValue.FINAL_DAMAGE_MODIFIER.holder,
                    new AttributeModifier(id(), amount, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            ));
        }

        return bonuses;
    }
}