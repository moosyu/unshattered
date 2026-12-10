package io.github.moosyu.abilities.data;

import io.github.moosyu.Unshattered;
import io.github.moosyu.abilities.*;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.attachments.PlayerStateAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.data.components.ItemCharges;
import io.github.moosyu.data.components.UnshatteredDataComponents;
import io.github.moosyu.packets.ZombieSwordEffectsPacket;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.function.Supplier;

public class InstantHeal extends ActiveAbility {
    private final int healAmount;

    public InstantHeal(ItemAbility data, int healAmount) {
        super(data);
        this.healAmount = healAmount;
    }

    @Override
    protected boolean canActivate(AbilityCall call) {
        if (!(call.event() instanceof AbilityEvent.ItemUse(Player player, ItemStack itemStack))) {
            return false;
        }

        ItemCharges charges = itemStack.get(UnshatteredDataComponents.CHARGES.get());
        if (player.getAttribute(UnshatteredAttributeValue.MAX_HEALTH.holder) == null || charges == null) {
            Unshattered.LOGGER.error("max health attribute or charges missing (from {})", id());
            return false;
        }

        return player.isCreative() || UnshatteredUtils.passesChargesCheck(player, charges, id());
    }

    @Override
    protected void onActivate(AbilityCall call, boolean refreshing) {
        if (!(call.event() instanceof AbilityEvent.ItemUse(Player player, ItemStack itemStack)) || !(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        if (!player.isCreative()) {
            ItemCharges charges = itemStack.get(UnshatteredDataComponents.CHARGES.get());
            if (charges != null) {
                itemStack.set(UnshatteredDataComponents.CHARGES.get(), charges.decrementCharges());
            }
        }

        double maxHealth = player.getAttributeValue(UnshatteredAttributeValue.MAX_HEALTH.holder);
        player.getData(UnshatteredAttachments.PLAYER_STATE.get())
                .increaseStatValue(PlayerStateAttachment.Stat.HEALTH, healAmount + maxHealth * 0.05, player);

        PacketDistributor.sendToPlayer(serverPlayer, new ZombieSwordEffectsPacket());
    }

    @Override
    protected long effectDuration(AbilityCall call) {
        if (call.player().isCreative() || !(call.event() instanceof AbilityEvent.ItemUse event)) {
            return 0;
        }

        ItemCharges charges = event.itemStack().get(UnshatteredDataComponents.CHARGES.get());
        return charges == null ? 0 : charges.rechargeTime();
    }

    @Override
    protected boolean canStartEffect(boolean refreshing) {
        return !refreshing;
    }

    @Override
    protected void onFinish(AbilityCall call) {
        ItemStack itemStack = call.source();
        if (itemStack == null) {
            return;
        }

        ItemCharges charges = itemStack.get(UnshatteredDataComponents.CHARGES.get());
        if (charges != null) {
            itemStack.set(UnshatteredDataComponents.CHARGES.get(), charges.incrementCharges());
        }
    }
}