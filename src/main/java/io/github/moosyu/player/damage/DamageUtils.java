package io.github.moosyu.player.damage;

import io.github.moosyu.abilities.*;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.attachments.PlayerCurrencyAttachment;
import io.github.moosyu.data.attachments.PlayerStateAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.datagen.UnshatteredEntityTagsProvider;
import io.github.moosyu.data.regions.TemperatureTypes;
import io.github.moosyu.items.ItemType;
import io.github.moosyu.items.enchantments.UnshatteredEnchantmentEffects;
import io.github.moosyu.packets.DamageNumberPacket;
import io.github.moosyu.packets.DeathSoundEffectPacket;
import io.github.moosyu.packets.WeakHitSoundEffectPacket;
import io.github.moosyu.util.UnshatteredUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.*;

import static io.github.moosyu.data.attachments.UnshatteredAttachments.PLAYER_CURRENCY;
import static io.github.moosyu.data.attachments.UnshatteredAttachments.PLAYER_STATE;

public final class DamageUtils {
    public static final List<FerocityHit> SCHEDULED_FEROCITY_ATTACKS = new ArrayList<>();
    public static final int FEROCITY_COOLDOWN = 4;
    public static final int INVULNERABILITY_TIME_MAX = 20;
    // eg a player with no stats does 1 when hitting with fists
    public static final int BASE_DAMAGE = 1;

