package io.github.moosyu.player.foraging;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashMap;

public record TreeDefinition(ResourceKey<Level> dimension, HashMap<BlockPos, BlockState> data, TreeType treeType) {
    private record Entry(BlockPos blockPos, BlockState data) {
        static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        BlockPos.CODEC.fieldOf("block_pos").forGetter(Entry::blockPos),
                        BlockState.CODEC.fieldOf("data").forGetter(Entry::data)
                ).apply(instance, Entry::new)
        );
    }

    public static final Codec<HashMap<BlockPos, BlockState>> MAP_CODEC = Entry.CODEC.listOf().xmap(
            list -> {
                HashMap<BlockPos, BlockState> map = new HashMap<>();
                for (Entry entry : list) {
                    map.put(entry.blockPos(), entry.data());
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
                    MAP_CODEC.fieldOf("data").forGetter(TreeDefinition::data),
                    TreeType.CODEC.fieldOf("tree_type").forGetter(TreeDefinition::treeType)
            ).apply(instance, TreeDefinition::new)
    );
}