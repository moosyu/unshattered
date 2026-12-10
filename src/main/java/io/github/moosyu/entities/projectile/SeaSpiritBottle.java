package io.github.moosyu.entities.projectile;

import io.github.moosyu.particles.UnshatteredParticleTypes;
import io.github.moosyu.player.damage.UnshatteredDamageSource;
import io.github.moosyu.player.damage.UnshatteredMobEffects;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.NonNull;

public class SeaSpiritBottle extends ThrowableProjectile {
    public static final ResourceKey<DamageType> SEA_SPIRIT_COLLISION = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("sea_spirit_collision"));

    public SeaSpiritBottle(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void onHitEntity(@NonNull EntityHitResult hitResult) {
        if (hitResult.getEntity() instanceof ServerPlayer player) {
            UnshatteredDamageSource.damagePlayer(player, player.level(), SEA_SPIRIT_COLLISION, 10.0f, this, getOwner());
        }

        super.onHitEntity(hitResult);
    }

    @Override
    protected void onHit(@NonNull HitResult hitResult) {
        super.onHit(hitResult);

        if (!level().isClientSide() && level() instanceof ServerLevel serverLevel) {
            serverLevel.playSound(null, getX(), getY(), getZ(), SoundEvents.SPLASH_POTION_BREAK, SoundSource.NEUTRAL, 1.0f, 1.0f);
        }

        AreaEffectCloud cloud = new AreaEffectCloud(level(), getX(), getY(), getZ());
        if (getOwner() instanceof LivingEntity livingEntity) {
            cloud.setOwner(livingEntity);
        }

        cloud.setCustomParticle(UnshatteredParticleTypes.SEA_SPIRIT.get());
        cloud.setRadius(2.5f);
        cloud.setDuration(200);
        cloud.setRadiusPerTick(-cloud.getRadius() / cloud.getDuration());
        cloud.setPotionDurationScale(0.25f);
        cloud.addEffect(new MobEffectInstance(UnshatteredMobEffects.SEA_SPIRITS, 1, 1));
        level().addFreshEntity(cloud);
        discard();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NonNull Builder builder) {}
}
