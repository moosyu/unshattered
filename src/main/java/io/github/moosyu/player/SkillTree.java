package io.github.moosyu.player;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.attachments.PowderAttachment;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Optional;
import java.util.function.Consumer;

public record SkillTree(HashMap<Integer, Perk> map) {
    public record Perk(Identifier identifier, PowderAttachment.Type type, int price, Optional<Consumer<Integer>> levelFormula) {
        public static Perk create(String identifier, PowderAttachment.Type type, int price, @Nullable Consumer<Integer> levelFormula) {
            return new Perk(UnshatteredUtils.getUnshatteredIdentifier(identifier), type, price, Optional.ofNullable(levelFormula));
        }

        public static final Codec<Perk> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Identifier.CODEC.fieldOf("identifier").forGetter(Perk::identifier),
                        PowderAttachment.Type.CODEC.fieldOf("type").forGetter(Perk::type),
                        Codec.INT.fieldOf("price").forGetter(Perk::price)
                ).apply(instance, Perk::new)
        );
    }

    public static final Codec<SkillTree> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.unboundedMap(Codec.INT, Identifier.CODEC).xmap(HashMap::new, map -> map).fieldOf("skill_tree").forGetter(SkillTree::map)
            ).apply(instance, SkillTree::new)
    );
}
