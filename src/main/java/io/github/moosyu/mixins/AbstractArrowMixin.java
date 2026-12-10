package io.github.moosyu.mixins;

import com.google.common.collect.Lists;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.player.damage.DamageUtils;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import java.util.List;

@Mixin(AbstractArrow.class)
public abstract class AbstractArrowMixin extends Projectile {
    @Shadow @Nullable private IntOpenHashSet piercingIgnoreEntityIds;
    @Shadow private @Nullable List<Entity> piercedAndKilledEntities;
    @Shadow private ItemStack firedFromWeapon;
    @Shadow private SoundEvent soundEvent;
    @Shadow protected abstract void doKnockback(LivingEntity entity, DamageSource source);
    @Shadow protected abstract void doPostHurtEffects(LivingEntity entity);
    @Shadow protected abstract ItemStack getPickupItem();

    protected AbstractArrowMixin(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    @ModifyConstant(method = "<init>", constant = @Constant(doubleValue = 2.0))
    private double setBaseDamage(double original) {
        if (getOwner() instanceof LivingEntity livingEntity) {
            return livingEntity.getAttributeValue(UnshatteredAttributeValue.DAMAGE.holder);
        } else {
            return original;
        }
    }

    @Inject(method = "onHitEntity", at = @At("HEAD"), cancellable = true)
    private void onHitEntity(EntityHitResult hitResult, CallbackInfo ci) {
        ci.cancel();

        Entity target = hitResult.getEntity();
        AbstractArrow arrow = (AbstractArrow) (Object)this;
        Entity currentOwner = getOwner();
        DamageSource damageSource = arrow.damageSources().arrow(arrow, (currentOwner != null ? currentOwner : arrow));

        if (arrow.getPierceLevel() > 0) {
            if (piercingIgnoreEntityIds == null) {
                piercingIgnoreEntityIds = new IntOpenHashSet(5);
            }

            if (piercedAndKilledEntities == null) {
                piercedAndKilledEntities = Lists.newArrayListWithCapacity(5);
            }

            if (piercingIgnoreEntityIds.size() >= arrow.getPierceLevel() + 1) {
                discard();
                return;
            }

            piercingIgnoreEntityIds.add(target.getId());
        }

        if (currentOwner instanceof LivingEntity livingOwner) {
            livingOwner.setLastHurtMob(target);
        }

        boolean isEnderman = target.is(EntityType.ENDERMAN);
        int remainingFireTicks = target.getRemainingFireTicks();
        if (isOnFire() && !isEnderman) {
            target.igniteForSeconds(5.0f);
        }

        if (isEnderman) {
            return;
        }

        if (target instanceof LivingEntity mob) {
            if (currentOwner instanceof Player player) {
                if (getWeaponItem() != null) {
                    DamageUtils.playerDealDamage(player,
                            mob,
                            getDeltaMovement().length() * player.getAttributeValue(UnshatteredAttributeValue.DAMAGE.holder),
                            false,
                            getWeaponItem(),
                            true,
                            false,
                            true
                    );
                }

                if (!level().isClientSide() && arrow.getPierceLevel() <= 0) {
                    mob.setArrowCount(mob.getArrowCount() + 1);
                }

                doKnockback(mob, damageSource);
                doPostHurtEffects(mob);

                if (mob instanceof Player && currentOwner instanceof ServerPlayer ownerPlayer) {
                    if (!isSilent() && mob != ownerPlayer) {
                        ownerPlayer.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.PLAY_ARROW_HIT_SOUND, 0.0f));
                    }
                }

                if (!target.isAlive() && piercedAndKilledEntities != null) {
                    piercedAndKilledEntities.add(mob);
                }

                if (!level().isClientSide() && currentOwner instanceof ServerPlayer serverPlayer) {
                    if (piercedAndKilledEntities != null) {
                        CriteriaTriggers.KILLED_BY_ARROW.trigger(serverPlayer, piercedAndKilledEntities, firedFromWeapon);
                    } else if (!target.isAlive()) {
                        CriteriaTriggers.KILLED_BY_ARROW.trigger(serverPlayer, List.of(target), firedFromWeapon);
                    }
                }

                playSound(soundEvent, 1.0f, 1.2f / (this.random.nextFloat() * 0.2f + 0.9f));
            } else if (target instanceof ServerPlayer targetPlayer && currentOwner instanceof LivingEntity livingOwner && level() instanceof ServerLevel serverLevel) {
                targetPlayer.hurtServer(serverLevel, damageSource, (float) livingOwner.getAttributeValue(UnshatteredAttributeValue.DAMAGE.holder));
                doPostHurtEffects(targetPlayer);
            }

            if (arrow.getPierceLevel() <= 0) {
                discard();
            }
        } else {
            target.setRemainingFireTicks(remainingFireTicks);
            deflect(ProjectileDeflection.REVERSE, target, owner, false);
            setDeltaMovement(getDeltaMovement().scale(0.2));
            Level level = arrow.level();
            if (level instanceof ServerLevel serverLevel) {
                if (getDeltaMovement().lengthSqr() < 1.0E-7) {
                    if (arrow.pickup == AbstractArrow.Pickup.DISALLOWED) {
                        spawnAtLocation(serverLevel, getPickupItem(), 0.1f);
                    }

                    arrow.discard();
                }
            }
        }
    }

    // disables picking up arrows entirely. infinite arrows should be an early game goal
    // and crafting them will be really easy anyways so hopefully this shouldnt cause issues
    @Inject(method = "playerTouch", at = @At("HEAD"), cancellable = true)
    public void onPlayerTouch(Player player, CallbackInfo ci) {
        ci.cancel();
    }
}