package io.github.moosyu.entities.renderer;

import io.github.moosyu.entities.animators.YetiAnimator;
import io.github.moosyu.entities.mob.Yeti;
import io.github.moosyu.util.UnshatteredUtils;
import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class YetiRenderer extends AzEntityRenderer<Yeti> {
    private static final Identifier GEO = UnshatteredUtils.getUnshatteredIdentifier("geo/entity/mobs/yeti.geo.json");
    private static final Identifier TEX = UnshatteredUtils.getUnshatteredIdentifier("textures/entity/mobs/yeti.png");

    public YetiRenderer(EntityRendererProvider.Context context) {
        super(AzEntityRendererConfig.<Yeti>builder(GEO, TEX)
                        .setAnimatorProvider(YetiAnimator::new)
                        .build(),
                context
        );
    }
}