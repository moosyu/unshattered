package io.github.moosyu.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import io.github.moosyu.data.attachments.PlayerFlagsAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class FlagsCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("flags")
                .then(Commands.literal("add")
                        .then(Commands.argument("flag", StringArgumentType.word())
                                .executes(context -> {
                                    ServerPlayer player = context.getSource().getPlayer();
                                    if (player == null) {
                                        return 0;
                                    }

                                    PlayerFlagsAttachment attachment = player.getData(UnshatteredAttachments.PLAYER_FLAGS.get());
                                    String flagName = StringArgumentType.getString(context, "flag");
                                    attachment.addFlag(UnshatteredUtils.getUnshatteredIdentifier(flagName));
                                    context.getSource().sendSuccess(() -> Component.literal("added flag \"" + flagName + "\""), false);

                                    return 1;
                                })
                        )
                ).requires(source -> source.getEntity() instanceof Player player && player.isCreative())
                .then(Commands.literal("remove")
                        .then(Commands.argument("flag", StringArgumentType.word())
                                .executes(context -> {
                                    ServerPlayer player = context.getSource().getPlayer();
                                    if (player == null) {
                                        return 0;
                                    }

                                    PlayerFlagsAttachment attachment = player.getData(UnshatteredAttachments.PLAYER_FLAGS.get());
                                    String flagName = StringArgumentType.getString(context, "flag");
                                    attachment.removeFlag(UnshatteredUtils.getUnshatteredIdentifier(flagName));
                                    context.getSource().sendSuccess(() -> Component.literal("removed flag \"" + flagName + "\""), false);

                                    return 1;
                                })
                        )
                ).requires(source -> source.getEntity() instanceof Player player && player.isCreative())
                .then(Commands.literal("reset")
                        .executes(context -> {
                            ServerPlayer player = context.getSource().getPlayer();
                            if (player == null) {
                                return 0;
                            }

                            PlayerFlagsAttachment attachment = player.getData(UnshatteredAttachments.PLAYER_FLAGS.get());
                            attachment.resetFlags(player);
                            context.getSource().sendSuccess(() -> Component.literal("reset dialogue flags!"), false);

                            return 1;
                        })
                ).requires(source -> source.getEntity() instanceof Player player && player.isCreative())
                .then(Commands.literal("get")
                        .executes(context -> {
                            ServerPlayer player = context.getSource().getPlayer();
                            if (player == null) {
                                return 0;
                            }

                            PlayerFlagsAttachment attachment = player.getData(UnshatteredAttachments.PLAYER_FLAGS.get());
                            attachment.getFlags().forEach(flag -> context.getSource().sendSystemMessage(Component.literal(flag.toString())));

                            context.getSource().sendSuccess(() -> Component.literal("flags outputted!"), false);

                            return 1;
                        })
                ).requires(source -> source.getEntity() instanceof Player player && player.isCreative())
        );
    }
}