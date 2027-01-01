package io.github.moosyu.player.skills;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.attachments.PlayerPowderAttachment;
import io.github.moosyu.data.drops.DropData;
import io.github.moosyu.data.drops.ForgeSlotsDropData;
import io.github.moosyu.data.drops.TokenDropData;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.*;

public record SkillTree(List<Perk> perks, int levels, int colour, SkillTreeReward... rewards) {
    /**
     * @param levelFormula optional formula used to calculate the price for a level
     * @param exclusiveOf other perks that cant be bought for this to be bought
     * @param connections checked for building the tree and seeing whether it can be bought
     */
    public record Perk(Identifier identifier, PlayerPowderAttachment.Type type, Optional<PerkFormula> levelFormula, int treeLevel, int maxLevel, Optional<HashSet<Identifier>> exclusiveOf, HashSet<Identifier> connections) {
        public Perk(Identifier identifier, PlayerPowderAttachment.Type type, @Nullable PerkFormula levelFormula, int treeLevel, int maxLevel, Set<Identifier> exclusiveOf, Identifier... connections) {
            this(identifier, type, Optional.ofNullable(levelFormula), treeLevel, maxLevel, Optional.of(new HashSet<>(exclusiveOf)), new HashSet<>(Arrays.asList(connections)));
        }

        public Perk(Identifier identifier, PlayerPowderAttachment.Type type, @Nullable PerkFormula levelFormula, int treeLevel, int maxLevel, Identifier... connections) {
            this(identifier, type, Optional.ofNullable(levelFormula), treeLevel, maxLevel, Optional.empty(), new HashSet<>(Arrays.asList(connections)));
        }

        public int priceForLevel(int level) {
            return levelFormula.map(formula -> formula.priceFor(level)).orElse(0);
        }

        public Component name() {
            return name(identifier);
        }

        public static Component name(Identifier identifier) {
            return Component.translatable("skill_tree.name." + identifier.getNamespace() + "." + identifier.getPath());
        }

        public static final Codec<Perk> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Identifier.CODEC.fieldOf("identifier").forGetter(Perk::identifier),
                        PlayerPowderAttachment.Type.CODEC.fieldOf("type").forGetter(Perk::type),
                        PerkFormulas.CODEC.optionalFieldOf("level_formula").forGetter(Perk::levelFormula),
                        Codec.INT.fieldOf("tree_level").forGetter(Perk::treeLevel),
                        Codec.INT.fieldOf("max_level").forGetter(Perk::maxLevel),
                        Identifier.CODEC.listOf()
                                .xmap(HashSet::new, set -> set.stream().toList())
                                .optionalFieldOf("exclusive_of")
                                .forGetter(Perk::exclusiveOf),
                        Identifier.CODEC.listOf()
                                .xmap(HashSet::new, set -> set.stream().toList())
                                .fieldOf("connections")
                                .forGetter(Perk::connections)
                ).apply(instance, Perk::new)
        );
    }

    public static MutableComponent getTokenComponent(Identifier treeId, boolean plural) {
        if (plural) {
            return Component.translatable("skill_tree.token.name." + treeId.getNamespace() + "." + treeId.getPath() + ".token.plural");
        } else {
            return Component.translatable("skill_tree.token.name." + treeId.getNamespace() + "." + treeId.getPath() + ".token");
        }
    }

    public @Nullable MutableComponent getRewardComponent(Identifier treeId, DropData dropData) {
        if (dropData.reward() instanceof TokenDropData tokenDropData) {
            return Component.literal(String.valueOf(tokenDropData.amount())).withColor(colour)
                    .append(" ")
                    .append(getTokenComponent(treeId, tokenDropData.amount() > 1).withColor(colour));
        } else if (dropData.reward() instanceof ForgeSlotsDropData(int amount)) {
            return Component.literal(String.valueOf(amount)).withColor(UnshatteredUtils.GREEN)
                    .append(" ")
                    .append(Component.translatable("skill_tree.reward.unshattered.forge_slot").withColor(UnshatteredUtils.GREEN));
        }

        return null;
    }

    /**
     * @param extraRewards like named rewards, for example unlocking areas
     */
    public record SkillTreeReward(List<DropData> dropData, Component... extraRewards) {
        public static final Codec<SkillTreeReward> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        DropData.CODEC.listOf().fieldOf("drop_data").forGetter(SkillTreeReward::dropData),
                        ComponentSerialization.CODEC.listOf().optionalFieldOf("extra_rewards").forGetter(reward -> Optional.of(List.of(reward.extraRewards)))
                ).apply(instance, (data, extraRewards) -> extraRewards.map(componentList -> new SkillTreeReward(data, componentList.toArray(Component[]::new))).orElseGet(() -> new SkillTreeReward(data))));
    }

    public static final Codec<SkillTree> CODEC = RecordCodecBuilder.<SkillTree>create(instance ->
            instance.group(
                    Perk.CODEC.listOf().fieldOf("perks").forGetter(SkillTree::perks),
                    Codec.INT.fieldOf("levels").forGetter(SkillTree::levels),
                    Codec.INT.fieldOf("colour").forGetter(SkillTree::colour),
                    SkillTreeReward.CODEC.listOf().fieldOf("rewards").forGetter(tree -> List.of(tree.rewards()))
            ).apply(instance, (perks, levels, colour, rewards) -> new SkillTree(perks, levels, colour, rewards.toArray(SkillTreeReward[]::new)))
    ).validate(tree -> tree.rewards().length == tree.levels()
            ? DataResult.success(tree)
            : DataResult.error(() -> "expected " + tree.levels() + " rewards but got " + tree.rewards().length)
    );
}
