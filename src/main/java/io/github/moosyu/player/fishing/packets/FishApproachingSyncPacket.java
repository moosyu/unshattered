package io.github.moosyu.player.fishing.packets;

import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jspecify.annotations.NonNull;

public record FishApproachingSyncPacket(boolean approaching) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<FishApproachingSyncPacket> TYPE = new CustomPacketPayload.Type<>(UnshatteredUtils.getUnshatteredIdentifier("fishing_approaching_sync_packet"));
    public static final StreamCodec<RegistryFriendlyByteBuf, FishApproachingSyncPacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, FishApproachingSyncPacket::approaching,
            FishApproachingSyncPacket::new
    );

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
