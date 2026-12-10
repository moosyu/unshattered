package io.github.moosyu.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.jspecify.annotations.NonNull;

public class SeaSpiritParticle extends SingleQuadParticle {
    private final SpriteSet sprites;
    private final double originX, originZ;
    private final double amplitude;
    private final double frequency;
    private final double phase;
    private final double riseSpeed;

    protected SeaSpiritParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites) {
        super(level, x, y, z, sprites.first());
        this.sprites = sprites;
        this.originX = x;
        this.originZ = z;

        this.lifetime = 40 + this.random.nextInt(20);
        this.amplitude = 0.15 + this.random.nextDouble() * 0.1;
        this.frequency = 0.25;
        this.phase = this.random.nextDouble() * Math.PI * 2;
        this.riseSpeed = 0.03;

        this.hasPhysics = false;
        this.gravity = 0;
        this.quadSize = 0.12f;
        this.setSpriteFromAge(sprites);
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;

        if (this.age++ >= this.lifetime) {
            this.remove();
            return;
        }

        double t = this.age * this.frequency + this.phase;
        this.setPos(
                this.originX + Math.sin(t) * this.amplitude,
                this.y + this.riseSpeed,
                this.originZ
        );

        this.setSpriteFromAge(this.sprites);
        this.setAlpha(1.0f - (float) this.age / this.lifetime); // optional fade-out
    }

    @Override
    protected SingleQuadParticle.@NonNull Layer getLayer() {
        return SingleQuadParticle.Layer.TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(@NonNull SimpleParticleType type, @NonNull ClientLevel level, double x, double y, double z, double xd, double yd, double zd, RandomSource random) {
            return new SeaSpiritParticle(level, x, y, z, sprites);
        }
    }
}