package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.data.components.ItemAbility;
import net.minecraft.tags.DamageTypeTags;

import java.util.Set;

public class Blazeborn extends Ability {
    public Blazeborn() {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_INCOMING_DAMAGE, new AbilityResults().add(AbilityResult.CANCEL_EVENT, true));
    }

    @Override
    public boolean conditionsMet(AbilityCall call) {
        return call.event() instanceof AbilityEvent.TakeDamage event && event.source().is(DamageTypeTags.IS_FIRE);
    }
}
