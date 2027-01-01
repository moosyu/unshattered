package io.github.moosyu.packets;

import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public record ResetSkillTreePacket(Identifier treeId) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<ResetSkillTreePacket> TYPE = new CustomPacketPayload.Type<>(UnshatteredUtils.getUnshatteredIdentifier("reset_skill_tree"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ResetSkillTreePacket> STREAM_CODEC = StreamCodec.composite(
            Identifier.STREAM_CODEC, ResetSkillTreePacket::treeId,
            ResetSkillTreePacket::new
    );

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
