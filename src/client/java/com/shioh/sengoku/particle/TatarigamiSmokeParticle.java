package com.shioh.sengoku.particle;

import com.shioh.sengoku.client.MusicController;
import com.shioh.sengoku.registry.ParticleRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.level.Level;

public class TatarigamiSmokeParticle extends TextureSheetParticle {

    // Blocks per tick
    private static final double WIND_X = 0.35D;
    private static final double WIND_Z = 0.13D;
    private static final int SPAWNS_PER_TICK = 4;
    private static final float MAX_ALPHA = 0.55F;

    protected TatarigamiSmokeParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites) {
        super(level, x, y, z);
        this.quadSize = 0.8F + this.random.nextFloat() * 1.4F;
        this.lifetime = 40 + this.random.nextInt(30);
        this.hasPhysics = false;

        this.xd = WIND_X + (this.random.nextDouble() - 0.5D) * 0.12D;
        this.yd = (this.random.nextDouble() - 0.4D) * 0.05D;
        this.zd = WIND_Z + (this.random.nextDouble() - 0.5D) * 0.12D;

        float shade = 0.08F + this.random.nextFloat() * 0.14F;
        this.setColor(shade, shade, shade);
        this.alpha = 0.0F;
        this.roll = this.random.nextFloat() * ((float) Math.PI * 2.0F);
        this.oRoll = this.roll;
        this.setSprite(sprites.get(this.random));
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.oRoll = this.roll;

        if (this.age++ >= this.lifetime) {
            this.remove();
            return;
        }

        // Gusting motion
        this.yd += Math.sin((this.age + this.roll) * 0.2D) * 0.003D;
        this.roll += 0.03F;
        this.move(this.xd, this.yd, this.zd);

        // Fade in and out
        float fadeIn = Math.min(1.0F, this.age / 8.0F);
        float fadeOut = Math.min(1.0F, (this.lifetime - this.age) / 15.0F);
        this.alpha = MAX_ALPHA * Math.min(fadeIn, fadeOut);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static void spawnAround(Minecraft client) {
        ClientLevel level = client.level;
        if (level == null || client.player == null || client.isPaused()) return;
        if (level.dimension() != Level.OVERWORLD || !MusicController.isTatarigamiActive()) return;

        for (int i = 0; i < SPAWNS_PER_TICK; i++) {
            // Offset upwind so the smoke blows past the player
            double x = client.player.getX() - WIND_X * 25.0D + (level.random.nextDouble() - 0.5D) * 40.0D;
            double y = client.player.getY() - 1.0D + level.random.nextDouble() * 12.0D;
            double z = client.player.getZ() - WIND_Z * 25.0D + (level.random.nextDouble() - 0.5D) * 40.0D;

            // Keeps smoke from starting inside buildings and caves
            if (!level.canSeeSky(BlockPos.containing(x, y, z))) continue;

            level.addParticle(ParticleRegistry.TATARIGAMI_SMOKE, x, y, z, 0.0D, 0.0D, 0.0D);
        }
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
                                       double xSpeed, double ySpeed, double zSpeed) {
            return new TatarigamiSmokeParticle(level, x, y, z, this.sprites);
        }
    }
}