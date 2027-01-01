package io.github.moosyu.data.attachments;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import io.github.moosyu.data.regions.UnshatteredRegions;
import io.github.moosyu.gui.menus.containers.SackOfSacksContainer;
import io.github.moosyu.gui.menus.containers.SellSlotContainer;
import io.github.moosyu.gui.menus.containers.StorageContainer;
import io.github.moosyu.gui.menus.containers.TalismanContainer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.function.Supplier;

import static io.github.moosyu.Unshattered.MODID;

// copy on death added to all even though the player should never really "die"
public final class UnshatteredAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MODID);

    public static final Supplier<AttachmentType<PlayerSkillsAttachment>> PLAYER_SKILLS = ATTACHMENT_TYPES.register("player_skills", () ->
            AttachmentType.builder(() -> new PlayerSkillsAttachment(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f))
                    .serialize(PlayerSkillsAttachment.CODEC.fieldOf("skills"))
                    .sync(PlayerSkillsAttachment.STREAM_CODEC)
                    .copyOnDeath()
                    .build()
    );

    // no serializer as the blockState should reset on rejoin
    public static final Supplier<AttachmentType<PlayerStateAttachment>> PLAYER_STATE = ATTACHMENT_TYPES.register("player_state", () ->
            AttachmentType.builder(PlayerStateAttachment::new)
                    .sync(new StateSyncHandler())
                    .build()
    );

    public static final Supplier<AttachmentType<PlayerAbilityEffectsAttachment>> PLAYER_ABILITIES = ATTACHMENT_TYPES.register("player_abilities", () ->
            AttachmentType.builder(PlayerAbilityEffectsAttachment::new).build()
    );

    public static final Supplier<AttachmentType<PlayerCurrencyAttachment>> PLAYER_CURRENCY = ATTACHMENT_TYPES.register("player_currency", () ->
            AttachmentType.builder(() -> new PlayerCurrencyAttachment(0, 0, 0))
                    .serialize(PlayerCurrencyAttachment.CODEC.fieldOf("currency"))
                    .sync(PlayerCurrencyAttachment.STREAM_CODEC)
                    .copyOnDeath()
                    .build()
    );

    public static final Supplier<AttachmentType<PlayerRegionAttachment>> PLAYER_REGION = ATTACHMENT_TYPES.register("player_region", () ->
            AttachmentType.builder(() -> new PlayerRegionAttachment(UnshatteredRegions.DEFAULT_REGION, new BlockPos(0, 0, 0)))
                    .serialize(PlayerRegionAttachment.RECORD_CODEC.fieldOf("region"))
                    .sync(PlayerRegionAttachment.STREAM_CODEC)
                    .copyOnDeath()
                    .build()
    );

    public static final Supplier<AttachmentType<Float>> PLAYER_TEMPERATURE = ATTACHMENT_TYPES.register("player_temperature", () ->
            AttachmentType.builder(() -> 37.0f)
                    .serialize(Codec.FLOAT.fieldOf("temperature"))
                    .sync(ByteBufCodecs.FLOAT)
                    .copyOnDeath()
                    .build()
    );

    public static final Supplier<AttachmentType<PlayerFlagsAttachment>> PLAYER_FLAGS = ATTACHMENT_TYPES.register("player_flags_flags", () ->
            AttachmentType.builder(PlayerFlagsAttachment::new)
                    .serialize(PlayerFlagsAttachment.CODEC.fieldOf("flags"))
                    .sync(PlayerFlagsAttachment.STREAM_CODEC)
                    .copyOnDeath()
                    .build()
    );

    public static final Supplier<AttachmentType<Integer>> PLAYER_FEROCITY_COOLDOWN = ATTACHMENT_TYPES.register("player_ferocity_cooldown", () -> AttachmentType.builder(() -> 0).build());

    public static final Supplier<AttachmentType<StorageContainer>> PLAYER_BANK_STORAGE = ATTACHMENT_TYPES.register("player_bank_storage", () -> AttachmentType.serializable(StorageContainer::new).build());

    public static final Supplier<AttachmentType<TalismanContainer>> PLAYER_TALISMAN_STORAGE = ATTACHMENT_TYPES.register("player_talisman_storage", () -> AttachmentType.serializable(TalismanContainer::new).build());

    public static final Supplier<AttachmentType<Integer>> PLAYER_BANK_PAGES = ATTACHMENT_TYPES.register("player_bank_pages", () -> AttachmentType.builder(() -> 1)
            .serialize(Codec.INT.flatXmap(
                    pageCount -> (pageCount <= StorageContainer.MAX_STORAGE_PAGES && pageCount > 0)
                            ? DataResult.success(pageCount)
                            : DataResult.error(() -> "player bank page count too big or too small!!"),
                    DataResult::success
            ).fieldOf("player_bank_pages"))
            .sync(ByteBufCodecs.VAR_INT)
            .build()
    );

    // to store last sell slot history between sessions
    public static final Supplier<AttachmentType<SellSlotContainer>> PLAYER_SELL_SLOT = ATTACHMENT_TYPES.register("player_sell_slot", () -> AttachmentType.serializable(SellSlotContainer::new).build());

    public static final Supplier<AttachmentType<PlayerForgeSlotsAttachment>> PLAYER_FORGE_SLOTS = ATTACHMENT_TYPES.register("player_forge_slots", () ->
            AttachmentType.builder(() -> new PlayerForgeSlotsAttachment(0, List.of()))
                    .serialize(PlayerForgeSlotsAttachment.CODEC.fieldOf("forge_slots"))
                    .sync(PlayerForgeSlotsAttachment.STREAM_CODEC)
                    .copyOnDeath()
                    .build()
    );

    public static final Supplier<AttachmentType<SackOfSacksContainer>> PLAYER_SACK_OF_SACKS_STORAGE = ATTACHMENT_TYPES.register("player_sack_of_sacks_storage", () -> AttachmentType.serializable(SackOfSacksContainer::new).build());

    public static final Supplier<AttachmentType<BlockPos>> MOB_SPAWN_BLOCK_POS = ATTACHMENT_TYPES.register("mob_spawn_block_pos", () ->
            AttachmentType.builder(() -> BlockPos.ZERO)
                    .serialize(BlockPos.CODEC.fieldOf("block_pos"))
                    .build()
    );

    // to track players receiving quest rewards offline
    public static final Supplier<AttachmentType<HashSet<Identifier>>> PLAYER_COMPLETED_QUESTS = ATTACHMENT_TYPES.register("player_completed_quests", () ->
            AttachmentType.<HashSet<Identifier>>builder(() -> new HashSet<>())
                    .serialize(Identifier.CODEC.listOf().xmap(
                            HashSet::new,
                            List::copyOf
                    ).fieldOf("completed_quests"))
                    .copyOnDeath()
                    .build()
    );

    public static final Supplier<AttachmentType<PlayerPowderAttachment>> PLAYER_POWDER = ATTACHMENT_TYPES.register("player_powder", () ->
            AttachmentType.builder(() -> new PlayerPowderAttachment())
                    .serialize(PlayerPowderAttachment.CODEC.fieldOf("powders"))
                    .sync(PlayerPowderAttachment.STREAM_CODEC)
                    .copyOnDeath()
                    .build()
    );

    public static final Supplier<AttachmentType<PlayerSkillTreesAttachment>> PLAYER_SKILL_TREES = ATTACHMENT_TYPES.register("player_skill_trees", () ->
            AttachmentType.builder(() -> new PlayerSkillTreesAttachment(new HashMap<>()))
                    .serialize(PlayerSkillTreesAttachment.CODEC.fieldOf("skill_trees"))
                    .sync(PlayerSkillTreesAttachment.STREAM_CODEC)
                    .copyOnDeath()
                    .build()
    );
}