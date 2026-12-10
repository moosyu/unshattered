package io.github.moosyu.entities.mob;

import io.github.moosyu.util.UnshatteredUtils;
import mod.azure.azurelib.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.animation.play_behavior.AzPlayBehaviors;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public abstract class UnshatteredMob<M extends UnshatteredMob<M>> extends PathfinderMob {
    // -1 is no attack, syncs locking rotation
    private static final EntityDataAccessor<Integer> CURRENT_ATTACK = SynchedEntityData.defineId(UnshatteredMob.class, EntityDataSerializers.INT);
    private static final int STILL_TICKS_BEFORE_STOPPED = 5;
    private static final Map<String, AzCommand> COMMANDS = new ConcurrentHashMap<>();

    private final List<Attack<M>> attacks = new ArrayList<>();
    private final Map<String, Attack<M>> attackIdentifiers = new HashMap<>();
    private int[] readyAt = new int[0];
    private boolean attacksBuilt;

    // server side
    private @Nullable Attack<M> running;
    private int elapsed;
    private @Nullable Attack<M> queued;
    private int nextActionTick;
    // is captured when an attack starts until its completion
    private @Nullable LivingEntity attackTarget;

    // one shot attack requested by a scripted reaction like punishing walking back that overrides usual
    // requirements
    private @Nullable Attack<M> forcedAttack;
    private int forcedAttackExpiry;

    // both sides
    private int stillTicks = 100;
    private boolean wasLocked;
    private float lockedYaw;

    // client side
    private boolean baseAnimStarted;
    private boolean baseAnimWalking;

    protected UnshatteredMob(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        nextActionTick = 20 + getRandom().nextInt(30);

        this.lookControl = new LookControl(this) {
            @Override
            public void tick() {
                // look control does nothing while rotation is locked
                if (!isRotationLocked()) {
                    super.tick();
                }
            }
        };
    }

    /**
     * register attacks using Add
     */
    protected abstract void registerAttacks();

    /**
     * @return controller name attack animations are played on
     */
    protected String actionController() {
        return "action";
    }

    /**
     * @return controller name idle/walk are played on
     */
    protected String baseController() {
        return "base";
    }

    // leave null to set these in the animator
    protected @Nullable String idleAnimation() {
        return null;
    }
    protected @Nullable String walkAnimation() {
        return null;
    }

    /**
     * @return transition length in ticks between idle and walk
     */
    protected float baseTransition() {
        return 15f;
    }

    /**
     * @return turn speed while walking in degree per tick
     */
    protected float moveTurnSpeed() {
        return 20f;
    }

    /**
     * @return how far the head may lead the body while standing
     * should be kept <= MAX_YAW in entity's animator
     */
    protected float maxBodyTwist() {
        return 30f;
    }

    /**
     * @return how fast a standing body follows the head's movement in degree per tick
     * 0 = only dragged when over the twist limit
     */
    protected float bodyFollowSpeed() {
        return 10f;
    }

    /**
     * @return head turn speed while facing a target in degree per tick
     */
    protected float headTurnSpeed() {
        return 20f;
    }

    protected double approachSpeed() {
        return 1.0;
    }

    /**
     * @return gap in blocks to keep between this entity's hitbox and the target's while walking toward it
     */
    protected double chaseStopDistance() {
        return 1.0;
    }

    /**
     * called on the server right after an attack ends with the target it was fighting (null if it died)
     * could be used to queueForcedAttack
     */
    protected void onAttackEnded(Attack<M> attack, @Nullable LivingEntity target) {}

    protected final Attack<M> attack(String name) {
        return new Attack<>(name);
    }

    protected final void add(Attack<M> attack) {
        attack.id = attacks.size();
        attacks.add(attack);
        attackIdentifiers.put(attack.name, attack);
    }

    private void ensureAttacks() {
        if (attacksBuilt) {
            return;
        }

        attacksBuilt = true;
        registerAttacks();
        readyAt = new int[attacks.size()];
    }


    /**
     * @return the attack currently running
     * works on both client and server and null if no attack is running
     */
    public @Nullable Attack<M> getCurrentAttack() {
        ensureAttacks();
        int id = entityData.get(CURRENT_ATTACK);
        return id >= 0 && id < attacks.size() ? attacks.get(id) : null;
    }

    public @Nullable String getCurrentAttackName() {
        Attack<M> attack = getCurrentAttack();
        return attack == null ? null : attack.name;
    }

    public boolean isAttacking() {
        return entityData.get(CURRENT_ATTACK) >= 0;
    }

    public boolean isRotationLocked() {
        Attack<M> attack = getCurrentAttack();
        return attack != null && attack.lockRotation;
    }

    /**
     * @return the ticks into the running attack
     * server only
     */
    public int getAttackTick() {
        return elapsed;
    }

    public boolean isMoving() {
        return stillTicks < STILL_TICKS_BEFORE_STOPPED;
    }

    /**
     * makes the attack the next one chosen if its conditions pass
     */
    public void queueAttack(String name) {
        ensureAttacks();
        queued = attackIdentifiers.get(name);
    }

    /**
     * starts the attack as soon as the current one ends, ignoring range, facing, cooldown and recovery
     */
    public void queueForcedAttack(String name) {
        ensureAttacks();
        queued = null;
        forcedAttack = attackIdentifiers.get(name);
        forcedAttackExpiry = tickCount + 40;
    }

    /**
     * skip the recovery delay so the next attack can start immediately
     */
    public void resetActionDelay() {
        nextActionTick = 0;
    }

    /**
     * @return yaw (degrees) from this mob to the entity
     */
    public float yawTo(LivingEntity livingEntity) {
        return (float) (Mth.atan2(livingEntity.getZ() - getZ(), livingEntity.getX() - getX()) * Mth.RAD_TO_DEG) - 90.0f;
    }

    /**
     * stops the mob dead
     */
    public void stand() {
        getNavigation().stop();
        getMoveControl().setWantedPosition(getX(), getY(), getZ(), 0);
        setDeltaMovement(0, getDeltaMovement().y, 0);
    }

    @SuppressWarnings("unchecked")
    public final @NonNull M self() {
        return (M) this;
    }

    protected static AzCommand playOnce(String controller, String anim) {
        // HOLD_ON_LAST_FRAME instead of PLAY_ONCE keeps the controller applying the final pose after the
        // animation ends so the animator can fade it out instead of it snapping back to the base animation
        return COMMANDS.computeIfAbsent("once|" + controller + "|" + anim, _ ->
                AzCommand.create(controller, anim, AzPlayBehaviors.HOLD_ON_LAST_FRAME, 0F, 1F, 4F, 0F, 1F, false)
        );
    }

    protected static AzCommand loop(String controller, String anim, float transition) {
        return COMMANDS.computeIfAbsent("loop|" + controller + "|" + anim + "|" + transition, _ ->
                AzCommand.create(controller, anim, AzPlayBehaviors.LOOP, 0F, 1F, transition, 0F, 1F, false)
        );
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NonNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(CURRENT_ATTACK, -1);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new AttackGoal<>(self()));
        goalSelector.addGoal(2, new ApproachGoal<>(self()));
        goalSelector.addGoal(3, new FaceTargetGoal<>(self()));
        goalSelector.addGoal(4, new IdleStrollGoal(this, approachSpeed()));
        goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 6.0f));
        goalSelector.addGoal(6, new RandomLookAroundGoal(this));

        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    private AttackContext<M> context(@Nullable LivingEntity target, int elapsed) {
        return AttackContext.of(self(), target, elapsed);
    }

    private boolean isReady(Attack<M> attack, AttackContext<M> context) {
        return readyAt[attack.id] <= tickCount && attack.isApplicable(context) && attack.isFacing(context);
    }

    /**
     * @return a weighted random pick among attacks usable right now where a forced follow-up always takes priority
     */
    @Nullable Attack<M> pickAttack(LivingEntity target) {
        ensureAttacks();

        Attack<M> forced = forcedAttack;
        if (forced != null) {
            forcedAttack = null;

            if (tickCount <= forcedAttackExpiry) {
                return forced;
            }
        }

        if (tickCount < nextActionTick) {
            return null;
        }

        AttackContext<M> context = context(target, 0);
        if (queued != null && isReady(queued, context)) {
            return queued;
        }

        int total = 0;
        for (Attack<M> attack : attacks) {
            if (isReady(attack, context)) {
                total += attack.weight;
            }
        }

        if (total <= 0) {
            return null;
        }

        int roll = getRandom().nextInt(total);
        for (Attack<M> attack : attacks) {
            if (!isReady(attack, context)) {
                continue;
            }

            roll -= attack.weight;
            if (roll < 0) {
                return attack;
            }
        }
        return null;
    }

    /**
     * @return true if any attack's range/line of sight/conditions pass, even if it is on cooldown or the mob isn't facing yet
     */
    boolean anyAttackInRange(LivingEntity target) {
        ensureAttacks();
        AttackContext<M> context = context(target, 0);
        for (Attack<M> attack : attacks) {
            if (attack.isApplicable(context)) return true;
        }

        return false;
    }

    /**
     * @return true when any attack can actually start now, including recovery, cooldown and facing
     */
    public boolean canStartAttack(LivingEntity target) {
        ensureAttacks();
        if (tickCount < nextActionTick) {
            return false;
        }

        AttackContext<M> context = context(target, 0);
        for (Attack<M> attack : attacks) {
            if (isReady(attack, context)) {
                return true;
            }
        }

        return false;
    }

    boolean isAttackRunning() {
        return running != null;
    }

    boolean isAttackFinished() {
        return running == null || elapsed >= running.duration;
    }

    void beginAttack(Attack<M> attack, LivingEntity target) {
        running = attack;
        elapsed = 0;
        attackTarget = target;
        if (queued == attack) {
            queued = null;
        }

        entityData.set(CURRENT_ATTACK, attack.id);
        stand();

        AttackContext<M> context = context(target, 0);
        String animation = attack.animation.apply(context);
        if (animation != null) {
            playOnce(actionController(), animation).sendForEntity(this);
        }
        attack.onStart.accept(context);
    }

    void tickAttack() {
        Attack<M> attack = running;
        if (attack == null) {
            return;
        }

        elapsed++;
        stand();

        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) {
            target = attackTarget;
            if (target != null && target.isAlive()) {
                setTarget(target);
            }
        }

        boolean hasTarget = target != null && target.isAlive();

        if (hasTarget && !attack.lockRotation && elapsed <= attack.trackUntil) {
            getLookControl().setLookAt(target, 30.0f, 30.0f);
        }

        if (!hasTarget && !attack.targetOptional) {
            return;
        }

        attack.fire(context(hasTarget ? target : null, elapsed));
    }

    void endAttack() {
        Attack<M> attack = running;
        if (attack == null) {
            return;
        }
        running = null;
        entityData.set(CURRENT_ATTACK, -1);

        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) {
            target = attackTarget;
        }

        attack.onEnd.accept(context((target != null && target.isAlive()) ? target : null, elapsed));
        attackTarget = null;

        readyAt[attack.id] = tickCount + attack.cooldown;

        int delay = Mth.randomBetweenInclusive(getRandom(), attack.minRecovery, attack.maxRecovery);
        if (attack.chainTo != null && getRandom().nextFloat() < attack.chainChance) {
            queued = attackIdentifiers.get(attack.chainTo);
            delay = Mth.randomBetweenInclusive(getRandom(), attack.chainMin, attack.chainMax);
        }

        nextActionTick = tickCount + delay;

        onAttackEnded(attack, target != null && target.isAlive() ? target : null);
    }

    @Override
    public void tick() {
        super.tick();

        boolean locked = isRotationLocked();
        if (locked) {
            if (!wasLocked) lockedYaw = yBodyRot;
            setYRot(lockedYaw);
            yBodyRot = lockedYaw;
            yRotO = lockedYaw;
            yBodyRotO = lockedYaw;
        }
        wasLocked = locked;

        if (level().isClientSide()) {
            String idle = idleAnimation();
            String walk = walkAnimation();
            if (idle == null || walk == null) {
                return;
            }

            boolean walking = isMoving();
            if (baseAnimStarted && walking == baseAnimWalking) {
                return;
            }
            baseAnimStarted = true;
            baseAnimWalking = walking;
            loop(baseController(), walking ? walk : idle, baseTransition()).sendForEntity(this);
        }
    }

    public void updateStillTicks() {
        double dx = getX() - xo;
        double dz = getZ() - zo;
        if (Mth.square(dx) + Mth.square(dz) > 2.5E-7) {
            stillTicks = 0;
        } else if (stillTicks < 100) {
            stillTicks++;
        }
    }

    @Override
    public void knockback(double strength, double x, double z) {
        Attack<M> attack = getCurrentAttack();
        if (attack != null && attack.knockbackImmune) {
            return;
        }

        super.knockback(strength, x, z);
    }

    @Override
    protected @NonNull BodyRotationControl createBodyControl() {
        return new AttackBodyControl<>(self());
    }

    private static class AttackBodyControl<M extends UnshatteredMob<M>> extends BodyRotationControl {
        private final M mob;

        AttackBodyControl(M mob) {
            super(mob);
            this.mob = mob;
        }

        @Override
        public void clientTick() {
            mob.updateStillTicks();
            if (mob.isRotationLocked()) {
                return;
            }

            if (mob.isMoving()) {
                mob.yBodyRot = Mth.approachDegrees(mob.yBodyRot, mob.getYRot(), mob.moveTurnSpeed());
                return;
            }

            // get head within twist limit
            float diff = Mth.wrapDegrees(mob.yHeadRot - mob.yBodyRot);
            float twist = mob.maxBodyTwist();
            if (Math.abs(diff) > twist) {
                float limit = mob.yHeadRot - Math.signum(diff) * twist;
                mob.yBodyRot = Mth.approachDegrees(mob.yBodyRot, limit, mob.moveTurnSpeed());
            }

            // square body up
            if (mob.bodyFollowSpeed() > 0) {
                mob.yBodyRot = Mth.approachDegrees(mob.yBodyRot, mob.yHeadRot, mob.bodyFollowSpeed());
            }
        }
    }

    private static class AttackGoal<M extends UnshatteredMob<M>> extends Goal {
        private final M mob;
        private @Nullable Attack<M> pending;

        AttackGoal(M mob) {
            this.mob = mob;
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = mob.getTarget();
            if (target == null || !target.isAlive()) {
                return false;
            }

            pending = mob.pickAttack(target);
            return pending != null;
        }

        @Override
        public boolean canContinueToUse() {
            return !mob.isAttackFinished();
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            LivingEntity target = mob.getTarget();
            if (pending != null && target != null) mob.beginAttack(pending, target);
            pending = null;
        }

        @Override
        public void tick() {
            mob.tickAttack();
        }

        @Override
        public void stop() {
            mob.endAttack();
        }
    }

    private static class ApproachGoal<M extends UnshatteredMob<M>> extends Goal {
        private final M mob;
        private int ticksUntilNewPath;

        ApproachGoal(M mob) {
            this.mob = mob;
            setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = mob.getTarget();
            return target != null && target.isAlive() && !mob.isAttackRunning();
        }

        @Override
        public boolean canContinueToUse() {
            return canUse();
        }

        @Override
        public void start() {
            ticksUntilNewPath = 0;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity target = mob.getTarget();
            if (target == null) return;

            double stopDistance = Math.max(0.0, mob.chaseStopDistance());
            AABB mobBox = mob.getBoundingBox();
            AABB targetBox = target.getBoundingBox();
            double dx = Math.max(Math.max(mobBox.minX - targetBox.maxX, targetBox.minX - mobBox.maxX), 0.0);
            double dz = Math.max(Math.max(mobBox.minZ - targetBox.maxZ, targetBox.minZ - mobBox.maxZ), 0.0);
            if (Mth.square(dx) + Mth.square(dz) <= Mth.square(stopDistance)) {
                mob.getNavigation().stop();
                ticksUntilNewPath = 0;
                return;
            }

            if (--ticksUntilNewPath <= 0) {
                ticksUntilNewPath = 6 + mob.getRandom().nextInt(7);
                if (!mob.getNavigation().moveTo(target, mob.approachSpeed())) {
                    Vec3 away = new Vec3(mob.getX() - target.getX(), 0.0, mob.getZ() - target.getZ());
                    double length = away.length();
                    away = length < UnshatteredUtils.VECTOR_ZERO_SIZE ? new Vec3(1.0, 0.0, 0.0) : away.scale(1.0 / length);

                    double centreStop = stopDistance + (mob.getBbWidth() + target.getBbWidth()) * 0.5;
                    Vec3 stopPos = target.position().add(away.scale(centreStop));
                    mob.getMoveControl().setWantedPosition(stopPos.x, target.getY(), stopPos.z, mob.approachSpeed());
                }
            }
        }

        @Override
        public void stop() {
            mob.stand();
        }
    }

    private static class FaceTargetGoal<M extends UnshatteredMob<M>> extends Goal {
        private final M mob;

        FaceTargetGoal(M mob) {
            this.mob = mob;
            setFlags(EnumSet.of(Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = mob.getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity target = mob.getTarget();
            if (target != null) {
                mob.getLookControl().setLookAt(target, mob.headTurnSpeed(), 30.0f);
            }
        }
    }

    private static class IdleStrollGoal extends WaterAvoidingRandomStrollGoal {
        IdleStrollGoal(PathfinderMob mob, double speed) {
            super(mob, speed);
        }

        @Override
        public boolean canUse() {
            return mob.getTarget() == null && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return mob.getTarget() == null && super.canContinueToUse();
        }
    }
}
