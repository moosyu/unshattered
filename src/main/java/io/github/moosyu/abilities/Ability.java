package io.github.moosyu.abilities;

import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;

import javax.annotation.Nullable;
import java.util.List;

public class Ability {
    public final ItemAbility data;
    public final @Nullable AbilityTriggerType trigger;
    /**
     * ability results run when the ability is successfully triggered
     */
    public final AbilityResults abilityResults;

    private @Nullable Identifier cachedId;

    protected Ability(ItemAbility data, @Nullable AbilityTriggerType trigger, AbilityResults abilityResults) {
        this.data = data;
        this.trigger = trigger;
        this.abilityResults = abilityResults;
    }

    protected Ability(ItemAbility data, @Nullable AbilityTriggerType trigger) {
        this(data, trigger, new AbilityResults());
    }

    public final Identifier id() {
        if (cachedId == null) {
            cachedId = UnshatteredAbilities.REGISTRY.getKey(this);
        }
        return cachedId;
    }

    public final boolean isTicking() {
        return trigger == AbilityTriggerType.ONGOING || trigger == AbilityTriggerType.TICKED;
    }

    /**
     * conditionsMet is run clientside for the tooltips so act accordingly
     */
    public boolean conditionsMet(AbilityCall call) {
        return true;
    }

    /**
     * adds attribute bonuses and runs {@link #onTrigger(AbilityCall)}, should be used instead of {@link #onTrigger(AbilityCall)} for firing abilities off
     *
     * @return the attribute bonuses that were applied
     */
    public List<UnshatteredUtils.AttributeGroup> activate(AbilityCall call) {
        List<UnshatteredUtils.AttributeGroup> bonuses = attributeBonuses(call);
        applyBonuses(call, bonuses);
        onTrigger(call);
        return bonuses;
    }

    /**
     * activates the ability with bonuses that were already computed
     */
    public final void activate(AbilityCall call, List<UnshatteredUtils.AttributeGroup> bonuses) {
        applyBonuses(call, bonuses);
        onTrigger(call);
    }

    /**
     * removes attribute bonuses and runs {@link #onFinish(AbilityCall)}, should be used instead of {@link #onFinish(AbilityCall)} for turning off abilities
     */
    public void deactivate(AbilityCall call) {
        removeBonuses(call);
        onFinish(call);
    }

    /**
     * deactivates the ability with bonuses that were already computed
     */
    public final void deactivate(AbilityCall call, List<UnshatteredUtils.AttributeGroup> bonuses) {
        removeBonuses(call, bonuses);
        onFinish(call);
    }

    public List<UnshatteredUtils.AttributeGroup> applyBonuses(AbilityCall call) {
        List<UnshatteredUtils.AttributeGroup> bonuses = attributeBonuses(call);
        applyBonuses(call, bonuses);
        return bonuses;
    }

    public final void applyBonuses(AbilityCall call, List<UnshatteredUtils.AttributeGroup> bonuses) {
        Player player = call.player();

        for (UnshatteredUtils.AttributeGroup group : bonuses) {
            AttributeInstance attribute = player.getAttribute(group.attributeHolder());
            if (attribute == null) continue;

            AttributeModifier existing = attribute.getModifier(group.modifier().id());
            if (!group.modifier().equals(existing)) {
                attribute.addOrUpdateTransientModifier(group.modifier());
            }
        }
    }

    public final void removeBonuses(AbilityCall call) {
        removeBonuses(call, attributeBonuses(call));
    }

    public final void removeBonuses(AbilityCall call, List<UnshatteredUtils.AttributeGroup> bonuses) {
        Player player = call.player();
        for (UnshatteredUtils.AttributeGroup group : bonuses) {
            AttributeInstance attribute = player.getAttribute(group.attributeHolder());
            if (attribute != null) {
                attribute.removeModifier(group.modifier().id());
            }
        }
    }

    protected void onTrigger(AbilityCall call) {}

    protected void onFinish(AbilityCall call) {}

    /**
     * attributeBonuses is run clientside for the tooltips so act accordingly
     */
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        return List.of();
    }

    public enum BonusDisplay {
        /**
         * never shown in tooltips
         */
        HIDDEN,
        /**
         * merged into normal stats while active
         */
        STATS,
        /**
         * added into its own little +x section of an attribute
         */
        CONDITIONAL
    }

    /**
     * how this ability's attributeBonuses show up in item tooltips
     */
    public BonusDisplay bonusDisplay() {
        return trigger == AbilityTriggerType.ONGOING ? BonusDisplay.STATS : BonusDisplay.HIDDEN;
    }
}