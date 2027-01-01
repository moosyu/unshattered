package io.github.moosyu.player.skills.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import io.github.moosyu.data.attachments.PlayerSkillTreesAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.IdentifierArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public class TokensCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("tokens")
                .then(Commands.literal("set")
                        .then(Commands.argument("identifier", IdentifierArgument.id())
                                .then(Commands.argument("amount", IntegerArgumentType.integer(0))
                                        .executes(context -> {
                                            Player player = context.getSource().getPlayer();

                                            if (player == null) {
                                                context.getSource().sendFailure(Component.literal("player is null??"));
                                                return 0;
                                            }

                                            PlayerSkillTreesAttachment skillTrees = player.getData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
                                            Identifier treeId = IdentifierArgument.getId(context, "identifier");
                                            PlayerSkillTreesAttachment.TreeData treeData = skillTrees.getOrCreateTreeData(treeId);

                                            int amount = IntegerArgumentType.getInteger(context, "amount");
                                            skillTrees.amounts.put(treeId, new PlayerSkillTreesAttachment.TreeData(treeData.experience, new UnshatteredUtils.Amount(amount, amount), treeData.purchasedPerks));
                                            player.syncData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
                                            context.getSource().sendSuccess(() -> Component.literal("tokens set to " + amount), false);
                                            return 1;
                                        })
                                )
                        )
                )
        );
    }
}
