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

public record TokenDropData(Identifier treeId, int amount) implements DropReward {
    public static final MapCodec<TokenDropData> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Identifier.CODEC.fieldOf("tree_identifier").forGetter(TokenDropData::treeId),
            Codec.INT.fieldOf("amount").forGetter(TokenDropData::amount)
    ).apply(instance, TokenDropData::new));

    @Override
    public Type type() {
        return Type.TOKENS;
    }

    @Override
    public float grant(ServerPlayer player, RandomSource random, @Nullable Double fortuneAmount, float modifiedPercentage) {
        PlayerSkillTreesAttachment skillTreesAttachment = player.getData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());
        skillTreesAttachment.getOrCreateTreeData(treeId).addTokens(amount);
        player.syncData(UnshatteredAttachments.PLAYER_SKILL_TREES.get());

        return amount;
    }
}