package io.github.moosyu.dialogue.quests;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.Unshattered;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.util.UnshatteredUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class QuestSavedData extends SavedData {
    public record QuestStages(int currentStage, int maxStage) {
        private static final Codec<QuestStages> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Codec.INT.fieldOf("current_stage").forGetter(QuestStages::currentStage),
                        Codec.INT.fieldOf("max_stage").forGetter(QuestStages::maxStage)
                ).apply(instance, QuestStages::new)
        );

        private static final StreamCodec<ByteBuf, QuestStages> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, QuestStages::currentStage,
                ByteBufCodecs.VAR_INT, QuestStages::maxStage,
                QuestStages::new
        );

        private static QuestStages create(int maxStages) {
            return new QuestStages(0, maxStages);
        }

        public boolean maxStepsReached() {
            return currentStage >= maxStage;
        }
    }

    // quest identifier -> whether the quest has been completed
    public final HashMap<Identifier, QuestStages> quests = new HashMap<>();

    /**
     * @return the quest data for this world created if it doesn't exist yet
     */
    public static QuestSavedData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(ID);
    }

    /**
     * @return whether this world has accepted the quest (completed or not)
     */
    public boolean hasQuest(Identifier questIdentifier) {
        return quests.containsKey(questIdentifier);
    }

    /**
     * @return whether this world has completed the quest
     */
    public boolean isQuestCompleted(Identifier questIdentifier) {
        QuestStages stages = quests.get(questIdentifier);

        return stages.maxStepsReached();
    }

    private QuestStages getQuestStages(Identifier questIdentifier) {
        return quests.get(questIdentifier);
    }

    /**
     * add a new quest to the world's active quests. quests can only ever be accepted once, so this does nothing if the
     * world already has the quest. marks the data as dirty so it gets saved.
     * @return true if the quest was added, false if the world already has it
     */
    public boolean addQuest(Identifier questIdentifier, ServerLevel level) {
        if (quests.containsKey(questIdentifier)) {
            return false;
        }

        Quest quest = level.registryAccess().lookupOrThrow(DataPackRegistryHandler.QUEST_REGISTRY_KEY).getValue(questIdentifier);
        if (quest == null) {
            Unshattered.LOGGER.error("failed to add quest (invalid quest identifier: {})", questIdentifier);
            return false;
        }

        quests.put(questIdentifier, QuestStages.create(quest.stages().size()));
        setDirty();

        level.players().forEach(player -> {
            player.connection.send(new ClientboundSetTitlesAnimationPacket(20, 80, 20));
            player.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("quest.name.unshattered." + questIdentifier.getPath())));
            player.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("quest.title.unshattered.quest_started")));
        });

        return true;
    }

    /**
     * marks an active quest as completed and gives every play the reward. a quest can only be completed once
     * so the reward cannot be claimed more than once. marks the data as dirty so it gets saved.
     * @return true if the quest was completed by this call
     */
    public boolean completeQuest(Identifier questIdentifier, ServerLevel level) {
        QuestStages questStages = quests.get(questIdentifier);
        // only an active quest should be completed
        if (questStages.maxStepsReached()) {
            return false;
        }

        Quest quest = level.registryAccess().lookupOrThrow(DataPackRegistryHandler.QUEST_REGISTRY_KEY).getValue(questIdentifier);
        if (quest == null) {
            Unshattered.LOGGER.error("failed to complete quest (invalid quest identifier: {})", questIdentifier);
            return false;
        }

        quests.put(questIdentifier, QuestStages.create(quest.stages().size()));
        setDirty();

        level.players().forEach(player -> {
            player.getData(UnshatteredAttachments.PLAYER_COMPLETED_QUESTS.get()).add(questIdentifier);
            quest.questCompleteEvent().ifPresent(event -> event.trigger(player));
        });

        return true;
    }

    private record SavedQuest(Optional<Identifier> questIdentifier, Optional<QuestStages> stages) {
        private static final Codec<SavedQuest> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Identifier.CODEC.optionalFieldOf("quest_identifier").forGetter(SavedQuest::questIdentifier),
                        QuestStages.CODEC.optionalFieldOf("stages").forGetter(SavedQuest::stages)
                ).apply(instance, SavedQuest::new)
        );

        private static SavedQuest fromEntry(Map.Entry<Identifier, QuestStages> entry) {
            return new SavedQuest(Optional.of(entry.getKey()), Optional.of(entry.getValue()));
        }
    }

    public static final Codec<QuestSavedData> CODEC = SavedQuest.CODEC.listOf().xmap(list -> {
        QuestSavedData data = new QuestSavedData();

        list.forEach(savedQuest -> {
            if (savedQuest.questIdentifier().isPresent() && savedQuest.stages().isPresent()) {
                data.quests.put(savedQuest.questIdentifier().get(), savedQuest.stages().get());
            }
        });

        return data;
        },data -> data.quests.entrySet().stream().map(SavedQuest::fromEntry).toList()
    );

    public static final SavedDataType<QuestSavedData> ID = new SavedDataType<>(UnshatteredUtils.getUnshatteredIdentifier("quests"), QuestSavedData::new, CODEC, null);

    private static final StreamCodec<ByteBuf, HashMap<Identifier, QuestStages>> QUESTS_STREAM_CODEC = ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, QuestStages.STREAM_CODEC);

    public static final StreamCodec<ByteBuf, QuestSavedData> STREAM_CODEC = QUESTS_STREAM_CODEC.map(map -> {
        QuestSavedData data = new QuestSavedData();
        data.quests.putAll(map);
        return data;
    }, data -> data.quests);
}