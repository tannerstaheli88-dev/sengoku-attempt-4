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
import net.minecraft.world.entity.player.Player;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Single-pixel glowing firefly particle. Simple independent-axis wander (no heading/facing
 * logic needed since a 1px dot has no orientation to convey), warm yellow tint, and a soft
 * blinking glow. Self-despawns once the player is out of range or dawn arrives.
 */
@Environment(EnvType.CLIENT)
public class FireflyParticle extends TextureSheetParticle {

    private static final AtomicInteger ACTIVE_COUNT = new AtomicInteger(0);

    public static int getActiveCount() {
        return ACTIVE_COUNT.get();
    }

    public static void resetActiveCount() {
        ACTIVE_COUNT.set(0);
    }

    private static final double DESPAWN_RANGE = 24.0D;
    private static final int RANGE_CHECK_INTERVAL = 20;

    private final SpriteSet sprites;
    private final float baseSize;

    // simple independent-axis wander — re-picks a random target velocity periodically and
    // lerps toward it, no facing/turn-rate logic needed for a single-pixel glow dot.
    private double targetXd;
    private double targetYd;
    private double targetZd;
    private int wanderTicks;

    // blink cycle: fireflies pulse on/off rather than glowing steadily
    private float blinkPhase;
    private final float blinkSpeed;
    private final float minGlow;
    private final float maxGlow;

    private boolean countedAsActive = true;

    protected FireflyParticle(
            ClientLevel level,
            double x, double y, double z,
            double xSpeed, double ySpeed, double zSpeed,
            SpriteSet sprites
    ) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.sprites = sprites;
        ACTIVE_COUNT.incrementAndGet();

        this.baseSize = 0.08F + this.random.nextFloat() * 0.03F;
        this.quadSize = this.baseSize;
        this.lifetime = Integer.MAX_VALUE;
        this.hasPhysics = false;
        this.gravity = 0.0F;

        this.xd = (this.random.nextDouble() - 0.5D) * 0.03D;
        this.yd = (this.random.nextDouble() - 0.5D) * 0.014D;
        this.zd = (this.random.nextDouble() - 0.5D) * 0.03D;
        this.targetXd = this.xd;
        this.targetYd = this.yd;
        this.targetZd = this.zd;
        this.wanderTicks = 10 + this.random.nextInt(15);

        this.blinkPhase = this.random.nextFloat() * ((float) Math.PI * 2.0F);
        this.blinkSpeed = 0.06F + this.random.nextFloat() * 0.05F;
        this.minGlow = 0.05F;
        this.maxGlow = 0.9F + this.random.nextFloat() * 0.1F;

        // warm yellow tint, with a little variation so the swarm isn't perfectly uniform
        this.rCol = 1.0F;
        this.gCol = 0.85F + this.random.nextFloat() * 0.15F;
        this.bCol = 0.15F + this.random.nextFloat() * 0.15F;

        this.alpha = 1.0F;

        this.setSprite(this.sprites.get(this.random));
    }

    @Override
    public void remove() {
        if (this.countedAsActive) {
            this.countedAsActive = false;
            ACTIVE_COUNT.decrementAndGet();
        }
        super.remove();
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;

        this.age++;

        if (this.age % RANGE_CHECK_INTERVAL == 0) {
            Player nearest = this.level.getNearestPlayer(this.x, this.y, this.z, DESPAWN_RANGE, false);
            if (nearest == null) {
                this.remove();
                return;
            }
        }

        if (--this.wanderTicks <= 0) {
            this.targetXd = (this.random.nextDouble() - 0.5D) * 0.05D;
            this.targetYd = (this.random.nextDouble() - 0.5D) * 0.02D;
            this.targetZd = (this.random.nextDouble() - 0.5D) * 0.05D;
            this.wanderTicks = 10 + this.random.nextInt(15);
        }

        this.xd = Mth.lerp(0.05D, this.xd, this.targetXd);
        this.yd = Mth.lerp(0.05D, this.yd, this.targetYd);
        this.zd = Mth.lerp(0.05D, this.zd, this.targetZd);

        this.move(this.xd, this.yd, this.zd);

        // blink: smooth pulse between minGlow and maxGlow rather than a hard on/off flip
        this.blinkPhase += this.blinkSpeed;
        float pulse = (Mth.sin(this.blinkPhase) + 1.0F) * 0.5F; // 0..1
        this.alpha = Mth.lerp(pulse, this.minGlow, this.maxGlow);

        this.quadSize = this.baseSize;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_LIT;
    }

    @Override
    public int getLightColor(float partialTick) {
        // fully lit regardless of ambient light so the glow reads even in darkness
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
            return new FireflyParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, this.sprites);
        }
    }
}