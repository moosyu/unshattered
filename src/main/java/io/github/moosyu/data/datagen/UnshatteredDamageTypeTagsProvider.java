package io.github.moosyu.data.datagen;

import io.github.moosyu.Unshattered;
import io.github.moosyu.abilities.data.PainToPower;
import io.github.moosyu.entities.mob.Frosty;
import io.github.moosyu.entities.mob.Yeti;
import io.github.moosyu.entities.projectile.FallingIcicle;
import io.github.moosyu.entities.projectile.SeaSpiritBottle;
import io.github.moosyu.entities.projectile.terrain.TossedTerrain;
import io.github.moosyu.entities.projectile.terrain.TossedTerrainGroup;
import io.github.moosyu.player.damage.UnshatteredDamageEffect;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.tags.DamageTypeTags;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class UnshatteredDamageTypeTagsProvider extends DamageTypeTagsProvider {
    public UnshatteredDamageTypeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Unshattered.MODID);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider registries) {
        tag(DamageTypeTags.NO_KNOCKBACK)
                .add(PainToPower.BLOOD_CHALICE_DAMAGE_TYPE)
                .add(FallingIcicle.ICICLE_SKEWER)
                .add(Yeti.ICE_BREATH_DAMAGE_TYPE)
                .add(UnshatteredDamageEffect.UNSHATTERED_DAMAGE_EFFECT_DAMAGE_TYPE);
        tag(DamageTypeTags.IS_PROJECTILE)
                .add(TossedTerrainGroup.TERRAIN_CRUSH)
                .add(TossedTerrain.TERRAIN_HIT)
                .add(FallingIcicle.ICICLE_SKEWER)
                .add(Frosty.FROSTY_SNOWBALL_DAMAGE_TYPE)
                .add(SeaSpiritBottle.SEA_SPIRIT_COLLISION);
        tag(DamageTypeTags.BYPASSES_SHIELD)
                .add(TossedTerrainGroup.TERRAIN_CRUSH)
                .add(FallingIcicle.ICICLE_SKEWER)
                .add(Yeti.ICE_BREATH_DAMAGE_TYPE);
    }
}
