package io.github.moosyu.entities.mob;

import io.github.moosyu.player.damage.UnshatteredDamageSource;
import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.entities.projectile.FallingIcicle;
import io.github.moosyu.sounds.UnshatteredSounds;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class Frosty extends UnshatteredMob<Frosty> {
    public static final ResourceKey<DamageType> FROSTY_SNOWBALL_DAMAGE_TYPE = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("frosty_snowball"));

    // icicle
    private static final int ICICLE_GRID_SIZE_SQRT = 5;
    private static final int ICICLE_GRID_GAP_SIZE = 1;
    private static final int ICICLE_DURATION = 40;
    private static final int ICICLE_COOLDOWN = 100;
    private static final double ICICLE_RANGE = 4.0;
    // snowball
    private static final int SNOWBALL_DURATION = 20;
    private static final int SNOWBALL_RELEASE_TICK = 6;
    private static final int SNOWBALL_COOLDOWN = 50;
    private static final double SNOWBALL_MAX_RANGE = 64.0;
    private static final double CHASE_STOP_DISTANCE = 4.0;

    public Frosty(EntityType<? extends Frosty> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return UnshatteredUtils.createHostileMobAttributes(400.0f, 3.5f)
                .add(Attributes.MOVEMENT_SPEED, 0.2f);
    }

    @Override
    protected double chaseStopDistance() {
        return CHASE_STOP_DISTANCE;
    }

    @Override
    protected float maxBodyTwist() {
        return 70.0f;
    }

    @Override
    protected float moveTurnSpeed() {
        return 15.0f;
    }

    @Override
    protected float bodyFollowSpeed() {
        return 0.0f;
    }

    @Override
    protected float headTurnSpeed() {
        return 60.0f;
    }

    @Override
    protected void registerAttacks() {
        add(attack("icicle").animation("icicle")
                .duration(ICICLE_DURATION)
                .cooldown(ICICLE_COOLDOWN)
                .recovery(10, 25)
                .range(0, ICICLE_RANGE)
                .weight(2)
                .facing(null)
                .trackTargetUntil(ICICLE_DURATION)
                .knockbackImmune()
                .targetOptional()
                .onStart(_ -> {
                    if (!(level() instanceof ServerLevel serverLevel)) {
                        return;
                    }

                    BlockPos centre = blockPosition();

                    int half = (ICICLE_GRID_SIZE_SQRT - 1) / 2;
                    // distance between the centres of neighbouring icicles
                    int spacing = ICICLE_GRID_GAP_SIZE + 1;

                    for (int row = -half; row <= half; row++) {
                        for (int col = -half; col <= half; col++) {
                            // one would otherwise drop on frosty itself
                            if (row == 0 && col == 0) {
                                continue;
                            }

                            FallingIcicle fallingIcicle = new FallingIcicle(UnshatteredEntities.FALLING_ICICLE.get(), serverLevel);
                            fallingIcicle.setOwner(this);
                            // 0.5 to centre on the block
                            fallingIcicle.setPos(new Vec3(centre.getX() + (col * spacing) + 0.5,
                                    centre.getY() + 7,
                                    centre.getZ() + (row * spacing) + 0.5)
                            );
                            serverLevel.addFreshEntity(fallingIcicle);
                        }
                    }

                    serverLevel.playSound(null,
                            centre.getX(),
                            centre.getY(),
                            centre.getZ(),
                            UnshatteredSounds.ICICLE_PLACE,
                            SoundSource.HOSTILE,
                            1.0f,
                            1.0f
                    );
                })
        );

        add(attack("snowball").animation("snowball")
                .duration(SNOWBALL_DURATION)
                .cooldown(SNOWBALL_COOLDOWN)
                .recovery(10, 25)
                .range(0, SNOWBALL_MAX_RANGE)
                .weight(1)
                .needsLineOfSight()
                .facing(null)
                .trackTargetUntil(SNOWBALL_DURATION)
                .at(SNOWBALL_RELEASE_TICK, context -> {
                    LivingEntity target = context.target();

                    if (target == null || !target.isAlive() || !(level() instanceof ServerLevel serverLevel)) {
                        return;
                    }

                    // see performRangedAttack in SnowGolem
                    double xd = target.getX() - getX();
                    double yd = target.getEyeY() - 1.1f;
                    double zd = target.getZ() - getZ();
                    double yo = Math.sqrt(xd * xd + zd * zd) * 0.2f;
                    ItemStack itemStack = new ItemStack(Items.SNOWBALL);
                    Projectile.spawnProjectile(
                            new Snowball(serverLevel, this, itemStack) {
                                @Override
                                protected void onHitEntity(@NonNull EntityHitResult hitResult) {
                                    super.onHitEntity(hitResult);

                                    Entity entity = hitResult.getEntity();
                                    if (entity instanceof Player player) {
                                        UnshatteredDamageSource.damagePlayer(player, serverLevel, FROSTY_SNOWBALL_DAMAGE_TYPE, 10, this, Frosty.this);
                                    }
                                }
                            },
                            serverLevel,
                            itemStack,
                            projectile -> projectile.shoot(xd, yd + yo - projectile.getY(), zd, 1.6f, 0.0f)
                    );

                    playSound(SoundEvents.SNOW_GOLEM_SHOOT, 1.0f, 0.4f / (getRandom().nextFloat() * 0.4f + 0.8f));
                })
        );
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return SoundEvents.SNOW_GOLEM_AMBIENT;
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(@NonNull DamageSource source) {
        return SoundEvents.SNOW_GOLEM_HURT;
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return SoundEvents.SNOW_GOLEM_DEATH;
    }
}
