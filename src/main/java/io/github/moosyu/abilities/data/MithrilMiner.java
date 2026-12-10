package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.data.datagen.UnshatteredBlockTagsProvider;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class MithrilMiner extends Ability {
    private final float speedBoost;
    private List<UnshatteredUtils.AttributeGroup> bonuses;

    public MithrilMiner(float speedBoost) {
        super(new ItemAbility(), AbilityTriggerType.ONGOING);

        this.speedBoost = speedBoost;
    }

    @Override
    public boolean conditionsMet(AbilityCall call) {
        Player player = call.player();
        return player.getData(UnshatteredAttachments.PLAYER_ABILITIES.get()).getLookedAtState(player).is(UnshatteredBlockTagsProvider.MITHRIL_BLOCKS);
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        if (bonuses == null) {
            bonuses = List.of(new UnshatteredUtils.AttributeGroup(UnshatteredAttributeValue.MINING_SPEED.holder, new AttributeModifier(id(), speedBoost, AttributeModifier.Operation.ADD_VALUE)));
        }
        return bonuses;
    }

    @Override
    public BonusDisplay bonusDisplay() {
        return BonusDisplay.CONDITIONAL;
    }
}
