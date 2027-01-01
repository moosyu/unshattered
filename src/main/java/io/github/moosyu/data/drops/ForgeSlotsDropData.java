package io.github.moosyu.data.drops;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.data.attachments.PlayerForgeSlotsAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import org.jspecify.annotations.Nullable;

public record ForgeSlotsDropData(int amount) implements DropReward {
    public static final MapCodec<ForgeSlotsDropData> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.INT.fieldOf("amount").forGetter(ForgeSlotsDropData::amount)
    ).apply(instance, ForgeSlotsDropData::new));

    @Override
    public Type type() {
        return Type.FORGE_SLOTS;
    }

    @Override
    public float grant(ServerPlayer player, RandomSource random, @Nullable Double fortuneAmount, float modifiedPercentage) {
        PlayerForgeSlotsAttachment forgeSlotsAttachment = player.getData(UnshatteredAttachments.PLAYER_FORGE_SLOTS.get());
        player.setData(UnshatteredAttachments.PLAYER_FORGE_SLOTS.get(), new PlayerForgeSlotsAttachment(forgeSlotsAttachment.availableSlots() + 1, forgeSlotsAttachment.slots()));

        return amount;
    }
}