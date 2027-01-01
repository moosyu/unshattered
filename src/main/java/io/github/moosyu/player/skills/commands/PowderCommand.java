package io.github.moosyu.player.skills.commands;

import com.mojang.brigadier.CommandDispatcher;
import io.github.moosyu.data.attachments.PlayerPowderAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public class PowderCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("powder")
                .then(Commands.literal("get")
                        .executes(context -> {
                            Player player = context.getSource().getPlayer();

                            if (player == null) {
                                context.getSource().sendFailure(Component.literal("player is null??"));
                                return 0;
                            }

                            PlayerPowderAttachment powderAttachment = player.getData(UnshatteredAttachments.PLAYER_POWDER.get());
                            powderAttachment.amounts.forEach(((type, amount) -> {
                                context.getSource().sendSystemMessage(Component.literal(type.getSerializedName() + " -> " + amount).withColor(type.colour));
                            }));

                            context.getSource().sendSystemMessage(Component.literal("output complete"));

                            return 1;
                        })
                )
        );
    }
}
