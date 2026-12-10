package io.github.moosyu.dialogue.packets;

import io.github.moosyu.dialogue.data.DialogueEventTypes;
import io.github.moosyu.dialogue.data.DialogueTriggeredEvent;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jspecify.annotations.NonNull;

public record TriggerEventPacket(DialogueTriggeredEvent dialogueTriggeredEvent) implements CustomPacketPayload {
    public static final Type<TriggerEventPacket> TYPE = new Type<>(UnshatteredUtils.getUnshatteredIdentifier("trigger_event"));
    public static final StreamCodec<RegistryFriendlyByteBuf, TriggerEventPacket> STREAM_CODEC = StreamCodec.composite(
            DialogueEventTypes.STREAM_CODEC, TriggerEventPacket::dialogueTriggeredEvent,
            TriggerEventPacket::new
    );

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
