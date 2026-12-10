package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.data.datagen.UnshatteredEntityTagsProvider;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class FishOutOfLava extends Ability {
    public FishOutOfLava() {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_DEAL_DAMAGE, new AbilityResults().add(AbilityResult.CANCEL_EVENT, true));
    }

    @Override
    public boolean conditionsMet(AbilityCall call) {
        return call.event() instanceof AbilityEvent.DealDamage event && !event.target().is(UnshatteredEntityTagsProvider.MAGMATIC);
    }

    @Override
    public void onTrigger(AbilityCall call) {
        if (call.player() instanceof ServerPlayer serverPlayer) {
            serverPlayer.sendSystemMessage(Component.translatable("combat.messages.unshattered.failed").withColor(UnshatteredUtils.RED), true);
        }
    }
}
