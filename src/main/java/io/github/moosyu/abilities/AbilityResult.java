package io.github.moosyu.abilities;

import io.github.moosyu.player.fishing.FishingWeightModifier;

import java.util.function.BinaryOperator;

public final class AbilityResult<T> {
    public static final AbilityResult<Boolean> CANCEL_EVENT = new AbilityResult<>("cancel_event", Boolean.class, false, Boolean::logicalOr);
    public static final AbilityResult<Boolean> CANCEL_COIN_LOSS = new AbilityResult<>("cancel_coin_loss", Boolean.class, false, Boolean::logicalOr);
    public static final AbilityResult<Float> MODIFY_COOLDOWN_AMOUNT = new AbilityResult<>("modify_cooldown_amount", Float.class, 0f, Float::sum);
    public static final AbilityResult<FishingWeightModifier> MODIFY_FISHING_MOB_WEIGHTS = new AbilityResult<>("modify_fishing_mob_weights", FishingWeightModifier.class, FishingWeightModifier.NONE, FishingWeightModifier::combine);
    public static final AbilityResult<FishingWeightModifier> MODIFY_FISHING_ITEM_WEIGHTS = new AbilityResult<>("modify_fishing_item_weights", FishingWeightModifier.class, FishingWeightModifier.NONE, FishingWeightModifier::combine);
    public static final AbilityResult<Float> ADD_PRESENT_EXPERIENCE_PERCENT = new AbilityResult<>("add_present_experience_percent", Float.class, 1.0f, AbilityResult::addPercentageFloats);
    public static final AbilityResult<Float> ADD_PRESENT_COINS_PERCENT = new AbilityResult<>("add_present_coins_percent", Float.class, 1.0f, AbilityResult::addPercentageFloats);

    private final String name;
    private final Class<T> type;
    private final T defaultValue;
    private final BinaryOperator<T> combiner;

    private AbilityResult(String name, Class<T> type, T defaultValue, BinaryOperator<T> combiner) {
        this.name = name;
        this.type = type;
        this.defaultValue = defaultValue;
        this.combiner = combiner;
    }

    public Class<T> type() {
        return type;
    }

    public T defaultValue() {
        return defaultValue;
    }

    public BinaryOperator<T> combiner() {
        return combiner;
    }

    @Override
    public String toString() {
        return name;
    }

    private static float addPercentageFloats(float a, float b) {
        return a + b - 1.0f;
    }
}