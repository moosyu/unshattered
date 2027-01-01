package io.github.moosyu.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.attachments.PlayerCurrencyAttachment;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class CoinsCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("coins")
                .then(Commands.literal("set")
                        .then(Commands.argument("amount", IntegerArgumentType.integer())
                                .executes(context -> {
                                    ServerPlayer player = context.getSource().getPlayerOrException();
                                    PlayerCurrencyAttachment coins = player.getData(UnshatteredAttachments.PLAYER_CURRENCY.get());
                                    int amount = IntegerArgumentType.getInteger(context, "amount");
                                    coins.setCoins(amount);
                                    player.syncData(UnshatteredAttachments.PLAYER_CURRENCY.get());

                                    context.getSource().sendSuccess(() -> Component.literal("coins set to " + amount), false);

                                    return 1;
                                })
                        )
                ).requires(source -> source.getEntity() instanceof Player player && player.isCreative())
                .then(Commands.literal("get").executes(context -> {
                    ServerPlayer player = context.getSource().getPlayerOrException();
                    PlayerCurrencyAttachment coins = player.getData(UnshatteredAttachments.PLAYER_CURRENCY.get());
                    context.getSource().sendSuccess(() -> Component.literal("coins are " + coins), false);

                    return 1;
                })).requires(source -> source.getEntity() instanceof Player player && player.isCreative())
        );
    }
}