package io.github.moosyu.entities.projectile.terrain;

import io.github.moosyu.player.damage.DamageUtils;
import io.github.moosyu.player.damage.UnshatteredDamageSource;
import io.github.moosyu.entities.mob.Yeti;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import java.util.List;

import static io.github.moosyu.entities.UnshatteredEntityDataSerializers.BLOCK_LIST;
import static io.github.moosyu.util.UnshatteredUtils.GRAVITY;

public class TossedTerrainGroup extends Projectile {
    public static final ResourceKey<DamageType> TERRAIN_CRUSH = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("terrain_crush"));
    private static final EntityDataAccessor<List<BlockState>> BLOCKS = SynchedEntityData.defineId(TossedTerrainGroup.class, BLOCK_LIST.get());

    public TossedTerrainGroup(EntityType<? extends TossedTerrainGroup> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(BLOCKS, List.of());
    }

    public void setBlockStates(List<BlockState> states) {
        entityData.set(BLOCKS, List.copyOf(states));
    }

    public List<BlockState> getBlockStates() {
        return entityData.get(BLOCKS);
    }

    @Override
    protected double getDefaultGravity() {
        return GRAVITY;
    }

    @Override
    public void tick() {
        super.tick();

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
            Entity tosser = getOwner();

            if (tosser instanceof Yeti yeti && result.getEntity() instanceof Player player) {
                UnshatteredDamageSource.damagePlayer(player, serverLevel, TERRAIN_CRUSH, 40, this, yeti);
                spawnImpact(serverLevel, result.getLocation());
                discard();
            }
        }
    }

    @Override
    protected void onHitBlock(@NonNull BlockHitResult result) {
        super.onHitBlock(result);
        if (level() instanceof ServerLevel serverLevel && !level().isClientSide()) {
            Entity tosser = getOwner();
            Vec3 impact = result.getLocation();

            if (tosser instanceof Player player) {
                UnshatteredUtils.getEntitiesInCollision(serverLevel, LivingEntity.class, 4, impact).forEach(livingEntity -> {
                    double damage = 2000;
                    // shouldnt be too expensive considering its only being run once
                    double distanceFromImpact = impact.distanceTo(livingEntity.position());

                    if (distanceFromImpact > 1) {
                        damage /= distanceFromImpact;
                    }

                    DamageUtils.playerDealDamage(player,
                            livingEntity,
                            damage,
                            false,
                            player.getMainHandItem(),
                            true,
                            true,
                            true
                    );
                });
            } else if (tosser instanceof Yeti yeti) {
                UnshatteredUtils.getEntitiesInCollision(serverLevel, Player.class, 0, impact).forEach(player -> {
                    DamageSource source = new UnshatteredDamageSource(player.registryAccess()
                            .lookupOrThrow(Registries.DAMAGE_TYPE)
                            .getOrThrow(TERRAIN_CRUSH),
                            this,
                            yeti,
                            Yeti.THROW_DAMAGE,
                            true
                    );

                    player.hurtServer(serverLevel, source, 1.0f);
                });
            }

            spawnImpact(serverLevel, impact);
        }

        discard();
    }

    private void spawnImpact(ServerLevel serverLevel, Vec3 impact) {
        RandomSource random = serverLevel.getRandom();
        List<BlockState> states = getBlockStates();

        serverLevel.playSound(null, impact.x, impact.y, impact.z, SoundEvents.GENERIC_EXPLODE, SoundSource.NEUTRAL, 5.0f, 0.7f);
        serverLevel.sendParticles(ParticleTypes.EXPLOSION,
                impact.x,
                impact.y,
                impact.z,
                0,
                0,
                0,
                0,
                1.0
        );

        if (!states.isEmpty()) {
            for (int i = 0; i < 80; i++) {
                BlockState state = states.get(random.nextInt(states.size()));
                double angle = random.nextDouble() * Math.TAU;
                double outward = 0.2 + random.nextDouble() * 0.6;

                serverLevel.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state),
                        impact.x,
                        impact.y + 0.3,
                        impact.z,
                        0,
                        Math.cos(angle) * outward,
                        (0.4 + random.nextDouble()) * 0.9,
                        Math.sin(angle) * outward,
                        1.0
                );
            }
        }
    }

    @Override
    protected void addAdditionalSaveData(@NonNull ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.store("Blocks", BlockState.CODEC.listOf(), getBlockStates());
    }

    @Override
    protected void readAdditionalSaveData(@NonNull ValueInput input) {
        super.readAdditionalSaveData(input);
        input.read("Blocks", BlockState.CODEC.listOf()).ifPresent(this::setBlockStates);
    }
}