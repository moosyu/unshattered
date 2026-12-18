package io.github.moosyu.data.datagen;

import io.github.moosyu.blocks.UnshatteredBlocks;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

import static io.github.moosyu.Unshattered.MODID;
import static io.github.moosyu.blocks.UnshatteredBlocks.*;

public class UnshatteredBlockTagsProvider extends BlockTagsProvider {
    public UnshatteredBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MODID);
    }

    public static final TagKey<Block> MITHRIL_BLOCKS = BlockTags.create(UnshatteredUtils.getUnshatteredIdentifier("mithril_blocks"));
    public static final TagKey<Block> FOLIAGE = BlockTags.create(UnshatteredUtils.getUnshatteredIdentifier("foliage"));

    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        tag(BlockTags.MINEABLE_WITH_AXE).add(BREAKABLE_FIG_LOG_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_AXE).add(BREAKABLE_OAK_LOG_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_AXE).add(BREAKABLE_BIRCH_LOG_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_AXE).add(BREAKABLE_SPRUCE_LOG_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_AXE).add(BREAKABLE_JUNGLE_LOG_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_AXE).add(BREAKABLE_ACACIA_LOG_BLOCK.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_STONE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_COBBLESTONE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_COAL_ORE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_IRON_ORE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_COPPER_ORE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_GOLD_ORE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_REDSTONE_ORE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_EMERALD_ORE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_DIAMOND_ORE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(PURE_DIAMOND_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_OBSIDIAN_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_SOFT_MITHRIL_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_HARD_MITHRIL_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_COBBLED_MITHRIL_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_LAPIS_ORE_BLOCK.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BREAKABLE_TITANIUM_BLOCK.get());

        tag(BlockTags.LOGS).add(FIG_LOG_BLOCK.get());
        tag(BlockTags.LOGS).add(BREAKABLE_FIG_LOG_BLOCK.get());
        tag(BlockTags.LOGS).add(BREAKABLE_OAK_LOG_BLOCK.get());
        tag(BlockTags.LOGS).add(BREAKABLE_BIRCH_LOG_BLOCK.get());
        tag(BlockTags.LOGS).add(BREAKABLE_SPRUCE_LOG_BLOCK.get());
        tag(BlockTags.LOGS).add(BREAKABLE_JUNGLE_LOG_BLOCK.get());
        tag(BlockTags.LOGS).add(BREAKABLE_ACACIA_LOG_BLOCK.get());

        tag(MITHRIL_BLOCKS).add(BREAKABLE_COBBLED_MITHRIL_BLOCK.get());
        tag(MITHRIL_BLOCKS).add(BREAKABLE_SOFT_MITHRIL_BLOCK.get());
        tag(MITHRIL_BLOCKS).add(BREAKABLE_HARD_MITHRIL_BLOCK.get());

        tag(FOLIAGE).addTag(BlockTags.LEAVES)
                .add(Blocks.PALE_MOSS_CARPET)
                .add(Blocks.MOSS_CARPET)
                .add(Blocks.VINE)
                .add(Blocks.LEAF_LITTER);

        tag(BlockTags.OAK_LOGS).add(BREAKABLE_OAK_LOG_BLOCK.get());

        tag(BlockTags.BIRCH_LOGS).add(BREAKABLE_BIRCH_LOG_BLOCK.get());

        tag(BlockTags.SPRUCE_LOGS).add(BREAKABLE_SPRUCE_LOG_BLOCK.get());
    }
}
