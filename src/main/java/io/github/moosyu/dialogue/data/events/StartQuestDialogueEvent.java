package io.github.moosyu.dialogue.data.events;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.Unshattered;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.data.attachments.PlayerQuestsAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.dialogue.data.DialogueTriggeredEvent;
import io.github.moosyu.dialogue.quests.Quest;
import net.minecraft.core.Registry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public record StartQuestDialogueEvent(Identifier questIdentifier) implements DialogueTriggeredEvent {
    @Override
    public void trigger(ServerPlayer player) {
        Optional<Registry<Quest>> questRegistry = player.registryAccess().lookup(DataPackRegistryHandler.QUEST_REGISTRY_KEY);

        if (questRegistry.isEmpty() || questRegistry.get().getValue(questIdentifier) == null) {
            Unshattered.LOGGER.error("tried to start unknown quest {}", questIdentifier);
            return;
        }

        PlayerQuestsAttachment playerQuests = player.getData(UnshatteredAttachments.PLAYER_QUESTS);

        // a quest can only be accepted once, even if the dialogue is triggered again
        if (!playerQuests.addQuest(questIdentifier, player)) {
            player.sendSystemMessage(Component.translatable("quest.message.unshattered.already_accepted")
                    .withColor(0xFFFF5555));
        }
    }

    @Override
    public MapCodec<? extends DialogueTriggeredEvent> codec() {
        return CODEC;
    }

    public static final MapCodec<StartQuestDialogueEvent> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Identifier.CODEC.fieldOf("quest_identifier").forGetter(StartQuestDialogueEvent::questIdentifier)
            ).apply(instance, StartQuestDialogueEvent::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, StartQuestDialogueEvent> STREAM_CODEC = StreamCodec.composite(
            Identifier.STREAM_CODEC, StartQuestDialogueEvent::questIdentifier,
            StartQuestDialogueEvent::new
    );
}
