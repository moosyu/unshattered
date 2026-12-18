package io.github.moosyu.player.handlers;

import io.github.moosyu.Unshattered;
import io.github.moosyu.data.attachments.PlayerStateAttachment;
import io.github.moosyu.attributes.UnshatteredAttributeValue;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import io.github.moosyu.data.regen.RegenClientCache;
import io.github.moosyu.dialogue.quests.Quest;
import io.github.moosyu.dialogue.quests.QuestSavedData;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static io.github.moosyu.Unshattered.MODID;
import static io.github.moosyu.data.attachments.UnshatteredAttachments.PLAYER_STATE;

@EventBusSubscriber(modid = MODID)
public class PlayerLevelChangeHandler {
    private static final Set<UUID> pendingAttributeUpdates = new HashSet<>();

    @SubscribeEvent
    public static void onPlayerJoin(EntityJoinLevelEvent event) {
        if (event.getEntity() instanceof Player player && player instanceof ServerPlayer serverPlayer) {
            pendingAttributeUpdates.add(player.getUUID());
            player.getData(UnshatteredAttachments.PLAYER_ABILITIES.get()).applyPassiveEffects(serverPlayer);

            HashSet<Identifier> completedQuests = serverPlayer.getData(UnshatteredAttachments.PLAYER_COMPLETED_QUESTS.get());

            int rewards = 0;
            QuestSavedData questSavedData = QuestSavedData.get(serverPlayer.level().getServer());

            for (HashMap.Entry<Identifier, QuestSavedData.QuestStages> entry : questSavedData.quests.entrySet()) {
                Identifier identifier = entry.getKey();
                QuestSavedData.QuestStages questStages = entry.getValue();

                if (questStages.maxStepsReached() && completedQuests.add(identifier)) {
                    rewards++;

                    Quest quest = serverPlayer.registryAccess().lookupOrThrow(DataPackRegistryHandler.QUEST_REGISTRY_KEY).getValue(identifier);
                    if (quest == null) {
                        Unshattered.LOGGER.error("attempted to complete quest with invalid identifier: {}", identifier);
                    } else {
                        quest.questCompleteEvent().ifPresent(dialogueTriggeredEvent -> dialogueTriggeredEvent.trigger(serverPlayer));
                    }
                }
            }

            if (rewards > 1) {
                serverPlayer.sendSystemMessage(Component.translatable("quest.message.unshattered.offline_multiple"));
            } else if (rewards == 1) {
                serverPlayer.sendSystemMessage(Component.translatable("quest.message.unshattered.offline_single"));
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (player.level().isClientSide() || !pendingAttributeUpdates.remove(player.getUUID())) {
            return;
        }

        PlayerStateAttachment stats = player.getData(PLAYER_STATE.get());
        AttributeInstance healthAttribute = player.getAttribute(UnshatteredAttributeValue.MAX_HEALTH.holder);
        AttributeInstance manaAttribute = player.getAttribute(UnshatteredAttributeValue.MANA.holder);

        if (healthAttribute == null || manaAttribute == null) {
            return;
        }

        stats.setStatValue(PlayerStateAttachment.Stat.HEALTH, healthAttribute.getValue(), player);
        stats.setStatValue(PlayerStateAttachment.Stat.MANA, manaAttribute.getValue(), player);
    }

    @SubscribeEvent
    public static void onPlayerLeave(EntityLeaveLevelEvent event) {
        if (event.getEntity() instanceof Player player && player.level().isClientSide()) {
            RegenClientCache.clear();
        }
    }
}
