package io.github.moosyu.entities.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.moosyu.entities.projectile.SeaSpiritBottle;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public class SeaSpiritBottleRenderer extends EntityRenderer<SeaSpiritBottle, EntityRenderState> {
    private static final Identifier TEXTURE = UnshatteredUtils.getUnshatteredIdentifier("textures/entity/projectile/sea_spirit_bottle.png");
    private static final RenderType RENDER_TYPE = RenderTypes.entityTranslucentCullItemTarget(TEXTURE);

    public SeaSpiritBottleRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void submit(@NonNull EntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.scale(0.5f, 0.5f, 0.5f);
        poseStack.mulPose(camera.orientation);
        submitNodeCollector.submitCustomGeometry(poseStack, RENDER_TYPE, (pose, buffer) -> {
            vertex(buffer, pose, state.lightCoords, 0.0f, 0, 0, 1);
            vertex(buffer, pose, state.lightCoords, 1.0f, 0, 1, 1);
            vertex(buffer, pose, state.lightCoords, 1.0f, 1, 1, 0);
            vertex(buffer, pose, state.lightCoords, 0.0f, 1, 0, 0);
        });
        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }


    @Override
    public @NonNull EntityRenderState createRenderState() {
        return new EntityRenderState();
    }

    public static void vertex(VertexConsumer buffer, PoseStack.Pose pose, int light, float x, float y, float u, float v) {
        buffer.addVertex(pose, x - 0.5f, y - 0.25f, 0.0f)
                .setColor(0xFFFFFFFF)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, 0.0f, 1.0f, 0.0f);
    }
}
