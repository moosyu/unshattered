package io.github.moosyu.player.skills.commands;

import com.mojang.brigadier.CommandDispatcher;
import io.github.moosyu.data.attachments.PlayerSkillTreesAttachment;
import io.github.moosyu.gui.screens.SkillTreeScreen;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class HOTFCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("hotf")
                .executes(_ -> {
                    Minecraft.getInstance().setScreen(new SkillTreeScreen(Component.literal("Heart of the Forest"), PlayerSkillTreesAttachment.HOTF));
                    return 1;
                })
        );
    }
}