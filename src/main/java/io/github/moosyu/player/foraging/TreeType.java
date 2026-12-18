package io.github.moosyu.player.foraging;

import com.mojang.serialization.Codec;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

import java.util.Locale;

public enum TreeType implements StringRepresentable {
    OAK(0.95f),
    BIRCH(0.95f),
    SPRUCE(0.9f),
    FIG(0.85f);

    public final float progressThreshold;
    public final Identifier treeDestroyedDropTableId;

    TreeType(float progressThreshold) {
        this.progressThreshold = progressThreshold;
        treeDestroyedDropTableId = UnshatteredUtils.getUnshatteredIdentifier(name().toLowerCase(Locale.ROOT));
    }

    @Override
    public @NonNull String getSerializedName() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static final Codec<TreeType> CODEC = StringRepresentable.fromEnum(TreeType::values);
}
