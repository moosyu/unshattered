package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.data.attachments.PlayerCurrencyAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.components.ItemAbility;
import net.minecraft.world.entity.player.Player;

public class Accrual extends Ability {
    public Accrual() {
        super(new ItemAbility(), AbilityTriggerType.TICKED);
    }

    @Override
    public void onTrigger(AbilityCall call) {
        Player player = call.player();
        if (player.getRandom().nextInt(2400) != 0) {
            return;
        }

        PlayerCurrencyAttachment currency = player.getData(UnshatteredAttachments.PLAYER_CURRENCY.get());
        currency.addCoins(player.getRandom().nextIntBetweenInclusive(1, 9));
        player.syncData(UnshatteredAttachments.PLAYER_CURRENCY.get());
    }
}
