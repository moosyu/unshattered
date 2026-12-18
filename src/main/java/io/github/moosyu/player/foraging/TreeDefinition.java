package io.github.moosyu.player.foraging;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashMap;

/**
 * @param maxLogs could technically be found by looping through data but that just feels wrong
 */
public record TreeDefinition(ResourceKey<Level> dimension, HashMap<BlockPos, BlockState> data, int maxLogs, TreeType treeType) {
    public record Entry(BlockPos blockPos, BlockState blockState) {
        static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        BlockPos.CODEC.fieldOf("block_pos").forGetter(Entry::blockPos),
                        BlockState.CODEC.fieldOf("block_state").forGetter(Entry::blockState)
                ).apply(instance, Entry::new)
        );
    }

    // types get weird when this in inlined
    public static final Codec<HashMap<BlockPos, BlockState>> MAP_CODEC = Entry.CODEC.listOf().xmap(
            list -> {
                HashMap<BlockPos, BlockState> map = new HashMap<>();
                for (Entry entry : list) {
                    map.put(entry.blockPos(), entry.blockState());
                }
                return map;
            },
            map -> map.entrySet().stream()
                    .map(entry -> new Entry(entry.getKey(), entry.getValue()))
                    .toList()
    );

    public static final Codec<TreeDefinition> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Level.RESOURCE_KEY_CODEC.fieldOf("dimension").forGetter(TreeDefinition::dimension),
                    MAP_CODEC.fieldOf("block_state").forGetter(TreeDefinition::data),
                    Codec.INT.fieldOf("max_logs").forGetter(TreeDefinition::maxLogs),
                    TreeType.CODEC.fieldOf("tree_type").forGetter(TreeDefinition::treeType)
            ).apply(instance, TreeDefinition::new)
    );
}