package io.github.moosyu.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.Unshattered;
import io.github.moosyu.abilities.AbilityEvent;
import io.github.moosyu.abilities.AbilityResult;
import io.github.moosyu.abilities.AbilityScope;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.ItemCount;
import io.github.moosyu.data.UnshatteredDataMaps;
import io.github.moosyu.data.attachments.*;
import io.github.moosyu.data.components.ItemCharges;
import io.github.moosyu.data.components.UnshatteredDataComponents;
import io.github.moosyu.data.drops.BlockBreakData;
import io.github.moosyu.data.drops.DropData;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.player.fishing.FishingCondition;
import io.github.moosyu.player.fishing.FishingEntry;
import io.github.moosyu.player.fishing.FishingWeightEntry;
import io.github.moosyu.data.recipes.ForgeRecipe;
import io.github.moosyu.data.recipes.ForgeRecipeInput;
import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.items.ItemType;
import io.github.moosyu.items.SackItem;
import io.github.moosyu.items.UnshatteredRarity;
import io.github.moosyu.player.skills.SkillTree;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.gui.Font;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2i;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.text.DecimalFormat;
import java.util.*;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static io.github.moosyu.Unshattered.MODID;

// generic utilities n just random stuff i use in multiple places
public final class UnshatteredUtils {
    public record AttributeGroup(Holder<Attribute> attributeHolder, AttributeModifier modifier) {}

    // text stuff
    public static DecimalFormat oneDecimalFormat = new DecimalFormat("0.#");
    public static final int BLACK = 0xFF000000;
    public static final int DARK_BLUE = 0xFF0000AA;
    public static final int DARK_GREEN = 0xFF00AA00;
    public static final int DARK_AQUA = 0xFF00AAAA;
    public static final int DARK_RED = 0xFFAA0000;
    public static final int PURPLE = 0xFFAA00AA;
    public static final int GOLD = 0xFFFFAA00;
    public static final int GRAY = 0xFFAAAAAA;
    public static final int DARK_GRAY = 0xFF555555;
    public static final int BLUE = 0xFF5555FF;
    public static final int GREEN = 0xFF55FF55;
    public static final int CYAN = 0xFF55FFFF;
    public static final int RED = 0xFFFF5555;
    public static final int MAGENTA = 0xFFFF55FF;
    public static final int YELLOW = 0xFFFFDE2F;
    public static final int WHITE = 0xFFFFFFFF;

    // usual gravity constant for stuff
    public static final double GRAVITY = 0.05;

    // for checking when the vector is "practically" 0 but not really
    public static final double VECTOR_ZERO_SIZE = 1.0E-6;

    public static final Item[] WOOL_TYPES = {
            Items.WHITE_WOOL,
            Items.ORANGE_WOOL,
            Items.MAGENTA_WOOL,
            Items.LIGHT_BLUE_WOOL,
            Items.YELLOW_WOOL,
            Items.LIME_WOOL,
            Items.PINK_WOOL,
            Items.GRAY_WOOL,
            Items.LIGHT_GRAY_WOOL,
            Items.CYAN_WOOL,
            Items.PURPLE_WOOL,
            Items.BLUE_WOOL,
            Items.BROWN_WOOL,
            Items.GREEN_WOOL,
            Items.RED_WOOL,
            Items.BLACK_WOOL
    };

    /**
     * pointless but i reckon it makes things more clear. not even sure if right is 1 i just guessed lol.
     */
    public enum MouseButton {
        LEFT(0),
        RIGHT(1);

        private final int button;

        public int getButton() {
            return button;
        }

        MouseButton(int button) {
            this.button = button;
        }
    }

    public static final Vector2i[] CARDINAL_DIRECTIONS = {
            new Vector2i(1, 0),
            new Vector2i(-1, 0),
            new Vector2i(0, 1),
            new Vector2i(0, -1)
    };

