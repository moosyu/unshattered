package io.github.moosyu.gui.screens;

import io.github.moosyu.data.attachments.PlayerPowderAttachment;
import io.github.moosyu.data.attachments.PlayerSkillTreesAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.gui.components.tabs.SkillTreeTabs;
import io.github.moosyu.gui.components.tabs.TabBar;
import io.github.moosyu.gui.components.tabs.UnshatteredTabs;
import io.github.moosyu.packets.ResetSkillTreePacket;
import io.github.moosyu.player.skills.SkillTree;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SkillTreeResetConfirmationScreen extends SimpleScreen {
    private static final int WIDTH = 176;
    private static final int HEIGHT = 166;
    private static final int EDGE_SIZE = 7;
    private static final int OFFSET = 2;
    private static final int PADDING = EDGE_SIZE + OFFSET;
    private static final int TEXT_WIDTH = WIDTH - (PADDING * 2);
    private static final int LINE_HEIGHT = 12;
    private static final int SECTION_SPACING = 8;
    private static final int BUTTON_WIDTH = 25;
    private static final int BUTTON_HEIGHT = 12;
    private static final Component REIMBURSEMENT_PREFIX = Component.literal(" - ").withColor(UnshatteredUtils.DARK_GRAY);

    private final TabBar tabBar;
    private final @Nullable SkillTree skillTree;
    private final Identifier treeId;
    private final List<FormattedCharSequence> reimbursementLines = new ArrayList<>();

    private List<FormattedCharSequence> keepLines;
    private List<FormattedCharSequence> confirmLines;
    private int keepY;
    private int reimbursementY;
    private int confirmY;
    private PlayerSkillTreesAttachment.@Nullable TreeData treeData;

    public SkillTreeResetConfirmationScreen(Identifier treeId) {
        super(Component.translatable("screen.unshattered.skill_tree.reset_confirmation"),
                WIDTH,
                HEIGHT,
                "textures/gui/empty_screen.png"
        );

        UnshatteredTabs.UnshatteredTab[] tabs = SkillTreeTabs.forTree(treeId);
        UnshatteredTabs.UnshatteredTab selected = tabs.length > 1 ? tabs[1] : null;
        tabBar = new TabBar(tabs, selected, TabBar.GENERIC_OFFSET_TOP, TabBar.GENERIC_OFFSET_BOTTOM);
        this.treeId = treeId;
        Player player = minecraft.player;

        if (player != null) {
            PlayerSkillTreesAttachment skillTreesAttachment = player.getData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
            treeData = skillTreesAttachment.getOrCreateTreeData(treeId);
            skillTree = player.registryAccess().lookupOrThrow(DataPackRegistryHandler.SKILL_TREES_REGISTRY_KEY).getValue(treeId);

            return;
        }

        treeData = null;
        skillTree = null;
    }

    @Override
    protected void init() {
        super.init();
        tabBar.init(backgroundTopLeft.x, backgroundTopLeft.y, this::addRenderableWidget);

        Component keepText = Component.translatable("screen.unshattered.skill_tree.you_will").withColor(UnshatteredUtils.GRAY)
                .append(" ")
                .append(Component.translatable("screen.unshattered.skill_tree.keep").withColor(UnshatteredUtils.GREEN))
                .append(" ")
                .append(Component.translatable("screen.unshattered.skill_tree.experience").withColor(UnshatteredUtils.GRAY));

        keepLines = font.split(keepText, TEXT_WIDTH);
        confirmLines = font.split(Component.translatable("screen.unshattered.skill_tree.reset_confirmation_text"), TEXT_WIDTH);
        buildReimbursementLines();

        int keepHeight = keepLines.size() * LINE_HEIGHT;
        int reimbursementHeight = reimbursementLines.size() * LINE_HEIGHT;
        int reimbursementGap = reimbursementLines.isEmpty() ? 0 : SECTION_SPACING;
        int confirmHeight = confirmLines.size() * LINE_HEIGHT;
        int buttonGap = SECTION_SPACING / 2;
        int contentHeight = keepHeight
                + SECTION_SPACING
                + reimbursementHeight
                + reimbursementGap
                + confirmHeight
                + buttonGap
                + BUTTON_HEIGHT;
        keepY = backgroundTopLeft.y + (HEIGHT - contentHeight) / 2;
        reimbursementY = keepY + keepHeight + SECTION_SPACING;
        confirmY = reimbursementY + reimbursementHeight + reimbursementGap;
        int buttonY = confirmY + confirmHeight + buttonGap;

        addRenderableWidget(Button.builder(Component.translatable("misc.unshattered.yes"), _ -> ClientPacketDistributor.sendToServer(new ResetSkillTreePacket(treeId))).pos((backgroundTopLeft.x + WIDTH / 2) - (BUTTON_WIDTH / 2), buttonY).size(BUTTON_WIDTH, BUTTON_HEIGHT).build());
    }

    private void buildReimbursementLines() {
        reimbursementLines.clear();

        if (treeData == null || skillTree == null) {
            return;
        }

        List<Component> entries = new ArrayList<>();

        int usedTokens = treeData.tokens.total() - treeData.tokens.current();
        if (usedTokens > 0) {
            entries.add(REIMBURSEMENT_PREFIX.copy()
                    .append(Component.literal(usedTokens + " ").withColor(skillTree.colour())
                            .append(SkillTree.getTokenComponent(treeId, usedTokens != 1))));
        }

        for (Map.Entry<PlayerPowderAttachment.Type, Integer> entry : treeData.spentPowder.entrySet()) {
            PlayerPowderAttachment.Type powderType = entry.getKey();
            int value = entry.getValue();

            if (value > 0) {
                entries.add(REIMBURSEMENT_PREFIX.copy()
                        .append(Component.literal(String.format("%,d ", value)).withColor(powderType.colour)
                                .append(PlayerPowderAttachment.Type.getComponent(powderType))));
            }
        }

        if (entries.isEmpty()) {
            return;
        }

        Component header = Component.translatable("screen.unshattered.skill_tree.reimbursed")
                .withColor(UnshatteredUtils.GRAY)
                .append(":");

        reimbursementLines.addAll(font.split(header, TEXT_WIDTH));
        for (Component line : entries) {
            reimbursementLines.addAll(font.split(line, TEXT_WIDTH));
        }
    }

    @Override
    public void extractBackground(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(graphics, mouseX, mouseY, partialTick);

        int centerX = backgroundTopLeft.x + WIDTH / 2;

        for (int i = 0; i < keepLines.size(); i++) {
            graphics.centeredText(font, keepLines.get(i), centerX, keepY + (i * LINE_HEIGHT), UnshatteredUtils.WHITE);
        }

        for (int i = 0; i < reimbursementLines.size(); i++) {
            graphics.centeredText(font, reimbursementLines.get(i), centerX, reimbursementY + (i * LINE_HEIGHT), UnshatteredUtils.WHITE);
        }

        for (int i = 0; i < confirmLines.size(); i++) {
            graphics.centeredText(font, confirmLines.get(i), centerX, confirmY + (i * LINE_HEIGHT), UnshatteredUtils.RED);
        }
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        tabBar.displayIcons(graphics, mouseX, mouseY);
    }

    public void refresh() {
        if (minecraft.player == null) {
            return;
        }

        treeData = minecraft.player.getData(UnshatteredAttachments.PLAYER_SKILL_TREES.get()).getOrCreateTreeData(treeId);
        rebuildWidgets();
    }
}