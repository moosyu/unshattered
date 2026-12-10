package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.*;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.entities.projectile.HomingBee;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class ApianAegis extends Ability {
    public ApianAegis() {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_TAKE_DAMAGE);
    }

    @Override
    public void onTrigger(AbilityCall call) {
        if (call.event() instanceof AbilityEvent.TakeDamage event) {
            ServerPlayer player = event.player();
            ServerLevel level = player.level();
            DamageSource source = event.source();

            if (!(source.getEntity() instanceof LivingEntity attacker) || attacker == player) {
                return;
            }

            Vec3 attackerPosition = attacker.getBoundingBox().getCenter();
            HomingBee bee = new HomingBee(UnshatteredEntities.HOMING_BEE.get(), level, player, attacker, 20);

            float yawRad = player.getYRot() * Mth.DEG_TO_RAD;
            Vec3 forward = new Vec3(-Mth.sin(yawRad), 0, Mth.cos(yawRad));
            double side = level.getRandom().nextBoolean() ? 1.0 : -1.0;
            Vec3 start = player.getEyePosition()
                    .subtract(0, bee.getBbHeight() / 2, 0)
                    .subtract(forward.scale(0.8))
                    .add(new Vec3(-forward.z, 0, forward.x).scale(side * 0.9));

            bee.setPos(start);
            bee.setDeltaMovement(attackerPosition.subtract(start).normalize().scale(HomingBee.SPEED));
            level.addFreshEntity(bee);
        }
    }
}
