package io.github.moosyu.entities.projectile;

import io.github.moosyu.abilities.data.EvilSnowman;
import io.github.moosyu.player.damage.DamageUtils;
import io.github.moosyu.player.damage.UnshatteredDamageSource;
import io.github.moosyu.sounds.UnshatteredSounds;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.*;
import org.jspecify.annotations.NonNull;

public class FallingIcicle extends Projectile {
    public static final ResourceKey<DamageType> ICICLE_SKEWER = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("icicle_skewer"));
    public static final int MAX_PIECES = 3;
    private static final EntityDataAccessor<Integer> PIECES = SynchedEntityData.defineId(FallingIcicle.class, EntityDataSerializers.INT);

    public FallingIcicle(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();

        // hold in place while shaking, no hit checks or gravity yet
        if (tickCount < getShakeDuration()) {
            return;
        }

        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hit.getType() != HitResult.Type.MISS) {
            hitTargetOrDeflectSelf(hit);
            if (isRemoved()) {
                return;
            }
        }

        Vec3 velocity = getDeltaMovement();
        setPos(getX(), getY() + velocity.y, getZ());
        applyGravity();
    }

    /**
     * @return 0 -> 1 during the shake then 0 once it's falling
     */
    public float getShakeProgress(float partialTick) {
        float age = tickCount + partialTick;
        return age >= getShakeDuration() ? 0f : age / getShakeDuration();
    }

    public int getPieces() {
        return entityData.get(PIECES);
    }

    private void setPieces(int pieces) {
        entityData.set(PIECES, pieces);
        refreshDimensions();
    }

    private void breakPiece() {
        if (!(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        serverLevel.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ICE.defaultBlockState()),
                getX(),
                getY() + 0.5,
                getZ(),
                20,
                0.3,
                0.3,
                0.3,
                0.05
        );

        serverLevel.playSound(null, getX(), getY(), getZ(), UnshatteredSounds.ICICLE_HIT.value(), SoundSource.NEUTRAL, 1.0f, 1.0f);

        int remainingPieces = getPieces() - 1;
        if (remainingPieces <= 0) {
            discard();
            return;
        }

        setPieces(remainingPieces);
        setPos(getX(), getY() + 1, getZ());
        setDeltaMovement(Vec3.ZERO);
    }

    private int getShakeDuration() {
        // so when players use it for frosty's arm it disables the animation entirely
        return getOwner() instanceof Player ? 0 : 40;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NonNull Builder builder) {
        builder.define(PIECES, MAX_PIECES);
    }

    @Override
    public void onSyncedDataUpdated(@NonNull EntityDataAccessor<?> accessor) {
        super.onSyncedDataUpdated(accessor);

        if (PIECES.equals(accessor)) {
            // keeps the client hitbox in synced to the shrunk body
            refreshDimensions();
        }
    }

    @Override
    public @NonNull EntityDimensions getDimensions(@NonNull Pose pose) {
        return EntityDimensions.scalable(1.0f, getPieces());
    }

    @Override
    protected double getDefaultGravity() {
        return UnshatteredUtils.GRAVITY * 3;
    }

    @Override
    protected void onHitEntity(@NonNull EntityHitResult result) {
        super.onHitEntity(result);
        if (level() instanceof ServerLevel serverLevel) {
            if (getOwner() instanceof Player player) {
                if (result.getEntity() instanceof LivingEntity livingEntity && livingEntity != player) {
                    DamageUtils.playerDealDamage(player,
                            livingEntity,
                            EvilSnowman.ABILITY_DAMAGE,
                            false,
                            player.getMainHandItem(),
                            true,
                            true,
                            false
                    );
                }
            } else if (result.getEntity() instanceof Player player) {
                UnshatteredDamageSource.damagePlayer(player, serverLevel, ICICLE_SKEWER, 20);
            }

            breakPiece();
        }
    }

    @Override
    protected void onHitBlock(@NonNull BlockHitResult result) {
        if (level() instanceof ServerLevel serverLevel) {
            if (getOwner() instanceof Player player) {
                serverLevel.getEntities(null, AABB.ofSize(result.getLocation(), 3, 1, 3)).forEach(entity -> {
                    if (entity instanceof LivingEntity livingEntity && livingEntity != player) {
                        DamageUtils.playerDealDamage(player,
                                livingEntity,
                                EvilSnowman.ABILITY_DAMAGE,
                                false,
                                player.getMainHandItem(),
                                true,
                                true,
                                false

                        );
                    }
                });
            }

            // snaps the tip to the surface so the next drop (hit) starts from the right spot
            setPos(result.getLocation());
            breakPiece();
        }
    }
}