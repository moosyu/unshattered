package io.github.moosyu.data.drops;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.attachments.PlayerSkillsAttachment;

import java.util.List;

public record BlockBreakData(List<DropData> dropData) {
    public static Codec<BlockBreakData> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    DropData.CODEC.listOf().fieldOf("drop_data").forGetter(BlockBreakData::dropData)
            ).apply(instance, BlockBreakData::new)
    );

    public PlayerSkillsAttachment.Skill skill() {
        for (DropData data : dropData) {
            if (data.reward() instanceof ExperienceReward experienceReward) {
                return experienceReward.skill();
            }
        }

        return null;
    }
}