package io.github.moosyu.entities.mob;

import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public final class Attack<M extends UnshatteredMob<M>> {
    private record Event<M extends UnshatteredMob<M>>(int tick, Consumer<AttackContext<M>> action) {}
    private record Window<M extends UnshatteredMob<M>>(int from, int to, Consumer<AttackContext<M>> action) {}

    public final String name;
    public int id = -1;
    public Function<AttackContext<M>, String> animation = _ -> null;
    public int duration = 0;
    public int cooldown = 0;
    public int minRecovery = 20;
    public int maxRecovery = 40;
    public int weight = 1;
    public double minRange = 0;
    public double maxRange = Double.MAX_VALUE;
    public boolean needsLineOfSight = false;
    public @Nullable Float facingTolerance = 15f;
    public boolean lockRotation = false;
    public boolean knockbackImmune = false;
    public boolean targetOptional = false;
    public int trackUntil = 0;
    public Predicate<AttackContext<M>> condition = _ -> true;
    public Consumer<AttackContext<M>> onStart = _ -> {};
    public Consumer<AttackContext<M>> onEnd = _ -> {};
    public String chainTo = null;
    public float chainChance = 0f;
    public int chainMin = 5;
    public int chainMax = 15;
    private final List<Event<M>> events = new ArrayList<>();
    private final List<Window<M>> windows = new ArrayList<>();

    Attack(String name) {
        this.name = name;
    }

    /**
     * select an animation by name
     */
    public Attack<M> animation(String animation) {
        this.animation = _ -> animation;
        return this;
    }

    /**
     * select an animation by context
     */
    public Attack<M> animation(Function<AttackContext<M>, String> chooser) {
        this.animation = chooser;
        return this;
    }

    /**
     * define a range in blocks
     */
    public Attack<M> range(double min, double max) {
        this.minRange = min;
        this.maxRange = max;
        return this;
    }

    /**
     * @param min define a min range in blocks
     */
    public Attack<M> minRange(double min) {
        this.minRange = min;
        return this;
    }

    /**
     * @param max define a max range in blocks
     */
    public Attack<M> maxRange(double max) {
        this.maxRange = max;
        return this;
    }

    public Attack<M> needsLineOfSight() {
        this.needsLineOfSight = true;
        return this;
    }

    /**
     * @param toleranceDegrees body must be within this many degrees of the target before the attack may start, set as negative number or null to disable
     * default 15
     */
    public Attack<M> facing(@Nullable Float toleranceDegrees) {
        this.facingTolerance = toleranceDegrees;
        return this;
    }

    /**
     * @param condition any extra conditions for an attack to trigger
     */
    public Attack<M> when(Predicate<AttackContext<M>> condition) {
        this.condition = this.condition.and(condition);
        return this;
    }

    /**
     * @param weight set the chance of being picked when several attacks are available
     * defaults to 1, lower weight is more likely to appear
     */
    public Attack<M> weight(int weight) {
        this.weight = Math.max(1, weight);
        return this;
    }

    public Attack<M> duration(int ticks) {
        this.duration = ticks;
        return this;
    }

    public Attack<M> cooldown(int ticks) {
        this.cooldown = ticks;
        return this;
    }

    /**
     * random gap before any attack can start after this one finishes
     * defaults 20-40.
     */
    public Attack<M> recovery(int min, int max) {
        this.minRecovery = min;
        this.maxRecovery = max;
        return this;
    }

    /**
     * whether body yaw is frozen for the whole attack
     */
    public Attack<M> lockRotation() {
        this.lockRotation = true;
        return this;
    }

    /**
     * whether to block knockback during this attack
     */
    public Attack<M> knockbackImmune() {
        this.knockbackImmune = true;
        return this;
    }

    /**
     * head keeps tracking the target up to and including this tick (ignored when rotation is locked)
     */
    public Attack<M> trackTargetUntil(int tick) {
        this.trackUntil = tick;
        return this;
    }

    /**
     * normally events/windows are skipped if the target died or vanished, set this for attacks that still run without
     * a target like it hit
     * should still run without one (a whip swing that hits whatever is in the hitboxes).
     * {@code context.target()} may then be null.
     */
    public Attack<M> targetOptional() {
        this.targetOptional = true;
        return this;
    }

    /**
     * runs something once on the exact tick given (the "release" of the attack).
     */
    public Attack<M> at(int tick, Consumer<AttackContext<M>> action) {
        events.add(new Event<>(tick, action));
        return this;
    }

    /**
     * runs every tick set inclusive
     */
    public Attack<M> during(int from, int to, Consumer<AttackContext<M>> action) {
        windows.add(new Window<>(from, to, action));
        return this;
    }

    /**
     * runs when the attack starts, server only
     */
    public Attack<M> onStart(Consumer<AttackContext<M>> action) {
        this.onStart = action;
        return this;
    }

    /**
     * runs when the attack ends, server only
     */
    public Attack<M> onEnd(Consumer<AttackContext<M>> action) {
        this.onEnd = action;
        return this;
    }

    /**
     * after this attack set a chance to queue another attack (by name identifier) after a delay range
     */
    public Attack<M> chainTo(String attackName, float chance, int minDelay, int maxDelay) {
        this.chainTo = attackName;
        this.chainChance = chance;
        this.chainMin = minDelay;
        this.chainMax = maxDelay;
        return this;
    }

    /**
     * range + line of sight + custom condition and ignores cooldown and facing
     */
    boolean isApplicable(AttackContext<M> context) {
        if (context.target() == null) {
            return false;
        }

        if (context.distanceSq() < minRange * minRange) {
            return false;
        }

        if (maxRange != Double.MAX_VALUE && context.distanceSq() > maxRange * maxRange) {
            return false;
        }

        if (needsLineOfSight && !context.lineOfSight()) {
            return false;
        }

        return condition.test(context);
    }

    boolean isFacing(AttackContext<M> context) {
        return  facingTolerance == null || facingTolerance < 0 || context.absYawOffset() <= facingTolerance;
    }

    void fire(AttackContext<M> context) {
        for (Event<M> event : events) {
            if (event.tick() == context.elapsed()) {
                event.action().accept(context);
            }
        }

        for (Window<M> window : windows) {
            if (context.elapsed() >= window.from() && context.elapsed() <= window.to()) {
                window.action().accept(context);
            }
        }
    }
}