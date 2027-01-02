package io.github.moosyu.gui.components.tabs;

import io.github.moosyu.gui.screens.SkillsScreen;
import io.github.moosyu.gui.screens.StatsScreen;
import io.github.moosyu.packets.OpenCraftingPacket;
import io.github.moosyu.packets.OpenSackOfSacksPacket;
import io.github.moosyu.packets.OpenStoragePacket;
import io.github.moosyu.packets.OpenTalismanBagPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import java.util.List;
import java.util.function.Supplier;

public class UnshatteredTabs {
    public record UnshatteredTab(String id, TabIcon icon, Runnable onClick, Supplier<List<Component>> tooltip) {
        public UnshatteredTab(String id, TabIcon icon, Runnable onClick, Component... lines) {
            this(id, icon, onClick, () -> List.of(lines));
        }
    }

    public static final UnshatteredTab INVENTORY = new UnshatteredTab("inventory",
            TabIcon.item(Items.IRON_CHESTPLATE),
            () -> {
                Minecraft minecraft = Minecraft.getInstance();
                if (minecraft.player != null) {
                    closeContainerKeepScreen();
                    minecraft.setScreen(new InventoryScreen(minecraft.player));
                }},
            Component.translatable("container.inventory")
    );

    public static final UnshatteredTab CRAFTING = new UnshatteredTab("crafting",
            TabIcon.item(Items.CRAFTING_TABLE),
            () -> {
                closeContainerKeepScreen();
                ClientPacketDistributor.sendToServer(new OpenCraftingPacket());
                },
            Component.translatable("container.unshattered.crafting")
    );

    public static final UnshatteredTab STORAGE = new UnshatteredTab("storage",
            TabIcon.item(Items.CHEST),
            () -> {
                closeContainerKeepScreen();
                ClientPacketDistributor.sendToServer(new OpenStoragePacket());
                },
            Component.translatable("container.unshattered.storage")
    );

    public static final UnshatteredTab TALISMAN_BAG = new UnshatteredTab("talisman_bag",
            TabIcon.item(Items.ENDER_CHEST),
            () -> {
                closeContainerKeepScreen();
                ClientPacketDistributor.sendToServer(new OpenTalismanBagPacket());
                },
            Component.translatable("container.unshattered.talisman_bag")
    );

    public static final UnshatteredTab STATS = new UnshatteredTab("stats",
            TabIcon.item(Items.BOOK),
            () -> openClientScreen(StatsScreen::new),
            Component.translatable("screen.unshattered.stats")
    );

    public static final UnshatteredTab SKILLS = new UnshatteredTab("skills",
            TabIcon.item(Items.ENCHANTED_BOOK),
            () -> openClientScreen(SkillsScreen::new),
            Component.translatable("screen.unshattered.skills")
    );

    public static final UnshatteredTab PETS = new UnshatteredTab("pets",
            TabIcon.item(Items.BONE),
            () -> {},
            Component.translatable("screen.unshattered.pets")
    );

    public static final UnshatteredTab QUESTS = new UnshatteredTab("quests",
            TabIcon.item(Items.WRITTEN_BOOK),
            () -> {},
            Component.translatable("screen.unshattered.quests")
    );

    public static final UnshatteredTab SACK_OF_SACKS = new UnshatteredTab("sack_of_sacks",
            TabIcon.item(Items.BUNDLE),
            () -> {
                closeContainerKeepScreen();
                ClientPacketDistributor.sendToServer(new OpenSackOfSacksPacket());
                },
            Component.translatable("screen.unshattered.sack_of_sacks")
    );

    public static final UnshatteredTab[] ALL = {INVENTORY, CRAFTING, STORAGE, TALISMAN_BAG, STATS, SKILLS, PETS, QUESTS, SACK_OF_SACKS};

    /**
     * needs to be called after super.extractBackground
     */
    public static void openClientScreen(Supplier<Screen> screen) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null) {
            minecraft.setScreen(screen.get());
        }
    }

    public static void closeContainerKeepScreen() {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }

        if (player.containerMenu != player.inventoryMenu) {
            AbstractContainerMenu oldMenu = player.containerMenu;
            // so the cursor doesnt reset
            player.connection.send(new ServerboundContainerClosePacket(oldMenu.containerId));
            // the inventory menu doesnt seem to update on the clientside so this (should) fix that
            player.inventoryMenu.setCarried(oldMenu.getCarried());
            player.containerMenu = player.inventoryMenu;
        }
    }
}
