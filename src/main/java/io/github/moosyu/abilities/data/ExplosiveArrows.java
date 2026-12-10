package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.player.damage.DamageUtils;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.items.ItemType;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class ExplosiveArrows extends Ability {
    // players currently in the middle of an explosion so splash hits don't retrigger it
    private static final Set<UUID> EXPLODING = new HashSet<>();
    private static final double SPLASH_DAMAGE_MULTIPLIER = 0.8;
    private static final double RADIUS = 4;

    public ExplosiveArrows() {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_DEAL_DAMAGE);
    }

    @Override
    public boolean conditionsMet(AbilityCall call) {
        return call.event() instanceof AbilityEvent.DealDamage event
                && (event.itemType() == ItemType.BOW || event.itemType() == ItemType.SHORTBOW);
    }

    @Override
    protected void onTrigger(AbilityCall call) {
        if (!(call.event() instanceof AbilityEvent.DealDamage event)) {
            return;
        }

        ServerPlayer player = event.player();
        if (player.getRandom().nextInt(5) != 0 || !EXPLODING.add(player.getUUID())) {
            return;
        }

        LivingEntity target = event.target();
        ServerLevel level = player.level();
        Optional<AttributeInstance> finalDamage = UnshatteredUtils.getAttributeInstance(player, UnshatteredAttributeValue.FINAL_DAMAGE_MODIFIER.holder);

        try {
            finalDamage.ifPresent(attribute -> {
                attribute.removeModifier(id());
                attribute.addTransientModifier(new AttributeModifier(
                        id(),
                        -(attribute.getValue() - SPLASH_DAMAGE_MULTIPLIER),
                        AttributeModifier.Operation.ADD_VALUE
                ));
            });

            AABB boundingBox = target.getBoundingBox().inflate(RADIUS, 0, RADIUS).expandTowards(0, 3, 0);

            int validEntities = 0;
            for (LivingEntity entity : level.getEntitiesOfClass(
                    LivingEntity.class,
                    boundingBox,
                    entity -> entity != target && entity.isAlive() && !(entity instanceof Player))) {
                DamageUtils.playerDealDamage(player,
                        entity,
                        player.getAttributeValue(UnshatteredAttributeValue.DAMAGE.holder),
                        false,
                        player.getMainHandItem(),
                        false,
                        true,
                        true
                );

                level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME,
                        entity.getX(),
                        entity.getY() + 0.2,
                        entity.getZ(),
                        10,
                        0.15,
                        0.25,
                        0.15,
                        0.1
                );

                validEntities++;
            }

            if (validEntities > 0) {
                level.playSound(null,
                        target.blockPosition(),
                        SoundEvents.SKELETON_HURT,
                        SoundSource.PLAYERS,
                        1.0f,
                        1.0f
                );
            }
        } finally {
            finalDamage.ifPresent(attribute -> attribute.removeModifier(id()));
            EXPLODING.remove(player.getUUID());
        }
    }
}