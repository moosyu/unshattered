package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

public class DrillEngineBonus extends Ability {
    private final float miningFortune;
    private final float miningSpeed;
    private List<UnshatteredUtils.AttributeGroup> bonuses;

    public DrillEngineBonus(float miningSpeed, float miningFortune) {
        super(new ItemAbility(), AbilityTriggerType.ONGOING);
        this.miningSpeed = miningSpeed;
        this.miningFortune = miningFortune;
    }

    private Identifier suffixed(String suffix) {
        return UnshatteredUtils.getUnshatteredIdentifier(id().getPath() + suffix);
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        if (bonuses == null) {
            bonuses = List.of(
                    new UnshatteredUtils.AttributeGroup(UnshatteredAttributeValue.MINING_SPEED.holder,
                            new AttributeModifier(suffixed("_mining_speed"), miningSpeed, AttributeModifier.Operation.ADD_VALUE)),
                    new UnshatteredUtils.AttributeGroup(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                            new AttributeModifier(suffixed("_mining_fortune"), miningFortune, AttributeModifier.Operation.ADD_VALUE))
            );
        }
        return bonuses;
    }
}