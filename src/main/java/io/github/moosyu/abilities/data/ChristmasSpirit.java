package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.UnshatteredStatistics;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class ChristmasSpirit extends Ability {
    private List<UnshatteredUtils.AttributeGroup> bonuses;
    private int lastGiftsOpened = -1;

    public ChristmasSpirit() {
        super(new ItemAbility(), AbilityTriggerType.ONGOING);
    }

    @Override
    public List<UnshatteredUtils.AttributeGroup> attributeBonuses(AbilityCall call) {
        Player player = call.player();

        int giftsOpened = 0;
        if (player instanceof ServerPlayer serverPlayer) {
            giftsOpened = serverPlayer.getStats().getValue(Stats.CUSTOM.get(UnshatteredStatistics.GIFTS_OPENED.get()));
        } else if (player instanceof LocalPlayer localPlayer) {
            giftsOpened = localPlayer.getStats().getValue(Stats.CUSTOM.get(UnshatteredStatistics.GIFTS_OPENED.get()));
        }

        if (bonuses == null || giftsOpened != lastGiftsOpened) {
            lastGiftsOpened = giftsOpened;
            bonuses = List.of(new UnshatteredUtils.AttributeGroup(
                    UnshatteredAttributeValue.MAX_HEALTH.holder,
                    new AttributeModifier(id(), (double) giftsOpened / 50, AttributeModifier.Operation.ADD_VALUE)
            ));
        }

        return bonuses;
    }
}