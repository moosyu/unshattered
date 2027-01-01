package io.github.moosyu.gui.components.tabs;

import io.github.moosyu.data.attachments.PlayerSkillTreesAttachment;
import io.github.moosyu.gui.screens.SkillTreeResetConfirmationScreen;
import io.github.moosyu.gui.screens.SkillTreeScreen;
import io.github.moosyu.gui.screens.SkillsScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.item.Items;

import java.util.Map;

public final class SkillTreeTabs {
    private static final UnshatteredTabs.UnshatteredTab[] NONE = new UnshatteredTabs.UnshatteredTab[0];

    private static final Map<Identifier, UnshatteredTabs.UnshatteredTab[]> TREE_TABS = Map.of(
            PlayerSkillTreesAttachment.HOTM, new UnshatteredTabs.UnshatteredTab[]{
                    new UnshatteredTabs.UnshatteredTab("hotm_tab_1",
                            TabIcon.item(Items.DIAMOND_PICKAXE),
                            Component.translatable("skill_tree.tabs.unshattered.hotm"),
                            () -> UnshatteredTabs.openClientScreen(() -> new SkillTreeScreen(Component.literal("Heart of the Mountain"), PlayerSkillTreesAttachment.HOTM))
                    ),
                    new UnshatteredTabs.UnshatteredTab("hotm_tab_2",
                            TabIcon.item(Items.ANVIL),
                            Component.translatable("misc.unshattered.reset"),
                            () -> UnshatteredTabs.openClientScreen(() -> new SkillTreeResetConfirmationScreen(PlayerSkillTreesAttachment.HOTM))
                    ),
                    new UnshatteredTabs.UnshatteredTab("hotm_tab_3",
                            TabIcon.item(Items.ARROW),
                            Component.translatable("misc.unshattered.back"),
                            () -> UnshatteredTabs.openClientScreen(SkillsScreen::new)
                    )
            },
            PlayerSkillTreesAttachment.HOTF, new UnshatteredTabs.UnshatteredTab[]{
                    empty("hotf_tab_1", Items.DIAMOND_AXE, "Placeholder 1"),
                    empty("hotf_tab_2", Items.OAK_SAPLING, "Placeholder 2")
            }
    );

    public static UnshatteredTabs.UnshatteredTab[] forTree(Identifier treeId) {
        return TREE_TABS.getOrDefault(treeId, NONE);
    }

    private static UnshatteredTabs.UnshatteredTab empty(String id, ItemLike icon, String key) {
        return new UnshatteredTabs.UnshatteredTab(id, TabIcon.item(icon), Component.translatable(key), () -> {});
    }
}