    /**
     * for tracking current amounts against lifetime amounts for spending
     */
    public record Amount(int current, int total) {
        public static final Amount ZERO = new Amount(0, 0);

        public static final Codec<Amount> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Codec.INT.fieldOf("current").forGetter(Amount::current),
                        Codec.INT.fieldOf("total").forGetter(Amount::total)
                ).apply(instance, Amount::new)
        );

        public static final StreamCodec<ByteBuf, Amount> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, Amount::current,
                ByteBufCodecs.VAR_INT, Amount::total,
                Amount::new
        );
    }

    /**
     * @param input string input to be converted to component
     * @param baseColor text colour to be used when section's colour is unspecified
     * @return parses components to work in bbcode-esque format where you can select colours with [c=...] [/c] in hexcode format as well as [i][/i] for italics, [b][/b] for bold and [p] for the player's name
     */
    public static Component parseStyledText(String input, int baseColor, String playerName) {
        MutableComponent result = Component.empty();
        Matcher matcher = Pattern.compile("\\[p]|\\[(/?)([cib])(?:=(0x[0-9A-Fa-f]{1,8}))?]").matcher(input);

        record Open(String tag, Style style) {}

        Deque<Open> stack = new ArrayDeque<>();
        Style base = Style.EMPTY.withColor(baseColor & 0xFFFFFF);
        Supplier<Style> current = () -> stack.isEmpty() ? base : stack.peek().style();
        int lastEnd = 0;

        while (matcher.find()) {
            if (matcher.start() > lastEnd) {
                result.append(Component.literal(input.substring(lastEnd, matcher.start())).withStyle(current.get()));
            }

            String match = matcher.group();

            if (match.equals("[p]")) {
                result.append(Component.literal(playerName).withStyle(current.get()));
            } else {
                boolean closing = !matcher.group(1).isEmpty();
                String tag = matcher.group(2);

                if (closing) {
                    if (!stack.isEmpty() && stack.peek().tag().equals(tag)) {
                        stack.pop();
                    } else {
                        // shows a random closing tag as plain text instead of trying to consume a random closing tag
                        result.append(Component.literal(match).withStyle(current.get()));
                    }
                } else {
                    Style style = current.get();
                    switch (tag) {
                        case "b" -> style = style.withBold(true);
                        case "i" -> style = style.withItalic(true).withColor(UnshatteredUtils.GRAY);
                        case "c" -> {
                            if (matcher.group(3) == null) {
                                result.append(Component.literal(match).withStyle(current.get()));
                                lastEnd = matcher.end();
                                continue;
                            }
                            int color = (int) (Long.parseLong(matcher.group(3).substring(2), 16) & 0xFFFFFF);
                            style = style.withColor(color);
                        }
                    }
                    stack.push(new Open(tag, style));
                }
            }

            lastEnd = matcher.end();
        }

        if (lastEnd < input.length()) {
            result.append(Component.literal(input.substring(lastEnd)).withStyle(current.get()));
        }

        return result;
    }

    /**
     * <a href="https://www.geeksforgeeks.org/dsa/converting-decimal-number-lying-between-1-to-3999-to-roman-numerals/">taken from geeksforgeeks 💋</a>
     * @param x the value to be converted to a roman numeral (has to be in the range 1-3999)
     * @return a roman numeral string
     */
    public static String convertTextToRomanNumeral(int x) {
        int[] base = {1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000};
        String[] sym = {"I", "IV", "V", "IX", "X", "XL", "L", "XC", "C", "CD", "D", "CM", "M"};

        // to store result
        StringBuilder res = new StringBuilder();

        // Loop from the right side to find
        // the largest smaller base value
        int i = base.length - 1;
        while (x > 0) {
            int div = x / base[i];
            while (div > 0) {
                res.append(sym[i]);
                div--;
            }

            // Repeat the process for remainder
            x = x % base[i];
            i--;
        }

        return res.toString();
    }

    /**
     * @param input string that may need conversion
     * @return lowercase string with spaces replaced with underscores
     */
    public static String convertToSnakeCase(String input) {
        return input.replace(" ", "_").toLowerCase();
    }

    // sounds

    /**
     * @param player the player having the sound played
     * @param soundEvent the sound event of the sound (usually taken from SoundEvents)
     * @param soundSource the source of the sound for volume settings
     * @param volume the volume of the sound
     * @param pitch the pitch of the sound
     */
    public static void playClientsideSound(Player player, SoundEvent soundEvent, SoundSource soundSource, float volume, float pitch) {
        Level level = player.level();
        if (level.isClientSide()) {
            level.playLocalSound(player.getX(), player.getY(), player.getZ(), soundEvent, soundSource, volume, pitch, false);
        }
    }

    /**
     * @param player the player having the sound played
     * @param soundEvent the sound event of the sound (usually taken from SoundEvents)
     * @param soundSource the source of the sound for volume settings
     * @param volume the volume of the sound
     */
    public static void playClientsideSound(Player player, SoundEvent soundEvent, SoundSource soundSource, float volume) {
        Level level = player.level();
        if (level.isClientSide()) {
            level.playLocalSound(player.getX(), player.getY(), player.getZ(), soundEvent, soundSource, volume, 1.0f, false);
        }
    }

    // misc

    /**
     * helper to get opacity in a more comfortable way. taken from <a href="https://stackoverflow.com/a/28483738">itemStack overflow</a>.
     * @param color hex colour without opacity set
     * @param opacity opacity, (1.0f is 100% opacity and 0.0f is 0%)
     * @return the hex colour with its opacity modified accordingly
     */
    public static int getOpacityColor(int color, float opacity) {
        return ((int)(opacity * 255) << 24) | (color & 0xFFFFFF);
    }

    /**
     * @param path identifier path
     * @return an identifier with unshattered's modid as the namespace (like withDefaultNamespace)
     */
    public static Identifier getUnshatteredIdentifier(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    /**
     * @param fortuneAmount the fortune of whatever type is being used
     * @param baseDropAmount base drop amount dropped when you break the block (usually itll be one but you never know)
     * @return amount of whatever the player should be given
     */
    public static int getItemsCount(double fortuneAmount, int baseDropAmount) {
        double prevHundred = (Math.floor(fortuneAmount / 100.0));
        int guaranteedDrops = (int) prevHundred + baseDropAmount;
        double nextHundredDiff = fortuneAmount - (prevHundred * 100);

        if (new Random().nextDouble(100.0d) < nextHundredDiff) {
            return guaranteedDrops + 1;
        } else {
            return guaranteedDrops;
        }
    }

    // dialogue

    /**
     * @param dialogueTreeIdentifier identifier probably created using {@link #getUnshatteredIdentifier(String)}
     * @param dialogueNodeName name of the node
     * @return an identifier for the dialogue node which will look something like initatior_name/dialogue_tree/node_nmae
     */
    public static Identifier createDialogueNodeIdentifier(Identifier dialogueTreeIdentifier, @NonNull String dialogueNodeName) {
        return getUnshatteredIdentifier(dialogueTreeIdentifier.getPath() + "/" +  dialogueNodeName);
    }

    // block drop methods

    /**
     * should be used always when giving an item to a player. handles stat tracking, overflows and sacks.
     * @param player player having the item added
     * @param itemStack itemstack being added to inventory
     */
    public static void addItemStackToInventory(Player player, ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return;
        }

        ((ServerPlayer) player).getStats().increment(player, Stats.ITEM_PICKED_UP.get(itemStack.getItem()), itemStack.count());

        int amountNotAddedToSack = addItemStackToSack(player, itemStack);

        if (amountNotAddedToSack > 0) {
            ItemStack newItemStack = new ItemStack(itemStack.getItem(), amountNotAddedToSack);
            if (!player.getInventory().add(newItemStack)) {
                ItemEntity drop = new ItemEntity(player.level(), player.getX(), player.getY(), player.getZ(), newItemStack);
                drop.setDeltaMovement(Vec3.ZERO);
                player.level().addFreshEntity(drop);
            }
        }
    }

    /**
     * @return remaining items not added to sack
     */
    public static int addItemStackToSack(Player player, ItemStack itemStack) {
        int remaining = itemStack.getCount();

        for (ItemStack sackItemStack : player.getData(UnshatteredAttachments.PLAYER_SACK_OF_SACKS_STORAGE.get()).getItems()) {
            if (remaining <= 0) {
                break;
            }

            if (!(sackItemStack.getItem() instanceof SackItem sackItem) || !sackItem.acceptedItems.contains(itemStack.getItem())) {
                continue;
            }

            HashMap<Holder<Item>, Integer> current = sackItemStack.get(UnshatteredDataComponents.SACK_CONTENTS.get());
            HashMap<Holder<Item>, Integer> newContents = current == null ? new HashMap<>() : new HashMap<>(current);
            int amountToAdd = Math.clamp(sackItem.sackSlotCapacity - newContents.getOrDefault(itemStack.typeHolder(), 0), 0, remaining);
            if (amountToAdd > 0) {
                newContents.merge(itemStack.typeHolder(), amountToAdd, Integer::sum);
                sackItemStack.set(UnshatteredDataComponents.SACK_CONTENTS.get(), newContents);
                remaining -= amountToAdd;
            }
        }

        return remaining;
    }

    public static void addBlockBrokenResultToInventory(Holder<Block> blockHolder, Player player, UnshatteredAttributeValue fortuneType) {
        if (player.level().isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        BlockBreakData blockBreakData = blockHolder.getData(UnshatteredDataMaps.BLOCK_BREAK_DATA);

        if (blockBreakData == null) {
            Unshattered.LOGGER.error("block broken ({}) without defined drop data.", blockHolder.getRegisteredName());
            return;
        }

        boolean rolledAboveOccasional = false;

        for (DropData blockDropData : blockBreakData.dropData()) {
            rolledAboveOccasional = blockDropData.getNonGuaranteedDrop(
                    rolledAboveOccasional,
                    serverPlayer,
                    fortuneType
            );
        }
    }

    // item requirements

    /**
     * @param player the player having their mana checked
     * @param manaCost the mana requirement to do whatever
     * @return true if the player passes false if they dont + text saying the player doesn't meet the requirement
     */
    public static boolean passesManaCheck(ServerPlayer player, int manaCost) {
        double playerManaAmount = player.getData(UnshatteredAttachments.PLAYER_STATE.get()).getStatValue(PlayerStateAttachment.Stat.MANA);
        if (playerManaAmount < manaCost) {
            player.sendSystemMessage(Component.literal("You don't have enough mana to use this " + "(" + ((int) (playerManaAmount)) + "/" + manaCost + ").").withColor(RED), true);
            return false;
        }

        return true;
    }

    /**
     * @param player the player using the item
     * @param itemCharges the item's charges
     * @param rechargeIdentifier identifier for the recharge ability to check time until expiration
     * @return true if the player passes false if they dont + text saying the player doesn't have any charges and how long they have to wait until it recharges.
     */
    public static boolean passesChargesCheck(Player player, ItemCharges itemCharges, Identifier rechargeIdentifier) {
        if (itemCharges.currentCharges() <= 0) {
            player.sendSystemMessage(
                    Component.literal("You don't have any charges left! Wait " + (((player.getData(UnshatteredAttachments.PLAYER_ABILITIES.get()).expiryTimeTicks(rechargeIdentifier) - player.level().getGameTime()) / 20) + 1) + "s.")
                            .withColor(RED));
            return false;
        }
        return true;
    }

    /**
     * @param player player having the attribute modified/checked
     * @param attribute the attribute to get instance of
     * @return an optional attribute instance of the selected attribute to modify
     */
    public static Optional<AttributeInstance> getAttributeInstance(Player player, Holder<Attribute> attribute) {
        AttributeInstance attributeInstance = player.getAttribute(attribute);
        if (attributeInstance == null) {
            Unshattered.LOGGER.error("{} is null (from getAttributeInstance)", attribute.getRegisteredName());
            return Optional.empty();
        }
        return Optional.of(attributeInstance);
    }

    public static <T extends LivingEntity> Optional<AttributeSupplier> getDefaultAttributes(T entity) {
        @SuppressWarnings("unchecked")
        EntityType<T> type = (EntityType<T>) entity.getType();
        return Optional.of(DefaultAttributes.getSupplier(type));
    }

    // enchantments

    public static int getEnchantmentLevel(ItemStack itemStack, Level level, ResourceKey<Enchantment> enchantment) {
        return itemStack.getEnchantmentLevel(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(enchantment));
    }

    // fishing

    public static double calculateTableWeight(Map<?, FishingWeightEntry> selectedMap) {
        return selectedMap.values().stream().mapToDouble(FishingWeightEntry::weight).sum();
    }

    public static <T> Map<T, FishingWeightEntry> filterFishingEntries(Map<T, FishingWeightEntry> entries, ServerPlayer player, BlockPos hookPos) {
        return entries.entrySet().stream()
                .filter(entry -> fishingRequirementsMet(entry.getValue(), player, hookPos))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));
    }

    public static boolean fishingRequirementsMet(FishingEntry entry, ServerPlayer player, BlockPos hookPos) {
        boolean metCondition = true;

        if (entry.conditions().isPresent()) {
            for (FishingCondition condition : entry.conditions().get()) {
                if (!condition.test(player.level(), hookPos)) {
                    metCondition = false;
                    break;
                }
            }
        }

        boolean metLevelRequirement;

        if (entry.fishingLevelRequirement().isPresent()) {
            PlayerSkillsAttachment playerSkillsAttachment = player.getData(UnshatteredAttachments.PLAYER_SKILLS.get());
            metLevelRequirement = playerSkillsAttachment.getLevel(playerSkillsAttachment.getExp(PlayerSkillsAttachment.Skill.FISHING)) >= entry.fishingLevelRequirement().get();
        } else {
            metLevelRequirement = true;
        }

        return metCondition && metLevelRequirement;
    }

    /**
     * @param price total price of items being bought (multiply by item count)
     */
    public static boolean canAffordCoins(int price, Player player) {
        return player.getData(UnshatteredAttachments.PLAYER_CURRENCY.get()).getCoins() >= price;
    }

    /**
     * @param purchasedItemCount the amount of items being purchased as required items is for 1
     */
    public static boolean canTradeItems(List<ItemCount> requiredItems, Player player, int purchasedItemCount) {
        for (ItemCount itemCount : requiredItems) {
            ItemStack itemCountStack = itemCount.item().asItem().getDefaultInstance();
            int totalAvailable = player.getInventory().clearOrCountMatchingItems(
                    itemStack -> ItemStack.isSameItemSameComponents(itemStack, itemCountStack),
                    0,
                    player.inventoryMenu.getCraftSlots()
            );

            if (totalAvailable < (itemCount.count() * purchasedItemCount)) {
                return false;
            }
        }
        return true;
    }

    /**
     * assumes {@link #canAffordCoins(int, Player)} was run to check whether the transaction can be made
     */
    public static void spendCoins(int price, Player player) {
        player.getData(UnshatteredAttachments.PLAYER_CURRENCY.get()).removeCoins(price);
        player.syncData(UnshatteredAttachments.PLAYER_CURRENCY);
    }

    /**
     * assumes {@link #canTradeItems(List, Player, int)} was run to check whether the transaction can be made
     */
    public static void tradeItems(List<ItemCount> requiredItems, Player player, int purchasedItemCount) {
        if (player.level().isClientSide()) {
            return;
        }

        for (ItemCount itemCount : requiredItems) {
            player.getInventory().clearOrCountMatchingItems(
                    itemStack -> ItemStack.isSameItemSameComponents(itemStack, itemCount.item().asItem().getDefaultInstance()),
                    itemCount.count() * purchasedItemCount,
                    player.inventoryMenu.getCraftSlots()
            );
        }
    }

    public static ItemType getItemType(ItemStack itemStack) {
        ItemType itemType = itemStack.typeHolder().getData(UnshatteredDataMaps.ITEM_TYPE_DATA);
        if (itemType == null) {
             return ItemType.ITEM;
        }

        return itemType;
    }

    public static UnshatteredRarity getItemRarity(ItemStack itemStack) {
        UnshatteredRarity rarity = itemStack.typeHolder().getData(UnshatteredDataMaps.ITEM_RARITY_DATA);
        if (rarity == null) {
            return UnshatteredRarity.COMMON;
        }

        return rarity;
    }

    public static int getItemSellValue(ItemStack itemStack) {
        Integer sellValue = itemStack.typeHolder().getData(UnshatteredDataMaps.ITEM_SELL_VALUE_DATA);
        if (sellValue == null) {
            return 0;
        }

        return sellValue;
    }

    /**
     * @return the fuel amount of a SINGLE item in the provided itemstack
     */
    public static int getItemFuelAmount(ItemStack itemStack) {
        Integer fuelAmount = itemStack.typeHolder().getData(UnshatteredDataMaps.ITEM_FUEL_VALUE_DATA);
        if (fuelAmount == null) {
            return 0;
        }

        return fuelAmount;
    }

    /**
     * for running clientside for an error message and then serverside to make sure no funny business went on
     */
    public static boolean canForgeItem(Player player, ForgeRecipe forgeRecipe) {
        return forgeRecipe.matches(ForgeRecipeInput.getRecipeInput(player), player.level());
    }

    public static List<Component> wrapText(Font font, Component text) {
        List<Component> tooltip = new ArrayList<>();

        for (FormattedText line : font.getSplitter().splitLines(text, 200, Style.EMPTY)) {
            MutableComponent lineComponent = Component.empty();
            line.visit((style, str) -> {
                lineComponent.append(Component.literal(str).withStyle(style));
                return Optional.empty();
            }, Style.EMPTY);
            tooltip.add(lineComponent);
        }

        return tooltip;
    }

    // intellij got really pissed off at me until i made this for whatever reason
    // what did this comment above mean why would intellij gaf if i made this or not
    public static @NonNull String getTimeDisplay(long seconds) {
        if (seconds < 60) {
            return seconds + "s";
        } else if (seconds < 3600) {
            return (seconds / 60) + "m";
        } else if (seconds < 86400) {
            return (seconds / 3600) + "h";
        } else {
            return (seconds / 86400) + "d";
        }
    }

    public static AttributeSupplier.Builder createHostileMobAttributes(double health, double damage) {
        return Monster.createMobAttributes()
                .add(Attributes.ATTACK_DAMAGE, 1.0f)
                .add(UnshatteredAttributeValue.MAX_HEALTH.holder, health)
                .add(UnshatteredAttributeValue.CURRENT_HEALTH.holder, health)
                .add(UnshatteredAttributeValue.DAMAGE.holder, damage);
    }

    public static <T extends LivingEntity> List<T> getEntitiesInCollision(ServerLevel serverLevel, Class<T> entityClass, double inflation, Vec3 position) {
        return serverLevel.getEntitiesOfClass(entityClass, UnshatteredEntities.YETI_TOSSED_TERRAIN_GROUP.get()
                .getDimensions()
                .makeBoundingBox(position).inflate(inflation)
        );
    }

    /**
     * @return the closest valid y position with a block to the position value or null if there were no valid positions
     */
    public static @Nullable Vec3 snapToGround(Level level, Entity context, Vec3 position, int snapSearchDistance) {
        // one block up which should hopefully make sure it doesn't start inside a block
        Vec3 startingPosition = position.add(0, 1, 0);
        BlockHitResult hit = level.clip(new ClipContext(startingPosition, startingPosition.add(0, -snapSearchDistance, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, context));

        return hit.getType() == HitResult.Type.MISS ? null : hit.getLocation();
    }

    public static void updateTemperature(ServerPlayer player, float amount) {
        float currentTemperature = player.getData(UnshatteredAttachments.PLAYER_TEMPERATURE.get());
        float newTemperature = currentTemperature + amount;

        try (AbilityScope scope = AbilityScope.open(player, AbilityTriggerType.PLAYER_CHANGE_TEMPERATURE, new AbilityEvent.ChangeTemperature(player, currentTemperature, newTemperature))) {
            if (scope.results.get(AbilityResult.CANCEL_EVENT)) {
                return;
            }

            player.setData(UnshatteredAttachments.PLAYER_TEMPERATURE.get(), newTemperature);
        }
    }

    /**
     * @return whether or not the purcahse failed
     */
    public static boolean tryBuyPerk(ServerPlayer player, Identifier treeId, Identifier perkId) {
        SkillTree tree = player.level().registryAccess()
                .lookupOrThrow(DataPackRegistryHandler.SKILL_TREES_REGISTRY_KEY)
                .getValue(treeId);

        if (tree == null) {
            return false;
        }

        SkillTree.Perk perk = null;
        for (SkillTree.Perk candidate : tree.perks()) {
            if (candidate.identifier().equals(perkId)) {
                perk = candidate;
                break;
            }
        }

        if (perk == null) {
            return false;
        }

        PlayerSkillTreesAttachment skillTrees = player.getData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
        PlayerSkillTreesAttachment.TreeData treeData = skillTrees.getOrCreateTreeData(treeId);
        int currentLevel = treeData.purchasedPerks.getOrDefault(perkId, 0);
        if (currentLevel >= perk.maxLevel()) {
            return false;
        }

        if (currentLevel == 0) {
            if (perk.treeLevel() > 1 && perk.connections().stream()
                    .noneMatch(id -> treeData.purchasedPerks.getOrDefault(id, 0) > 0)
            ) {
                return false;
            }
        }

        for (Map.Entry<Identifier, Integer> entry : treeData.purchasedPerks.entrySet()) {
            if (entry.getValue() <= 0 || entry.getKey().equals(perkId)) {
                continue;
            }

            if (perk.exclusiveOf().map(exclusive -> exclusive.contains(entry.getKey())).orElse(false)) {
                return false;
            }
        }

        for (SkillTree.Perk other : tree.perks()) {
            if (other.identifier().equals(perkId) || treeData.purchasedPerks.getOrDefault(other.identifier(), 0) <= 0) {
                continue;
            }

            if (other.exclusiveOf().map(exclusive -> exclusive.contains(perkId)).orElse(false)) {
                return false;
            }
        }

        if (currentLevel == 0) {
            if (treeData.tokens.current() < 1) {
                return false;
            }

            treeData.tokens = new UnshatteredUtils.Amount(treeData.tokens.current() - 1, treeData.tokens.total());
        } else {
            int price = perk.priceForLevel(currentLevel + 1);
            PlayerPowderAttachment powder = player.getData(UnshatteredAttachments.PLAYER_POWDER.get());
            if (!powder.spend(perk.type(), price)) {
                return false;
            }
            player.syncData(UnshatteredAttachments.PLAYER_POWDER.get());
        }

        treeData.purchasedPerks.put(perkId, currentLevel + 1);
        player.syncData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
        player.getData(UnshatteredAttachments.PLAYER_ABILITIES.get()).onPerksChanged(player, Set.of(perkId));
        return true;
    }
}