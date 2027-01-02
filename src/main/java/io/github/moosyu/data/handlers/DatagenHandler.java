package io.github.moosyu.data.handlers;

import io.github.moosyu.Unshattered;
import io.github.moosyu.abilities.data.PainToPower;
import io.github.moosyu.blocks.BreakableTitaniumBlock;
import io.github.moosyu.blocks.TalkingRockBlock;
import io.github.moosyu.blocks.UnshatteredBlocks;
import io.github.moosyu.data.attachments.PlayerPowderAttachment;
import io.github.moosyu.data.attachments.PlayerSkillTreesAttachment;
import io.github.moosyu.data.drops.DropData;
import io.github.moosyu.data.drops.ForgeSlotsDropData;
import io.github.moosyu.data.drops.TokenDropData;
import io.github.moosyu.dialogue.data.*;
import io.github.moosyu.dialogue.data.events.*;
import io.github.moosyu.entities.mob.SeaWitch;
import io.github.moosyu.entities.projectile.SeaSpiritBottle;
import io.github.moosyu.entities.projectile.terrain.TossedTerrainGroup;
import io.github.moosyu.player.skills.TreePerkIdentifiers;
import io.github.moosyu.player.skills.PerkFormulas;
import io.github.moosyu.player.skills.SkillTree;
import io.github.moosyu.player.damage.UnshatteredDamageEffect;
import io.github.moosyu.player.fishing.FishingCondition;
import io.github.moosyu.player.fishing.TriggerMiscReward;
import io.github.moosyu.player.fishing.rewards.CoinReward;
import io.github.moosyu.dialogue.quests.Quest;
import io.github.moosyu.dialogue.quests.QuestTypes;
import io.github.moosyu.data.regen.RegenCondition;
import io.github.moosyu.data.regen.RegenPaths.*;
import io.github.moosyu.data.regions.*;
import io.github.moosyu.data.datagen.*;
import io.github.moosyu.entities.UnshatteredEntities;
import io.github.moosyu.entities.mob.Frosty;
import io.github.moosyu.entities.mob.Yeti;
import io.github.moosyu.entities.npc.*;
import io.github.moosyu.entities.projectile.FallingIcicle;
import io.github.moosyu.entities.projectile.terrain.TossedTerrain;
import io.github.moosyu.player.foraging.TreeDefinition;
import io.github.moosyu.player.foraging.TreeType;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.core.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.joml.Vector2i;

import javax.annotation.Nullable;
import java.util.*;
import java.util.concurrent.CompletableFuture;

import static io.github.moosyu.Unshattered.MODID;

