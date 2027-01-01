package io.github.moosyu.data.attachments;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.drops.DropData;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.player.skills.SkillTree;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import java.util.*;

public final class PlayerSkillTreesAttachment {
    public static final Identifier HOTM = UnshatteredUtils.getUnshatteredIdentifier("heart_of_the_mountain");
    public static final Identifier HOTF = UnshatteredUtils.getUnshatteredIdentifier("heart_of_the_forest");

    /**
     * cumulative
     */
    public static final int[] SKILL_TREE_EXPERIENCE_TABLE = {400, 3000, 12000, 37000, 97000};

    public final HashMap<Identifier, TreeData> amounts = new HashMap<>();

    public PlayerSkillTreesAttachment(HashMap<Identifier, TreeData> amounts) {
        this.amounts.putAll(amounts);
    }

    public TreeData getOrCreateTreeData(Identifier treeId) {
        return amounts.computeIfAbsent(treeId, _ -> new TreeData(0, UnshatteredUtils.Amount.ZERO, new HashMap<>(), new HashMap<>()));
    }

    public int getPerkLevel(Identifier treeId, Identifier perkId) {
        TreeData treeData = amounts.get(treeId);
        return treeData == null ? 0 : treeData.purchasedPerks.getOrDefault(perkId, 0);
    }

    /**
     * looks through every tree for the perk, used by abilities since perk identifiers are global
     */
    public int getPerkLevel(Identifier perkId) {
        for (TreeData treeData : amounts.values()) {
            Integer level = treeData.purchasedPerks.get(perkId);
            if (level != null && level > 0) {
                return level;
            }
        }
        return 0;
    }

    public static final Codec<HashMap<Identifier, TreeData>> MAP_CODEC = Codec.unboundedMap(Identifier.CODEC, TreeData.CODEC)
            .xmap(HashMap::new, map -> map);

    public static final Codec<PlayerSkillTreesAttachment> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    MAP_CODEC.fieldOf("amounts").forGetter(skillTreesAttachment -> skillTreesAttachment.amounts)
            ).apply(instance, PlayerSkillTreesAttachment::new)
    );

    public static final StreamCodec<FriendlyByteBuf, PlayerSkillTreesAttachment> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, TreeData.STREAM_CODEC), data -> data.amounts,
            PlayerSkillTreesAttachment::new
    );

    public static class TreeData {
        public int experience;
        public UnshatteredUtils.Amount tokens;
        // integer is level of the perk bought
        public final HashMap<Identifier, Integer> purchasedPerks;
        public final HashMap<PlayerPowderAttachment.Type, Integer> spentPowder;

        public TreeData(int experience, UnshatteredUtils.Amount tokens, HashMap<Identifier, Integer> purchasedPerks, HashMap<PlayerPowderAttachment.Type, Integer> spentPowder) {
            this.experience = experience;
            this.tokens = tokens;
            this.purchasedPerks = purchasedPerks;
            this.spentPowder = spentPowder;
        }

        public void addExperience(ServerPlayer player, int addedExperience, Identifier treeId) {
            if (addedExperience <= 0) {
                return;
            }

            int newExperience = experience + addedExperience;
            int previousLevel = 0;

            while (previousLevel < SKILL_TREE_EXPERIENCE_TABLE.length && experience >= SKILL_TREE_EXPERIENCE_TABLE[previousLevel]) {
                previousLevel++;
            }

            int newLevel = previousLevel;
            while (newLevel < SKILL_TREE_EXPERIENCE_TABLE.length && newExperience >= SKILL_TREE_EXPERIENCE_TABLE[newLevel]) {
                newLevel++;
            }

            experience = newExperience;

            if (newLevel > previousLevel) {
                SkillTree skillTree = player.registryAccess().lookupOrThrow(DataPackRegistryHandler.SKILL_TREES_REGISTRY_KEY).getValue(treeId);
                if (skillTree != null) {
                    StringBuilder borderBar = new StringBuilder();
                    borderBar.repeat("▬", 60);
                    Component rewardBase = Component.literal("    ").append("+").withColor(UnshatteredUtils.DARK_GRAY);

                    for (int level = previousLevel; level < newLevel && level < skillTree.rewards().length; level++) {
                        int tier = level + 1;
                        SkillTree.SkillTreeReward reward = skillTree.rewards()[level];

                        player.sendSystemMessage(Component.literal(borderBar.toString()).withColor(skillTree.colour()));

                        player.sendSystemMessage(Component.literal(" ")
                                .append(Component.literal(treeId.toString()).withColor(skillTree.colour()).withStyle(ChatFormatting.BOLD))
                                .append(Component.literal(" "))
                                .append(Component.translatable("misc.unshattered.tier").withColor(UnshatteredUtils.WHITE))
                                .append(Component.literal(" " + tier).withColor(UnshatteredUtils.WHITE))
                        );

                        player.sendSystemMessage(Component.empty());

                        player.sendSystemMessage(Component.literal(" ").append(Component.translatable("misc.unshattered.rewards").withColor(UnshatteredUtils.GREEN).withStyle(ChatFormatting.BOLD)));

                        for (DropData dropData : reward.dropData()) {
                            Component rewardComponent = skillTree.getRewardComponent(treeId, dropData);
                            if (rewardComponent == null) {
                                continue;
                            }

                            player.sendSystemMessage(rewardBase.copy().append(rewardComponent));
                            dropData.reward().grant(player, player.getRandom(), null);
                        }

                        for (Component extraReward : reward.extraRewards()) {
                            player.sendSystemMessage(rewardBase.copy().append(extraReward));
                        }

                        player.sendSystemMessage(Component.literal(borderBar.toString()).withColor(skillTree.colour()));
                    }
                }
            }

            player.syncData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
        }

        public void addTokens(int addedTokens) {
            this.tokens = new UnshatteredUtils.Amount(this.tokens.current() + addedTokens, this.tokens.total() + addedTokens);
        }

        public void setTokens(int currentTokens, int totalTokens) {
            this.tokens = new UnshatteredUtils.Amount(currentTokens, totalTokens);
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

                treeData.spentPowder.merge(perk.type(), price, Integer::sum);
                player.syncData(UnshatteredAttachments.PLAYER_POWDER.get());
            }

            treeData.purchasedPerks.put(perkId, currentLevel + 1);
            player.syncData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
            // update perks state
            return true;
        }

        public static final Codec<TreeData> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Codec.INT.fieldOf("experience").forGetter(data -> data.experience),
                        UnshatteredUtils.Amount.CODEC.fieldOf("tokens").forGetter(data -> data.tokens),
                        Codec.unboundedMap(Identifier.CODEC, Codec.INT)
                                .xmap(HashMap::new, map -> map)
                                .fieldOf("purchased_perks")
                                .forGetter(data -> data.purchasedPerks),
                        Codec.unboundedMap(PlayerPowderAttachment.Type.CODEC, Codec.INT)
                                .xmap(HashMap::new, map -> map)
                                .fieldOf("spent_powder")
                                .forGetter(data -> data.spentPowder)
                        ).apply(instance, TreeData::new)
        );

        public static final StreamCodec<FriendlyByteBuf, TreeData> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, data -> data.experience,
                UnshatteredUtils.Amount.STREAM_CODEC, data -> data.tokens,
                ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, ByteBufCodecs.VAR_INT), data -> data.purchasedPerks,
                ByteBufCodecs.map(HashMap::new, PlayerPowderAttachment.Type.STREAM_CODEC, ByteBufCodecs.VAR_INT), data -> data.spentPowder,
                TreeData::new
        );
    }
}
