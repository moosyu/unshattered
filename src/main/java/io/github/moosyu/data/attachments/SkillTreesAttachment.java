package io.github.moosyu.data.attachments;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.moosyu.util.UnshatteredUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

import java.util.*;

public class SkillTreesAttachment {
    public final HashMap<Identifier, TreeData> amounts = new HashMap<>();

    public SkillTreesAttachment(HashMap<Identifier, TreeData> amounts) {
        this.amounts.putAll(amounts);
    }

    public static final Codec<HashMap<Identifier, TreeData>> MAP_CODEC = Codec.unboundedMap(Identifier.CODEC, TreeData.CODEC)
            .xmap(HashMap::new, map -> map);

    public static final Codec<SkillTreesAttachment> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    MAP_CODEC.fieldOf("amounts").forGetter(skillTreesAttachment -> skillTreesAttachment.amounts)
            ).apply(instance, SkillTreesAttachment::new)
    );

    public static final StreamCodec<ByteBuf, SkillTreesAttachment> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, TreeData.STREAM_CODEC), data -> data.amounts,
            SkillTreesAttachment::new
    );

    public static class TreeData {
        public int experience;
        public UnshatteredUtils.Amount tokens;
        // integer is level of the perk bought
        public final HashMap<Identifier, Integer> purchasedPerks;

        public TreeData(int experience, UnshatteredUtils.Amount tokens, HashMap<Identifier, Integer> purchasedPerks) {
            this.experience = experience;
            this.tokens = tokens;
            this.purchasedPerks = purchasedPerks;
        }

        public static final Codec<HashMap<Identifier, Integer>> MAP_CODEC = Codec.unboundedMap(Identifier.CODEC, Codec.INT)
                .xmap(HashMap::new, map -> map);


        public static final Codec<TreeData> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Codec.INT.fieldOf("experience").forGetter(data -> data.experience),
                        UnshatteredUtils.Amount.CODEC.fieldOf("tokens").forGetter(data -> data.tokens),
                        MAP_CODEC.fieldOf("purchased_perks").forGetter(data -> data.purchasedPerks)
                ).apply(instance, TreeData::new)
        );

        public static final StreamCodec<ByteBuf, TreeData> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, data -> data.experience,
                UnshatteredUtils.Amount.STREAM_CODEC, data -> data.tokens,
                ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, ByteBufCodecs.VAR_INT), data -> data.purchasedPerks,
                TreeData::new
        );
    }
}
