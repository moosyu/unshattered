package io.github.moosyu.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import io.github.moosyu.player.skills.PerkGrids;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class SkillsCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("skills")
                .then(Commands.literal("tree")
                        .then(Commands.literal("build")
                                .then(Commands.argument("identifier", StringArgumentType.word())
                                        .executes(context -> {
                                            PerkGrids.build(context.getSource().getLevel(), UnshatteredUtils.getUnshatteredIdentifier(StringArgumentType.getString(context, "identifier")));
                                            return 1;
                                        })
                                )
                        )
                )
        );
    }
}
