package io.github.moosyu.player.foraging;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import io.github.moosyu.data.UnshatteredDataMaps;
import io.github.moosyu.data.datagen.UnshatteredBlockTagsProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.*;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Collectors;

public class TreeCommand {
    private static final int MAX_SEARCH_DISTANCE = 2;
    private static final int MAX_SEARCHED_POSITIONS = 50000;

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("tree")
                .then(Commands.literal("register")
                        .executes(context -> registerTree(context, null))
                        .then(Commands.argument("from", BlockPosArgument.blockPos())
                                .then(Commands.argument("to", BlockPosArgument.blockPos())
                                        .executes(context -> registerTree(context, BoundingBox.fromCorners(
                                                BlockPosArgument.getBlockPos(context, "from"),
                                                BlockPosArgument.getBlockPos(context, "to")
                                        )))
                                )
                        )
                ).then(Commands.literal("get")
                        .executes(context -> {
                            CommandSourceStack source = context.getSource();
                            ServerPlayer player = context.getSource().getPlayer();
                            ServerLevel level = context.getSource().getLevel();

                            if (player == null) {
                                return 0;
                            }

                            if (TreeIndex.treeIndex == null) {
                                source.sendFailure(Component.literal("tree index is null"));
                                return 0;
                            }

                            HitResult hit = player.pick(player.getAttributeValue(Attributes.BLOCK_INTERACTION_RANGE), 0.0f, false);

                            if (!(hit instanceof BlockHitResult blockHit) || blockHit.getType() != HitResult.Type.BLOCK) {
                                source.sendFailure(Component.literal("you aren't looking at a block"));
                                return 0;
                            }

                            BlockPos hitBlockPos = blockHit.getBlockPos();

                            TreeIndex.TreeData treeData = TreeIndex.treeIndex.lookup(level.dimension(), hitBlockPos);
                            source.sendSuccess(() -> Component.literal(treeData == null ? "the block being looked at (" + hitBlockPos + ") isn't part of a tree" : treeData.id().toString()), false);

                            return 1;
                        }))
        );
    }

    private static int registerTree(CommandContext<CommandSourceStack> context, @Nullable BoundingBox bounds) {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = source.getPlayer();

        if (player == null) {
            return 0;
        }

        ServerLevel level = player.level();
        HitResult hit = player.pick(player.getAttributeValue(Attributes.BLOCK_INTERACTION_RANGE), 0.0f, false);

        if (!(hit instanceof BlockHitResult blockHit) || blockHit.getType() != HitResult.Type.BLOCK) {
            source.sendFailure(Component.literal("tree register failed, look at a log"));
            return 0;
        }

        BlockPos start = blockHit.getBlockPos();
        BlockState startBlockState = level.getBlockState(start);

        if (!startBlockState.is(BlockTags.LOGS)) {
            source.sendFailure(Component.literal("tree register failed, look at a log"));
            return 0;
        }

        if (bounds != null && !bounds.isInside(start)) {
            source.sendFailure(Component.literal("tree register failed, the block you are looking at is outside the given bounds"));
            return 0;
        }

        int maxLogs = 0;
        HashMap<BlockPos, BlockState> data = new HashMap<>();
        Map<BlockPos, Integer> bestDistance = new HashMap<>();
        Queue<QueuedPosition> queue = new ArrayDeque<>();

        bestDistance.put(start, 0);
        queue.add(new QueuedPosition(start, 0));

        while (!queue.isEmpty()) {
            QueuedPosition current = queue.poll();

            // a shorter path to this position was found after this entry was queued so its stale
            if (current.distance > bestDistance.get(current.blockPos)) {
                continue;
            }

            TreePositionType positionType = getPositionType(level, current.blockPos);

            if (positionType != TreePositionType.NONE) {
                data.put(current.blockPos, level.getBlockState(current.blockPos));
                if (positionType == TreePositionType.LOG) {
                    maxLogs++;
                }
            }

            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    for (int z = -1; z <= 1; z++) {
                        // centre
                        if (x == 0 && y == 0 && z == 0) {
                            continue;
                        }

                        BlockPos candidate = current.blockPos.offset(x, y, z);

                        if (bounds != null && !bounds.isInside(candidate)) {
                            continue;
                        }

                        if (!level.isLoaded(candidate)) {
                            continue;
                        }

                        int candidateDistance;
                        if (getPositionType(level, candidate) == TreePositionType.NONE) {
                            candidateDistance = current.distance + 1;
                            if (candidateDistance > MAX_SEARCH_DISTANCE) {
                                continue;
                            }
                        } else {
                            candidateDistance = 0;
                        }

                        if (candidateDistance < bestDistance.getOrDefault(candidate, Integer.MAX_VALUE)) {
                            bestDistance.put(candidate, candidateDistance);
                            queue.add(new QueuedPosition(candidate, candidateDistance));
                        }
                    }
                }
            }

            if (bestDistance.size() > MAX_SEARCHED_POSITIONS) {
                source.sendFailure(Component.literal("tree register failed, search area too large, set bounds with /tree register <from> <to>"));
                return 0;
            }
        }

        String treeTypeText;
        TreeType treeType = startBlockState.getData(UnshatteredDataMaps.TREE_TYPE_DATA);
        if (treeType != null) {
            treeTypeText = "TreeType." + treeType.name();
        } else {
            treeTypeText = "TreeType.MISSING /* fill in manually */";
            source.sendSystemMessage(Component.literal("warning: no tree type data found for the viewed log, fill in tree_type manually").withStyle(ChatFormatting.YELLOW));
        }

        String text = "new TreeDefinition(" + dimensionToString(level) + ", new HashMap<>(Map.ofEntries(\n"
                + data.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> "        Map.entry(new BlockPos(" + entry.getKey().getX() + ", " + entry.getKey().getY() + ", " + entry.getKey().getZ() + "), "
                        + blockStateToString(entry.getValue()) + ")")
                .collect(Collectors.joining(",\n"))
                + "\n)), " + maxLogs + ", " + treeTypeText + "),";

        Component message = Component.literal("registered tree (" + data.size() + " blocks), click to copy")
                .withStyle(Style.EMPTY
                        .withUnderlined(true)
                        .withClickEvent(new ClickEvent.CopyToClipboard(text))
                        .withHoverEvent(new HoverEvent.ShowText(Component.literal("click to copy")))
                );

        source.sendSuccess(() -> message, false);

        return 1;
    }

    public static TreePositionType getPositionType(ServerLevel level, BlockPos blockPos) {
        BlockState blockState = level.getBlockState(blockPos);

        if (blockState.is(BlockTags.LOGS)) {
            return TreePositionType.LOG;
        } else if (blockState.is(UnshatteredBlockTagsProvider.FOLIAGE)) {
            return TreePositionType.FOLIAGE;
        } else {
            return TreePositionType.NONE;
        }
    }

    private static String dimensionToString(ServerLevel level) {
        ResourceKey<Level> dimension = level.dimension();

        if (dimension == Level.OVERWORLD) {
            return "Level.OVERWORLD";
        } else if (dimension == Level.NETHER) {
            return "Level.NETHER";
        } else if (dimension == Level.END) {
            return "Level.END";
        }

        return "/* " + dimension + " */";
    }

    private static String blockStateToString(BlockState state) {
        Block block = state.getBlock();
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        BlockState defaultState = block.defaultBlockState();

        StringBuilder builder = new StringBuilder();

        if (id.getNamespace().equals("minecraft")) {
            builder.append("Blocks.").append(id.getPath().toUpperCase(Locale.ROOT));
        } else {
            builder.append("BuiltInRegistries.BLOCK.getValue(UnshatteredUtils.getUnshatteredIdentifier(\"").append(id.getPath()).append("\"))");
        }

        builder.append(".defaultBlockState()");

        for (Property<?> property : state.getProperties()) {
            Object value = state.getValue(property);

            if (value.equals(defaultState.getValue(property))) {
                continue;
            }

            builder.append(".setValue(")
                    .append(propertyToString(property))
                    .append(", ")
                    .append(propertyValueToString(value))
                    .append(")");
        }

        return builder.toString();
    }

    private static String propertyToString(Property<?> property) {
        for (Field field : BlockStateProperties.class.getFields()) {
            try {
                if (property.equals(field.get(null))) {
                    return "BlockStateProperties." + field.getName();
                }
            } catch (IllegalAccessException ignored) {
            }
        }

        return "/* unknown property: " + property.getName() + " */ null";
    }

    private static String propertyValueToString(Object value) {
        if (value instanceof Enum<?> enumValue) {
            Class<?> enumClass = enumValue.getDeclaringClass();
            String className = enumClass.getCanonicalName().substring(enumClass.getPackageName().length() + 1);
            return className + "." + enumValue.name();
        }

        return value.toString();
    }
    record QueuedPosition(BlockPos blockPos, int distance) {}
}