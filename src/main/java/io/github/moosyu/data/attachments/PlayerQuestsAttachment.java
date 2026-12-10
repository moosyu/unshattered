package io.github.moosyu.data.attachments;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.Unshattered;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.dialogue.quests.Quest;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class PlayerQuestsAttachment {
    // quest identifier -> whether the quest has been completed
    private final HashMap<Identifier, Boolean> quests = new HashMap<>();

    /**
     * @param questIdentifier identifier of the quest being checked
     * @return whether the player has accepted this quest (completed or not)
     */
    public boolean hasQuest(Identifier questIdentifier) {
        return quests.containsKey(questIdentifier);
    }

    /**
     * @param questIdentifier identifier of the quest being checked
     * @return whether the player has completed this quest
     */
    public boolean isQuestCompleted(Identifier questIdentifier) {
        return Boolean.TRUE.equals(quests.get(questIdentifier));
    }

    /**
     * add a new quest to a player's active quests. quests can only ever be accepted once, so this does nothing if the
     * player already has the quest. syncs the attachment too.
     * @param questIdentifier identifier of the quest being added
     * @param player player accepting the quest
     * @return true if the quest was added, false if the player already has it
     */
    public boolean addQuest(Identifier questIdentifier, ServerPlayer player) {
        if (quests.containsKey(questIdentifier)) {
            return false;
        }

        quests.put(questIdentifier, false);

        player.connection.send(new ClientboundSetTitlesAnimationPacket(20, 80, 20));
        player.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("quest.name.unshattered." + questIdentifier.getPath())));
        player.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("quest.title.unshattered.quest_started")));

        player.syncData(UnshatteredAttachments.PLAYER_QUESTS);
        return true;
    }

    /**
     * marks an active quest as completed and runs its completion event (reward). a quest can only be completed once
     * so the reward cannot be claimed more than once. syncs the attachment too.
     * @param questIdentifier identifier of the quest being completed
     * @param player player completing the quest
     * @return true if the quest was completed by this call, false if it wasn't active or was already completed
     */
    public boolean completeQuest(Identifier questIdentifier, ServerPlayer player) {
        // only an active quest can be completed
        if (!Boolean.FALSE.equals(quests.get(questIdentifier))) {
            return false;
        }

        // mark as completed before running the reward so a failing event can't be triggered again
        quests.put(questIdentifier, true);
        player.syncData(UnshatteredAttachments.PLAYER_QUESTS);

        Quest quest = player.registryAccess()
                .lookup(DataPackRegistryHandler.QUEST_REGISTRY_KEY)
                .map(registry -> registry.getValue(questIdentifier))
                .orElse(null);

        if (quest == null) {
            Unshattered.LOGGER.warn("completed unknown quest {}", questIdentifier);
            return true;
        }

        quest.questCompleteEvent().ifPresent(event -> event.trigger(player));
        return true;
    }

    /**
     * @return an unmodifiable view of the player's quests mapped to their completion state
     */
    public Map<Identifier, Boolean> getQuests() {
        return Collections.unmodifiableMap(quests);
    }

    private record SavedQuest(Optional<Identifier> questIdentifier, boolean completed) {
        private static final Codec<SavedQuest> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Identifier.CODEC.optionalFieldOf("quest_identifier").forGetter(SavedQuest::questIdentifier),
                        Codec.BOOL.optionalFieldOf("completed", false).forGetter(SavedQuest::completed)
                ).apply(instance, SavedQuest::new)
        );

        private static SavedQuest fromEntry(Map.Entry<Identifier, Boolean> entry) {
            return new SavedQuest(Optional.of(entry.getKey()), entry.getValue());
        }
    }

    public static final Codec<PlayerQuestsAttachment> CODEC = SavedQuest.CODEC.listOf().xmap(list -> {
        PlayerQuestsAttachment attachment = new PlayerQuestsAttachment();
        // entries from before quests were stored by identifier have no identifier and are dropped
        list.forEach(savedQuest -> savedQuest.questIdentifier()
                .ifPresent(questIdentifier -> attachment.quests.put(questIdentifier, savedQuest.completed())));
        return attachment;
    }, attachment -> attachment.quests.entrySet().stream().map(SavedQuest::fromEntry).toList());

    public static final StreamCodec<ByteBuf, PlayerQuestsAttachment> STREAM_CODEC =
            ByteBufCodecs.map(HashMap::new,
                    Identifier.STREAM_CODEC,
                    ByteBufCodecs.BOOL
            ).map(map -> {
                PlayerQuestsAttachment attachment = new PlayerQuestsAttachment();
                attachment.quests.putAll(map);
                return attachment;
            }, attachment -> attachment.quests);
}
