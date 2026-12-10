package io.github.moosyu.player.foraging;

import net.minecraft.core.BlockPos;

import java.util.Queue;

public class TreeProgress {
    Queue<BlockPos> brokenFoliage;
    Queue<BlockPos> brokenLogs;
    long lastBreakTick = -1;
}
