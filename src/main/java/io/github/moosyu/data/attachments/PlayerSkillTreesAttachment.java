package io.github.moosyu.data.attachments;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.drops.DropData;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.player.skills.SkillTree;
import io.github.moosyu.util.UnshatteredUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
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
        return amounts.computeIfAbsent(treeId, _ -> new TreeData(0, UnshatteredUtils.Amount.ZERO, new HashMap<>()));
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

    public static final StreamCodec<ByteBuf, PlayerSkillTreesAttachment> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, TreeData.STREAM_CODEC), data -> data.amounts,
            PlayerSkillTreesAttachment::new
    );

    public static class TreeData {
        public int experience;
        public UnshatteredUtils.Amount tokens;
        // integer is level of the perk bought
        public final HashMap<Identifier, Integer> purchasedPerks;

        public TreeData(int experience, UnshatteredUtils.Amount tokens, HashMap<Identifier, Integer> purchasedPerks) {
            this.experience = experience;
            this.tokens = tokens;
            this.purchasedPerks = purchasedPerks;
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

        public void addToken(int addedTokens) {
            this.tokens = new UnshatteredUtils.Amount(this.tokens.current() + addedTokens, this.tokens.total() + addedTokens);
        }

        public static final Codec<HashMap<Identifier, Integer>> MAP_CODEC = Codec.unboundedMap(Identifier.CODEC, Codec.INT)
                .xmap(HashMap::new, map -> map);


        public static final Codec<TreeData> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Codec.INT.fieldOf("experience").forGetter(data -> data.experience),
                        UnshatteredUtils.Amount.CODEC.fieldOf("tokens").forGetter(data -> data.tokens),
                        MAP_CODEC.fieldOf("purchased_perks").forGetter(data -> data.purchasedPerks)
                ).apply(instance, TreeData::new)
        );

        public static final StreamCodec<ByteBuf, TreeData> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, data -> data.experience,
                UnshatteredUtils.Amount.STREAM_CODEC, data -> data.tokens,
                ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, ByteBufCodecs.VAR_INT), data -> data.purchasedPerks,
                TreeData::new
        );
    }
}
