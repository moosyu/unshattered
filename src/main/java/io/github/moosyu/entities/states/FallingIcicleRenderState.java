package io.github.moosyu.entities.states;

import io.github.moosyu.entities.projectile.FallingIcicle;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

public class FallingIcicleRenderState extends EntityRenderState {
    public int pieces = FallingIcicle.MAX_PIECES;
    public float shakeProgress;
}
