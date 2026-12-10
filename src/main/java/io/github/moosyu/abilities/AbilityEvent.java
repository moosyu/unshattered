package io.github.moosyu.abilities;

import io.github.moosyu.entities.decoration.present.PresentTypes;
import io.github.moosyu.items.ItemType;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public sealed interface AbilityEvent {
    Player player();

    record BlockBreak(Player player, BlockState state, ItemStack tool, int brokenCount) implements AbilityEvent {}
    record DealDamage(ServerPlayer player, LivingEntity target, double amount, ItemType itemType) implements AbilityEvent {}
    record TakeDamage(ServerPlayer player, DamageSource source, double amount) implements AbilityEvent {}
    record ItemUse(Player player, ItemStack itemStack) implements AbilityEvent {}
    record Present(Player player, PresentTypes.PresentType type) implements AbilityEvent {}
    record StartedSneaking(ServerPlayer player) implements AbilityEvent {}
    record Passive(Player player) implements AbilityEvent {}
    record EntityDeath(ServerPlayer player, LivingEntity target) implements AbilityEvent {}
    record TakeKnockback(ServerPlayer player) implements AbilityEvent {}
    record UseAmmo(ServerPlayer player, ItemStack weapon, ItemStack projectile) implements AbilityEvent {}
    record Fish(ServerPlayer player, FishingHook fishingHook) implements AbilityEvent {}
    record Tooltip(Player player) implements AbilityEvent {}
    /**
     * @param newTemperature what the temperature will be if the event isn't cancelled
     */
    record ChangeTemperature(ServerPlayer player, float temperature, float newTemperature) implements AbilityEvent {}
}