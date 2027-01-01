package io.github.moosyu.data.drops;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.attachments.PlayerSkillTreesAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import org.jspecify.annotations.Nullable;

public record SkillTreeExperienceReward(Identifier treeId, int experience) implements DropReward {
    public static final MapCodec<SkillTreeExperienceReward> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Identifier.CODEC.fieldOf("tree_identifier").forGetter(SkillTreeExperienceReward::treeId),
            Codec.INT.fieldOf("experience").forGetter(SkillTreeExperienceReward::experience)
    ).apply(instance, SkillTreeExperienceReward::new));

    @Override
    public Type type() {
        return Type.SKILL_TREE_EXPERIENCE;
    }

    @Override
    public float grant(ServerPlayer player, RandomSource random, @Nullable Double fortuneAmount, float modifiedPercentage) {
        PlayerSkillTreesAttachment skillTreesAttachment = player.getData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
        skillTreesAttachment.getOrCreateTreeData(treeId).addExperience(player, experience, treeId);

        return experience;
    }
}