package io.github.moosyu.player.skills;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.attachments.PowderAttachment;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.*;

public record SkillTree(List<Perk> perks, int levels) {
    /**
     * @param levelFormula optional formula used to calculate the price for a level
     * @param exclusiveOf other perks that cant be bought for this to be bought
     * @param connections checked for building the tree and seeing whether it can be bought
     */
    public record Perk(Identifier identifier, PowderAttachment.Type type, Optional<PerkFormula> levelFormula, int maxLevel, Optional<HashSet<Identifier>> exclusiveOf, HashSet<Identifier> connections) {
        public Perk(Identifier identifier, PowderAttachment.Type type, @Nullable PerkFormula levelFormula, int maxLevel, Set<Identifier> exclusiveOf, Identifier... connections) {
            this(identifier, type, Optional.ofNullable(levelFormula), maxLevel, Optional.of(new HashSet<>(exclusiveOf)), new HashSet<>(Arrays.asList(connections)));
        }

        public Perk(Identifier identifier, PowderAttachment.Type type, @Nullable PerkFormula levelFormula, int maxLevel, Identifier... connections) {
            this(identifier, type, Optional.ofNullable(levelFormula), maxLevel, Optional.empty(), new HashSet<>(Arrays.asList(connections)));
        }

        public int priceForLevel(int level) {
            return levelFormula.map(formula -> formula.priceFor(level)).orElse(0);
        }

        public static final Codec<Perk> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Identifier.CODEC.fieldOf("identifier").forGetter(Perk::identifier),
                        PowderAttachment.Type.CODEC.fieldOf("type").forGetter(Perk::type),
                        PerkFormulas.CODEC.optionalFieldOf("level_formula").forGetter(Perk::levelFormula),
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

    public static final Codec<SkillTree> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Perk.CODEC.listOf().fieldOf("perks").forGetter(SkillTree::perks),
                    Codec.INT.fieldOf("levels").forGetter(SkillTree::levels)
            ).apply(instance, SkillTree::new)
    );
}
