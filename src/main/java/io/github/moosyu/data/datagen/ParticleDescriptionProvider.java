package io.github.moosyu.data.datagen;

import io.github.moosyu.particles.UnshatteredParticleTypes;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

public class ParticleDescriptionProvider extends net.neoforged.neoforge.client.data.ParticleDescriptionProvider {
    public ParticleDescriptionProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void addDescriptions() {
        spriteSet(UnshatteredParticleTypes.SEA_SPIRIT.get(), UnshatteredUtils.getUnshatteredIdentifier("sea_spirit"));
        spriteSet(UnshatteredParticleTypes.BLUE_SNOWFLAKE.get(),
                Identifier.withDefaultNamespace("generic_7"),
                Identifier.withDefaultNamespace("generic_6"),
                Identifier.withDefaultNamespace("generic_5"),
                Identifier.withDefaultNamespace("generic_4"),
                Identifier.withDefaultNamespace("generic_3"),
                Identifier.withDefaultNamespace("generic_2"),
                Identifier.withDefaultNamespace("generic_1"),
                Identifier.withDefaultNamespace("generic_0")
        );
    }
}
