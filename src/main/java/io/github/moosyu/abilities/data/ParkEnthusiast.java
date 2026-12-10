package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.data.regions.UnshatteredRegions;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class ParkEnthusiast extends Ability {
    private final float foragingFortuneAmount;
    private List<UnshatteredUtils.AttributeGroup> bonuses;

    public ParkEnthusiast(float foragingFortuneAmount) {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_BREAK_SWEEP_BLOCK);
        this.foragingFortuneAmount = foragingFortuneAmount;
    }

    @Override
    public boolean conditionsMet(AbilityCall call) {
        Player player = call.player();
        return player.getData(UnshatteredAttachments.PLAYER_REGION.get()).regionKey() == UnshatteredRegions.PLAINS_REGION;
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        if (bonuses == null) {
            bonuses = List.of(new UnshatteredUtils.AttributeGroup(UnshatteredAttributeValue.FORAGING_FORTUNE.holder, new AttributeModifier(id(), foragingFortuneAmount, AttributeModifier.Operation.ADD_VALUE)));
        }
        return bonuses;
    }

    @Override
    public BonusDisplay bonusDisplay() {
        return BonusDisplay.CONDITIONAL;
    }
}
