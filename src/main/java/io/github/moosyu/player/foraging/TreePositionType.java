package io.github.moosyu.player.foraging;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

import java.util.Locale;

public enum TreePositionType implements StringRepresentable {
    LOG,
    FOLIAGE,
    NONE;

    @Override
    public @NonNull String getSerializedName() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static final Codec<TreePositionType> CODEC = StringRepresentable.fromEnum(TreePositionType::values);
}