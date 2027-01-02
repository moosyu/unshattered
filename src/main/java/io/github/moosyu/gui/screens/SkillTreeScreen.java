package io.github.moosyu.gui.screens;

import com.mojang.blaze3d.platform.cursor.CursorTypes;
import io.github.moosyu.data.attachments.PlayerPowderAttachment;
import io.github.moosyu.data.attachments.PlayerSkillTreesAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.drops.DropData;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.gui.components.tabs.SkillTreeTabs;
import io.github.moosyu.gui.components.tabs.TabBar;
import io.github.moosyu.gui.components.tabs.UnshatteredTabs;
import io.github.moosyu.packets.AttemptBuyPerkPacket;
import io.github.moosyu.player.skills.PerkGrids;
import io.github.moosyu.player.skills.SkillTree;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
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
    private static final int GRID_MARGIN = 13;
    private static final int CELL = 20;
    private static final int NODE = 16;
    private static final int PAD = (CELL - NODE) / 2;
    private static final int PANEL_TOP_HEIGHT = 7;
    private static final int PANEL_BOTTOM_HEIGHT = 7;
    private static final int PANEL_MIDDLE_V = 80;
    private static final int PANEL_BOTTOM_V = 159;

    private final Identifier treeId;
    private final DoubleSupplier progress;
    private final TabBar tabBar;
    private final @Nullable SkillTree skillTree;
    private SkillTree.Perk[][] grid;

    public SkillTreeScreen(Component title, Identifier treeId) {
        this(title, treeId, () -> 0);
    }

    public SkillTreeScreen(Component title, Identifier treeId, DoubleSupplier progress) {
        super(title, 176, 166, "textures/gui/empty_screen.png");
        this.treeId = treeId;
        this.progress = progress;

        UnshatteredTabs.UnshatteredTab[] tabs = SkillTreeTabs.forTree(treeId);
        UnshatteredTabs.UnshatteredTab selected = tabs.length > 0 ? tabs[0] : null;
        tabBar = new TabBar(tabs, selected, TabBar.GENERIC_OFFSET_TOP, TabBar.GENERIC_OFFSET_BOTTOM);
        Player player = getMinecraft().player;
        skillTree = player == null ? null : player.registryAccess().lookupOrThrow(DataPackRegistryHandler.SKILL_TREES_REGISTRY_KEY).getValue(treeId);
    }

    @Override
    protected void init() {
        grid = PerkGrids.getGrid(minecraft.level, treeId);
        imageHeight = grid.length * CELL + GRID_MARGIN * 2;
        super.init();
        tabBar.init(backgroundTopLeft.x, backgroundTopLeft.y, this::addRenderableWidget);
    }

    @Override
    public void extractBackground(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        extractTransparentBackground(graphics);

        int x = backgroundTopLeft.x;
        int y = backgroundTopLeft.y;
        int middleHeight = imageHeight - PANEL_TOP_HEIGHT - PANEL_BOTTOM_HEIGHT;

        graphics.blit(RenderPipelines.GUI_TEXTURED,
                texture,
                x,
                y,
                0,
                0,
                imageWidth,
                PANEL_TOP_HEIGHT,
                256,
                256
        );

        graphics.blit(RenderPipelines.GUI_TEXTURED,
                texture,
                x,
                y + PANEL_TOP_HEIGHT,
                0,
                PANEL_MIDDLE_V,
                imageWidth,
                middleHeight,
                imageWidth,
                1,
                256,
                256
        );
        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y + imageHeight - PANEL_BOTTOM_HEIGHT, 0, PANEL_BOTTOM_V, imageWidth, PANEL_BOTTOM_HEIGHT, 256, 256);
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        tabBar.displayIcons(graphics, mouseX, mouseY);

        int hoveredLevel = hoveredLevel(mouseX, mouseY);
        if (hoveredLevel >= 0) {
            int y = rowY(hoveredLevel);
            graphics.fill(backgroundTopLeft.x + GRID_X, y,
                    backgroundTopLeft.x + GRID_X + grid[0].length * CELL, y + CELL, 0x22FFFFFF);
        }

        int length = grid.length * CELL;
        int x = backgroundTopLeft.x + BAR_X;
        int bottom = backgroundTopLeft.y + imageHeight - GRID_MARGIN;

        double visibleProgress = Math.clamp(progress.getAsDouble(), 0, grid.length);
        int filled = (int) Math.round(visibleProgress * CELL);

        graphics.pose().pushMatrix();
        graphics.pose().translate(x, bottom);
        graphics.pose().rotate((float) (-Math.PI / 2));
        blitBar(graphics, BAR_BACKGROUND, length, length);
        blitBar(graphics, BAR_PROGRESS, length, filled);
        graphics.pose().popMatrix();

        for (int i = 1; i < grid.length; i++) {
            graphics.fill(x, bottom - i * CELL, x + BAR_THICKNESS, bottom - i * CELL + 1, 0xFF000000);
        }

        if (hoveredLevel >= 0) {
            graphics.outline(x - 1, rowY(hoveredLevel), BAR_THICKNESS + 2, CELL, 0xFFFFFFFF);
        }

        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }

        PlayerSkillTreesAttachment skillTreesAttachment = player.getData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
        PlayerPowderAttachment powderAttachment = player.getData(UnshatteredAttachments.PLAYER_POWDER.get());
        PlayerSkillTreesAttachment.TreeData treeData = skillTreesAttachment.getOrCreateTreeData(treeId);
        HashMap<Identifier, Integer> purchased = treeData.purchasedPerks;
        SkillTree.Perk hovered = null;

        for (int level = 0; level < grid.length; level++) {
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

                    graphics.fill(lineX, lineY, lineX + lineWidth, lineY + lineHeight, bought ? UnshatteredUtils.GOLD : UnshatteredUtils.DARK_GRAY);
                }
            }
        }

        if (hovered != null) {
            graphics.requestCursor(CursorTypes.POINTING_HAND);

            int currentLevel = purchased.getOrDefault(hovered.identifier(), 0);
            List<Component> lines = new ArrayList<>();
            MutableComponent title = hovered.name().copy();
            lines.add(title);

            lines.add(Component.translatable("misc.unshattered.level").withColor(UnshatteredUtils.GRAY).append(": ").append(Component.literal(currentLevel + "/" + hovered.maxLevel()).withColor(UnshatteredUtils.DARK_GRAY)));

            if (currentLevel < hovered.maxLevel()) {
                lines.add(Component.empty());
                lines.add(Component.translatable("misc.unshattered.cost").withColor(UnshatteredUtils.GRAY));
            }

            if (currentLevel == 0) {
                String tokenId = "skill_tree.token.name." + treeId.getNamespace() + "." + treeId.getPath() + ".token";
                int tokenColour = skillTree == null ? UnshatteredUtils.GRAY : skillTree.colour();

                title.withColor(UnshatteredUtils.RED);

                lines.add(Component.literal("1 ").withColor(tokenColour).append(Component.translatable(tokenId)));

                if (treeData.tokens.current() == 0) {
                    lines.add(Component.empty());
                    lines.add(Component.translatable("screen.unshattered.skill_tree.not_enough").withColor(UnshatteredUtils.RED).append(" ")
                            .append(Component.translatable(tokenId + "." + "plural").withColor(tokenColour))
                            .withColor(UnshatteredUtils.RED)
                            .append(Component.literal("!")).withColor(UnshatteredUtils.RED)
                    );
                } else {
                    boolean hasConnection = false;

                    for (Identifier connection : hovered.connections()) {
                        if (treeData.purchasedPerks.containsKey(connection)) {
                            hasConnection = true;
                            break;
                        }
                    }

                    // as perks at level 1 shouldnt require like level 2 perks to buy
                    if (!hasConnection && hovered.treeLevel() != 1) {
                        lines.add(Component.translatable("screen.unshattered.skill_tree.requires").withColor(UnshatteredUtils.RED)
                                .append(" ")
                                .append(ComponentUtils.formatList(hovered.connections(), Component.literal("/"), SkillTree.Perk::name))
                        );
                    }

                    int skillTreeLevel = treeData.getLevel();
                    if (hovered.treeLevel() > skillTreeLevel) {
                        lines.add(Component.translatable("screen.unshattered.skill_tree.requires").withColor(UnshatteredUtils.RED)
                                .append(" ")
                                .append(SkillTree.getSkillTreeName(treeId))
                                .append(" ")
                                .append(Component.translatable("misc.unshattered.tier").getString().toLowerCase(Locale.ROOT))
                                .append(" ")
                                .append(String.valueOf(hovered.treeLevel()))
                        );
                    }
                }

            } else if (currentLevel < hovered.maxLevel()) {
                int nextLevelPrice = hovered.levelFormula().map(formula -> formula.priceFor(currentLevel + 1)).orElse(0);
                MutableComponent powderName = PlayerPowderAttachment.Type.getComponent(hovered.type());

                title.withColor(UnshatteredUtils.YELLOW);

                lines.add(Component.literal(String.format("%,d", nextLevelPrice)).withColor(hovered.type().colour)
                        .append(" ")
                        .append(powderName)
                );

                if (powderAttachment.getCurrent(hovered.type()) < nextLevelPrice) {
                    lines.add(Component.empty());
                    lines.add(Component.translatable("screen.unshattered.skill_tree.not_enough").withColor(UnshatteredUtils.RED)
                            .append(" ")
                            .append(powderName.withColor(hovered.type().colour))
                            .append("!")
                    );
                }
            } else {
                title.withColor(UnshatteredUtils.GREEN);
            }

            hovered.exclusiveOf().ifPresent(others -> others.forEach(other -> {
                lines.add(Component.empty());

                lines.add(Component.translatable("screen.unshattered.skill_tree.exclusive_with")
                        .withColor(UnshatteredUtils.RED)
                        .append(" ")
                        .append(SkillTree.Perk.name(other))
                );
            }));

            graphics.setComponentTooltipForNextFrame(font, lines, mouseX, mouseY);
        }

        if (hoveredLevel >= 0) {
            double percent = (progress.getAsDouble() - hoveredLevel) * 100;
            Component progressComponent;
            int tierColour;

            if (percent >= 100) {
                tierColour = UnshatteredUtils.GREEN;
                progressComponent = Component.empty();
            } else if (percent >= 0) {
                tierColour = UnshatteredUtils.YELLOW;
                progressComponent = Component.translatable("misc.unshattered.progress").withColor(UnshatteredUtils.DARK_GRAY)
                        .append(": ").withColor(UnshatteredUtils.GRAY)
                        .append(Component.literal(UnshatteredUtils.ONE_DECIMAL_FORMAT.format(Math.clamp(percent, 0, 100)) + "%").withColor(UnshatteredUtils.YELLOW));
            } else {
                tierColour = UnshatteredUtils.RED;
                progressComponent = Component.empty();
            }

            List<Component> lines = new ArrayList<>();
            lines.add(Component.translatable("misc.unshattered.tier").withColor(tierColour).append(" " + (hoveredLevel + 1)));
            lines.add(Component.empty());
            if (!progressComponent.equals(Component.empty())) {
                lines.add(progressComponent);
                lines.add(Component.empty());
            }
            lines.add(Component.translatable("misc.unshattered.rewards").withColor(UnshatteredUtils.GRAY));

            if (skillTree != null && hoveredLevel < skillTree.rewards().size()) {
                SkillTree.SkillTreeReward reward = skillTree.rewards().get(hoveredLevel);
                Component rewardBase = Component.literal("+").withColor(UnshatteredUtils.DARK_GRAY);

                for (DropData dropData : reward.dropData()) {
                    Component rewardComponent = skillTree.getRewardComponent(treeId, dropData);
                    if (rewardComponent != null) {
                        lines.add(rewardBase.copy().append(rewardComponent));
                    }
                }

                for (Component extraReward : reward.extraRewards()) {
                    lines.add(rewardBase.copy().append(extraReward ));
                }
            }

            graphics.setComponentTooltipForNextFrame(font, lines, mouseX, mouseY);
        }
    }

    @Override
    public boolean mouseClicked(@NonNull MouseButtonEvent event, boolean doubleClick) {
        if (super.mouseClicked(event, doubleClick)) {
            return true;
        }

        if (event.button() == 0) {
            SkillTree.Perk perk = perkAt((int) event.x(), (int) event.y());
            if (perk != null) {
                ClientPacketDistributor.sendToServer(new AttemptBuyPerkPacket(treeId, perk));
                return true;
            }
        }

        return false;
    }

    private SkillTree.@Nullable Perk perkAt(int mouseX, int mouseY) {
        if (grid == null) {
            return null;
        }

        for (int level = 0; level < grid.length; level++) {
            int row = grid.length - 1 - level;
            int y = rowY(level) + PAD;

            for (int col = 0; col < grid[row].length; col++) {
                SkillTree.Perk perk = grid[row][col];
                if (perk == null) {
                    continue;
                }

                int perkX = backgroundTopLeft.x + GRID_X + col * CELL + PAD;
                if (mouseX >= perkX && mouseX < perkX + NODE && mouseY >= y && mouseY < y + NODE) {
                    return perk;
                }
            }
        }

        return null;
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

    private int rowY(int level) {
        return backgroundTopLeft.y + imageHeight - GRID_MARGIN - (level + 1) * CELL;
    }

    private int hoveredLevel(int mouseX, int mouseY) {
        int x = backgroundTopLeft.x + BAR_X;
        if (mouseX < x - 1 || mouseX > x + BAR_THICKNESS) {
            return -1;
        }

        for (int level = 0; level < grid.length; level++) {
            if (mouseY >= rowY(level) && mouseY < rowY(level) + CELL) {
                return level;
            }
        }

        return -1;
    }
}