package io.github.moosyu.entities.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import io.github.moosyu.entities.projectile.FallingIcicle;
import io.github.moosyu.entities.states.FallingIcicleRenderState;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jspecify.annotations.NonNull;

public class FallingIcicleRenderer extends EntityRenderer<FallingIcicle, FallingIcicleRenderState> {
    private static final Identifier TEXTURE = UnshatteredUtils.getUnshatteredIdentifier("textures/entity/projectile/icicle.png");
    private static final RenderType RENDER_TYPE = RenderTypes.entityTranslucentCullItemTarget(TEXTURE);

    // two perpendicular planes, and then their equivalent backs. 45 and 135 are the fronts and 225 and 315 are the back.
    private static final float[] ANGLES = {45, 135, 225, 315};

    public FallingIcicleRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public @NonNull FallingIcicleRenderState createRenderState() {
        return new FallingIcicleRenderState();
    }

    @Override
    public void extractRenderState(@NonNull FallingIcicle fallingIcicle, @NonNull FallingIcicleRenderState state, float partialTick) {
        super.extractRenderState(fallingIcicle, state, partialTick);
        state.pieces = fallingIcicle.getPieces();
        state.shakeProgress = fallingIcicle.getShakeProgress(partialTick);
    }

    @Override
    public void submit(@NonNull FallingIcicleRenderState state, PoseStack poseStack, @NonNull SubmitNodeCollector collector, @NonNull CameraRenderState camera) {
        poseStack.pushPose();

        // rattle harder the closer it is to dropping (two different frequencies so it isn't a straight line)
        float shake = state.shakeProgress * 0.06f;
        poseStack.translate(
                Mth.sin(state.ageInTicks * 3.1f) * shake,
                0,
                Mth.cos(state.ageInTicks * 2.3f) * shake
        );

        // the bottom (tip) pieces are gone, so draw only what's left and keep the texture top-aligned
        float height = state.pieces;
        float vBottom = height / FallingIcicle.MAX_PIECES;

        for (float angle : ANGLES) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.YP.rotationDegrees(angle));

            collector.submitCustomGeometry(poseStack, RENDER_TYPE, (pose, buffer) -> {
                vertex(buffer, pose, -0.5f, 0f, 0f, vBottom, state.lightCoords);
                vertex(buffer, pose, 0.5f, 0f, 1f, vBottom, state.lightCoords);
                vertex(buffer, pose, 0.5f, height, 1f, 0f, state.lightCoords);
                vertex(buffer, pose, -0.5f, height, 0f, 0f, state.lightCoords);
            });

            poseStack.popPose();
        }

        poseStack.popPose();
        super.submit(state, poseStack, collector, camera);
    }

    /**
     * shoutout {@link net.minecraft.client.renderer.entity.ExperienceOrbRenderer}
     */
    public static void vertex(VertexConsumer buffer, PoseStack.Pose pose, float x, float y, float u, float v, int light) {
        buffer.addVertex(pose, x, y, 0.0f)
                .setColor(0xFFFFFFFF)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, 0.0f, 1.0f, 0.0f);
    }
}