package io.github.moosyu.data.drops;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.attachments.PlayerPowderAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import org.jspecify.annotations.Nullable;

public record PowderReward(PlayerPowderAttachment.Type powderType, int amount) implements DropReward {
    public static final MapCodec<PowderReward> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            PlayerPowderAttachment.Type.CODEC.fieldOf("powder_type").forGetter(PowderReward::powderType),
            Codec.INT.fieldOf("amount").forGetter(PowderReward::amount)
    ).apply(instance, PowderReward::new));

    @Override
    public Type type() {
        return Type.POWDER;
    }

    @Override
    public float grant(ServerPlayer player, RandomSource random, @Nullable Double fortuneAmount, float modifiedPercentage) {
        PlayerPowderAttachment powderAttachment = player.getData(UnshatteredAttachments.PLAYER_POWDER.get());
        powderAttachment.add(powderType, amount);
        player.syncData(UnshatteredAttachments.PLAYER_POWDER.get());

        return amount;
    }
}