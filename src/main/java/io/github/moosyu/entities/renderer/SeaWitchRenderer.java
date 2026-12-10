package io.github.moosyu.entities.renderer;

import io.github.moosyu.entities.animators.SeaWitchAnimator;
import io.github.moosyu.entities.mob.SeaWitch;
import io.github.moosyu.util.UnshatteredUtils;
import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class SeaWitchRenderer extends AzEntityRenderer<SeaWitch> {
    private static final Identifier GEO = UnshatteredUtils.getUnshatteredIdentifier("geo/entity/mobs/sea_witch.geo.json");
    private static final Identifier TEX = UnshatteredUtils.getUnshatteredIdentifier("textures/entity/mobs/sea_witch.png");

    public SeaWitchRenderer(EntityRendererProvider.Context context) {
        super(AzEntityRendererConfig.<SeaWitch>builder(GEO, TEX)
                        .setAnimatorProvider(SeaWitchAnimator::new)
                        .build(),
                context
        );
    }
}
