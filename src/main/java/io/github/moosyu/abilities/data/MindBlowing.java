package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

public class MindBlowing extends Ability {
    private List<UnshatteredUtils.AttributeGroup> bonus;

    public MindBlowing() {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_DEAL_DAMAGE);
    }

    @Override
    public boolean conditionsMet(AbilityCall call) {
        return call.event() instanceof AbilityEvent.DealDamage event && event.target().is(EntityTypeTags.UNDEAD);
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        if (bonus == null) {
            bonus = List.of(new UnshatteredUtils.AttributeGroup(UnshatteredAttributeValue.FINAL_DAMAGE_MODIFIER.holder, new AttributeModifier(id(),
                    1.0,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            ));
        }

        return bonus;
    }
}
