package io.github.moosyu.player.damage;

import io.github.moosyu.Unshattered;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class UnshatteredMobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, Unshattered.MODID);

    public static final DeferredHolder<MobEffect, UnshatteredDamageEffect> SEA_SPIRITS = MOB_EFFECTS.register("unshattered_mob_effect", () -> new UnshatteredDamageEffect(12.5f));
}
