package io.github.moosyu.entities.renderer;

import io.github.moosyu.entities.animators.FrostyAnimator;
import io.github.moosyu.entities.mob.Frosty;
import io.github.moosyu.util.UnshatteredUtils;
import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class FrostyRenderer extends AzEntityRenderer<Frosty> {
    private static final Identifier GEO = UnshatteredUtils.getUnshatteredIdentifier("geo/entity/mobs/frosty.geo.json");
    private static final Identifier TEX = UnshatteredUtils.getUnshatteredIdentifier("textures/entity/mobs/frosty.png");

    public FrostyRenderer(EntityRendererProvider.Context context) {
        super(AzEntityRendererConfig.<Frosty>builder(GEO, TEX)
                        .setAnimatorProvider(FrostyAnimator::new)
                        .build(),
                context
        );
    }
}