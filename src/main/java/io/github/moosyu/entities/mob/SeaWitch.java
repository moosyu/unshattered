package io.github.moosyu.entities.mob;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.entities.projectile.SeaSpiritBottle;
import io.github.moosyu.player.damage.UnshatteredDamageSource;
import io.github.moosyu.util.UnshatteredUtils;
import mod.azure.azurelib.hitbox.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class SeaWitch extends UnshatteredMob<SeaWitch> implements AzHitboxHolder {
    public static final ResourceKey<DamageType> WHIP = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("whip"));

    // whip
    public static final int WHIP_ANIM_TICKS = 21;
    public static final int WHIP_ACTIVE_START = 5;
    public static final int WHIP_ACTIVE_END = 20;
    public static final int WHIP_LAG_TICKS = 2;
    public static final int WHIP_TOTAL_TICKS = WHIP_ANIM_TICKS + WHIP_LAG_TICKS;
    private static final float WHIP_RANGE = 2.0f;
    public static final int WHIP_COOLDOWN = 30;
    private static final String[] WHIP_HITBOXES = {"segment5", "segment6", "segment7", "segment8", "segment9"};
    // throw
    public static final int THROW_TICKS = 10;
    public static final int THROW_RELEASE_TICK = 5;
    public static final int THROW_COOLDOWN = 40;
    private static final float THROW_RANGE = 10.0f;
    private static final float THROW_FACING_TOLERANCE = 10.0f;

    private static final AzHitboxSet HITBOXES = AzHitboxSet.builder()
            .add("segment5", AzHitbox.Builder::anchor)
            .add("segment6", AzHitbox.Builder::anchor)
            .add("segment7", AzHitbox.Builder::anchor)
            .add("segment8", AzHitbox.Builder::anchor)
            .add("segment9", AzHitbox.Builder::anchor)
            .keepEntityBox(true)
            .reportInterval(1)
            .build();

    private final Set<UUID> hitThisSwing = new HashSet<>();

    public SeaWitch(EntityType<? extends SeaWitch> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return UnshatteredUtils.createHostileMobAttributes(300.0f, 30.0f)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected @Nullable String idleAnimation() {
        return "idle";
    }

    @Override
    protected @Nullable String walkAnimation() {
        return "move";
    }

    @Override
    protected float maxBodyTwist() {
        return 50.0f;
    }

    @Override
    protected float bodyFollowSpeed() {
        return 30.0f;
    }

    @Override
    protected float moveTurnSpeed() {
        return 30.0f;
    }

    @Override
    public AzHitboxSet getHitboxSet() {
        return HITBOXES;
    }

    @Override
    protected double chaseStopDistance() {
        return 0.5;
    }

    @Override
    protected void registerAttacks() {
        add(attack("throw").animation("throw")
                .duration(THROW_TICKS)
                .cooldown(THROW_COOLDOWN)
                .recovery(10, 20)
                .range(0, THROW_RANGE)
                .needsLineOfSight()
                .facing(THROW_FACING_TOLERANCE)
                .when(context -> context.distance() > WHIP_RANGE)
                .trackTargetUntil(THROW_TICKS)
                .at(THROW_RELEASE_TICK, context -> {
                    LivingEntity target = context.target();

                    if (target == null || !target.isAlive()) {
                        return;
                    }

                    SeaSpiritBottle seaSpiritBottle = new SeaSpiritBottle(UnshatteredEntities.SEA_SPIRIT.get(), target.level());
                    seaSpiritBottle.setOwner(this);
                    seaSpiritBottle.setPos(getX(), getEyeY() - 0.1, getZ());

                    Vec3 targetVelocity = target.getDeltaMovement();
                    double dx = target.getX() + targetVelocity.x - getX();
                    double dy = target.getEyeY() - 1.1 - seaSpiritBottle.getY();
                    double dz = target.getZ() + targetVelocity.z - getZ();
                    double distance = Math.sqrt(dx * dx + dz * dz);

                    seaSpiritBottle.shoot(dx, dy + distance * 0.2, dz, 0.75f, 0.0f);
                    target.level().addFreshEntity(seaSpiritBottle);
                })
        );

        add(attack("whip").animation(context -> context.targetIsLeft() ? "whip_left" : "whip_right")
                .duration(WHIP_TOTAL_TICKS)
                .cooldown(WHIP_COOLDOWN)
                .recovery(5, 15)
                .range(0, WHIP_RANGE)
                .lockRotation()
                .targetOptional()
                .onStart(_ -> {
                    hitThisSwing.clear();
                })
                .during(WHIP_ACTIVE_START, WHIP_ACTIVE_END + WHIP_LAG_TICKS, _ -> {
                    for (String whipHitbox : WHIP_HITBOXES) {
                        AzOrientedBox box = AzHitboxes.getWorldBox(this, whipHitbox);
                        if (box == null) {
                            continue;
                        }

                        for (LivingEntity victim : this.level().getEntitiesOfClass(LivingEntity.class,
                                box.bounds(),
                                livingEntity -> livingEntity != this
                                        && livingEntity.isAlive()
                                        && !(livingEntity instanceof SeaWitch)
                                        && !hitThisSwing.contains(livingEntity.getUUID()
                                )
                        )) {
                            if (!box.intersects(victim.getBoundingBox())) {
                                continue;
                            }

                            hitThisSwing.add(victim.getUUID());

                            if (victim instanceof Player player && player.level() instanceof ServerLevel serverLevel) {
                                UnshatteredDamageSource.damagePlayer(player, serverLevel, WHIP, 20, this, this);
                            }

                            Vec3 distance = victim.position().subtract(position());
                            if (distance.horizontalDistanceSqr() > UnshatteredUtils.VECTOR_ZERO_SIZE) {
                                distance = distance.normalize();
                                victim.push(distance.x * 0.8, 0.45, distance.z * 0.8);
                            } else {
                                victim.push(0.0, 0.45, 0.0);
                            }
                        }
                    }
                })
        );
    }
}
