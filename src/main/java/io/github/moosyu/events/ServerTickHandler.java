package io.github.moosyu.events;

import io.github.moosyu.data.regen.RegenSavedData;
import io.github.moosyu.player.fishing.handlers.ItemFishedHandler;
import io.github.moosyu.player.foraging.TreeDefinition;
import io.github.moosyu.player.foraging.TreeIndex;
import io.github.moosyu.player.foraging.TreeProgress;
import io.github.moosyu.player.foraging.TreeProgressSavedData;
import net.minecraft.core.GlobalPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.Iterator;
import java.util.Map;

import static io.github.moosyu.Unshattered.MODID;
import static io.github.moosyu.player.fishing.handlers.ItemFishedHandler.ACTIVE_LAUNCHES;

@EventBusSubscriber(modid = MODID)
public class ServerTickHandler {
    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        ServerLevel level = server.overworld();

        RegenSavedData regenSavedData = server.overworld().getDataStorage().computeIfAbsent(RegenSavedData.ID);

        Map<GlobalPos, RegenSavedData.RegenState> regen = regenSavedData.regenQueue;
        Iterator<Map.Entry<GlobalPos, RegenSavedData.RegenState>> regenIterator = regen.entrySet().iterator();
        while (regenIterator.hasNext()) {
            Map.Entry<GlobalPos, RegenSavedData.RegenState> entry = regenIterator.next();
            if (!regenSavedData.tickBlock(entry.getKey())) {
                continue;
            }

            ServerLevel regenLevel = server.getLevel(entry.getKey().dimension());
            if (regenLevel == null) {
                continue;
            }

            // regenerateBlock no longer removes the entry itself so we can remove it through the iterator safely
            if (regenSavedData.regenerateBlock(entry.getKey(), regenLevel)) {
                regenIterator.remove();
            }
        }

        TreeProgressSavedData treeProgressSavedData = TreeProgressSavedData.get(server);
        Iterator<Map.Entry<Identifier, TreeProgress>> treeIterator = treeProgressSavedData.modifiedTrees.entrySet().iterator();
        while (treeIterator.hasNext()) {
            Map.Entry<Identifier, TreeProgress> entry = treeIterator.next();
            TreeProgress treeProgress = entry.getValue();

            if (treeProgress.lastBreakTick == -1) {
                continue;
            }

            TreeDefinition treeDefinition = TreeIndex.treeIndex == null ? null : TreeIndex.treeIndex.get(entry.getKey());
            ServerLevel treeLevel = treeDefinition == null ? level : server.getLevel(treeDefinition.dimension());
            if (treeLevel == null) {
                treeLevel = level;
            }

            // tickTree handles felling, locking and staged regeneration, and returns true once the entry can be removed
            if (treeProgressSavedData.tickTree(treeLevel, entry.getKey(), treeProgress)) {
                treeIterator.remove();
            }
        }

        if (!ACTIVE_LAUNCHES.isEmpty()) {
            Iterator<Map.Entry<Entity, ItemFishedHandler.LaunchData>> launchIterator = ACTIVE_LAUNCHES.entrySet().iterator();
            while (launchIterator.hasNext()) {
                Map.Entry<Entity, ItemFishedHandler.LaunchData> mapEntry = launchIterator.next();
                Entity entity = mapEntry.getKey();
                ItemFishedHandler.LaunchData data = mapEntry.getValue();

                if (!entity.isAlive()) {
                    launchIterator.remove();
                    continue;
                }

                long elapsed = entity.level().getGameTime() - data.startTick();

                if (elapsed >= data.durationTicks()) {
                    entity.setDeltaMovement(Vec3.ZERO);
                    entity.setPos(data.target().x, data.target().y, data.target().z);

                    if (entity instanceof Mob mob) {
                        mob.setNoAi(false);
                    }

                    launchIterator.remove();
                    continue;
                }

                double progress = (double) elapsed / data.durationTicks();
                entity.setPos(Mth.lerp(progress, data.start().x, data.target().x),
                        Mth.lerp(progress,
                                Mth.lerp(progress, data.start().y, data.peakY()),
                                Mth.lerp(progress, data.peakY(), data.target().y)
                        ),
                        Mth.lerp(progress, data.start().z, data.target().z));
                entity.setDeltaMovement(Vec3.ZERO);
            }
        }
    }
}
