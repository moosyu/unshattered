package io.github.moosyu.entities.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.moosyu.entities.projectile.terrain.TossedTerrain;
import io.github.moosyu.entities.projectile.terrain.TossedTerrainGroup;
import io.github.moosyu.entities.projectile.terrain.YetiTossShape;
import io.github.moosyu.entities.states.TossedTerrainGroupRenderState;
import io.github.moosyu.entities.states.TossedTerrainRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class YetiTossedTerrainRenderer extends EntityRenderer<TossedTerrain, TossedTerrainRenderState> {
    private static final float PIVOT = 0.5f;
    private static final float RADIANS_PER_TICK = 0.2f;

    public YetiTossedTerrainRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public @NonNull TossedTerrainRenderState createRenderState() {
        return new TossedTerrainRenderState();
    }

    @Override
    public void extractRenderState(@NonNull TossedTerrain tossedTerrain, @NonNull TossedTerrainRenderState state, float partialTicks) {
        super.extractRenderState(tossedTerrain, state, partialTicks);

        BlockPos blockPos = BlockPos.containing(tossedTerrain.getX(), tossedTerrain.getBoundingBox().maxY, tossedTerrain.getZ());
        BlockState blockState = tossedTerrain.getBlockState();
        Vec3 velocity = tossedTerrain.getDeltaMovement();
        double horizontalMagnitude = Math.sqrt(Mth.square(velocity.x) + Mth.square(velocity.z));

        if (horizontalMagnitude > 0.01) {
            state.dirX = (float) (velocity.x / horizontalMagnitude);
            state.dirZ = (float) (velocity.z / horizontalMagnitude);
        } else {
            // fallback for looking straight up or down
            state.dirX = 0;
            state.dirZ = 1;
        }

        MovingBlockRenderState block = new MovingBlockRenderState();
        // rotation gets weird as it moves as the seed will keep changing, this sets a static one
        block.randomSeedPos = new BlockPos(tossedTerrain.getId(), 0, 0);
        block.blockPos = blockPos;
        block.blockState = blockState;
        block.biome = tossedTerrain.level().getBiome(blockPos);
        block.cardinalLighting = tossedTerrain.level().dimensionType().cardinalLightType().get();
        block.lightEngine = tossedTerrain.level().getLightEngine();

        state.block = block;
    }

    @Override
    public void submit(TossedTerrainRenderState state, @NonNull PoseStack poseStack, @NonNull SubmitNodeCollector collector, @NonNull CameraRenderState camera) {
        poseStack.pushPose();

        poseStack.translate(0.0, PIVOT, 0.0);
        float angle = state.ageInTicks * RADIANS_PER_TICK;
        poseStack.mulPose(new Quaternionf().rotationAxis(angle, state.dirZ, 0, -state.dirX));
        poseStack.translate(-PIVOT, -PIVOT, -PIVOT);
        collector.submitMovingBlock(poseStack, state.block);

        poseStack.popPose();

        super.submit(state, poseStack, collector, camera);
    }
}