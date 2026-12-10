package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.ActiveAbility;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.entities.projectile.terrain.TossedTerrainGroup;
import io.github.moosyu.entities.projectile.terrain.YetiTossShape;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

import static io.github.moosyu.util.UnshatteredUtils.GRAVITY;

public class TerrainToss extends ActiveAbility {
    public static final double MAX_RANGE = 24.0;
    // blocks/tick horizontally
    public static final double H_SPEED = 1.2;
    public static final int MIN_TICKS = 6;
    public static final int MAX_TICKS = 40;

    public TerrainToss() {
        // update mana to 40 when done testing
        super(new ItemAbility(40, 20, 0));
    }

    /**
     * so if the player is jumping or falling close to the ground they can still throw
     * @return the solid block below the player, or null if there isn't one within 4 blocks
     */
    private static @Nullable BlockPos findGround(Player player) {
        Level level = player.level();
        BlockPos.MutableBlockPos pos = player.blockPosition().below().mutable();

        for (int i = 0; i < 4; i++) {
            if (!level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()) {
                return pos.immutable();
            }

            pos.move(Direction.DOWN);
        }

        return null;
    }

    @Override
    protected boolean canActivate(AbilityCall call) {
        return findGround(call.player()) != null;
    }

    @Override
    protected void onActivate(AbilityCall call, boolean refreshing) {
        if (!(call.player() instanceof ServerPlayer player)) {
            return;
        }

        BlockPos ground = findGround(player);
        if (ground == null) {
            return;
        }

        throwTerrain(ground, player.level(), player, player.pick(MAX_RANGE, 1.0f, false).getLocation(), Blocks.AIR, 1.0f, 1.5);
    }

    /**
     * @return flightTime
     */
    public static int throwTerrain(BlockPos blockPosCenter, Level level, Entity owner, Vec3 targetPosition, Block fallbackBlock, float heightMultiplier, double startYOffset) {
        // EntityDataAccessor works better with lists than arrays
        List<BlockState> sampled = new ArrayList<>(YetiTossShape.OFFSETS.size());

        // had an array earlier but here we are i guess
        for (int i = 0; i < YetiTossShape.OFFSETS.size(); i++) {
            BlockState sample = level.getBlockState(blockPosCenter.offset(YetiTossShape.OFFSETS.get(i)));
            if (sample.getRenderShape() == RenderShape.MODEL) {
                sampled.add(sample);
            } else {
                sampled.add(fallbackBlock.defaultBlockState());
            }
        }

        TossedTerrainGroup tossedTerrainGroup = new TossedTerrainGroup(UnshatteredEntities.YETI_TOSSED_TERRAIN_GROUP.get(), level);
        tossedTerrainGroup.setOwner(owner);
        tossedTerrainGroup.setBlockStates(sampled);

        Vec3 eye = owner.getEyePosition();
        Vec3 startPosition = new Vec3(eye.x, eye.y + startYOffset, eye.z);
        tossedTerrainGroup.setPos(startPosition.x, startPosition.y, startPosition.z);

        // if the ray never hit anything this is just max range
        Vec3 displacement = targetPosition.subtract(startPosition);
        Vec3 horizontal = new Vec3(displacement.x, 0, displacement.z);
        double horizontalDist = horizontal.length();
        double timeScale = Math.sqrt(heightMultiplier);
        int flightTime = Mth.clamp((int) Math.ceil(horizontalDist / H_SPEED * timeScale), MIN_TICKS, (int) Math.ceil(MAX_TICKS * timeScale));
        Vec3 vx = horizontalDist > UnshatteredUtils.VECTOR_ZERO_SIZE ? horizontal.scale(1.0 / flightTime) : Vec3.ZERO;
        double vy = (displacement.y + GRAVITY * flightTime * (flightTime - 1) / 2.0) / flightTime;

        tossedTerrainGroup.setDeltaMovement(vx.x, vy, vx.z);
        level.addFreshEntity(tossedTerrainGroup);

        return flightTime;
    }
}