@EventBusSubscriber(modid = MODID)
public class DatagenHandler {
    @SubscribeEvent
    public static void onGatherDataClient(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        event.createProvider(UnshatteredModelProvider::new);
        event.createProvider(UnshatteredEquipmentAssetProvider::new);
        event.createProvider(UnshatteredBlockTagsProvider::new);
        event.createProvider(UnshatteredItemTagsProvider::new);
        event.createProvider(UnshatteredEntityTagsProvider::new);
        event.createProvider(UnshatteredDataMapProvider::new);
        event.createProvider(UnshatteredSoundDefinitionsProvider::new);
        event.createProvider(UnshatteredRecipeProvider.Runner::new);
        event.createProvider(ParticleDescriptionProvider::new);

        RegistrySetBuilder registrySetBuilder = new RegistrySetBuilder().add(DataPackRegistryHandler.REGION_REGISTRY_KEY, bootstrap -> {
                    bootstrap.register(UnshatteredRegions.PLAINS_REGION, new Region(0xFF71AD1C, RegionTemperatureTypes.COMFORTABLE, false));
                    bootstrap.register(UnshatteredRegions.DEFAULT_REGION, new Region(0xFFFFFFFF, RegionTemperatureTypes.COLD, false));
                    bootstrap.register(UnshatteredRegions.FORGOTTEN_DWELLING, new Region(0xFFCCD9E3, RegionTemperatureTypes.COMFORTABLE, false));
                    bootstrap.register(UnshatteredRegions.HYTHE, new Region(0xFFB1FA96, RegionTemperatureTypes.COMFORTABLE, false));
                    bootstrap.register(UnshatteredRegions.SKY, new Region(0xFF96E3FA, RegionTemperatureTypes.COLD, false));
                    bootstrap.register(UnshatteredRegions.OASIS, new Region(0xFFF1E9E0, RegionTemperatureTypes.COMFORTABLE, false));
                    bootstrap.register(UnshatteredRegions.JERRY_WORKSHOP, new Region(0xFF55FFFF, RegionTemperatureTypes.COLD, false));
                }).add(DataPackRegistryHandler.REGION_BOUNDARY_REGISTRY_KEY, bootstrap -> {
                    HolderGetter<Region> regions = bootstrap.lookup(DataPackRegistryHandler.REGION_REGISTRY_KEY);

                    createRegionBoundary(bootstrap, new BoundaryCoordinates(new Vector2i(-2048, -2048), new Vector2i(2048, 2048), Integer.MIN_VALUE, 200, 0), UnshatteredRegions.DEFAULT_REGION, regions);
                    createRegionBoundary(bootstrap, new BoundaryCoordinates(new Vector2i(-2048, -2048), new Vector2i(2048, 2048), 200, Integer.MAX_VALUE, 0), UnshatteredRegions.SKY, regions);
                    createRegionBoundary(bootstrap, new BoundaryCoordinates(new Vector2i(-846, 688), new Vector2i(-1119, 825), 1), UnshatteredRegions.PLAINS_REGION, regions);
                    createRegionBoundary(bootstrap, new BoundaryCoordinates(new Vector2i(-1035, 837), new Vector2i(-1070, 805), 2), UnshatteredRegions.FORGOTTEN_DWELLING, regions);
                    createRegionBoundary(bootstrap, new BoundaryCoordinates(new Vector2i(-864, 707), new Vector2i(-937, 792), 2), UnshatteredRegions.HYTHE, regions);
                }).add(DataPackRegistryHandler.DIALOGUE_TREE_REGISTRY_KEY, bootstrap -> {
                    createDialogueTree(bootstrap,
                            TalkingRockBlock.ROCK_IDENTIFIER,
                            new DialogueTree(List.of(
                                    createDialogueOriginWithSelfFlag(
                                            0,
                                            new DialogueNode(Component.literal("hi, im a rock"),
                                                    true,
                                                    new DialogueChoice(Component.literal("interesting"),
                                                            new DialogueNode(Component.literal("im glad you think so :)"))
                                                    ),
                                                    new DialogueChoice(Component.literal("..."))
                                            ),
                                            TalkingRockBlock.HI_MESSAGE_IDENTIFIER),
                                    createDialogueOriginWithSelfFlag(1,
                                            new DialogueNode(Component.literal("you've already spoken to me"),
                                                    true,
                                                    new DialogueChoice(Component.literal("i know right"),
                                                            new DialogueNode(Component.literal("does seem that way"),
                                                                    false,
                                                                    new DialogueChoice(Component.literal("..."),
                                                                            new GiveItemDialogueEvent(BuiltInRegistries.ITEM
                                                                                    .wrapAsHolder(Items.DIAMOND), 1)
                                                                    )
                                                            )
                                                    )
                                            ),
                                            List.of(TalkingRockBlock.HI_MESSAGE_IDENTIFIER),
                                            List.of(),
                                            List.of(),
                                            TalkingRockBlock.HI2_MESSAGE_IDENTIFIER
                                    ),
                                    createDialogueOrigin(2,
                                            new DialogueNode(Component.literal("find my pages"),
                                                    true,
                                                    new DialogueChoice(Component.literal("i guess"),
                                                            List.of(TalkingRockBlock.ROCKS_QUEST),
                                                            new StartQuestDialogueEvent(TalkingRockBlock.ROCKS_QUEST)),
                                                    new DialogueChoice(Component.literal("no thanks"),
                                                            new DialogueNode(Component.literal("yeah ok i see how it is between us now"))
                                                    )

                                            ),
                                            List.of(TalkingRockBlock.HI2_MESSAGE_IDENTIFIER),
                                            List.of(TalkingRockBlock.ROCKS_QUEST)
                                    )
                            ))
                    );

                    // got claude to make me a little webpage to help create these so i wouldnt go off the rails (sorry ocean) so this is just gonna look a little nasty
                    createDialogueTree(bootstrap,
                            JotraelineGreatforge.JOTRAELINE_GREATFORGE_IDENTIFIER,
                            new DialogueTree(List.of(new DialogueTreeOrigin(0,
                                    new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.introduction"),
                                            Optional.of(List.of(
                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.jotraeline_greatforge.player_drills_choice"),
                                                            Optional.of(
                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.player_drills"),
                                                                            Optional.of(List.of(
                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                            Optional.of(
                                                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.introduction_go_on"),
                                                                                                            Optional.of(List.of(
                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.jotraeline_greatforge.player_sorry_choice"),
                                                                                                                            Optional.of(
                                                                                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.player_sorry"),
                                                                                                                                            Optional.of(List.of(
                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                            Optional.of(
                                                                                                                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.introduction_flow"),
                                                                                                                                                                            Optional.of(List.of(
                                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.jotraeline_greatforge.player_yes_choice"),
                                                                                                                                                                                            Optional.of(
                                                                                                                                                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.player_yes"),
                                                                                                                                                                                                            false,
                                                                                                                                                                                                            new DialogueChoice(Component.literal("..."), new OpenDrillAttachmentEvent())
                                                                                                                                                                                                    )
                                                                                                                                                                                            ),
                                                                                                                                                                                            Optional.empty(), List.of(JotraelineGreatforge.INTRODUCTION_MESSAGE_IDENTIFIER),
                                                                                                                                                                                            Optional.empty()),
                                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_no_choice"),
                                                                                                                                                                                            Optional.of(
                                                                                                                                                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.player_no"),
                                                                                                                                                                                                            Optional.of(List.of(
                                                                                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                                                                                            Optional.of(
                                                                                                                                                                                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.introduction_scowl"),
                                                                                                                                                                                                                                            true,
                                                                                                                                                                                                                                            new DialogueChoice(Component.literal("...")))
                                                                                                                                                                                                                            ),
                                                                                                                                                                                                                            Optional.empty(),
                                                                                                                                                                                                                            List.of(JotraelineGreatforge.ANGRY_IDENTIFIER),
                                                                                                                                                                                                                            Optional.empty()
                                                                                                                                                                                                                    )
                                                                                                                                                                                                            )),
                                                                                                                                                                                                            false
                                                                                                                                                                                                    )
                                                                                                                                                                                            ),
                                                                                                                                                                                            Optional.empty(), List.of(),
                                                                                                                                                                                            Optional.empty())
                                                                                                                                                                            )),
                                                                                                                                                                            true)),
                                                                                                                                                            Optional.empty(), List.of(),
                                                                                                                                                            Optional.empty())
                                                                                                                                            )),
                                                                                                                                            false)),
                                                                                                                            Optional.empty(), List.of(),
                                                                                                                            Optional.empty())
                                                                                                            )),
                                                                                                            true)),
                                                                                            Optional.empty(), List.of(),
                                                                                            Optional.empty())
                                                                            )),
                                                                            false)),
                                                            Optional.empty(), List.of(),
                                                            Optional.empty()),
                                                    new DialogueChoice(Component.literal("..."),
                                                            Optional.of(
                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.introduction_smrik"),
                                                                            Optional.of(List.of(
                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.jotraeline_greatforge.player_sure_choice"),
                                                                                            Optional.empty(),
                                                                                            Optional.empty(), List.of(JotraelineGreatforge.INTRODUCTION_MESSAGE_IDENTIFIER),
                                                                                            Optional.of(new OpenDrillAttachmentEvent())),
                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.jotraeline_greatforge.player_no_thanks_choice"))
                                                                            )),
                                                                            true)
                                                            ),
                                                            Optional.empty(),
                                                            List.of(JotraelineGreatforge.INTRODUCTION_MESSAGE_IDENTIFIER),
                                                            Optional.empty())
                                            )),
                                            true),
                                    Optional.empty(),
                                    List.of()),
                                    createDialogueOrigin(2,
                                            new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.still_angry"),
                                                    true,
                                                    new DialogueChoice(Component.literal("..."), new StartQuestDialogueEvent(JotraelineGreatforge.APOLOGY_TOUR))
                                            ),
                                            List.of(JotraelineGreatforge.ANGRY_IDENTIFIER),
                                            List.of()
                                    ),
                                    createDialogueOrigin(1,
                                            new DialogueNode(Component.translatable("dialogue.unshattered.jotraeline_greatforge.greeting"), true, new DialogueChoice(Component.literal("..."), new OpenDrillAttachmentEvent())),
                                            List.of(JotraelineGreatforge.INTRODUCTION_MESSAGE_IDENTIFIER),
                                            List.of()
                                    )
                            ))
                    );

                    createDialogueTree(bootstrap,
                            WoolWeaver.WOOL_WEAVER_IDENTIFIER,
                            new DialogueTree(List.of(new DialogueTreeOrigin(1,
                                    new DialogueNode(Component.translatable("dialogue.unshattered.wool_weaver.greeting"),
                                            true,
                                            new DialogueChoice(Component.translatable("dialogue.unshattered.wool_weaver.player_yeah_choice"),
                                                    new DialogueNode(Component.translatable("dialogue.unshattered.wool_weaver.player_yeah"),
                                                            false,
                                                            new DialogueChoice(Component.literal("..."),
                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.wool_weaver.meant_to_be"),
                                                                            true,
                                                                            new DialogueChoice(Component.translatable("dialogue.unshattered.wool_weaver.player_woolhead_choice"),
                                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.wool_weaver.player_woolhead"),
                                                                                            false,
                                                                                            new DialogueChoice(Component.literal("..."),
                                                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.wool_weaver.woolhead"),
                                                                                                            true,
                                                                                                            new DialogueChoice(Component.literal("..."), List.of(WoolWeaver.WOOLHEAD_IDENTIFIER), new OpenStoreMenuEvent(UnshatteredEntities.WOOL_WEAVER.get()))
                                                                                                    )
                                                                                            )
                                                                                    )
                                                                            ),
                                                                            new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_no_choice"),
                                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.wool_weaver.vibrant"))
                                                                            )
                                                                    )
                                                            )
                                                    )
                                            ),
                                            new DialogueChoice(Component.translatable("dialogue.unshattered.wool_weaver.player_no_choice"),
                                                    new DialogueNode(Component.translatable("dialogue.unshattered.wool_weaver.player_no"),
                                                            false,
                                                            new DialogueChoice(Component.literal("..."),
                                                                    new DialogueNode(Component.translatable("dialogue.unshattered.wool_weaver.really"),
                                                                            true,
                                                                            new DialogueChoice(Component.translatable("dialogue.unshattered.wool_weaver.okay"), new OpenStoreMenuEvent(UnshatteredEntities.WOOL_WEAVER.get())),
                                                                            new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_no_choice"))
                                                                    )
                                                            )
                                                    )
                                            )
                                    ),
                                    List.of(WoolWeaver.INTRODUCTION_MESSAGE_IDENTIFIER))
                            ))
                    );

                    createDialogueTree(bootstrap,
                            Bubu.BUBU_IDENTIFIER,
                            new DialogueTree(List.of(new DialogueTreeOrigin(0,
                                    new DialogueNode(Component.translatable("dialogue.unshattered.bubu_introduction"),
                                            true,
                                            new DialogueChoice(Component.literal("..."),
                                                    new OpenStoreMenuEvent(UnshatteredEntities.BUBU.get()))
                                    )
                            )))
                    );

                    createDialogueTree(bootstrap,
                            Forger.FORGER_IDENTIFIER,
                            new DialogueTree(List.of(
                                    new DialogueTreeOrigin(0,
                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_introduction"), true,
                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.forger_player_name_choice"),
                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_name"), false,
                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.forger_player_forge"),
                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_forge"), true,
                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.player_divan"),
                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_divan"), true,
                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_divan_2"), true,
                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.player_dwarven_lords"),
                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords"), true,
                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_2"), true,
                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_3"), true,
                                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_4"), true,
                                                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_dialogue_finished"), true,
                                                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_yes_choice"), new OpenForgeEvent()),
                                                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_no_choice"))
                                                                                                                                                                                            )
                                                                                                                                                                                    )
                                                                                                                                                                            )
                                                                                                                                                                    )
                                                                                                                                                            )
                                                                                                                                                    )
                                                                                                                                            )
                                                                                                                                    )
                                                                                                                            )
                                                                                                                    ),
                                                                                                                    new DialogueChoice(Component.literal("..."), new OpenForgeEvent())
                                                                                                            )
                                                                                                    )
                                                                                            )
                                                                                    ),
                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.player_dwarven_lords"),
                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords"), true,
                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_2"), true,
                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_3"), true,
                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_4"), true,
                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_dialogue_finished"), true,
                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_yes_choice"), new OpenForgeEvent()),
                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_no_choice"))
                                                                                                                                                            )
                                                                                                                                                    )
                                                                                                                                            )
                                                                                                                                    )
                                                                                                                            )
                                                                                                                    )
                                                                                                            )
                                                                                                    )
                                                                                            )
                                                                                    ),
                                                                                    new DialogueChoice(Component.literal("..."), new OpenForgeEvent())
                                                                            )
                                                                    )
                                                            )
                                                    ),
                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.forger_player_forge"),
                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_forge"), true,
                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.player_divan"),
                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_divan"), true,
                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_divan_2"), true,
                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.player_dwarven_lords"),
                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords"), true,
                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_2"), true,
                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_3"), true,
                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_4"), true,
                                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_dialogue_finished"), true,
                                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_yes_choice")),
                                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_no_choice"))
                                                                                                                                                                            )
                                                                                                                                                                    )
                                                                                                                                                            )
                                                                                                                                                    )
                                                                                                                                            )
                                                                                                                                    )
                                                                                                                            )
                                                                                                                    )
                                                                                                            )
                                                                                                    ),
                                                                                                    new DialogueChoice(Component.literal("..."), new OpenForgeEvent())
                                                                                            )
                                                                                    )
                                                                            )
                                                                    ),
                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.player_dwarven_lords"),
                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords"), true,
                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_2"), true,
                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_3"), true,
                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_lords_4"), true,
                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.player_divan"),
                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_divan"), true,
                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_divan_2"), true,
                                                                                                                                                                    new DialogueChoice(Component.literal("..."),
                                                                                                                                                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_dialogue_finished"), true,
                                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_yes_choice")),
                                                                                                                                                                                    new DialogueChoice(Component.translatable("dialogue.unshattered.generic.player_no_choice"))
                                                                                                                                                                            )
                                                                                                                                                                    )
                                                                                                                                                            )
                                                                                                                                                    )
                                                                                                                                            )
                                                                                                                                    ),
                                                                                                                                    new DialogueChoice(Component.literal("..."), new OpenForgeEvent())
                                                                                                                            )
                                                                                                                    )
                                                                                                            )
                                                                                                    )
                                                                                            )
                                                                                    )
                                                                            )
                                                                    ),
                                                                    new DialogueChoice(Component.literal("..."), new OpenForgeEvent())
                                                            )
                                                    )
                                            ),
                                            Optional.empty(),
                                            List.of(Forger.FORGER_INTRODUCTION)
                                    ),
                                    new DialogueTreeOrigin(1,
                                            new DialogueNode(Component.translatable("dialogue.unshattered.forger_player_return"),
                                                    true,
                                                    new DialogueChoice(Component.literal("..."), new OpenForgeEvent())
                                            ),
                                            Optional.of(new DialogueFlagRequirements(List.of(Forger.FORGER_INTRODUCTION), List.of())),
                                            List.of()
                                    )
                            ))
                    );

                    createDialogueTree(bootstrap,
                            Jenny.JENNY_IDENTIFIER,
                            new DialogueTree(List.of(new DialogueTreeOrigin(2,
                                    new DialogueNode(Component.translatable("dialogue.unshattered.jenny_introduction"),
                                            true,
                                            new DialogueChoice(Component.literal("..."), new OpenStoreMenuEvent(UnshatteredEntities.JENNY.get()))),
                                    List.of(Jenny.JENNY_INTRODUCTION))
                            ))
                    );

                    createDialogueTree(bootstrap,
                            Einary.EINARY_IDENTIFIER,
                            new DialogueTree(List.of(new DialogueTreeOrigin(1,
                                    new DialogueNode(Component.translatable("dialogue.unshattered.einary_introduction"),
                                            true,
                                            new DialogueChoice(Component.literal("..."), new OpenStoreMenuEvent(UnshatteredEntities.EINARY.get()))),
                                    List.of(Einary.EIANARY_INTRODUCTION)),

                                    new DialogueTreeOrigin(0,
                                            new DialogueNode(Component.literal("dialogue.unshattered.einary_return"),
                                                    true,
                                                    new DialogueChoice(Component.literal("..."), new OpenStoreMenuEvent(UnshatteredEntities.EINARY.get()))
                                            )
                                    )
                            ))
                    );
                }).add(DataPackRegistryHandler.QUEST_REGISTRY_KEY, bootstrap -> {
                    createQuest(bootstrap, TalkingRockBlock.ROCKS_QUEST, List.of(), QuestTypes.NOVICE, new GiveItemDialogueEvent(BuiltInRegistries.ITEM.wrapAsHolder(Items.STONE), 1));
                    createQuest(bootstrap, JotraelineGreatforge.APOLOGY_TOUR, List.of(), QuestTypes.NOVICE, null);
                }).add(DataPackRegistryHandler.REGEN_PATH_REGISTRY_KEY, bootstrap -> {
                    createRegenPathWithBlocks(bootstrap, "stone", List.of(UnshatteredBlocks.BREAKABLE_STONE_BLOCK.get(),
                                    UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(),
                                    Blocks.BEDROCK
                            ), 120
                    );

                    createRegenPathWithBlocks(bootstrap, "coal", List.of(UnshatteredBlocks.BREAKABLE_COAL_ORE_BLOCK.get(),
                            UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(), Blocks.BEDROCK),
                            150
                    );

                    createRegenPathWithBlocks(bootstrap, "iron", List.of(UnshatteredBlocks.BREAKABLE_IRON_ORE_BLOCK.get(),
                            UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(), Blocks.BEDROCK),
                            150
                    );

                    createRegenPathWithBlocks(bootstrap, "copper", List.of(UnshatteredBlocks.BREAKABLE_COPPER_ORE_BLOCK.get(),
                            UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(), Blocks.BEDROCK),
                            150
                    );

                    createRegenPathWithBlocks(bootstrap,"gold", List.of(UnshatteredBlocks.BREAKABLE_GOLD_ORE_BLOCK.get(),
                            UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(), Blocks.BEDROCK),
                            150
                    );

                    createRegenPathWithBlocks(bootstrap, "redstone", List.of(UnshatteredBlocks.BREAKABLE_REDSTONE_ORE_BLOCK.get(),
                            UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(), Blocks.BEDROCK),
                            150
                    );

                    createRegenPathWithBlocks(bootstrap, "emerald", List.of(UnshatteredBlocks.BREAKABLE_EMERALD_ORE_BLOCK.get(),
                            UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(), Blocks.BEDROCK),
                            150
                    );

                    createRegenPathWithBlocks(bootstrap, "diamond", List.of(UnshatteredBlocks.BREAKABLE_DIAMOND_ORE_BLOCK.get(),
                            UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(), Blocks.BEDROCK),
                            150
                    );

                    createRegenPathWithBlocks(bootstrap, "lapis", List.of(UnshatteredBlocks.BREAKABLE_LAPIS_ORE_BLOCK.get(),
                                    UnshatteredBlocks.BREAKABLE_COBBLESTONE_BLOCK.get(), Blocks.BEDROCK),
                            150
                    );

                    createRegenPathWithBlocks(bootstrap, "pure_diamond", List.of(UnshatteredBlocks.PURE_DIAMOND_BLOCK.get(),
                            Blocks.BEDROCK),
                            200
                    );

                    createRegenPathWithBlocks(bootstrap, "obsidian", List.of(UnshatteredBlocks.BREAKABLE_OBSIDIAN_BLOCK.get(),
                                    Blocks.BEDROCK),
                            240
                    );

                    createRegenPathWithBlocks(bootstrap, "fig_wood", List.of(UnshatteredBlocks.BREAKABLE_FIG_LOG_BLOCK.get(),
                            Blocks.AIR),
                            200
                    );

                    createRegenPathWithBlocks(bootstrap, "oak_wood", List.of(UnshatteredBlocks.BREAKABLE_OAK_LOG_BLOCK.get(),
                                    Blocks.AIR),
                            200
                    );

                    createRegenPathWithBlocks(bootstrap, "birch_wood", List.of(UnshatteredBlocks.BREAKABLE_BIRCH_LOG_BLOCK.get(),
                                    Blocks.AIR),
                            200
                    );

                    createRegenPathWithBlocks(bootstrap, "spruce_wood", List.of(UnshatteredBlocks.BREAKABLE_SPRUCE_LOG_BLOCK.get(),
                                    Blocks.AIR),
                            200
                    );

                    createRegenPathWithBlocks(bootstrap, "jungle_wood", List.of(UnshatteredBlocks.BREAKABLE_JUNGLE_LOG_BLOCK.get(),
                                    Blocks.AIR),
                            200
                    );

                    createRegenPathWithBlocks(bootstrap, "acacia_wood", List.of(UnshatteredBlocks.BREAKABLE_ACACIA_LOG_BLOCK.get(),
                                    Blocks.AIR),
                            200
                    );

                    createRegenPathWithBlocks(bootstrap, "dark_oak_wood", List.of(UnshatteredBlocks.BREAKABLE_DARK_OAK_LOG_BLOCK.get(),
                                    Blocks.AIR),
                            200
                    );

                    createRegenPathWithBlocks(bootstrap, "oak_leaf", List.of(Blocks.OAK_LEAVES,
                                    Blocks.AIR),
                            200
                    );

                    createRegenPath(bootstrap,
                            "soft_mithril",
                            List.of(UnshatteredBlocks.BREAKABLE_SOFT_MITHRIL_BLOCK.get().defaultBlockState(), Blocks.BEDROCK.defaultBlockState()),
                            220,
                            1,
                            new RegenPath.RegenVariant(UnshatteredBlocks.BREAKABLE_TITANIUM_BLOCK.get()
                                    .defaultBlockState()
                                    .setValue(BreakableTitaniumBlock.ORIGIN,
                                            BreakableTitaniumBlock.MithrilOrigin.SOFT
                                    ),
                                    0.005f
                            ),
                            null
                    );

                    createRegenPath(bootstrap,
                            "hard_mithril",
                            List.of(UnshatteredBlocks.BREAKABLE_HARD_MITHRIL_BLOCK.get().defaultBlockState(), Blocks.BEDROCK.defaultBlockState()),
                            220,
                            1,
                            new RegenPath.RegenVariant(UnshatteredBlocks.BREAKABLE_TITANIUM_BLOCK.get()
                                    .defaultBlockState()
                                    .setValue(BreakableTitaniumBlock.ORIGIN,
                                            BreakableTitaniumBlock.MithrilOrigin.HARD
                                    ),
                                    0.005f
                            ),
                            null
                    );

                    createRegenPath(bootstrap,
                            "cobbled_mithril",
                            List.of(UnshatteredBlocks.BREAKABLE_COBBLED_MITHRIL_BLOCK.get().defaultBlockState(), Blocks.BEDROCK.defaultBlockState()),
                            220,
                            1,
                            new RegenPath.RegenVariant(UnshatteredBlocks.BREAKABLE_TITANIUM_BLOCK.get()
                                    .defaultBlockState()
                                    .setValue(BreakableTitaniumBlock.ORIGIN,
                                            BreakableTitaniumBlock.MithrilOrigin.COBBLED
                                    ),
                                    0.005f
                            ),
                            null
                    );

                    createRegenPathWithBlocks(bootstrap, "ice", List.of(UnshatteredBlocks.BREAKABLE_ICE_BLOCK.get(), Blocks.AIR), 220);

                    createCropRegenPath(bootstrap, Blocks.WHEAT, UnshatteredBlocks.BREAKABLE_WHEAT_BLOCK.get(), 7);

                    createCropRegenPath(bootstrap,
                            Blocks.POTATOES,
                            UnshatteredBlocks.BREAKABLE_POTATO_BLOCK.get(),
                            4,
                            new RegenPath.RegenVariant(UnshatteredBlocks.GIANT_POTATO.get().defaultBlockState(), 0.01f),
                            null
                    );

                    createCropRegenPath(bootstrap,
                            Blocks.CARROTS,
                            UnshatteredBlocks.BREAKABLE_CARROT_BLOCK.get(),
                            4,
                            new RegenPath.RegenVariant(UnshatteredBlocks.GIANT_CARROT.get().defaultBlockState(), 0.01f),
                            null
                    );


                    createRegenPathWithBlocks(bootstrap, "pumpkin", List.of(UnshatteredBlocks.BREAKABLE_PUMPKIN_BLOCK.get(), Blocks.AIR), 560);

                    createRegenPathWithBlocks(bootstrap, "melon", List.of(UnshatteredBlocks.BREAKABLE_MELON_BLOCK.get(), Blocks.AIR), 560);

                    createRegenPathWithBlocks(bootstrap, "sand", List.of(UnshatteredBlocks.BREAKABLE_SAND_BLOCK.get(), Blocks.SANDSTONE), 180);

                    createRegenPathWithBlocks(bootstrap, "red_mushroom", List.of(UnshatteredBlocks.BREAKABLE_RED_MUSHROOM.get(), Blocks.AIR), 400);

                    createRegenPathWithBlocks(bootstrap, "brown_mushroom", List.of(UnshatteredBlocks.BREAKABLE_BROWN_MUSHROOM.get(), Blocks.AIR), 400);

                    createRegenPathWithBlocks(bootstrap, "red_mushroom_block", List.of(UnshatteredBlocks.BREAKABLE_RED_MUSHROOM_BLOCK.get(), Blocks.AIR), 600);

                    createRegenPathWithBlocks(bootstrap, "brown_mushroom_block", List.of(UnshatteredBlocks.BREAKABLE_BROWN_MUSHROOM_BLOCK.get(), Blocks.AIR), 600);

                    createRegenPath(bootstrap,
                            "cactus",
                            List.of(UnshatteredBlocks.BREAKABLE_CACTUS_BLOCK.get().defaultBlockState(),
                                    Blocks.AIR.defaultBlockState()
                            ),
                            500,
                            1,
                            null,
                            RegenCondition.NOT_ABOVE_AIR
                    );

                    createRegenPath(bootstrap,
                            "sugarcane",
                            List.of(UnshatteredBlocks.BREAKABLE_SUGARCANE_BLOCK.get().defaultBlockState(), Blocks.AIR.defaultBlockState()),
                            500,
                            1,
                            null,
                            RegenCondition.NOT_ABOVE_AIR
                    );

                    createRegenPathWithBlocks(bootstrap, "cocoa", List.of(UnshatteredBlocks.BREAKABLE_COCOA_BEAN_BLOCK.get(), Blocks.AIR), 600);
                }).add(DataPackRegistryHandler.FISHING_MISC_REWARD_KEY, bootstrap -> {
                    bootstrap.register(createMiscRewardResourceKey("skills.messages.unshattered.fishing.good_catch"), new CoinReward(25000,
                            5000,
                            "good_catch",
                            0xFF810AF3,
                            100.0f,
                            Optional.of(List.of(FishingCondition.WATER)),
                            20.0d,
                            Optional.of(1))
                    );

                    bootstrap.register(createMiscRewardResourceKey("skills.messages.unshattered.fishing.great_catch"), new CoinReward(100000,
                            250000,
                            "great_catch",
                            0xFFFFAA00,
                            1000.0f,
                            Optional.of(List.of(FishingCondition.WATER)),
                            5.0d,
                            Optional.of(5))
                    );

                    bootstrap.register(createMiscRewardResourceKey("skills.messages.unshattered.fishing.outstanding_catch"), new CoinReward(500000,
                            1000000,
                            "outstanding_catch",
                            0xFFFF55FF,
                            10000.0f,
                            Optional.of(List.of(FishingCondition.WATER)),
                            1.0d,
                            Optional.of(10))
                    );
                }).add(Registries.DAMAGE_TYPE, bootstrap -> {
                    createDamageType(bootstrap, PainToPower.BLOOD_CHALICE_DAMAGE_TYPE);
                    createDamageType(bootstrap, TossedTerrainGroup.TERRAIN_CRUSH);
                    createDamageType(bootstrap, TossedTerrain.TERRAIN_HIT);
                    createDamageType(bootstrap, FallingIcicle.ICICLE_SKEWER);
                    createDamageType(bootstrap, Frosty.FROSTY_SNOWBALL_DAMAGE_TYPE);
                    createDamageType(bootstrap, Yeti.ICE_BREATH_DAMAGE_TYPE);
                    createDamageType(bootstrap, Yeti.SLAM_DAMAGE_TYPE);
                    createDamageType(bootstrap, UnshatteredDamageEffect.UNSHATTERED_DAMAGE_EFFECT_DAMAGE_TYPE);
                    createDamageType(bootstrap, SeaWitch.WHIP);
                    createDamageType(bootstrap, SeaSpiritBottle.SEA_SPIRIT_COLLISION);
                }).add(DataPackRegistryHandler.TREE_REGISTRY_KEY, bootstrap -> {
                    TreeDefinition[] definitions = {new TreeDefinition(Level.OVERWORLD, new HashMap<>(Map.ofEntries(
                            Map.entry(new BlockPos(-10, 63, 0), BuiltInRegistries.BLOCK.getValue(UnshatteredUtils.getUnshatteredIdentifier("breakable_spruce_log")).defaultBlockState()),
                            Map.entry(new BlockPos(-10, 64, 0), BuiltInRegistries.BLOCK.getValue(UnshatteredUtils.getUnshatteredIdentifier("breakable_spruce_log")).defaultBlockState()),
                            Map.entry(new BlockPos(-10, 65, 0), BuiltInRegistries.BLOCK.getValue(UnshatteredUtils.getUnshatteredIdentifier("breakable_spruce_log")).defaultBlockState()),
                            Map.entry(new BlockPos(-9, 65, 0), BuiltInRegistries.BLOCK.getValue(UnshatteredUtils.getUnshatteredIdentifier("breakable_spruce_log")).defaultBlockState().setValue(BlockStateProperties.AXIS, Direction.Axis.X)),
                            Map.entry(new BlockPos(-10, 66, -1), Blocks.SPRUCE_LEAVES.defaultBlockState().setValue(BlockStateProperties.DISTANCE, 2).setValue(BlockStateProperties.PERSISTENT, true)),
                            Map.entry(new BlockPos(-10, 66, 0), Blocks.SPRUCE_LEAVES.defaultBlockState().setValue(BlockStateProperties.DISTANCE, 1).setValue(BlockStateProperties.PERSISTENT, true)),
                            Map.entry(new BlockPos(-9, 66, 0), Blocks.SPRUCE_LEAVES.defaultBlockState().setValue(BlockStateProperties.DISTANCE, 1).setValue(BlockStateProperties.PERSISTENT, true)),
                            Map.entry(new BlockPos(-10, 67, 0), Blocks.SPRUCE_LEAVES.defaultBlockState().setValue(BlockStateProperties.DISTANCE, 2).setValue(BlockStateProperties.PERSISTENT, true))
                    )), 4, TreeType.SPRUCE)};

                    for (int i = 0; i < definitions.length; i++) {
                        bootstrap.register(ResourceKey.create(DataPackRegistryHandler.TREE_REGISTRY_KEY, UnshatteredUtils.getUnshatteredIdentifier("tree_" + i)),
                                definitions[i]
                        );
                    }
                }).add(DataPackRegistryHandler.SKILL_TREES_REGISTRY_KEY, bootstrap -> {
                    createSkillTree(bootstrap, PlayerSkillTreesAttachment.HOTM, new SkillTree.Builder(5, UnshatteredUtils.PURPLE)
                            // tier 1
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.MINING_SPEED, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.MINING_SPEED, 1, 50, TreePerkIdentifiers.MINING_FORTUNE))
                            // tier 2
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.MINING_SPEED_BOOST, PlayerPowderAttachment.Type.MITHRIL_POWDER, null, 2, 1, Set.of(TreePerkIdentifiers.PICKOBULUS), TreePerkIdentifiers.PRECISION_MINING, TreePerkIdentifiers.LUCK_OF_THE_CAVE))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.PRECISION_MINING, PlayerPowderAttachment.Type.MITHRIL_POWDER, null, 2, 1, TreePerkIdentifiers.MINING_SPEED_BOOST, TreePerkIdentifiers.MINING_FORTUNE))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.MINING_FORTUNE, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.MINING_FORTUNE, 2, 50, TreePerkIdentifiers.MINING_SPEED, TreePerkIdentifiers.PRECISION_MINING, TreePerkIdentifiers.TITANIUM_INSANIUM, TreePerkIdentifiers.EFFICIENT_MINER))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.TITANIUM_INSANIUM, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.TITANIUM_INSANIUM, 2, 50, TreePerkIdentifiers.MINING_FORTUNE, TreePerkIdentifiers.PICKOBULUS))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.PICKOBULUS, PlayerPowderAttachment.Type.MITHRIL_POWDER, null, 2, 1, Set.of(TreePerkIdentifiers.MINING_SPEED_BOOST), TreePerkIdentifiers.TITANIUM_INSANIUM, TreePerkIdentifiers.QUICK_FORGE))
                            // tier 3
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.LUCK_OF_THE_CAVE, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.LUCK_OF_THE_CAVE, 3, 45, TreePerkIdentifiers.OLD_SCHOOL, TreePerkIdentifiers.MINING_SPEED_BOOST))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.EFFICIENT_MINER, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.EFFICIENT_MINER, 3, 100, TreePerkIdentifiers.MOLE, TreePerkIdentifiers.MINING_FORTUNE))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.QUICK_FORGE, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.QUICK_FORGE, 3, 20, TreePerkIdentifiers.SEASONED_MINEMAN, TreePerkIdentifiers.PICKOBULUS))
                            // tier 4
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.OLD_SCHOOL, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.OLD_SCHOOL, 4, 20, TreePerkIdentifiers.STAR_POWDER, TreePerkIdentifiers.LUCK_OF_THE_CAVE, TreePerkIdentifiers.PROFESSIONAL))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.PROFESSIONAL, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.PROFESSIONAL, 4, 140, TreePerkIdentifiers.OLD_SCHOOL, TreePerkIdentifiers.MOLE))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.MOLE, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.MOLE, 4, 200, TreePerkIdentifiers.CORE_OF_THE_MOUNTAIN, TreePerkIdentifiers.PROFESSIONAL, TreePerkIdentifiers.EFFICIENT_MINER, TreePerkIdentifiers.GEM_LOVER))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.GEM_LOVER, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.GEM_LOVER, 4, 20, TreePerkIdentifiers.MOLE, TreePerkIdentifiers.SEASONED_MINEMAN))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.SEASONED_MINEMAN, PlayerPowderAttachment.Type.MITHRIL_POWDER, PerkFormulas.SEASONED_MINEMAN, 4, 100, TreePerkIdentifiers.GOBLIN_KILLER, TreePerkIdentifiers.GEM_LOVER, TreePerkIdentifiers.QUICK_FORGE))
                            // tier 5
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.STAR_POWDER, PlayerPowderAttachment.Type.MITHRIL_POWDER, null, 5, 1, TreePerkIdentifiers.OLD_SCHOOL))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.CORE_OF_THE_MOUNTAIN, PlayerPowderAttachment.Type.MITHRIL_POWDER, null, 5, 5, TreePerkIdentifiers.MOLE))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.GOBLIN_KILLER, PlayerPowderAttachment.Type.MITHRIL_POWDER, null, 5, 1, TreePerkIdentifiers.SEASONED_MINEMAN))
                            .addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTM, 1), 1.0f))
                                    .build()
                            ).addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTM, 2), 1.0f))
                                    .addDropData(new DropData(new ForgeSlotsDropData(1), 1.0f))
                                    .build()
                            ).addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTM, 2), 1.0f))
                                    .addDropData(new DropData(new ForgeSlotsDropData(1), 1.0f))
                                    .build()
                            ).addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTM, 2), 1.0f))
                                    .addDropData(new DropData(new ForgeSlotsDropData(1), 1.0f))
                                    .addExtraReward(Component.translatable("screen.unshattered.skill_tree.access_to_ch").withColor(UnshatteredUtils.MAGENTA))
                                    .build()
                            ).addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTM, 2), 1.0f))
                                    .addDropData(new DropData(new ForgeSlotsDropData(1), 1.0f))
                                    .build()
                            ).addPowderType(PlayerPowderAttachment.Type.MITHRIL_POWDER)
                            .build()
                    );

                    createSkillTree(bootstrap, PlayerSkillTreesAttachment.HOTF, new SkillTree.Builder(5, UnshatteredUtils.GREEN)
                            // tier 1
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.SWEEP, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.SWEEP, 1, 1, TreePerkIdentifiers.FORAGING_FORTUNE))
                            // tier 2
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.DAMAGE_BOOST, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.SWEEP, 2, 1, Set.of(TreePerkIdentifiers.AXE_TOSS), TreePerkIdentifiers.LUCK_OF_THE_FOREST))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.LUCK_OF_THE_FOREST, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.LUCK_OF_THE_FOREST, 2, 40, TreePerkIdentifiers.DAMAGE_BOOST, TreePerkIdentifiers.FORAGING_FORTUNE))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.FORAGING_FORTUNE, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.FORAGING_FORTUNE, 2, 50, TreePerkIdentifiers.LUCK_OF_THE_FOREST, TreePerkIdentifiers.COLLECTOR))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.COLLECTOR, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.COLLECTOR, 2, 50, TreePerkIdentifiers.COLLECTOR, TreePerkIdentifiers.AXE_TOSS))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.AXE_TOSS, PlayerPowderAttachment.Type.FOREST_WHISPERS, null, 2, 1, Set.of(TreePerkIdentifiers.DAMAGE_BOOST), TreePerkIdentifiers.COLLECTOR))
                            // tier 3
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.DEEP_WATERS, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.DEEP_WATERS, 3, 50, TreePerkIdentifiers.LOTTERY, TreePerkIdentifiers.DAMAGE_BOOST))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.HUNTERS_LUCK, PlayerPowderAttachment.Type.FOREST_WHISPERS, null, 3, 50, TreePerkIdentifiers.IRON_LUNGS, TreePerkIdentifiers.FORAGING_FORTUNE))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.GALATEAS_MIGHT, PlayerPowderAttachment.Type.FOREST_WHISPERS, null, 3, 50, TreePerkIdentifiers.PRECISION_CUTTING, TreePerkIdentifiers.AXE_TOSS))
                            // tier 4
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.LOTTERY, PlayerPowderAttachment.Type.FOREST_WHISPERS, null, 4, 1, TreePerkIdentifiers.FOREST_FISHER, TreePerkIdentifiers.DEEP_WATERS, TreePerkIdentifiers.FORAGING_MADNESS))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.FORAGING_MADNESS, PlayerPowderAttachment.Type.FOREST_WHISPERS, null, 4, 1, TreePerkIdentifiers.LOTTERY, TreePerkIdentifiers.IRON_LUNGS))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.IRON_LUNGS, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.IRON_LUNGS, 4, 50, TreePerkIdentifiers.PITH_OF_THE_FOREST, TreePerkIdentifiers.FORAGING_MADNESS, TreePerkIdentifiers.HUNTERS_LUCK, TreePerkIdentifiers.EFFICIENT_FORAGER))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.EFFICIENT_FORAGER, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.EFFICIENT_FORAGER, 4, 100, TreePerkIdentifiers.IRON_LUNGS, TreePerkIdentifiers.PRECISION_CUTTING))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.PRECISION_CUTTING, PlayerPowderAttachment.Type.FOREST_WHISPERS, null, 4, 1, TreePerkIdentifiers.SPEED_BOOST, TreePerkIdentifiers.EFFICIENT_FORAGER, TreePerkIdentifiers.GALATEAS_MIGHT))
                            // tier 5
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.FOREST_FISHER, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.FOREST_FISHER, 5, 40, TreePerkIdentifiers.LOTTERY))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.PITH_OF_THE_FOREST, PlayerPowderAttachment.Type.FOREST_WHISPERS, null, 5, 5, TreePerkIdentifiers.IRON_LUNGS))
                            .addPerk(new SkillTree.Perk(TreePerkIdentifiers.SPEED_BOOST, PlayerPowderAttachment.Type.FOREST_WHISPERS, PerkFormulas.SPEED_BOOST, 5, 50, TreePerkIdentifiers.PRECISION_CUTTING))
                            .addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTF, 1), 1.0f))
                                    .build()
                            ).addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTF, 2), 1.0f))
                                    .build()
                            ).addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTF, 2), 1.0f))
                                    .build()
                            ).addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTF, 2), 1.0f))
                                    .build()
                            ).addReward(new SkillTree.SkillTreeReward.Builder()
                                    .addDropData(new DropData(new TokenDropData(PlayerSkillTreesAttachment.HOTF, 2), 1.0f))
                                    .build()
                            ).addPowderType(PlayerPowderAttachment.Type.FOREST_WHISPERS)
                            .build()
                    );
        });

        DatapackBuiltinEntriesProvider datapackProvider = new DatapackBuiltinEntriesProvider(packOutput, lookupProvider, registrySetBuilder, Set.of(MODID));
        event.addProvider(datapackProvider);
        CompletableFuture<HolderLookup.Provider> datapackLookup = datapackProvider.getRegistryProvider();
        generator.addProvider(true, new UnshatteredDamageTypeTagsProvider(packOutput, datapackLookup));

    }

    private static void createSkillTree(BootstrapContext<SkillTree> bootstrap, Identifier identifier, SkillTree skillTree) {
        bootstrap.register(ResourceKey.create(DataPackRegistryHandler.SKILL_TREES_REGISTRY_KEY, identifier), skillTree);
    }

    public static void createDamageType(BootstrapContext<DamageType> bootstrap, ResourceKey<DamageType> damageTypeKey) {
        bootstrap.register(damageTypeKey, new DamageType(damageTypeKey.identifier().getPath(), DamageScaling.NEVER, 1.0f));
    }

    private static void createRegionBoundary(BootstrapContext<RegionBoundary> bootstrap, BoundaryCoordinates boundaryCoordinates, ResourceKey<Region> region, HolderGetter<Region> regions) {
        Holder<Region> regionHolder = regions.getOrThrow(region);

        bootstrap.register(
                ResourceKey.create(DataPackRegistryHandler.REGION_BOUNDARY_REGISTRY_KEY, UnshatteredUtils.getUnshatteredIdentifier(region.identifier().getPath() + "_bounds")),
                new RegionBoundary(regionHolder, boundaryCoordinates)
        );
    }

    private static void createDialogueTree(BootstrapContext<DialogueTree> bootstrap, Identifier dialogueTreeIdentifier, DialogueTree dialogueTree) {
        bootstrap.register(ResourceKey.create(DataPackRegistryHandler.DIALOGUE_TREE_REGISTRY_KEY, dialogueTreeIdentifier), dialogueTree);
    }

    private static DialogueTreeOrigin createDialogueOrigin(int priority, DialogueNode dialogueNode, List<Identifier> requiredFlags, List<Identifier> excludedFlags) {
        return new DialogueTreeOrigin(priority, dialogueNode, Optional.of(new DialogueFlagRequirements(requiredFlags, excludedFlags)), List.of());
    }

    /**
     * @return a dialogue tree origin with itself as a flag along with any extra flags to be tracked
     */
    private static DialogueTreeOrigin createDialogueOriginWithSelfFlag(int priority, DialogueNode dialogueNode, List<Identifier> requiredFlags, List<Identifier> excludedFlags, List<Identifier> extraSetFlags, Identifier treeOriginIdentifier) {
        List<Identifier> combinedSetFlags = new ArrayList<>(1 + extraSetFlags.size());
        combinedSetFlags.add(treeOriginIdentifier);
        combinedSetFlags.addAll(extraSetFlags);

        return new DialogueTreeOrigin(priority, dialogueNode, Optional.of(new DialogueFlagRequirements(requiredFlags, excludedFlags)), combinedSetFlags);
    }

    /**
     * @return a dialogue tree origin with itself as a flag to be tracked
     */
    private static DialogueTreeOrigin createDialogueOriginWithSelfFlag(int priority, DialogueNode dialogueNode, Identifier treeOriginIdentifier) {
        return new DialogueTreeOrigin(priority, dialogueNode, List.of(treeOriginIdentifier));
    }

    private static void createQuest(BootstrapContext<Quest> bootstrap, Identifier questIdentifier, List<Quest.Stage> stages, QuestTypes questTypes, @Nullable DialogueTriggeredEvent questCompleteEvent) {
        if (stages.isEmpty()) {
            Unshattered.LOGGER.error("attempt to datagen a quest without any stages failed!");
        } else {
            bootstrap.register(ResourceKey.create(DataPackRegistryHandler.QUEST_REGISTRY_KEY, questIdentifier), new Quest(questTypes, stages, Optional.ofNullable(questCompleteEvent)));
        }
    }

    private static void createRegenPathWithBlocks(BootstrapContext<RegenPath> bootstrap, String identifier, List<Block> blocks, int regenTicks) {
        bootstrap.register(ResourceKey.create(DataPackRegistryHandler.REGEN_PATH_REGISTRY_KEY, UnshatteredUtils.getUnshatteredIdentifier(identifier)),
                new RegenPath(blocks.stream().map(Block::defaultBlockState).toList(), regenTicks));
    }

    private static void createRegenPath(BootstrapContext<RegenPath> bootstrap, String identifier, List<BlockState> blocks, int regenTicks, int stagesIncremented, @Nullable RegenPath.RegenVariant variant, @Nullable RegenCondition condition) {
        bootstrap.register(ResourceKey.create(DataPackRegistryHandler.REGEN_PATH_REGISTRY_KEY, UnshatteredUtils.getUnshatteredIdentifier(identifier)),
                new RegenPath(blocks, regenTicks, stagesIncremented, Optional.ofNullable(variant), Optional.ofNullable(condition)));
    }

    private static void createRegenPath(BootstrapContext<RegenPath> bootstrap, String identifier, List<BlockState> blocks, int regenTicks) {
        bootstrap.register(ResourceKey.create(DataPackRegistryHandler.REGEN_PATH_REGISTRY_KEY, UnshatteredUtils.getUnshatteredIdentifier(identifier)),
                new RegenPath(blocks, regenTicks));
    }

    /**
     * @param blockStateCrop crop that presumably has seven unbreakable stages to get block states from
     * @param finalStageCrop the final growth stage
     */
    private static void createCropRegenPath(BootstrapContext<RegenPath> bootstrap, Block blockStateCrop, Block finalStageCrop, int stages) {
        createCropRegenPath(bootstrap, blockStateCrop, finalStageCrop, stages, null, null);
    }

    /**
     * @param blockStateCrop crop that presumably has seven unbreakable stages to get block states from
     * @param finalStageCrop the final growth stage
     */
    private static void createCropRegenPath(BootstrapContext<RegenPath> bootstrap, Block blockStateCrop, Block finalStageCrop, int stages, RegenPath.RegenVariant regenVariant, @Nullable RegenCondition condition) {
        List<BlockState> blockStates = new ArrayList<>();
        blockStates.add(finalStageCrop.defaultBlockState());

        for (int stage = stages - 1; stage >= 0; stage--) {
            blockStates.add(blockStateCrop.defaultBlockState().setValue(CropBlock.AGE, stage));
        }

        createRegenPath(bootstrap, BuiltInRegistries.BLOCK.getKey(finalStageCrop).getPath(), blockStates, 200, stages - 1, regenVariant, condition);
    }

    private static ResourceKey<TriggerMiscReward> createMiscRewardResourceKey(String path) {
        return ResourceKey.create(DataPackRegistryHandler.FISHING_MISC_REWARD_KEY, UnshatteredUtils.getUnshatteredIdentifier(path));
    }
}
