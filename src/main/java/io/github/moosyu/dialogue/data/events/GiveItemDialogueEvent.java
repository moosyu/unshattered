package io.github.moosyu.dialogue.data.events;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.dialogue.data.DialogueTriggeredEvent;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public record GiveItemDialogueEvent(Holder<Item> item, int count) implements DialogueTriggeredEvent {
    @Override
    public void trigger(ServerPlayer player) {
        // guards against malformed/negative counts being sent from the client
        if (count <= 0) {
            return;
        }

        UnshatteredUtils.addItemStackToInventory(player, new ItemStack(item, count));
    }

    @Override
    public MapCodec<? extends DialogueTriggeredEvent> codec() {
        return CODEC;
    }

    public static final MapCodec<GiveItemDialogueEvent> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(Item.CODEC.fieldOf("item").forGetter(GiveItemDialogueEvent::item),
                    Codec.intRange(1, Integer.MAX_VALUE).fieldOf("count").forGetter(GiveItemDialogueEvent::count)
            ).apply(instance, GiveItemDialogueEvent::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, GiveItemDialogueEvent> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.holderRegistry(Registries.ITEM), GiveItemDialogueEvent::item,
            ByteBufCodecs.VAR_INT, GiveItemDialogueEvent::count,
            GiveItemDialogueEvent::new
    );
}
