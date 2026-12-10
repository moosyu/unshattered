package io.github.moosyu.player.foraging;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.github.moosyu.Unshattered.LOGGER;

public class TreeIndex {
    public static @Nullable TreeIndex treeIndex = null;

    public record TreeData(Identifier id, TreeDefinition definition, BlockState block) {}
    private record Entry(Identifier id, TreeDefinition definition) {}

    private final Map<ResourceKey<Level>, Long2IntOpenHashMap> byDimension = new HashMap<>();
    private final List<Entry> trees = new ArrayList<>();
    private final Map<Identifier, TreeDefinition> byId = new HashMap<>();

    public static TreeIndex create(Registry<TreeDefinition> registry) {
        TreeIndex index = new TreeIndex();
        registry.entrySet().forEach(entry -> {
            Identifier id = entry.getKey().identifier();
            TreeDefinition definition = entry.getValue();

            int treeId = index.trees.size();
            index.trees.add(new Entry(id, definition));
            index.byId.put(id, definition);

            Long2IntOpenHashMap map = index.byDimension.computeIfAbsent(definition.dimension(), _ -> {
                Long2IntOpenHashMap newMap = new Long2IntOpenHashMap();
                newMap.defaultReturnValue(-1);
                return newMap;
            });

            for (BlockPos pos : definition.data().keySet()) {
                int previous = map.put(pos.asLong(), treeId);
                if (previous != -1 && previous != treeId) {
                    LOGGER.warn("{} overlaps with {} at {}", id, index.trees.get(previous).id(), pos);
                }
            }
        });

        return index;
    }

    public @Nullable TreeData lookup(ResourceKey<Level> dimension, BlockPos pos) {
        Long2IntOpenHashMap map = byDimension.get(dimension);
        if (map == null) {
            return null;
        }

        int i = map.get(pos.asLong());
        if (i == -1) {
            return null;
        }

        Entry entry = trees.get(i);
        return new TreeData(entry.id(), entry.definition(), entry.definition().data().get(pos));
    }

    public @Nullable TreeDefinition get(Identifier id) { return byId.get(id); }
}