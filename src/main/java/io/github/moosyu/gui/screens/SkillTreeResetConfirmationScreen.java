package io.github.moosyu.gui.screens;

import io.github.moosyu.gui.components.tabs.SkillTreeTabs;
import io.github.moosyu.gui.components.tabs.TabBar;
import io.github.moosyu.gui.components.tabs.UnshatteredTabs;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public class SkillTreeResetConfirmationScreen extends SimpleScreen{
    private final TabBar tabBar;

    public SkillTreeResetConfirmationScreen(Component title, Identifier treeId) {
        super(title, 176, 166, "textures/gui/empty_screen.png");

        UnshatteredTabs.UnshatteredTab[] tabs = SkillTreeTabs.forTree(treeId);
        UnshatteredTabs.UnshatteredTab selected = tabs.length > 0 ? tabs[1] : null;
        tabBar = new TabBar(tabs, selected, TabBar.GENERIC_OFFSET_TOP, TabBar.GENERIC_OFFSET_BOTTOM);
    }

    @Override
    protected void init() {
        super.init();
        tabBar.init(backgroundTopLeft.x, backgroundTopLeft.y, this::addRenderableWidget);
    }

    @Override
    public void extractBackground(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(graphics, mouseX, mouseY, partialTick);

        graphics.text(minecraft.font,
                Component.translatable("screen.unshattered.skill_tree.reset_confirmation"),
                1,
                1,
                UnshatteredUtils.RED,
                true
        );
    }
}
