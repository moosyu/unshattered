package io.github.moosyu.gui.screens;

import io.github.moosyu.data.attachments.SkillTreesAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.player.skills.PerkGrids;
import io.github.moosyu.player.skills.SkillTree;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.joml.Vector2i;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.*;
import java.util.function.DoubleSupplier;

public class SkillTreeScreen extends SimpleScreen {
    private static final Identifier BAR_BACKGROUND = Identifier.withDefaultNamespace("hud/experience_bar_background");
    private static final Identifier BAR_PROGRESS = Identifier.withDefaultNamespace("hud/experience_bar_progress");
    private static final int BAR_SPRITE_LENGTH = 182;
    private static final int BAR_THICKNESS = 5;
    private static final int BAR_X = 13;
    private static final int GRID_X = 23;
    private static final int GRID_BOTTOM = 153;
    private static final int CELL = 20;
    private static final int NODE = 16;
    private static final int PAD = (CELL - NODE) / 2;
    private static final int MAX_VISIBLE_ROWS = 7;
    private static final int LINK_UNBOUGHT_COLOUR = 0xFFC6C6C6;
    private static final int LINK_BOUGHT_COLOUR = 0xFFFFE600;

    private final Identifier treeId;
    private final DoubleSupplier progress;
    private SkillTree.Perk[][] grid;
    private int scroll;

    public SkillTreeScreen(Component title, Identifier treeId) {
        this(title, treeId, () -> 0);
    }

    public SkillTreeScreen(Component title, Identifier treeId, DoubleSupplier progress) {
        super(title, 176, 166, "textures/gui/empty_screen.png");
        this.treeId = treeId;
        this.progress = progress;
    }

    @Override
    protected void init() {
        super.init();
        grid = PerkGrids.getGrid(minecraft.level, treeId);
        scroll = Math.clamp(scroll, 0, maxScroll());
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);

        int hoveredLevel = hoveredLevel(mouseX, mouseY);
        if (hoveredLevel >= 0) {
            int y = rowY(hoveredLevel);
            graphics.fill(backgroundTopLeft.x + GRID_X, y,
                    backgroundTopLeft.x + GRID_X + grid[0].length * CELL, y + CELL, 0x22FFFFFF);
        }

        int length = visibleRows() * CELL;
        int x = backgroundTopLeft.x + BAR_X;
        int bottom = backgroundTopLeft.y + GRID_BOTTOM;

        double visibleProgress = Math.clamp(progress.getAsDouble() - scroll, 0, visibleRows());
        int filled = (int) Math.round(visibleProgress * CELL);

        graphics.pose().pushMatrix();
        graphics.pose().translate(x, bottom);
        graphics.pose().rotate((float) (-Math.PI / 2));
        blitBar(graphics, BAR_BACKGROUND, length, length);
        blitBar(graphics, BAR_PROGRESS, length, filled);
        graphics.pose().popMatrix();

        for (int i = 1; i < visibleRows(); i++) {
            graphics.fill(x, bottom - i * CELL, x + BAR_THICKNESS, bottom - i * CELL + 1, 0xFF000000);
        }

