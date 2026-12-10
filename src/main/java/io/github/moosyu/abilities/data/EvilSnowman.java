package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityEvent;
import io.github.moosyu.abilities.ActiveAbility;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.entities.projectile.FallingIcicle;
import io.github.moosyu.sounds.UnshatteredSounds;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class EvilSnowman extends ActiveAbility {
    public static final int ABILITY_DAMAGE = 80;

    public EvilSnowman() {
        super(new ItemAbility(25, 40, 0));
    }

    @Override
    protected void onActivate(AbilityCall call, boolean refreshing) {
        if (call.event() instanceof AbilityEvent.ItemUse event && event.player() instanceof ServerPlayer player) {
            double range = 64.0;
            Level level = player.level();
            HitResult blockHit = player.pick(range, 1.0f, false);
            Vec3 eyePos = player.getEyePosition();
            Vec3 viewVector = player.getViewVector(1.0f);
            Vec3 end = eyePos.add(viewVector.scale(range));
            // so walls block casts
            double blockDistSquared = blockHit.getType() != HitResult.Type.MISS ? blockHit.getLocation().distanceToSqr(eyePos) : Mth.square(range);
            // uses an expanded bounding box to use as scanning region, inflated by 1 just in case an entity is right
            // at the edge of the box
            AABB searchBox = player.getBoundingBox().expandTowards(viewVector.scale(range)).inflate(1.0);
            // the variable is maxValue but im quite sure the value is meant to be squared
            EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(player, eyePos, end, searchBox, Entity::isPickable, blockDistSquared);
            Vec3 location;

            if (entityHit != null) {
                Entity target = entityHit.getEntity();
                location = new Vec3(target.getX(), target.getBoundingBox().maxY, target.getZ());
            } else if (blockHit.getType() != HitResult.Type.MISS) {
                location = blockHit.getLocation();
            } else {
                player.sendSystemMessage(Component.translatable("combat.messages.unshattered.frosty_arm_failed").withColor(UnshatteredUtils.RED), true);
                return;
            }

            BlockPos base = BlockPos.containing(location);

            for (int offset = 4; offset >= 2; offset--) {
                BlockPos candidate = base.above(offset);

                if (!level.isInWorldBounds(candidate)) {
                    continue;
                }

                BlockState state = level.getBlockState(candidate);
                if (state.getCollisionShape(level, candidate).isEmpty()) {
                    FallingIcicle fallingIcicle = new FallingIcicle(UnshatteredEntities.FALLING_ICICLE.get(), level);
                    fallingIcicle.setOwner(player);
                    fallingIcicle.setPos(new Vec3(location.x(), candidate.getY(), location.z()));
                    level.addFreshEntity(fallingIcicle);

                    level.playSound(null, location.x(), candidate.getY(), location.z(), UnshatteredSounds.ICICLE_PLACE, SoundSource.PLAYERS, 1.0f, 1.0f);
                    return;
                }
            }

            player.sendSystemMessage(Component.translatable("combat.messages.unshattered.frosty_arm_failed").withColor(UnshatteredUtils.RED), true);
        }
    }
}
