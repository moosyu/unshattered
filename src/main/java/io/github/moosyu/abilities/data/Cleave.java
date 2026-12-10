package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityEvent;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.player.damage.DamageUtils;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class Cleave extends Ability {
    // players currently in the middle of a cleave so its known when a cleave is active
    private static final Set<UUID> CLEAVING = new HashSet<>();

    private final float radius;
    private final float cleaveDamageFraction;

    public Cleave(float radius, float cleaveDamageFraction) {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_DEAL_DAMAGE);

        this.radius = radius;
        this.cleaveDamageFraction = cleaveDamageFraction;
    }

    @Override
    protected void onTrigger(AbilityCall call) {
        if (!(call.event() instanceof AbilityEvent.DealDamage event)) {
            return;
        }

        ServerPlayer player = event.player();
        if (!CLEAVING.add(player.getUUID())) {
            return;
        }

        LivingEntity target = event.target();
        Optional<AttributeInstance> finalDamage = UnshatteredUtils.getAttributeInstance(player, UnshatteredAttributeValue.FINAL_DAMAGE_MODIFIER.holder);

        try {
            finalDamage.ifPresent(attribute -> {
                attribute.removeModifier(id());
                attribute.addTransientModifier(new AttributeModifier(
                        id(),
                        -(attribute.getValue() - (1 - cleaveDamageFraction)),
                        AttributeModifier.Operation.ADD_VALUE
                ));
            });

            AABB boundingBox = target.getBoundingBox().inflate(radius);
            for (LivingEntity entity : player.level().getEntitiesOfClass(
                    LivingEntity.class,
                    boundingBox,
                    entity -> entity != target && entity.isAlive() && !(entity instanceof Player))) {
                DamageUtils.playerDealDamage(player,
                        entity,
                        player.getAttributeValue(UnshatteredAttributeValue.DAMAGE.holder),
                        false,
                        player.getMainHandItem(),
                        false,
                        false,
                        false
                );
            }
        } finally {
            finalDamage.ifPresent(attribute -> attribute.removeModifier(id()));
            CLEAVING.remove(player.getUUID());
        }
    }
}
