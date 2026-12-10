package io.github.moosyu.entities.projectile.terrain;

import io.github.moosyu.entities.mob.Yeti;
import io.github.moosyu.player.damage.UnshatteredDamageSource;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import static io.github.moosyu.util.UnshatteredUtils.GRAVITY;

public class TossedTerrain extends Projectile {
    public static final ResourceKey<DamageType> TERRAIN_HIT = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("terrain_hit"));
    private static final EntityDataAccessor<BlockState> BLOCK = SynchedEntityData.defineId(TossedTerrain.class, EntityDataSerializers.BLOCK_STATE);
    private static final int MAX_LIFE_TICKS = 200;

    private float damage = 40.0f;

    public TossedTerrain(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(BLOCK, Blocks.STONE.defaultBlockState());
    }

    public void setBlockState(BlockState state) {
        entityData.set(BLOCK, state);
    }

    public BlockState getBlockState() {
        return entityData.get(BLOCK);
    }

    public void setDamage(float damage) {
        this.damage = damage;
    }

    public float getDamage() {
        return damage;
    }

    @Override
    protected double getDefaultGravity() {
        return GRAVITY;
    }

    @Override
    public void tick() {
        super.tick();

        if (!level().isClientSide() && tickCount > MAX_LIFE_TICKS) {
            discard();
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
        setPos(getX() + velocity.x, getY() + velocity.y, getZ() + velocity.z);
        applyGravity();
    }

    @Override
    protected void onHitEntity(@NonNull EntityHitResult result) {
        super.onHitEntity(result);

        if (level() instanceof ServerLevel serverLevel && !level().isClientSide()) {
            if (getOwner() instanceof Yeti yeti && result.getEntity() instanceof Player player) {
                // terrain_hit is not in bypasses_shield, and the source position is this projectile,
                // so a player looking at it can block the hit with a shield.
                UnshatteredDamageSource.damagePlayer(player, serverLevel, TERRAIN_HIT, damage, this, yeti);
                spawnImpact(serverLevel, result.getLocation());
            }
        }

        discard();
    }

    @Override
    protected void onHitBlock(@NonNull BlockHitResult result) {
        super.onHitBlock(result);

        if (level() instanceof ServerLevel serverLevel && !level().isClientSide()) {
            spawnImpact(serverLevel, result.getLocation());
        }

        discard();
    }

    private void spawnImpact(ServerLevel level, Vec3 position) {
        BlockState state = getBlockState();

        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state),
                position.x,
                position.y + 0.15,
                position.z,
                14,
                0.3,
                0.3,
                0.3,
                0.12
        );

        level.playSound(null, position.x, position.y, position.z, SoundEvents.GENERIC_EXPLODE, SoundSource.NEUTRAL, 3.0f, 1.5f);
    }

    @Override
    protected void addAdditionalSaveData(@NonNull ValueOutput output) {
        super.addAdditionalSaveData(output);

        output.store("Blocks", BlockState.CODEC, getBlockState());
    }

    @Override
    protected void readAdditionalSaveData(@NonNull ValueInput input) {
        super.readAdditionalSaveData(input);

        input.read("Blocks", BlockState.CODEC).ifPresent(this::setBlockState);
    }
}
