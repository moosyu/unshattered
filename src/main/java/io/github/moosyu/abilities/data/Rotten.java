package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityEvent;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class Rotten extends Ability {
    public static final int DIAMETER = 10;
    private static final int FORTUNE_PER_UNDEAD = 5;
    private static final Object UNDEAD_COUNT_KEY = new Object();

    public Rotten() {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_BREAK_MINING_BLOCK);
    }

    private static int countUndead(Player player) {
        AABB boundingBox = AABB.ofSize(player.position(), DIAMETER + 1, DIAMETER + 1, DIAMETER + 1);
        return player.level().getEntities((Entity) null, boundingBox, entity -> entity.is(EntityTypeTags.UNDEAD)).size();
    }

    /**
     * conditionsMet, applyBonuses and removeBonuses all share one call, so this scans once per event instead of three times.
     */
    private static int countUndead(AbilityCall call) {
        return call.getOrCompute(UNDEAD_COUNT_KEY, () -> countUndead(call.player()));
    }

    @Override
    public boolean conditionsMet(AbilityCall call) {
        return countUndead(call) > 0;
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        int undead = countUndead(call);
        if (call.event() instanceof AbilityEvent.Tooltip) {
            undead = Math.max(1, undead);
        }

        return List.of(new UnshatteredUtils.AttributeGroup(UnshatteredAttributeValue.MINING_FORTUNE.holder,
                new AttributeModifier(id(), undead * FORTUNE_PER_UNDEAD, AttributeModifier.Operation.ADD_VALUE)
        ));
    }

    @Override
    public BonusDisplay bonusDisplay() {
        return BonusDisplay.CONDITIONAL;
    }
}