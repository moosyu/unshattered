package io.github.moosyu.commands.handlers;

import io.github.moosyu.player.skills.commands.HOTFCommand;
import io.github.moosyu.player.skills.commands.HOTMCommand;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;

import static io.github.moosyu.Unshattered.MODID;

@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class ClientCommandsHandler {
    @SubscribeEvent
    public static void onRegisterCommands(RegisterClientCommandsEvent event) {
        HOTMCommand.register(event.getDispatcher());
        HOTFCommand.register(event.getDispatcher());
    }
}
