package io.github.moosyu.data.attachments;

import com.mojang.serialization.Codec;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.neoforged.neoforge.network.codec.NeoForgeStreamCodecs;
import org.jspecify.annotations.NonNull;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

public final class PlayerPowderAttachment {
    public enum Type implements StringRepresentable {
        MITHRIL_POWDER(UnshatteredUtils.DARK_GREEN),
        GEMSTONE_POWDER(UnshatteredUtils.MAGENTA),
        GLACITE_POWDER(UnshatteredUtils.CYAN),
        FOREST_WHISPERS(UnshatteredUtils.DARK_AQUA),
        DESERT_WHISPERS(UnshatteredUtils.GOLD);

        public final int colour;
        Type(int colour) {
            this.colour = colour;
        }

        public static final Codec<Type> CODEC = StringRepresentable.fromEnum(Type::values);
        public static final StreamCodec<FriendlyByteBuf, Type> STREAM_CODEC = NeoForgeStreamCodecs.enumCodec(Type.class);

        public MutableComponent getComponent() {
            return Component.translatable("skill_tree.powder.unshattered." + name().toLowerCase(Locale.ROOT));
        }

        public static MutableComponent getComponent(Type type) {
            return Component.translatable("skill_tree.powder.unshattered." + type.name().toLowerCase(Locale.ROOT));
        }

        @Override
        public @NonNull String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public final Map<Type, UnshatteredUtils.Amount> amounts = new EnumMap<>(Type.class);

    public PlayerPowderAttachment() {}

    public PlayerPowderAttachment(Map<Type, UnshatteredUtils.Amount> amounts) {
        this.amounts.putAll(amounts);
    }

    public UnshatteredUtils.Amount get(Type type) {
        return amounts.getOrDefault(type, UnshatteredUtils.Amount.ZERO);
    }

    public int getCurrent(Type type) {
        return get(type).current();
    }

    public int getTotal(Type type) {
        return get(type).total();
    }

    public void add(Type type, int amount) {
        UnshatteredUtils.Amount old = get(type);
        amounts.put(type, new UnshatteredUtils.Amount(old.current() + amount, old.total() + amount));
    }

    /**
     * @return false if you dont have enough to go through
     */
    public boolean spend(Type type, int amount) {
        UnshatteredUtils.Amount old = get(type);
        if (old.current() < amount) {
            return false;
        }

        amounts.put(type, new UnshatteredUtils.Amount(old.current() - amount, old.total()));
        return true;
    }

    public void set(Type type, int current, int total) {
        amounts.put(type, new UnshatteredUtils.Amount(current, total));
    }

    public static final Codec<PlayerPowderAttachment> CODEC = Codec.unboundedMap(Type.CODEC, UnshatteredUtils.Amount.CODEC)
            .xmap(PlayerPowderAttachment::new, powderAttachment -> powderAttachment.amounts);

    public static final StreamCodec<FriendlyByteBuf, PlayerPowderAttachment> STREAM_CODEC = ByteBufCodecs.<FriendlyByteBuf, Type, UnshatteredUtils.Amount, Map<Type, UnshatteredUtils.Amount>>map(
            _ -> new EnumMap<>(Type.class),
            Type.STREAM_CODEC,
            UnshatteredUtils.Amount.STREAM_CODEC
    ).map(PlayerPowderAttachment::new, powderAttachment -> powderAttachment.amounts);
}