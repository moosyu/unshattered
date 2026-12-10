package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.attachments.PlayerStateAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.Optional;

public class Lifesteal extends Ability {
    private final float lifeStealAmount;

    public Lifesteal(float lifeStealAmount) {
        super(new ItemAbility(), AbilityTriggerType.ENTITY_DEATH);

        this.lifeStealAmount = lifeStealAmount;
    }

    @Override
    protected void onTrigger(AbilityCall call) {
        if (!(call.event() instanceof AbilityEvent.EntityDeath(ServerPlayer player, LivingEntity target)) || !target.isDeadOrDying()) {
            return;
        }

        double targetMaxHealth = UnshatteredUtils.getDefaultAttributes(target)
                .map(supplier -> supplier.getBaseValue(UnshatteredAttributeValue.MAX_HEALTH.holder))
                .orElse(0.0);

        player.getData(UnshatteredAttachments.PLAYER_STATE.get()).increaseStatValue(PlayerStateAttachment.Stat.HEALTH, targetMaxHealth * lifeStealAmount, player);
    }
}