package io.github.moosyu.abilities.data;

import io.github.moosyu.abilities.Ability;
import io.github.moosyu.abilities.AbilityCall;
import io.github.moosyu.abilities.AbilityEvent;
import io.github.moosyu.abilities.AbilityTriggerType;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.player.damage.UnshatteredDamageSource;
import io.github.moosyu.data.attachments.PlayerAbilityEffectsAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.components.ItemAbility;
import io.github.moosyu.packets.ClientsidePlayerSoundEffectPacket;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.neoforged.neoforge.network.PacketDistributor;

public class PainToPower extends Ability {
    public static final ResourceKey<DamageType> BLOOD_CHALICE_DAMAGE_TYPE = ResourceKey.create(Registries.DAMAGE_TYPE, UnshatteredUtils.getUnshatteredIdentifier("blood_chalice"));

    private static final double FEROCITY_PER_STACK = 20;
    private static final long DURATION_TICKS = 600;

    public PainToPower() {
        super(new ItemAbility(), AbilityTriggerType.PLAYER_STARTED_SNEAKING);
    }

    @Override
    protected void onTrigger(AbilityCall call) {
        if (!(call.event() instanceof AbilityEvent.StartedSneaking(ServerPlayer player))) {
            return;
        }

        AttributeInstance ferocity = player.getAttribute(UnshatteredAttributeValue.FEROCITY.holder);
        AttributeInstance health = player.getAttribute(UnshatteredAttributeValue.MAX_HEALTH.holder);
        if (ferocity == null || health == null) {
            return;
        }

        PacketDistributor.sendToPlayer(player, new ClientsidePlayerSoundEffectPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.TRIDENT_HIT), 1.0f));

        AttributeModifier previous = ferocity.getModifier(id());
        double amount = (previous != null ? previous.amount() : 0) + FEROCITY_PER_STACK;
        ferocity.addOrUpdateTransientModifier(new AttributeModifier(id(), amount, AttributeModifier.Operation.ADD_VALUE));

        // removal is tied to the timer, not to the scope closing (which happens right after onTrigger for this trigger)
        PlayerAbilityEffectsAttachment abilities = player.getData(UnshatteredAttachments.PLAYER_ABILITIES.get());
        abilities.addActiveEffect(id(), DURATION_TICKS, player.level(), () -> {
            AttributeInstance attribute = player.getAttribute(UnshatteredAttributeValue.FEROCITY.holder);
            if (attribute != null) {
                attribute.removeModifier(id());
            }
        });

        UnshatteredDamageSource source = new UnshatteredDamageSource(player.registryAccess()
                .lookupOrThrow(Registries.DAMAGE_TYPE)
                .getOrThrow(BLOOD_CHALICE_DAMAGE_TYPE),
                null,
                player,
                health.getValue() * 0.3,
                true
        );

        player.hurtServer(player.level(), source, 1.0f);
    }
}
