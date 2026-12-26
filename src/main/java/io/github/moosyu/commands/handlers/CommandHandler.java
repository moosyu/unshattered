package io.github.moosyu.commands.handlers;

import io.github.moosyu.commands.*;
import io.github.moosyu.player.foraging.TreeCommand;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import static io.github.moosyu.Unshattered.MODID;

@EventBusSubscriber(modid = MODID)
public class CommandHandler {
    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CoinsCommand.register(event.getDispatcher());
        FlagsCommand.register(event.getDispatcher());
        TreeCommand.register(event.getDispatcher());
        SkillsCommand.register(event.getDispatcher());
    }
}