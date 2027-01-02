package io.github.moosyu.player.skills;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.attachments.PlayerPowderAttachment;
import io.github.moosyu.data.drops.DropData;
import io.github.moosyu.data.drops.ForgeSlotsDropData;
import io.github.moosyu.data.drops.TokenDropData;
import io.github.moosyu.packets.AttemptBuyPerkPacket;
import io.github.moosyu.util.UnshatteredUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.*;

public record SkillTree(List<Perk> perks, int levels, int colour, List<PlayerPowderAttachment.Type> powderTypes, List<SkillTreeReward> rewards) {
    // might start doing these because lowkey lists look so ugly to define
    public static class Builder {
        private final int levels;
        private final int colour;
        private final List<Perk> perks = new ArrayList<>();
        private final List<PlayerPowderAttachment.Type> powderTypes = new ArrayList<>();
        private final List<SkillTreeReward> rewards = new ArrayList<>();

        public Builder(int levels, int colour) {
            this.levels = levels;
            this.colour = colour;
        }

        public Builder addPerk(Perk perk) {
            perks.add(perk);

            return this;
        }

        public Builder addPowderType(PlayerPowderAttachment.Type powderType) {
            powderTypes.add(powderType);

            return this;
        }

        public Builder addReward(SkillTreeReward reward) {
            rewards.add(reward);

            return this;
        }

        public SkillTree build() {
            return new SkillTree(perks, levels, colour, powderTypes, rewards);
        }
    }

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

        private static final StreamCodec<ByteBuf, HashSet<Identifier>> ID_SET_STREAM_CODEC = ByteBufCodecs.collection(HashSet::new, Identifier.STREAM_CODEC);

        public static final StreamCodec<RegistryFriendlyByteBuf, Perk> STREAM_CODEC = StreamCodec.composite(
                Identifier.STREAM_CODEC, Perk::identifier,
                ByteBufCodecs.fromCodec(PlayerPowderAttachment.Type.CODEC), Perk::type,
                ByteBufCodecs.optional(ByteBufCodecs.fromCodecWithRegistries(PerkFormulas.CODEC)), Perk::levelFormula,
                ByteBufCodecs.VAR_INT, Perk::treeLevel,
                ByteBufCodecs.VAR_INT, Perk::maxLevel,
                ByteBufCodecs.optional(ID_SET_STREAM_CODEC), Perk::exclusiveOf,
                ID_SET_STREAM_CODEC, Perk::connections,
                Perk::new
        );
    }

    public static MutableComponent getSkillTreeName(Identifier treeId) {
        return Component.translatable("skill_tree." + treeId.getNamespace() + "." + treeId.getPath());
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
    public record SkillTreeReward(List<DropData> dropData, List<Component> extraRewards) {
        public static class Builder {
            private final List<DropData> dropData = new ArrayList<>();
            private final List<Component> extraRewards = new ArrayList<>();

            public Builder addDropData(DropData dropData) {
                this.dropData.add(dropData);

                return this;
            }

            public Builder addExtraReward(Component component) {
                this.extraRewards.add(component);

                return this;
            }

            public SkillTreeReward build() {
                return new SkillTreeReward(dropData, extraRewards);
            }
        }

        public static final Codec<SkillTreeReward> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        DropData.CODEC.listOf().fieldOf("drop_data").forGetter(SkillTreeReward::dropData),
                        ComponentSerialization.CODEC.listOf().optionalFieldOf("extra_rewards").forGetter(skillTreeReward -> Optional.of(skillTreeReward.extraRewards))
                ).apply(instance, (dropData, extraRewards) -> new SkillTreeReward(dropData, extraRewards.orElse(List.of())))
        );
    }

    public static final Codec<SkillTree> CODEC = RecordCodecBuilder.<SkillTree>create(instance ->
            instance.group(
                    Perk.CODEC.listOf().fieldOf("perks").forGetter(SkillTree::perks),
                    Codec.INT.fieldOf("levels").forGetter(SkillTree::levels),
                    Codec.INT.fieldOf("colour").forGetter(SkillTree::colour),
                    PlayerPowderAttachment.Type.CODEC.listOf().fieldOf("powder_types").forGetter(SkillTree::powderTypes),
                    SkillTreeReward.CODEC.listOf().fieldOf("rewards").forGetter(SkillTree::rewards)
            ).apply(instance, SkillTree::new)
    ).validate(tree -> tree.rewards().size() == tree.levels()
            ? DataResult.success(tree)
            : DataResult.error(() -> "expected " + tree.levels() + " rewards but got " + tree.rewards().size())
    );
}
