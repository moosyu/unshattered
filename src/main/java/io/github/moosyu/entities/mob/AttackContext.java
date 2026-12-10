package io.github.moosyu.entities.mob;

import io.github.moosyu.attributes.UnshatteredAttributeValue;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;

/**
 * @param target current target, or null (only ever null inside attacks with targetOptional())
 * @param elapsed ticks since the attack started (0 while still choosing an attack)
 * @param distanceSq squared distance to the target
 * @param lineOfSight whether the mob can see the target
 * @param yawOffset degrees from the body's facing to the target with positive = right vice versa
 */
public record AttackContext<M extends UnshatteredMob<M>>(M mob, @Nullable LivingEntity target, int elapsed, double distanceSq, boolean lineOfSight, float yawOffset) {
    public static <M extends UnshatteredMob<M>> AttackContext<M> of(M mob, @Nullable LivingEntity target, int elapsed) {
        if (target == null) {
            return new AttackContext<>(mob, null, elapsed, Double.MAX_VALUE, false, 0f);
        }

        float offset = Mth.wrapDegrees(mob.yawTo(target) - mob.yBodyRot);
        return new AttackContext<>(mob, target, elapsed, mob.distanceToSqr(target), mob.getSensing().hasLineOfSight(target), offset);
    }

    public double distance() {
        return Math.sqrt(distanceSq);
    }

    public boolean hasTarget() {
        return target != null;
    }

    public boolean targetIsRight() {
        return yawOffset > 0;
    }

    public boolean targetIsLeft() {
        return yawOffset < 0;
    }

    public float absYawOffset() {
        return Math.abs(yawOffset);
    }

    public double healthFraction() {
        return mob.getAttributeValue(UnshatteredAttributeValue.CURRENT_HEALTH.holder)
                / mob.getAttributeValue(UnshatteredAttributeValue.MAX_HEALTH.holder);
    }
}