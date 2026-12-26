package io.github.moosyu.commands;

import com.mojang.brigadier.CommandDispatcher;
import io.github.moosyu.gui.screens.SkillTreeScreen;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class HOTMCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("hotm")
                .executes(_ -> {
                    Minecraft.getInstance().setScreen(new SkillTreeScreen(Component.literal("Heart of the Mountain"), UnshatteredUtils.getUnshatteredIdentifier("heart_of_the_mountain")));
                    return 1;
                })
        );
    }
}