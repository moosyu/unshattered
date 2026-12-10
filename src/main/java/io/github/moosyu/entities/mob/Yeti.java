package io.github.moosyu.entities.mob;

import io.github.moosyu.abilities.data.TerrainToss;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.entities.decoration.GroundIndicator;
import io.github.moosyu.entities.projectile.terrain.TossedTerrain;
import io.github.moosyu.particles.UnshatteredParticleTypes;
import io.github.moosyu.player.damage.UnshatteredDamageSource;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import static io.github.moosyu.util.UnshatteredUtils.GRAVITY;

public class Yeti extends UnshatteredMob<Yeti> {
    public static final ResourceKey<DamageType> ICE_BREATH_DAMAGE_TYPE = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("yeti_ice_breath"));
    public static final ResourceKey<DamageType> SLAM_DAMAGE_TYPE = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("yeti_slam"));
    private static final int SNAP_SEARCH_DISTANCE = 16;
    // reach of the close attacks in blocks
    private static final double CLOSE_MAX_RANGE = 7.0;
    // when far attacks can start, this Math.sqrt(150) value was just kind of eyeballed from printing the player's
    // distance to figure out what looked right ~(12.25 blocks)
    private static final double FAR_RANGE = Math.sqrt(150);
    private static final double FAR_MAX_RANGE = TerrainToss.MAX_RANGE;
    // slam
    private static final double SLAM_RADIUS = 4.0;
    private static final double SLAM_DAMAGE = 35.0;
    private static final int SLAM_BLOCK_COUNT = 8;
    private static final float SLAM_BLOCK_DAMAGE = 40.0f;
    // breath
    private static final double BREATH_RANGE = 8.0;
    private static final double BREATH_COS_HALF_ANGLE = Math.cos(Math.toRadians(35.0));
    private static final double BREATH_DAMAGE = 16.0;
    private static final int BREATH_PULSE_INTERVAL = 10;
    private static final SimpleParticleType BREATH_PARTICLE = UnshatteredParticleTypes.BLUE_SNOWFLAKE.get();
    private static final int BREATH_LINGER_TICKS = 70;
    // toss
    private static final float TOSS_DAMAGE = 40.0f;
    private static final double TOSS_BLOCK_SPEED = 1.9;
    // throw
    public static final float THROW_DAMAGE = 60.0f;

    // server side only
    private boolean targetWasInMelee;

    public Yeti(EntityType<? extends Yeti> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return UnshatteredUtils.createHostileMobAttributes(5000.0f, 15.0f)
                .add(Attributes.MOVEMENT_SPEED, 0.3f)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.STEP_HEIGHT, 1.0f);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected double approachSpeed() {
        return 0.35;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) {
            return;
        }

        // punishes the player backing off too much to dodge a close range attack
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) {
            targetWasInMelee = false;
            return;
        }

        double distanceSq = distanceToSqr(target);
        boolean inMelee = distanceSq <= Mth.square(CLOSE_MAX_RANGE);
        boolean leftMelee = targetWasInMelee && !inMelee;
        targetWasInMelee = inMelee;

        if (!leftMelee || isAttackRunning() || distanceSq > FAR_MAX_RANGE * FAR_MAX_RANGE) {
            return;
        }

        queueForcedAttack(getRandom().nextBoolean() ? "toss" : "throw");
    }

    @Override
    protected String idleAnimation() {
        return "idle";
    }

    @Override
    protected String walkAnimation() {
        return "walk";
    }

    @Override
    protected void registerAttacks() {
        add(attack("slam").animation("slam")
                .duration(60)
                .recovery(20, 40)
                .range(0, CLOSE_MAX_RANGE).weight(3)
                .lockRotation().targetOptional()
                .onStart(_ -> {
                    if (!(level() instanceof ServerLevel serverLevel)) {
                        return;
                    }

                    Vec3 centre = UnshatteredUtils.snapToGround(serverLevel, this, position(), SNAP_SEARCH_DISTANCE);
                    if (centre == null) {
                        centre = position();
                    }

                    float diameter = (float) (SLAM_RADIUS * 2.0);
                    GroundIndicator.spawn(serverLevel,
                            centre,
                            diameter,
                            diameter,
                            23,
                            GroundIndicator.DEFAULT_INNER_COLOUR,
                            GroundIndicator.DEFAULT_OUTLINE_COLOUR
                    );
                })
                .at(23, _ -> {
                    if (level().isClientSide() || !(level() instanceof ServerLevel serverLevel)) {
                        return;
                    }

                    AABB area = getBoundingBox().inflate(SLAM_RADIUS, 2.0, SLAM_RADIUS);
                    for (Player player : serverLevel.getEntitiesOfClass(Player.class, area)) {
                        if (player.distanceToSqr(this) > SLAM_RADIUS * SLAM_RADIUS + UnshatteredUtils.VECTOR_ZERO_SIZE) {
                            continue;
                        }

                        UnshatteredDamageSource.damagePlayer(player, serverLevel, SLAM_DAMAGE_TYPE, SLAM_DAMAGE, this, this);

                        Vec3 distance = player.position().subtract(position());
                        if (distance.horizontalDistanceSqr() > UnshatteredUtils.VECTOR_ZERO_SIZE) {
                            distance = distance.normalize();
                            player.push(distance.x * 0.8, 0.45, distance.z * 0.8);
                        } else {
                            player.push(0.0, 0.45, 0.0);
                        }

                        // the push above has to reach the client even if the slam was perfect blocked
                        player.hurtMarked = true;
                    }

                    Vec3 front = position().add(horizontalLook().scale(1.9));
                    Vec3 ground = UnshatteredUtils.snapToGround(serverLevel, this, front, SNAP_SEARCH_DISTANCE);
                    Vec3 impact = ground != null ? ground : front;

                    BlockPos impactBlockPos = BlockPos.containing(impact);
                    BlockState blockState = groundBlockState(serverLevel);
                    Vec3 forward = horizontalLook();
                    SoundEvent breakBlockSound = blockState.getSoundType(serverLevel, impactBlockPos, null).getBreakSound();

                    serverLevel.playSound(null, impact.x, impact.y, impact.z, breakBlockSound, SoundSource.HOSTILE, 2.0f, 1.0f);

                    BlockParticleOption debris = new BlockParticleOption(ParticleTypes.BLOCK, blockState);
                    RandomSource random = serverLevel.getRandom();
                    for (int i = 0; i < 40; i++) {
                        double angle = random.nextDouble() * Math.TAU;
                        double outward = 0.2 + random.nextDouble() * 0.5;

                        serverLevel.sendParticles(debris,
                                impact.x,
                                impact.y + 0.2,
                                impact.z,
                                0,
                                Math.cos(angle) * outward,
                                0.2 + random.nextDouble() * 0.4,
                                Math.sin(angle) * outward,
                                1.0
                        );
                    }

                    for (int i = 0; i < SLAM_BLOCK_COUNT; i++) {
                        float spread = (random.nextFloat() - 0.5f) * 1.6f;
                        Vec3 direction = forward.yRot(spread);
                        double speed = 0.75 + random.nextDouble() * 0.55;
                        Vec3 velocity = new Vec3(
                                direction.x * speed,
                                0.45 + random.nextDouble() * 0.35,
                                direction.z * speed
                        );

                        spawnFlyingBlock(serverLevel, impact.add(0.0, 0.35, 0.0), blockState, velocity, SLAM_BLOCK_DAMAGE);
                    }
                })
        );

        add(attack("ice_breath").animation("ice_breath")
                .duration(90).recovery(30, 60)
                .range(0, CLOSE_MAX_RANGE).weight(2)
                .lockRotation().targetOptional()
                .during(24, 66, _ -> {
                    if (!(level() instanceof ServerLevel serverLevel)) {
                        return;
                    }

                    int tick = getAttackTick();
                    if ((tick - 24) % BREATH_PULSE_INTERVAL != 0) {
                        return;
                    }

                    Vec3 eye = getEyePosition();
                    Vec3 look = getLookAngle();

                    if (tick == 24) {
                        serverLevel.playSound(null, eye.x, eye.y, eye.z, SoundEvents.ENDER_DRAGON_GROWL, SoundSource.HOSTILE, 2.0f, 1.25f);
                        double[] distances = {2, 4, 6, 7.5};
                        float[] radii = {1.0f, 1.6f, 2.1f, 2.4f};

                        for (int i = 0; i < distances.length; i++) {
                            Vec3 centre = eye.add(look.scale(distances[i]));

                            Vec3 ground = UnshatteredUtils.snapToGround(serverLevel, this, centre, SNAP_SEARCH_DISTANCE);
                            if (ground != null) {
                                // raised slightly so the particles dont spawn inside the floor
                                centre = ground.add(0.0, 0.1, 0.0);
                            }

                            AreaEffectCloud cloud = new AreaEffectCloud(serverLevel, centre.x, centre.y, centre.z);
                            cloud.setCustomParticle(BREATH_PARTICLE);
                            cloud.setRadius(radii[i]);
                            cloud.setDuration(BREATH_LINGER_TICKS);
                            cloud.setWaitTime(0);
                            cloud.setRadiusPerTick(-0.01f);
                            serverLevel.addFreshEntity(cloud);
                        }
                    }

                    for (ServerPlayer player : serverLevel.getEntitiesOfClass(ServerPlayer.class, getBoundingBox().inflate(BREATH_RANGE))) {
                        Vec3 toPlayer = player.getEyePosition().subtract(eye);
                        double distance = toPlayer.length();
                        if (distance < UnshatteredUtils.VECTOR_ZERO_SIZE
                                || distance > BREATH_RANGE
                                || toPlayer.normalize().dot(look) < BREATH_COS_HALF_ANGLE
                                || !getSensing().hasLineOfSight(player)
                        ) {
                            continue;
                        }

                        UnshatteredDamageSource.damagePlayer(player, serverLevel, ICE_BREATH_DAMAGE_TYPE, BREATH_DAMAGE, this, this);

                        UnshatteredUtils.updateTemperature(player, -1.0f);
                    }

                    RandomSource random = serverLevel.getRandom();
                    for (int i = 0; i < 24; i++) {
                        double distance = 0.8 + random.nextDouble() * (BREATH_RANGE - 0.8);
                        double spread = 0.15 + distance * 0.06;

                        serverLevel.sendParticles(BREATH_PARTICLE,
                                eye.x + look.x * distance + (random.nextDouble() - 0.5) * spread,
                                eye.y + look.y * distance + (random.nextDouble() - 0.5) * spread,
                                eye.z + look.z * distance + (random.nextDouble() - 0.5) * spread,
                                1,
                                0.0,
                                0.0,
                                0.0,
                                0.0
                        );
                    }
                })
        );

        add(attack("throw").animation("throw")
                .duration(40).recovery(30, 50)
                .range(FAR_RANGE, FAR_MAX_RANGE)
                .weight(3)
                .trackTargetUntil(28)
                .chainTo("toss", 0.15f, 5, 15)
                .at(28, context -> {
                    LivingEntity target = context.target();

                    if (target == null) {
                        return;
                    }

                    int flightTime = TerrainToss.throwTerrain(blockPosition().mutable(),
                            level(),
                            this,
                            target.position(),
                            Blocks.SNOW_BLOCK,
                            2.0f,
                            -0.6
                    );

                    spawnTossIndicator(target, flightTime, UnshatteredEntities.YETI_TOSSED_TERRAIN_GROUP.get().getWidth());
                })
        );

        add(attack("toss").animation("toss")
                .duration(40)
                .recovery(20, 35)
                .range(FAR_RANGE, FAR_MAX_RANGE)
                .weight(2)
                .trackTargetUntil(18)
                .at(18, context -> {
                    LivingEntity target = context.target();

                    if (target == null || !(level() instanceof ServerLevel serverLevel)) {
                        return;
                    }

                    // an approximation of where the hand probably is in the world by this point (basically just eyeballed it)
                    Vec3 forward = horizontalLook();
                    Vec3 right = new Vec3(-forward.z, 0.0, forward.x);
                    Vec3 start = position().add(0.0, getBbHeight() * 0.72, 0.0).add(forward.scale(0.55)).add(right.scale(0.72));

                    Vec3 aim = target.position().add(0.0, target.getBbHeight() * 0.5, 0.0).subtract(start);

                    double horizontalDistance = Math.sqrt(Mth.square(aim.x) + Mth.square(aim.z));
                    int flightTime = Math.max(1, (int) Math.ceil(horizontalDistance / TOSS_BLOCK_SPEED));
                    Vec3 horizontalVelocity = new Vec3(aim.x, 0.0, aim.z).scale(1.0 / flightTime);
                    double verticalVelocity = (aim.y + GRAVITY * flightTime * (flightTime - 1) / 2.0) / flightTime;

                    spawnFlyingBlock(serverLevel,
                            start,
                            groundBlockState(serverLevel),
                            new Vec3(horizontalVelocity.x, verticalVelocity, horizontalVelocity.z),
                            TOSS_DAMAGE
                    );

                    spawnTossIndicator(target, flightTime, 1.5f);
                })
        );
    }

    @Override
    protected void onAttackEnded(Attack<Yeti> attack, @Nullable LivingEntity target) {
        if (target == null || !target.isAlive()) {
            return;
        }

        if (attack.maxRange > CLOSE_MAX_RANGE) {
            return;
        }

        double distanceToTargetSqrt = distanceToSqr(target);
        if (distanceToTargetSqrt > Mth.square(CLOSE_MAX_RANGE) && distanceToTargetSqrt <= Mth.square(FAR_MAX_RANGE)) {
            queueForcedAttack(getRandom().nextBoolean() ? "toss" : "throw");
        }

    }

    private void spawnTossIndicator(LivingEntity target, int flightTime, float size) {
        Vec3 groundPos = UnshatteredUtils.snapToGround(level(), this, target.position(), SNAP_SEARCH_DISTANCE);
        if (groundPos == null) {
            return;
        }

        GroundIndicator.spawn(level(),
                groundPos,
                size,
                size,
                flightTime,
                GroundIndicator.DEFAULT_INNER_COLOUR,
                GroundIndicator.DEFAULT_OUTLINE_COLOUR
        );
    }

    /**
     * @return flat normalised body facing direction
     */
    private Vec3 horizontalLook() {
        Vec3 look = getLookAngle();
        Vec3 flat = new Vec3(look.x, 0.0, look.z);
        return flat.lengthSqr() < UnshatteredUtils.VECTOR_ZERO_SIZE ? new Vec3(0.0, 0.0, 1.0) : flat.normalize();
    }

    private BlockState groundBlockState(ServerLevel serverLevel) {
        BlockState state = serverLevel.getBlockState(blockPosition().below());
        return state.isAir() ? Blocks.SNOW_BLOCK.defaultBlockState() : state;
    }

    private void spawnFlyingBlock(ServerLevel serverLevel, Vec3 position, BlockState state, Vec3 velocity, float damage) {
        TossedTerrain block = new TossedTerrain(UnshatteredEntities.YETI_TOSSED_TERRAIN.get(), serverLevel);
        block.setOwner(this);
        block.setBlockState(state);
        block.setDamage(damage);
        block.setPos(position.x, position.y, position.z);
        block.setDeltaMovement(velocity);
        serverLevel.addFreshEntity(block);
    }
}
