package io.github.moosyu.entities.states;

import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

public class TossedTerrainRenderState extends EntityRenderState {
    public MovingBlockRenderState block = new MovingBlockRenderState();

    public float dirX;
    public float dirZ;
}
