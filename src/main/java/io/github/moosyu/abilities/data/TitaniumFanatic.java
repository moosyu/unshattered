package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.blocks.UnshatteredBlocks;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class TitaniumFanatic extends Ability {
    private final int fortuneBoost;
    private List<UnshatteredUtils.AttributeGroup> bonuses;

    public TitaniumFanatic(int fortuneBoost) {
        super(new ItemAbility(), AbilityTriggerType.ONGOING);

        this.fortuneBoost = fortuneBoost;
    }

    @Override
    public boolean conditionsMet(AbilityCall call) {
        Player player = call.player();

        return player.getData(UnshatteredAttachments.PLAYER_ABILITIES.get())
                .getLookedAtState(player)
                .is(UnshatteredBlocks.BREAKABLE_TITANIUM_BLOCK.get());
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        if (bonuses == null) {
            bonuses = List.of(new UnshatteredUtils.AttributeGroup(UnshatteredAttributeValue.MINING_FORTUNE.holder, new AttributeModifier(id(), fortuneBoost, AttributeModifier.Operation.ADD_VALUE)));
        }
        return bonuses;
    }

    @Override
    public BonusDisplay bonusDisplay() {
        return BonusDisplay.CONDITIONAL;
    }
}
