package io.github.moosyu.packets;

import io.github.moosyu.player.skills.SkillTree;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public record AttemptBuyPerkPacket(Identifier treeId, SkillTree.Perk perk) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<AttemptBuyPerkPacket> TYPE = new CustomPacketPayload.Type<>(UnshatteredUtils.getUnshatteredIdentifier("buy_perk"));
    public static final StreamCodec<RegistryFriendlyByteBuf, AttemptBuyPerkPacket> STREAM_CODEC = StreamCodec.composite(
            Identifier.STREAM_CODEC, AttemptBuyPerkPacket::treeId,
            SkillTree.Perk.STREAM_CODEC, AttemptBuyPerkPacket::perk,
            AttemptBuyPerkPacket::new
    );

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
