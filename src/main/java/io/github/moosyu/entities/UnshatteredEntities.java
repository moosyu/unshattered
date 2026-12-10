package io.github.moosyu.entities;

import io.github.moosyu.entities.decoration.GroundIndicator;
import io.github.moosyu.entities.decoration.present.Present;
import io.github.moosyu.entities.mob.*;
import io.github.moosyu.entities.mob.Frosty;
import io.github.moosyu.entities.npc.*;
import io.github.moosyu.entities.projectile.FallingIcicle;
import io.github.moosyu.entities.projectile.HomingBee;
import io.github.moosyu.entities.projectile.SeaSpiritBottle;
import io.github.moosyu.entities.projectile.terrain.TossedTerrain;
import io.github.moosyu.entities.projectile.terrain.TossedTerrainGroup;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static io.github.moosyu.Unshattered.MODID;

public class UnshatteredEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.createEntities(MODID);

    public static final Supplier<EntityType<GraveyardZombieVillager>> GRAVEYARD_ZOMBIE_VILLAGER = ENTITY_TYPES.register(
            "graveyard_zombie_villager", () -> EntityType.Builder.of(GraveyardZombieVillager::new, MobCategory.MONSTER)
                    .sized(1.0f, 1.0f)
                    // A multiplicative factor (scalar) used by mobs that spawn in varying sizes.
                    // In vanilla, these are only slimes and magma cubes, both of which use 4.0f.
                    .spawnDimensionsScale(4.0f)
                    // The eye height, in blocks from the bottom of the size. Defaults to height * 0.85.
                    // This must be called after #sized to have an effect.
                    .eyeHeight(0.5f)
                    // Prevents the entity from being saved to disk.
                    .noSave()
                    // Disables a rule in the spawn handler that limits the distance at which entities can spawn.
                    // This means that no matter the distance to the player, this entity can spawn.
                    // Vanilla enables this for pillagers and shulkers.
                    .canSpawnFarFromPlayer()
                    // The range in which the entity is kept loaded by the client, in chunks.
                    // Vanilla values for this vary, but it's often something around 8 or 10. Defaults to 5.
                    // Be aware that if this is greater than the client's chunk view distance,
                    // then that chunk view distance is effectively used here instead.
                    .clientTrackingRange(8)
                    // How often update packets are sent for this entity, in once every x ticks. This is set to higher values
                    // for entities that have predictable movement patterns, for example projectiles. Defaults to 3.
                    .updateInterval(10)
                    // Build the entity type using a resource key. The second parameter should be the same as the entity id.
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("graveyard_zombie_villager")))
    );

    public static final Supplier<EntityType<HomingBee>> HOMING_BEE = ENTITY_TYPES.register(
            "homing_bee",
            () -> EntityType.Builder.<HomingBee>of(HomingBee::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.7f, 0.6f)
                    .eyeHeight(0.3f)
                    .updateInterval(1)
                    .noSave()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("homing_bee")))
    );

    public static final Supplier<EntityType<JotraelineGreatforge>> JOTRAELINE_GREATFORGE = ENTITY_TYPES.register(
            "jotraeline_greatforge",
            () -> EntityType.Builder.of(JotraelineGreatforge::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.6f, 1.8f)
                    .eyeHeight(1.62f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, JotraelineGreatforge.JOTRAELINE_GREATFORGE_IDENTIFIER))
    );

    public static final Supplier<EntityType<WoolWeaver>> WOOL_WEAVER = ENTITY_TYPES.register(
            "wool_weaver",
            () -> EntityType.Builder.of(WoolWeaver::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.6f, 1.8f)
                    .eyeHeight(1.62f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, WoolWeaver.WOOL_WEAVER_IDENTIFIER))
    );

    public static final Supplier<EntityType<Forger>> FORGER = ENTITY_TYPES.register(
            "forger",
            () -> EntityType.Builder.of(Forger::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.6f, 1.8f)
                    .eyeHeight(1.62f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Forger.FORGER_IDENTIFIER))
    );

    public static final Supplier<EntityType<Bubu>> BUBU = ENTITY_TYPES.register(
            "bubu",
            () -> EntityType.Builder.of(Bubu::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.6f, 1.8f)
                    .eyeHeight(1.62f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Bubu.BUBU_IDENTIFIER))
    );

    public static final Supplier<EntityType<Jenny>> JENNY = ENTITY_TYPES.register(
            "jenny",
            () -> EntityType.Builder.of(Jenny::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.6f, 1.8f)
                    .eyeHeight(1.62f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Jenny.JENNY_IDENTIFIER))
    );

    public static final Supplier<EntityType<SneakyCreeper>> SNEAKY_CREEPER = ENTITY_TYPES.register(
            "sneaky_creeper",
            () -> EntityType.Builder.of(SneakyCreeper::new, MobCategory.MONSTER)
                    .noLootTable()
                    .sized(0.6f, 1.7f)
                    .clientTrackingRange(8)
                    .notInPeaceful()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("sneaky_creeper")))
    );

    public static final Supplier<EntityType<LapisZombie>> LAPIS_ZOMBIE = ENTITY_TYPES.register(
            "lapis_zombie",
            () -> EntityType.Builder.of(LapisZombie::new, MobCategory.MONSTER)
                    .noLootTable()
                    .sized(0.6f, 1.95f)
                    .eyeHeight(1.74f)
                    .passengerAttachments(2.0125f)
                    .ridingOffset(-0.7f)
                    .clientTrackingRange(8)
                    .notInPeaceful()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("lapis_zombie")))
    );

    public static final Supplier<EntityType<SlimeChild>> SLIME_CHILD = ENTITY_TYPES.register(
            "slime_child",
            () -> EntityType.Builder.of(SlimeChild::new, MobCategory.MONSTER)
                    .noLootTable()
                    .sized(1.04f, 1.04f)
                    .eyeHeight(0.65f)
                    .clientTrackingRange(10)
                    .notInPeaceful()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("slime_child")))
    );

    public static final Supplier<EntityType<EmeraldSlime>> EMERALD_SLIME = ENTITY_TYPES.register(
            "emerald_slime",
            () -> EntityType.Builder.of(EmeraldSlime::new, MobCategory.MONSTER)
                    .noLootTable()
                    .sized(1.56f, 1.56f)
                    .eyeHeight(0.975f)
                    .clientTrackingRange(10)
                    .notInPeaceful()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("emerald_slime")))
    );

    public static final Supplier<EntityType<MassiveEmeraldSlime>> MASSIVE_EMERALD_SLIME = ENTITY_TYPES.register(
            "massive_emerald_slime",
            () -> EntityType.Builder.of(MassiveEmeraldSlime::new, MobCategory.MONSTER)
                    .noLootTable()
                    .sized(4.16f, 4.16f)
                    .eyeHeight(2.6f)
                    .clientTrackingRange(10)
                    .notInPeaceful()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("massive_emerald_slime")))
    );

    public static final Supplier<EntityType<Rhys>> RHYS = ENTITY_TYPES.register(
            "rhys",
            () -> EntityType.Builder.of(Rhys::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.6f, 1.8f)
                    .eyeHeight(1.62f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Rhys.RHYS_IDENTIFIER))
    );

    public static final Supplier<EntityType<SkeletonMiner>> SKELETON_MINER = ENTITY_TYPES.register(
            "skeleton_miner",
            () -> EntityType.Builder.of(SkeletonMiner::new, MobCategory.MONSTER)
                    .noLootTable()
                    .sized(0.6f, 1.8f)
                    .eyeHeight(1.62f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("skeleton_miner")))
    );

    public static final Supplier<EntityType<RedstonePigman>> REDSTONE_PIGMAN = ENTITY_TYPES.register(
            "redstone_pigman",
            () -> EntityType.Builder.of(RedstonePigman::new, MobCategory.MONSTER)
                    .noLootTable()
                    .fireImmune()
                    .sized(0.6f, 1.95f)
                    .eyeHeight(1.79f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("redstone_pigman")))
    );

    public static final Supplier<EntityType<SeaWalker>> SEA_WALKER = ENTITY_TYPES.register(
            "sea_walker",
            () -> EntityType.Builder.of(SeaWalker::new, MobCategory.MONSTER)
                    .noLootTable()
                    .sized(0.6f, 1.95f)
                    .eyeHeight(1.74f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("sea_walker")))
    );

    public static final Supplier<EntityType<OasisSheep>> OASIS_SHEEP = ENTITY_TYPES.register(
            "oasis_sheep",
            () -> EntityType.Builder.of(OasisSheep::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.9f, 1.3f)
                    .eyeHeight(1.235f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("oasis_sheep")))
    );

    public static final Supplier<EntityType<OasisRabbit>> OASIS_RABBIT = ENTITY_TYPES.register(
            "oasis_rabbit",
            () -> EntityType.Builder.of(OasisRabbit::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.49f, 0.6f)
                    .eyeHeight(0.59f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("oasis_rabbit")))
    );

    public static final Supplier<EntityType<FrozenSteve>> FROZEN_STEVE = ENTITY_TYPES.register(
            "frozen_steve",
            () -> EntityType.Builder.of(FrozenSteve::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.6f, 1.95f)
                    .eyeHeight(1.74f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("frozen_steve")))
    );

    public static final DeferredHolder<EntityType<?>, EntityType<Present>> PRESENT = ENTITY_TYPES.register(
            "present",
            () -> EntityType.Builder.<Present>of(Present::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(3)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("present")))
    );

    public static final Supplier<EntityType<Einary>> EINARY = ENTITY_TYPES.register(
            "einary",
            () -> EntityType.Builder.of(Einary::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.6f, 1.8f)
                    .eyeHeight(1.62f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Einary.EINARY_IDENTIFIER))
    );

    public static final Supplier<EntityType<Grinch>> GRINCH = ENTITY_TYPES.register(
            "grinch",
            () -> EntityType.Builder.of(Grinch::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.6f, 1.95f)
                    .eyeHeight(1.74f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("grinch")))
    );

    public static final Supplier<EntityType<Frosty>> FROSTY = ENTITY_TYPES.register(
            "frosty",
            () -> EntityType.Builder.of(Frosty::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(0.7f, 1.9f)
                    .eyeHeight(1.7f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("frosty")))
    );

    public static final Supplier<EntityType<Yeti>> YETI = ENTITY_TYPES.register(
            "yeti",
            () -> EntityType.Builder.of(Yeti::new, MobCategory.CREATURE)
                    .noLootTable()
                    .sized(1.6f, 2.6f)
                    .eyeHeight(2.4f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("yeti")))
    );

    public static final DeferredHolder<EntityType<?>, EntityType<TossedTerrainGroup>> YETI_TOSSED_TERRAIN_GROUP = ENTITY_TYPES.register(
            "yeti_tossed_terrain_group",
            () -> EntityType.Builder.of(TossedTerrainGroup::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(5.0f, 3.0f)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .noSave()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("yeti_tossed_terrain_group")))
            );

    public static final DeferredHolder<EntityType<?>, EntityType<GroundIndicator>> GROUND_INDICATOR = ENTITY_TYPES.register(
            "ground_indicator",
            () -> EntityType.Builder.of(GroundIndicator::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0, 0)
                    .clientTrackingRange(10)
                    .updateInterval(20)
                    .noSave()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("ground_indicator")))
            );

    public static final DeferredHolder<EntityType<?>, EntityType<TossedTerrain>> YETI_TOSSED_TERRAIN = ENTITY_TYPES.register(
            "yeti_tossed_terrain",
            () -> EntityType.Builder.of(TossedTerrain::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(1.0f, 1.0f)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .noSave()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("yeti_tossed_terrain")))
    );

    public static final DeferredHolder<EntityType<?>, EntityType<FallingIcicle>> FALLING_ICICLE = ENTITY_TYPES.register(
            "falling_icicle",
            () -> EntityType.Builder.of(FallingIcicle::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(1.0f, 3.0f)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .noSave()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("falling_icicle")))
    );

    public static final Supplier<EntityType<SeaWitch>> SEA_WITCH = ENTITY_TYPES.register(
            "sea_witch",
            () -> EntityType.Builder.of(SeaWitch::new, MobCategory.MONSTER)
                    .noLootTable()
                    .sized(0.6f, 3.2f)
                    .eyeHeight(2.3f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("sea_witch")))
    );

    public static final DeferredHolder<EntityType<?>, EntityType<SeaSpiritBottle>> SEA_SPIRIT = ENTITY_TYPES.register(
            "sea_spirit",
            () -> EntityType.Builder.of(SeaSpiritBottle::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.25f, 0.25f)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, UnshatteredUtils.getUnshatteredIdentifier("sea_spirit")))
    );
}
