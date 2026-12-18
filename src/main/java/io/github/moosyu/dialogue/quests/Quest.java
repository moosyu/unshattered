package io.github.moosyu.dialogue.quests;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.dialogue.data.DialogueEventTypes;
import io.github.moosyu.dialogue.data.DialogueTriggeredEvent;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.network.codec.NeoForgeStreamCodecs;

import java.util.List;
import java.util.Optional;

public record Quest(QuestTypes questType, List<Stage> stages, Optional<DialogueTriggeredEvent> questCompleteEvent) {
    public record Stage(Identifier name, Identifier description, Optional<DialogueTriggeredEvent> stageCompleteEvent) {
        public static final Codec<Stage> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Identifier.CODEC.fieldOf("name").forGetter(Stage::name),
                        Identifier.CODEC.fieldOf("description").forGetter(Stage::description),
                        Codec.lazyInitialized(() -> DialogueEventTypes.CODEC).optionalFieldOf("stage_complete_event").forGetter(Stage::stageCompleteEvent)
                ).apply(instance, Stage::new)
        );

        public static final StreamCodec<RegistryFriendlyByteBuf, Stage> STREAM_CODEC = StreamCodec.composite(
                Identifier.STREAM_CODEC, Stage::name,
                Identifier.STREAM_CODEC, Stage::description,
                ByteBufCodecs.optional(NeoForgeStreamCodecs.lazy(() -> DialogueEventTypes.STREAM_CODEC)), Stage::stageCompleteEvent,
                Stage::new
        );
    }

    public static final Codec<Quest> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    QuestTypes.CODEC.fieldOf("quest_type").forGetter(Quest::questType),
                    Stage.CODEC.listOf().fieldOf("stages").forGetter(Quest::stages),
                    Codec.lazyInitialized(() -> DialogueEventTypes.CODEC).optionalFieldOf("quest_complete_event").forGetter(Quest::questCompleteEvent)
            ).apply(instance, Quest::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, Quest> STREAM_CODEC = StreamCodec.composite(
            QuestTypes.STREAM_CODEC, Quest::questType,
            Stage.STREAM_CODEC.apply(ByteBufCodecs.list()), Quest::stages,
            ByteBufCodecs.optional(NeoForgeStreamCodecs.lazy(() -> DialogueEventTypes.STREAM_CODEC)), Quest::questCompleteEvent,
            Quest::new
    );
}