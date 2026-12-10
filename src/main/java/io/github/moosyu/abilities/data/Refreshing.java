package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.data.components.ItemAbility;

public class Refreshing extends Ability {
    public Refreshing() {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_FISH, new AbilityResults().add(AbilityResult.CANCEL_EVENT, true));
    }

    @Override
    public boolean conditionsMet(AbilityCall call) {
        return call.event() instanceof AbilityEvent.ChangeTemperature event && event.newTemperature() > 0 && call.player().getRandom().nextInt(4) == 3;
    }
}
