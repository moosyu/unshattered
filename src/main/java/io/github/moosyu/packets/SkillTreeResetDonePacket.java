package io.github.moosyu.packets;

import io.github.moosyu.util.UnshatteredUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jspecify.annotations.NonNull;

public record SkillTreeResetDonePacket() implements CustomPacketPayload {
    public static final Type<SkillTreeResetDonePacket> TYPE = new Type<>(UnshatteredUtils.getUnshatteredIdentifier("skill_tree_reset_done"));

    public static final StreamCodec<ByteBuf, SkillTreeResetDonePacket> STREAM_CODEC = StreamCodec.unit(new SkillTreeResetDonePacket());

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}