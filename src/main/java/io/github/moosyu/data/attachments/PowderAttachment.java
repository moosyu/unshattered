package io.github.moosyu.data.attachments;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.neoforged.neoforge.network.codec.NeoForgeStreamCodecs;
import org.jspecify.annotations.NonNull;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

public class PowderAttachment {
    public enum Type implements StringRepresentable {
        MITHRIL_POWDER,
        GEMSTONE_POWDER,
        GLACITE_POWDER,
        FOREST_WHISPERS,
        DESERT_WHISPERS;

        public static final Codec<Type> CODEC = StringRepresentable.fromEnum(Type::values);
        public static final StreamCodec<FriendlyByteBuf, Type> STREAM_CODEC = NeoForgeStreamCodecs.enumCodec(Type.class);

        @Override
        public @NonNull String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    /**
     * @param current spendable powder
     * @param total lifetime powder
     */
    public record Amount(int current, int total) {
        public static final Amount ZERO = new Amount(0, 0);

        public static final Codec<Amount> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Codec.INT.fieldOf("current").forGetter(Amount::current),
                        Codec.INT.fieldOf("total").forGetter(Amount::total)
                ).apply(instance, Amount::new)
        );

        public static final StreamCodec<ByteBuf, Amount> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, Amount::current,
                ByteBufCodecs.VAR_INT, Amount::total,
                Amount::new
        );
    }

    public final Map<Type, Amount> amounts = new EnumMap<>(Type.class);

    public PowderAttachment() {}

    public PowderAttachment(Map<Type, Amount> amounts) {
        this.amounts.putAll(amounts);
    }

    public Amount get(Type type) {
        return amounts.getOrDefault(type, Amount.ZERO);
    }

    public int getCurrent(Type type) {
        return get(type).current();
    }

    public int getTotal(Type type) {
        return get(type).total();
    }

    public void add(Type type, int amount) {
        Amount old = get(type);
        amounts.put(type, new Amount(old.current() + amount, old.total() + amount));
    }

    /**
     * @return false if you dont have enough to go through
     */
    public boolean spend(Type type, int amount) {
        Amount old = get(type);
        if (old.current() < amount) {
            return false;
        }

        amounts.put(type, new Amount(old.current() - amount, old.total()));
        return true;
    }

    public void set(Type type, int current, int total) {
        amounts.put(type, new Amount(current, total));
    }

    public static final Codec<PowderAttachment> CODEC = Codec.unboundedMap(Type.CODEC, Amount.CODEC)
            .xmap(PowderAttachment::new, powderAttachment -> powderAttachment.amounts);

    public static final StreamCodec<FriendlyByteBuf, PowderAttachment> STREAM_CODEC = ByteBufCodecs.<FriendlyByteBuf, Type, Amount, Map<Type, Amount>>map(
            _ -> new EnumMap<>(Type.class),
            Type.STREAM_CODEC,
            Amount.STREAM_CODEC
    ).map(PowderAttachment::new, powderAttachment -> powderAttachment.amounts);
}