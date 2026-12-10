package io.github.moosyu.player.damage;

import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class UnshatteredDamageEffect extends InstantenousMobEffect {
    public static final ResourceKey<DamageType> UNSHATTERED_DAMAGE_EFFECT_DAMAGE_TYPE = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("unshattered_damage_effect"));

    private final double damage;

    public UnshatteredDamageEffect(double damage) {
        super(MobEffectCategory.HARMFUL, 0xFFFFFFFF);

        this.damage = damage;
    }

    @Override
    public void applyInstantenousEffect(@NonNull ServerLevel level, @Nullable Entity source, @Nullable Entity owner, LivingEntity target, int amplifier, double scale) {
        target.hurtServer(level, new UnshatteredDamageSource(level.registryAccess()
                .lookupOrThrow(Registries.DAMAGE_TYPE)
                .getOrThrow(UNSHATTERED_DAMAGE_EFFECT_DAMAGE_TYPE),
                source,
                owner,
                damage,
                false),
                1.0f
        );
    }
}