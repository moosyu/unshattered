package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;

import java.util.List;

public class LineBonus extends Ability {
    private final List<UnshatteredUtils.AttributeGroup> attributeGroups;

    public LineBonus(UnshatteredUtils.AttributeGroup... attributeGroups) {
        super(new ItemAbility(), AbilityTriggerType.ONGOING);

        this.attributeGroups = List.of(attributeGroups);
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        return attributeGroups;
    }
}