    /**
     * runs damage code for a player attacking an entity that factors in unshattered damage attributes and checks skill requirements.
     * @param player player dealing damage
     * @param target target attempting to be damaged
     * @param damage base damage prior to modification by stats
     * @param useAttackStrength whether attack strength should be applied on this attack
     * @param weapon the weapon (or random itemstack) used to attack
     * @param triggerAbilities whether the attack should trigger abilities. should be true for most normal attacks, only really to stop cascades of an ability triggering itself
     * @param useMana whether the attack damage should be scaled with mana (for magic attacks)
     * @param knockback whether to apply knockback
     */
    public static void playerDealDamage(Player player, LivingEntity target, double damage, boolean useAttackStrength, ItemStack weapon, boolean triggerAbilities, boolean useMana, boolean knockback) {
        if (!player.isCreative() && target.is(EntityType.ARMOR_STAND)) {
            return;
        }

        if (player.level().isClientSide()) {
            target.hurtClient(target.damageSources().playerAttack(player));
        } else if (!target.isDeadOrDying()) {
            ItemType itemType = UnshatteredUtils.getItemType(weapon);
            ServerPlayer serverPlayer = (ServerPlayer) player;
            AbilityEvent abilityEvent = new AbilityEvent.DealDamage(serverPlayer, target, damage, itemType);

            try (AbilityScope scope = AbilityScope.open(serverPlayer, AbilityTriggerType.PLAYER_DEAL_DAMAGE, abilityEvent)) {
                if (scope.results.get(AbilityResult.CANCEL_EVENT)) {
                    return;
                }

                float attackStrength = player.getAttackStrengthScale(0.0f);
                double critDamage = 0.0d;
                boolean weakAttack = attackStrength < 0.9f;
                double damageBonus = 0.0d;

                for (Object2IntMap.Entry<Holder<Enchantment>> entry : weapon.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY).entrySet()) {
                    Optional<ResourceKey<Enchantment>> key = entry.getKey().unwrapKey();
                    if (key.isEmpty()) {
                        continue;
                    }

                    Optional<UnshatteredEnchantmentEffects.UnshatteredSimpleEffect> effect = UnshatteredEnchantmentEffects.getEffect(key.get());
                    if (effect.isPresent()
                            && effect.get() instanceof UnshatteredEnchantmentEffects.DamageComplexEffect damageEffect
                            && damageEffect.checkPassesEffectRequirement(player, target)
                    ) {
                        damageBonus += damageEffect.getEffectBonus(entry.getIntValue());
                    }
                }

                if (useAttackStrength && weakAttack) {
                    PacketDistributor.sendToPlayer(serverPlayer, new WeakHitSoundEffectPacket());
                    // just to further disincentivise spam clicking on weapons where you aren't meant to be
                    attackStrength /= 2;
                } else {
                    critDamage = player.getRandom().nextDouble() * 100.0 < player.getAttributeValue(UnshatteredAttributeValue.CRITICAL_CHANCE.holder)
                            ? player.getAttributeValue(UnshatteredAttributeValue.CRITICAL_DAMAGE.holder)
                            : 0.0d;
                }

                // trying out doing this instead of long things of multiplying and adding, i think it's more readable but idk about it just yet
                damage += damageBonus;
                damage *= (1 + (critDamage / 20));
                damage *= player.getAttributeValue(UnshatteredAttributeValue.FINAL_DAMAGE_MODIFIER.holder);

                if (useAttackStrength) {
                    damage *= attackStrength;
                }

                if (useMana) {
                    damage *= Math.max(player.getAttributeValue(UnshatteredAttributeValue.MANA.holder) / 50, 1);
                } else {
                    damage *= (1 + (player.getAttributeValue(UnshatteredAttributeValue.STRENGTH.holder) / 20));
                }

                AttributeInstance targetHealth = target.getAttribute(UnshatteredAttributeValue.CURRENT_HEALTH.holder);

                if (targetHealth != null) {
                    boolean usingHitCount = target.is(UnshatteredEntityTagsProvider.HIT_COUNT_HEALTH);
                    boolean crit = critDamage > 0.0d;

                    if (crit) {
                        // displays crit particles
                        player.crit(target);
                        target.playSound(SoundEvents.PLAYER_ATTACK_CRIT, 1.0f, 1.0f);
                    }

                    if (usingHitCount) {
                        damage = 1;
                    }

                    // divided by 10 when displayed so multiplied here
                    serverPlayer.awardStat(Stats.DAMAGE_DEALT, (int) (damage * 10));

                    Vec3 preHitMovement = target.getDeltaMovement();

                    if ((targetHealth.getBaseValue() - damage) > 0) {
                        targetHealth.setBaseValue(targetHealth.getBaseValue() - damage);
                        // fake hit to trigger some of the effects which i cant be bothered replicating
                        target.hurtServer((ServerLevel) target.level(), target.damageSources().playerAttack(player), 0.0f);

                        double ferocityAmount = player.getAttributeValue(UnshatteredAttributeValue.FEROCITY.holder);
                        if (ferocityAmount > 0 && player.getData(UnshatteredAttachments.PLAYER_FEROCITY_COOLDOWN) <= 0) {
                            // shouldn't ever be negative so id hope this is fine
                            int prevHundredPlace = (int) (ferocityAmount / 100.0);
                            double nextHundredDiff = ferocityAmount - (prevHundredPlace * 100);
                            int ferocityHits = prevHundredPlace;

                            if ((player.getRandom().nextDouble() * 100.0d) < nextHundredDiff) {
                                ferocityHits++;
                            }

                            for (int i = 0; i < ferocityHits; i++) {
                                SCHEDULED_FEROCITY_ATTACKS.add(new FerocityHit(target, FEROCITY_COOLDOWN + ((FEROCITY_COOLDOWN / 2) * i), damage, player, i == 0));
                            }

                            player.setData(UnshatteredAttachments.PLAYER_FEROCITY_COOLDOWN, FEROCITY_COOLDOWN * 2);
                        }
                        // has to be placed after hurt as hurt sets its own invulnerability
                        target.invulnerableTime = itemType.getInvulnerability();
                    } else {
                        targetHealth.setBaseValue(0.0);
                        target.hurtServer((ServerLevel) target.level(), target.damageSources().playerAttack(player), Integer.MAX_VALUE);
                    }

                    if (!knockback) {
                        target.setDeltaMovement(preHitMovement);
                        target.hurtMarked = true;
                    }

                    PacketDistributor.sendToPlayer(serverPlayer, new DamageNumberPacket((int) damage,
                            target.position(),
                            crit ? DamageType.CRITICAL : DamageType.NORMAL)
                    );
                }

                if (useAttackStrength) {
                    player.resetAttackStrengthTicker();
                }
            }
        }
    }

    /**
     * deal damage to a player
     * @param player player being damaged
     * @param damageDealt damage being dealt to the player
     * @param overrideInvulnerability whether invulnerability stops the attack
     * @param damageSource damage source
     * @return whether the damage killed the player
     */
    public static boolean damagePlayer(Player player, double damageDealt, boolean overrideInvulnerability, DamageSource damageSource) {
        if (player.level().isClientSide()) {
            player.hurtClient(damageSource);
            return false;
        } else {
            if (!(player instanceof ServerPlayer serverPlayer)) {
                return false;
            }

            AbilityEvent.TakeDamage event = new AbilityEvent.TakeDamage(serverPlayer, damageSource, damageDealt);

            try (AbilityScope scope = AbilityScope.open(serverPlayer, AbilityTriggerType.PLAYER_TAKE_DAMAGE, event)) {
                if (scope.results.get(AbilityResult.CANCEL_EVENT)) {
                    return false;
                }

                PlayerStateAttachment states = player.getData(PLAYER_STATE.get());
                double playerHealth = states.getStatValue(PlayerStateAttachment.Stat.HEALTH);
                double effectiveDamage = damageDealt;

                if (!overrideInvulnerability) {
                    if (states.getInvulnerableTime() > INVULNERABILITY_TIME_MAX / 2) {
                        if (damageDealt <= states.getLastHitAmount()) return false;
                        effectiveDamage = damageDealt - states.getLastHitAmount();
                    }
                    states.setLastHitAmount(damageDealt);
                    states.setInvulnerableTime(INVULNERABILITY_TIME_MAX);
                }

                boolean killed = playerHealth - effectiveDamage <= 0.0d;

                // it's divided by 10 when displayed so this is just kind of a work-around
                serverPlayer.awardStat(Stats.DAMAGE_TAKEN, (int) (effectiveDamage * 10));
                if (!killed) {
                    states.decreaseStatValue(PlayerStateAttachment.Stat.HEALTH, effectiveDamage, player);
                } else {
                    int coinsLost;

                    PlayerCurrencyAttachment currency = player.getData(PLAYER_CURRENCY.get());
                    BlockPos spawnPos = player.level().getRespawnData().pos();
                    // uses the vanilla death message for the damage source, the text itself is overridden in the lang file
                    Component deathMessage = Component.literal("☠ ").append(damageSource.getLocalizedDeathMessage(player));

                    // greed makes you lose all your coins
                    if (player.getData(UnshatteredAttachments.PLAYER_ABILITIES).activeEffects.containsKey(UnshatteredAbilities.GREED.get().id())) {
                        coinsLost = currency.getCoins();
                    } else if (scope.results.get(AbilityResult.CANCEL_COIN_LOSS)) {
                        coinsLost = 0;
                    } else {
                        coinsLost = currency.getCoins() / 2;
                    }

                    player.teleportTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);
                    player.resetFallDistance();
                    player.setAirSupply(player.getMaxAirSupply());

                    for (ServerPlayer playerOnServer : serverPlayer.level().getServer().getPlayerList().getPlayers()) {
                        if (playerOnServer == serverPlayer) {
                            playerOnServer.sendSystemMessage(deathMessage.copy().withStyle(ChatFormatting.RED).append(Component.literal("!"))
                                    .append(coinsLost > 0 ? Component.literal(" You lost " + String.format("%,d", coinsLost) + " coins.") : Component.empty())
                            );
                        } else {
                            playerOnServer.sendSystemMessage(deathMessage.copy().withStyle(ChatFormatting.RED));
                        }
                    }

                    states.setStatValue(PlayerStateAttachment.Stat.HEALTH, player.getAttributeValue(UnshatteredAttributeValue.MAX_HEALTH.holder), player);
                    states.setStatValue(PlayerStateAttachment.Stat.MANA, player.getAttributeValue(UnshatteredAttributeValue.MANA.holder), player);
                    player.setData(UnshatteredAttachments.PLAYER_TEMPERATURE.get(), TemperatureTypes.BASE_TEMP.getValue());

                    if (coinsLost > 0) {
                        currency.removeCoins(coinsLost);
                        player.syncData(PLAYER_CURRENCY.get());
                    }

                    PacketDistributor.sendToPlayer(serverPlayer, new DeathSoundEffectPacket());
                    states.setCancelledKnockback(true);

                    if (player.isOnFire()) {
                        player.clearFire();
                    }

                    serverPlayer.getStats().setValue(player, Stats.CUSTOM.get(Stats.TIME_SINCE_DEATH), 0);
                    if (damageSource.getEntity() != null) {
                        serverPlayer.getStats().increment(player, Stats.ENTITY_KILLED_BY.get(damageSource.getEntity().getType()), 1);
                    }
                    serverPlayer.getStats().increment(player, Stats.CUSTOM.get(Stats.DEATHS), 1);
                }

                player.invulnerableTime = 0;
                return killed;
            }
        }
    }
}