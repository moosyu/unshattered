package io.github.moosyu.entities.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.moosyu.entities.decoration.GroundIndicator;
import io.github.moosyu.entities.states.GroundIndicatorRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.jspecify.annotations.NonNull;

public class GroundIndicatorRenderer extends EntityRenderer<GroundIndicator, GroundIndicatorRenderState> {
    private static final float OUTLINE = 0.08f;

    public GroundIndicatorRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void extractRenderState(@NonNull GroundIndicator tossedTerrain, @NonNull GroundIndicatorRenderState state, float partialTicks) {
        super.extractRenderState(tossedTerrain, state, partialTicks);

        state.halfWidth = tossedTerrain.getHalfWidth();
        state.halfHeight = tossedTerrain.getHalfHeight();
        state.innerColour = tossedTerrain.getInnerColour();
        state.outlineColour = tossedTerrain.getOutlineColour();
        state.duration = tossedTerrain.getDuration();
    }

    @Override
    public @NonNull GroundIndicatorRenderState createRenderState() {
        return new GroundIndicatorRenderState();
    }

    @Override
    public void submit(GroundIndicatorRenderState state, @NonNull PoseStack poseStack, @NonNull SubmitNodeCollector collector, @NonNull CameraRenderState camera) {
        final float hw = state.halfWidth;
        final float hH = state.halfHeight;

        collector.submitCustomGeometry(poseStack, RenderTypes.debugQuads(), (pose, consumer) -> {
            // each layer sits slightly higher to avoid z-fighting with the ground and each other
            quad(pose, consumer, -hw, -hH, hw, hH, 0.02f, state.innerColour);

            // outline as four thin strips
            float y = 0.04f;
            quad(pose, consumer, -hw, -hH, hw, -hH + OUTLINE, y, state.outlineColour);
            quad(pose, consumer, -hw, hH - OUTLINE, hw, hH, y, state.outlineColour);
            quad(pose, consumer, -hw, -hH + OUTLINE, -hw + OUTLINE, hH - OUTLINE, y, state.outlineColour);
            quad(pose, consumer, hw - OUTLINE, -hH + OUTLINE, hw, hH - OUTLINE, y, state.outlineColour);
        });

        super.submit(state, poseStack, collector, camera);
    }

    private static void quad(PoseStack.Pose pose, VertexConsumer consumer, float x0, float z0, float x1, float z1, float y, int colour) {
        // both windings so it's visible regardless of culling
        consumer.addVertex(pose, x0, y, z0).setColor(colour);
        consumer.addVertex(pose, x0, y, z1).setColor(colour);
        consumer.addVertex(pose, x1, y, z1).setColor(colour);
        consumer.addVertex(pose, x1, y, z0).setColor(colour);

        consumer.addVertex(pose, x1, y, z0).setColor(colour);
        consumer.addVertex(pose, x1, y, z1).setColor(colour);
        consumer.addVertex(pose, x0, y, z1).setColor(colour);
        consumer.addVertex(pose, x0, y, z0).setColor(colour);
    }
}
