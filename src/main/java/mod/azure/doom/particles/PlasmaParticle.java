package mod.azure.doom.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.NotNull;

public class PlasmaParticle extends SingleQuadParticle {
    private final SpriteSet sprites;

    PlasmaParticle(ClientLevel clientWorld, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteSet) {
        super(clientWorld, x, y, z, velocityX, velocityY, velocityZ, spriteSet.first());
        friction = 0.96F;
        speedUpWhenYMotionIsBlocked = true;
        sprites = spriteSet;
        quadSize *= 0.75F;
        hasPhysics = false;
        setSpriteFromAge(spriteSet);
    }

    @Override
    public @NotNull SingleQuadParticle.Layer getLayer() {
        return SingleQuadParticle.Layer.TRANSLUCENT;
    }

    @Override
    public int getLightCoords(float partialTick) {
        return LightCoordsUtil.addSmoothBlockEmission(super.getLightCoords(partialTick), (age + partialTick) / lifetime);
    }

    @Override
    public void tick() {
        super.tick();
        setSpriteFromAge(sprites);
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites1;

        public Factory(SpriteSet sprites) {
            sprites1 = sprites;
        }

        @Override
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel clientWorld, double d, double e, double f, double g, double h, double i, @NotNull RandomSource random) {
            final var glowParticle = new PlasmaParticle(clientWorld, d, e, f, 0.0D, 0.0D, 0.0D, sprites1);
            glowParticle.setColor(1.0F, 0.9F, 1.0F);
            glowParticle.setParticleSpeed(g * 0.25D, h * 0.25D, i * 0.25D);
            glowParticle.setLifetime(random.nextInt(2) + 2);
            return glowParticle;
        }
    }
}
