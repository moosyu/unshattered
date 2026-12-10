package io.github.moosyu.particles;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

import static io.github.moosyu.Unshattered.MODID;

@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class RegisterParticleProvidersHandler {
    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(UnshatteredParticleTypes.SEA_SPIRIT.get(), SeaSpiritParticle.Provider::new);
        event.registerSpriteSet(UnshatteredParticleTypes.BLUE_SNOWFLAKE.get(), BlueSnowflakeParticleProvider::new);
    }
}
