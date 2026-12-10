package io.github.moosyu.entities.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.moosyu.entities.projectile.terrain.TossedTerrainGroup;
import io.github.moosyu.entities.projectile.terrain.YetiTossShape;
import io.github.moosyu.entities.states.TossedTerrainGroupRenderState;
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

public class YetiTossedTerrainGroupRenderer extends EntityRenderer<TossedTerrainGroup, TossedTerrainGroupRenderState> {
    // i think this is the centre?
    private static final float RADIANS_PER_TICK = 0.3f;
    private static final double PIVOT_X;
    private static final double PIVOT_Y;
    private static final double PIVOT_Z;

    static {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int minZ = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxZ = Integer.MIN_VALUE;

        for (BlockPos offset : YetiTossShape.OFFSETS) {
            minX = Math.min(minX, offset.getX()); maxX = Math.max(maxX, offset.getX());
            minY = Math.min(minY, offset.getY()); maxY = Math.max(maxY, offset.getY());
            minZ = Math.min(minZ, offset.getZ()); maxZ = Math.max(maxZ, offset.getZ());
        }

        PIVOT_X = (minX + maxX + 1) / 2.0 - 0.5;
        PIVOT_Y = (minY + maxY + 1) / 2.0 + 2;
        PIVOT_Z = (minZ + maxZ + 1) / 2.0 - 0.5;
    }

    public YetiTossedTerrainGroupRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public @NonNull TossedTerrainGroupRenderState createRenderState() {
        return new TossedTerrainGroupRenderState();
    }

    @Override
    public void extractRenderState(@NonNull TossedTerrainGroup tossedTerrainGroup, @NonNull TossedTerrainGroupRenderState state, float partialTicks) {
        super.extractRenderState(tossedTerrainGroup, state, partialTicks);

        BlockPos blockPos = BlockPos.containing(tossedTerrainGroup.getX(), tossedTerrainGroup.getBoundingBox().maxY, tossedTerrainGroup.getZ());
        List<BlockState> states = tossedTerrainGroup.getBlockStates();
        Vec3 velocity = tossedTerrainGroup.getDeltaMovement();
        double horizontalMagnitude = Math.sqrt(Mth.square(velocity.x) + Mth.square(velocity.z));

        if (horizontalMagnitude > 0.01) {
            state.dirX = (float) (velocity.x / horizontalMagnitude);
            state.dirZ = (float) (velocity.z / horizontalMagnitude);
        } else {
            // fallback for looking straight up or down
            state.dirX = 0;
            state.dirZ = 1;
        }

        state.blocks.clear();
        for (int i = 0; i < states.size(); i++) {
            MovingBlockRenderState block = new MovingBlockRenderState();
            // rotation gets weird as it moves as the seed will keep changing, this sets a static one
            block.randomSeedPos = new BlockPos(tossedTerrainGroup.getId(), i, 0);
            block.blockPos = blockPos;
            block.blockState = states.get(i);
            block.biome = tossedTerrainGroup.level().getBiome(blockPos);
            block.cardinalLighting = tossedTerrainGroup.level().dimensionType().cardinalLightType().get();
            block.lightEngine = tossedTerrainGroup.level().getLightEngine();
            state.blocks.add(block);
        }
    }

    @Override
    public void submit(TossedTerrainGroupRenderState state, @NonNull PoseStack poseStack, @NonNull SubmitNodeCollector collector, @NonNull CameraRenderState camera) {
        // data hasnt been synced yet if this is true
        if (state.blocks.size() != YetiTossShape.OFFSETS.size()) {
            return;
        }

        poseStack.pushPose();

        // pivot translate -> rotate -> translate back
        float angle = state.ageInTicks * RADIANS_PER_TICK;
        poseStack.translate(PIVOT_X, PIVOT_Y, PIVOT_Z);
        poseStack.mulPose(new Quaternionf().rotationAxis(angle, state.dirZ, 0, -state.dirX));
        poseStack.translate(-PIVOT_X, -PIVOT_Y, -PIVOT_Z);

        for (int i = 0; i < YetiTossShape.OFFSETS.size(); i++) {
            BlockPos offset = YetiTossShape.OFFSETS.get(i);

            poseStack.pushPose();
            poseStack.translate(offset.getX() - 0.5, offset.getY() + 2, offset.getZ() - 0.5);
            collector.submitMovingBlock(poseStack, state.blocks.get(i));
            poseStack.popPose();
        }

        poseStack.popPose();

        super.submit(state, poseStack, collector, camera);
    }
}