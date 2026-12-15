package com.shioh.sengoku.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;

/**
 * Short-lived glowing green spore. Drifts gently upward with a slow wander, fades in and out.
 */
@Environment(EnvType.CLIENT)
public class YakoSporeParticle extends TextureSheetParticle {

    private static final int FADE_IN_TICKS = 10;
    private static final int FADE_OUT_TICKS = 25;
    private static final float MAX_ALPHA = 0.9F;

    private double targetXd;
    private double targetYd;
    private double targetZd;
    private int wanderTicks;

    protected YakoSporeParticle(
            ClientLevel level,
            double x, double y, double z,
            SpriteSet sprites
    ) {
        super(level, x, y, z, 0.0D, 0.0D, 0.0D);

        this.quadSize = 0.08F + this.random.nextFloat() * 0.04F;
        // 3 to 6 seconds
        this.lifetime = 60 + this.random.nextInt(60);
        this.hasPhysics = false;
        this.gravity = 0.0F;

        this.xd = (this.random.nextDouble() - 0.5D) * 0.01D;
        this.yd = 0.005D + this.random.nextDouble() * 0.01D;
        this.zd = (this.random.nextDouble() - 0.5D) * 0.01D;
        this.targetXd = this.xd;
        this.targetYd = this.yd;
        this.targetZd = this.zd;
        this.wanderTicks = 10 + this.random.nextInt(15);

        // green tint with slight variation
        this.rCol = 0.35F + this.random.nextFloat() * 0.15F;
        this.gCol = 0.9F + this.random.nextFloat() * 0.1F;
        this.bCol = 0.4F + this.random.nextFloat() * 0.2F;

        this.alpha = 0.0F;
        this.setSprite(sprites.get(this.random));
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

        if (--this.wanderTicks <= 0) {
            this.targetXd = (this.random.nextDouble() - 0.5D) * 0.02D;
            this.targetYd = 0.003D + this.random.nextDouble() * 0.012D;
            this.targetZd = (this.random.nextDouble() - 0.5D) * 0.02D;
            this.wanderTicks = 10 + this.random.nextInt(15);
        }

        this.xd = Mth.lerp(0.05D, this.xd, this.targetXd);
        this.yd = Mth.lerp(0.05D, this.yd, this.targetYd);
        this.zd = Mth.lerp(0.05D, this.zd, this.targetZd);

        this.move(this.xd, this.yd, this.zd);

        float fadeIn = Math.min(1.0F, this.age / (float) FADE_IN_TICKS);
        float fadeOut = Math.min(1.0F, (this.lifetime - this.age) / (float) FADE_OUT_TICKS);
        this.alpha = MAX_ALPHA * Math.min(fadeIn, fadeOut);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_LIT;
    }

    @Override
    public int getLightColor(float partialTick) {
        return 0xF000F0;
    }

    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(
                SimpleParticleType type,
                ClientLevel level,
                double x, double y, double z,
                double xSpeed, double ySpeed, double zSpeed
        ) {
            return new YakoSporeParticle(level, x, y, z, this.sprites);
        }
    }
}