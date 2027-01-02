package io.github.moosyu.gui.components.tabs;

import io.github.moosyu.Unshattered;
import io.github.moosyu.data.attachments.PlayerPowderAttachment;
import io.github.moosyu.data.attachments.PlayerSkillTreesAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.gui.screens.SkillTreeResetConfirmationScreen;
import io.github.moosyu.gui.screens.SkillTreeScreen;
import io.github.moosyu.gui.screens.SkillsScreen;
import io.github.moosyu.player.skills.SkillTree;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class SkillTreeTabs {
    private static final UnshatteredTabs.UnshatteredTab[] NONE = new UnshatteredTabs.UnshatteredTab[0];

    private static final Map<Identifier, UnshatteredTabs.UnshatteredTab[]> TREE_TABS = Map.of(
            PlayerSkillTreesAttachment.HOTM, new UnshatteredTabs.UnshatteredTab[]{
                    new UnshatteredTabs.UnshatteredTab("hotm_tab_1",
                            TabIcon.item(Items.DIAMOND_PICKAXE),
                            () -> UnshatteredTabs.openClientScreen(() -> new SkillTreeScreen(Component.literal("Heart of the Mountain"), PlayerSkillTreesAttachment.HOTM)),
                            () -> skillTreeInfoTooltip(PlayerSkillTreesAttachment.HOTM)
                    ),
                    new UnshatteredTabs.UnshatteredTab("hotm_tab_2",
                            TabIcon.item(Items.ANVIL),
                            () -> UnshatteredTabs.openClientScreen(() -> new SkillTreeResetConfirmationScreen(PlayerSkillTreesAttachment.HOTM)),
                            Component.translatable("misc.unshattered.reset")
                    ),
                    new UnshatteredTabs.UnshatteredTab("hotm_tab_3",
                            TabIcon.item(Items.ARROW),
                            () -> UnshatteredTabs.openClientScreen(SkillsScreen::new),
                            Component.translatable("misc.unshattered.back")
                    )
            },
            PlayerSkillTreesAttachment.HOTF, new UnshatteredTabs.UnshatteredTab[]{
                    new UnshatteredTabs.UnshatteredTab("hotf_tab_1",
                            TabIcon.item(Items.DIAMOND_AXE),
                            () -> UnshatteredTabs.openClientScreen(() -> new SkillTreeScreen(Component.literal("Heart of the Forest"), PlayerSkillTreesAttachment.HOTF)),
                            () -> skillTreeInfoTooltip(PlayerSkillTreesAttachment.HOTF)
                    ),
                    new UnshatteredTabs.UnshatteredTab("hotf_tab_2",
                            TabIcon.item(Items.ANVIL),
                            () -> UnshatteredTabs.openClientScreen(() -> new SkillTreeResetConfirmationScreen(PlayerSkillTreesAttachment.HOTF)),
                            Component.translatable("misc.unshattered.reset")
                    ),
                    new UnshatteredTabs.UnshatteredTab("hotf_tab_3",
                            TabIcon.item(Items.ARROW),
                            () -> UnshatteredTabs.openClientScreen(SkillsScreen::new),
                            Component.translatable("misc.unshattered.back")
                    )
            }
    );

    public static List<Component> skillTreeInfoTooltip(Identifier treeId) {
        List<Component> lines = new ArrayList<>();
        Player player = Minecraft.getInstance().player;

        if (player != null) {
            PlayerSkillTreesAttachment skillTreesAttachment = player.getData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
            PlayerSkillTreesAttachment.TreeData treeData = skillTreesAttachment.getOrCreateTreeData(treeId);
            SkillTree skillTree = player.registryAccess().lookupOrThrow(DataPackRegistryHandler.SKILL_TREES_REGISTRY_KEY).getValue(treeId);

            if (skillTree == null) {
                Unshattered.LOGGER.error("skill tree for identifier {} doesn't exist (from skill tree tabs)", treeId);

                return lines;
            }

            lines.add(SkillTree.getSkillTreeName(treeId).withColor(skillTree.colour()));
            lines.add(Component.empty());

            lines.add(SkillTree.getTokenComponent(treeId, treeData.tokens.total() > 1).withColor(UnshatteredUtils.GRAY)
                    .append(": ")
                    .append(Component.literal(treeData.tokens.current() + " (" + treeData.tokens.total() + ") ").withColor(skillTree.colour())));

            PlayerPowderAttachment powderAttachment = player.getData(UnshatteredAttachments.PLAYER_POWDER.get());
            for (PlayerPowderAttachment.Type type : skillTree.powderTypes()) {
                lines.add(type.getComponent().withColor(UnshatteredUtils.GRAY)
                        .append(": ")
                        .append(Component.literal(String.format("%,d", powderAttachment.getCurrent(type))).withColor(type.colour))
                        .append(Component.literal(" (").withColor(type.colour))
                        .append(Component.literal(String.valueOf(powderAttachment.getTotal(type))).withColor(type.colour))
                        .append(Component.literal(")").withColor(type.colour))
                );
            }
        }

        return lines;
    }

    public static UnshatteredTabs.UnshatteredTab[] forTree(Identifier treeId) {
        return TREE_TABS.getOrDefault(treeId, NONE);
    }

    private static UnshatteredTabs.UnshatteredTab empty(String id, ItemLike icon, String key) {
        return new UnshatteredTabs.UnshatteredTab(id, TabIcon.item(icon), () -> {}, Component.translatable(key));
    }
}
