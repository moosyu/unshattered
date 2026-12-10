package io.github.moosyu.player.fishing;

import com.mojang.serialization.MapCodec;
import net.minecraft.server.level.ServerPlayer;

public interface TriggerMiscReward extends FishingEntry {
    void trigger(ServerPlayer player);

    MapCodec<? extends TriggerMiscReward> codec();
}