        if (hoveredLevel >= 0) {
            graphics.outline(x - 1, rowY(hoveredLevel), BAR_THICKNESS + 2, CELL, 0xFFFFFFFF);
        }

        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }

        SkillTreesAttachment.TreeData treeData = player.getData(UnshatteredAttachments.PLAYER_SKILL_TREES.get()).amounts.get(treeId);
        HashMap<Identifier, Integer> purchased = treeData == null ? new HashMap<>() : treeData.purchasedPerks;

        SkillTree.Perk hovered = null;

        for (int level = scroll; level < scroll + visibleRows(); level++) {
            int row = grid.length - 1 - level;
            int y = rowY(level) + PAD;

            for (int col = 0; col < grid[row].length; col++) {
                SkillTree.Perk perk = grid[row][col];
                if (perk == null) {
                    continue;
                }

                int perkX = backgroundTopLeft.x + GRID_X + col * CELL + PAD;
                int mid = (NODE / 2) - 1;

                boolean over = mouseX >= perkX && mouseX < perkX + NODE && mouseY >= y && mouseY < y + NODE;
                if (over) {
                    hovered = perk;
                }

                graphics.fill(perkX, y, perkX + NODE, y + NODE, 0xFF373737);
                graphics.outline(perkX, y, NODE, NODE, over ? 0xFFFFFFFF : 0xFFC6C6C6);
                String[] words = perk.name().getString().split(" ");
                String result = words[0].charAt(0) + (words.length > 1 ? words[1].substring(0, 1) : "");

                graphics.centeredText(font, result.toUpperCase(Locale.ROOT), perkX + NODE / 2, y + 4, 0xFFFFFFFF);

                for (Vector2i direction : UnshatteredUtils.CARDINAL_DIRECTIONS) {
                    int dRow = direction.x;
                    int dCol = direction.y;

                    SkillTree.Perk perkOffset = linked(row + dRow, col + dCol);
                    if (perkOffset == null) {
                        continue;
                    }

                    int lineX = perkX + (dCol == 0 ? mid : dCol < 0 ? -PAD : NODE);
                    int lineY = y + (dRow == 0 ? mid : dRow < 0 ? -PAD : NODE);
                    int lineWidth = dCol == 0 ? 2 : PAD;
                    int lineHeight = dRow == 0 ? 2 : PAD;

                    // this actually only draws half and the other half is drawn by the connecting next perk node so both should be checked
                    boolean bought = purchased.containsKey(perk.identifier()) && purchased.containsKey(perkOffset.identifier());

                    graphics.fill(lineX, lineY, lineX + lineWidth, lineY + lineHeight, bought ? LINK_BOUGHT_COLOUR : LINK_UNBOUGHT_COLOUR);
                }
            }
        }

        if (hovered != null) {
            List<Component> lines = new ArrayList<>();
            lines.add(hovered.name());

            lines.add(Component.translatable("misc.unshattered.level").withStyle(ChatFormatting.GRAY).append(": " + purchased.getOrDefault(hovered.identifier(), 0) + "/" + hovered.maxLevel()));
            hovered.exclusiveOf().ifPresent(others -> others.forEach(other -> lines.add(Component.translatable("screen.unshattered.skill_tree.exclusive_with")
                    .withStyle(ChatFormatting.RED)
                    .append(" ")
                    .append(SkillTree.Perk.name(other))
            )));

            graphics.setComponentTooltipForNextFrame(font, lines, mouseX, mouseY);
        }

        if (hoveredLevel >= 0) {
            int percent = (int) (Math.clamp(progress.getAsDouble() - hoveredLevel, 0, 1) * 100);
            graphics.setComponentTooltipForNextFrame(font, List.of(
                    Component.translatable("misc.unshattered.level")
                            .append(" " + (hoveredLevel + 1)),
                    Component.literal(percent + "%").withStyle(ChatFormatting.GREEN)
            ), mouseX, mouseY);
        }
    }

    private void blitBar(GuiGraphicsExtractor graphics, Identifier sprite, int length, int amount) {
        int head = length / 2;
        int first = Math.min(amount, head);
        if (first > 0) {
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, BAR_SPRITE_LENGTH, BAR_THICKNESS,
                    0, 0, 0, 0, first, BAR_THICKNESS);
        }

        if (amount > head) {
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, BAR_SPRITE_LENGTH, BAR_THICKNESS,
                    BAR_SPRITE_LENGTH - (length - head), 0, head, 0, amount - head, BAR_THICKNESS);
        }
    }

    private SkillTree.@Nullable Perk linked(int row, int col) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length || grid[row][col] == null) {
            return null;
        }

        return grid[row][col];
    }

    private int visibleRows() {
        return Math.min(grid.length, MAX_VISIBLE_ROWS);
    }

    private int maxScroll() {
        return grid.length - visibleRows();
    }

    private int rowY(int level) {
        return backgroundTopLeft.y + GRID_BOTTOM - (level - scroll + 1) * CELL;
    }

    private int hoveredLevel(int mouseX, int mouseY) {
        int x = backgroundTopLeft.x + BAR_X;
        if (mouseX < x - 1 || mouseX > x + BAR_THICKNESS) {
            return -1;
        }

        for (int level = scroll; level < scroll + visibleRows(); level++) {
            if (mouseY >= rowY(level) && mouseY < rowY(level) + CELL) {
                return level;
            }
        }

        return -1;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        scroll = Math.clamp(scroll + (int) Math.signum(scrollY), 0, maxScroll());
        return true;
    }
}