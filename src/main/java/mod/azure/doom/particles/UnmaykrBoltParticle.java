package mod.azure.doom.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.NotNull;

public class UnmaykrBoltParticle extends SingleQuadParticle {
    private final SpriteSet sprites;

    UnmaykrBoltParticle(ClientLevel clientWorld, double x, double y, double z, double velocityX, SpriteSet spriteSet) {
        super(clientWorld, x, y, z, 0.0D, 0.0D, 0.0D, spriteSet.first());
        sprites = spriteSet;
        lifetime = 1;
        quadSize = 1.0F - (float) velocityX * 0.5F;
        setSpriteFromAge(spriteSet);
    }

    @Override
    public int getLightCoords(float partialTick) {
        return 15728880;
    }

    @Override
    public void tick() {
        xo = x;
        yo = y;
        zo = z;
        if (age++ >= lifetime) remove();
        else setSpriteFromAge(sprites);
    }

    @Override
    public @NotNull SingleQuadParticle.Layer getLayer() {
        return SingleQuadParticle.Layer.OPAQUE;
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites1;

        public Factory(SpriteSet sprites) {
            sprites1 = sprites;
        }

        @Override
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel clientWorld, double d, double e, double f, double g, double h, double i, @NotNull RandomSource random) {
            return new UnmaykrBoltParticle(clientWorld, d, e, f, g, sprites1);
        }
    }
}
