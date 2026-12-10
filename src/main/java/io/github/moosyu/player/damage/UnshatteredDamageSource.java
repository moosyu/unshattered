package io.github.moosyu.player.damage;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import javax.annotation.Nullable;

/**
 * should be used specifically for damaging players, connecting in {@link io.github.moosyu.events.LivingDamageHandler}
 */
public class UnshatteredDamageSource extends DamageSource {
    private final double damage;
    private final boolean overrideInvulnerability;

    public UnshatteredDamageSource(Holder<DamageType> type, @Nullable Entity directEntity, @Nullable Entity causingEntity, double damage, boolean overrideInvulnerability) {
        super(type, directEntity, causingEntity);
        this.damage = damage;
        this.overrideInvulnerability = overrideInvulnerability;
    }

    public double getDamage() {
        return damage;
    }

    public boolean shouldOverrideInvulnerability() {
        return overrideInvulnerability;
    }

    public static void damagePlayer(Player player, ServerLevel level, ResourceKey<DamageType> damageType, double damageAmount) {
        damagePlayer(player, level, damageType, damageAmount, null, player);
    }

    public static void damagePlayer(Player player, ServerLevel level, ResourceKey<DamageType> damageType, double damageAmount, @Nullable Entity directEntity, @Nullable Entity causingEntity) {
        UnshatteredDamageSource source = new UnshatteredDamageSource(player.registryAccess()
                .lookupOrThrow(Registries.DAMAGE_TYPE)
                .getOrThrow(damageType),
                directEntity,
                causingEntity,
                damageAmount,
                true
        );

        // 1 is just a placeholder to make sure damage is actually simulated
        player.hurtServer(level, source, 1.0f);
    }
}