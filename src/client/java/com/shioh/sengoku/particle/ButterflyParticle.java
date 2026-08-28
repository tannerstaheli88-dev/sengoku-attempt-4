package com.shioh.sengoku.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Vector3f;

import java.util.concurrent.atomic.AtomicInteger;

@Environment(EnvType.CLIENT)
public class ButterflyParticle extends TextureSheetParticle {

    // shared across all colors — this is a global "how many butterflies exist right now" count,
    // used by ButterflyParticleSpawner to cap total concurrent butterflies for performance.
    private static final AtomicInteger ACTIVE_COUNT = new AtomicInteger(0);

    public static int getActiveCount() {
        return ACTIVE_COUNT.get();
    }

    /** Call on world/level change (join/leave/dimension switch) to avoid a stale nonzero count. */
    public static void resetActiveCount() {
        ACTIVE_COUNT.set(0);
    }

    private static final double DESPAWN_RANGE = 32.0D;
    private static final int RANGE_CHECK_INTERVAL = 20;

    private final SpriteSet sprites;
    private final float baseSize;

    // wander state (heading-based so the sprite always faces its travel direction)
    private float heading;
    private float targetHeading;
    private double speed;
    private double targetSpeed;
    private double targetYd;
    private int wanderTicks;

    // wing-flap animation cycling (independent of lifetime, which is infinite)
    // matches a 7-frame sheet at 1 tick/frame (7 ticks); adjust if your texture list length changes
    private static final int ANIMATION_LENGTH_TICKS = 7;

    // radians/tick the heading is allowed to turn toward its target; lower = lazier arcs
    private static final float MAX_TURN_RATE = 0.05F;
    // art has head pointing "up" in the texture; ROLL_OFFSET rotates atan2's zero-angle
    // (pointing screen-right) to match. Since roll is now computed from the actual camera
    // each frame, this should only need trying 0, π/2, π, or -π/2 once to get right —
    // and will then look correct from every camera angle, not just one.
    private static final float ROLL_OFFSET = (float) (-Math.PI / 2.0D);

    // flap-driven vertical bob (visual only, not motion)
    private float flapPhase;
    private final float flapSpeed;

    private boolean countedAsActive = true;

    @Override
    public void remove() {
        if (this.countedAsActive) {
            this.countedAsActive = false;
            ACTIVE_COUNT.decrementAndGet();
        }
        super.remove();
    }

    protected ButterflyParticle(
            ClientLevel level,
            double x, double y, double z,
            double xSpeed, double ySpeed, double zSpeed,
            SpriteSet sprites
    ) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.sprites = sprites;
        ACTIVE_COUNT.incrementAndGet();

        this.baseSize = 0.55F + this.random.nextFloat() * 0.2F;
        this.quadSize = this.baseSize;
        this.lifetime = Integer.MAX_VALUE;
        this.hasPhysics = false;
        this.gravity = 0.0F;

        this.heading = this.random.nextFloat() * ((float) Math.PI * 2.0F);
        this.targetHeading = this.heading;
        this.speed = 0.06D + this.random.nextDouble() * 0.02D;
        this.targetSpeed = this.speed;

        this.xd = Mth.cos(this.heading) * this.speed;
        this.zd = Mth.sin(this.heading) * this.speed;
        this.yd = (this.random.nextDouble() - 0.5D) * 0.02D;
        this.targetYd = this.yd;

        this.wanderTicks = 10 + this.random.nextInt(15);

        this.flapPhase = this.random.nextFloat() * ((float) Math.PI * 2.0F);
        this.flapSpeed = 0.5F + this.random.nextFloat() * 0.3F;

        this.alpha = 1.0F;
        // roll is recomputed every frame in render() from the camera's actual screen-space axes;
        // this initial value only matters for the very first frame before render() runs.
        this.roll = 0.0F;
        this.oRoll = 0.0F;

        this.setSprite(this.sprites.get(0, ANIMATION_LENGTH_TICKS));
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.oRoll = this.roll;

        this.age++;

        if (this.age % RANGE_CHECK_INTERVAL == 0) {
            Player nearest = this.level.getNearestPlayer(this.x, this.y, this.z, DESPAWN_RANGE, false);
            if (nearest == null) {
                this.remove();
                return;
            }
        }

        if (--this.wanderTicks <= 0) {
            // small heading nudge, not a full random direction, so turns stay gentle/continuous
            this.targetHeading = this.heading + (float) ((this.random.nextDouble() - 0.5D) * Math.PI * 0.9D);
            this.targetSpeed = 0.02D + this.random.nextDouble() * 0.02D;
            this.targetYd = (this.random.nextDouble() - 0.5D) * 0.02D;
            this.wanderTicks = 10 + this.random.nextInt(15);
        }

        // turn toward target heading via shortest angular path, capped at MAX_TURN_RATE per tick
        float deltaAngle = Mth.wrapDegrees((this.targetHeading - this.heading) * Mth.RAD_TO_DEG) * Mth.DEG_TO_RAD;
        if (deltaAngle > MAX_TURN_RATE) {
            deltaAngle = MAX_TURN_RATE;
        } else if (deltaAngle < -MAX_TURN_RATE) {
            deltaAngle = -MAX_TURN_RATE;
        }
        this.heading += deltaAngle;

        this.speed = Mth.lerp(0.05D, this.speed, this.targetSpeed);

        this.flapPhase += this.flapSpeed;
        double flapBob = Mth.sin(this.flapPhase) * 0.008D;
        this.yd = Mth.lerp(0.05D, this.yd, this.targetYd) + flapBob;

        // always move in the direction currently faced, no independent backward drift
        this.xd = Mth.cos(this.heading) * this.speed;
        this.zd = Mth.sin(this.heading) * this.speed;

        this.move(this.xd, this.yd, this.zd);

        this.quadSize = this.baseSize;
        this.setSprite(this.sprites.get(this.age % ANIMATION_LENGTH_TICKS, ANIMATION_LENGTH_TICKS));
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        // Billboard `roll` rotates the quad around the CAMERA's view axis, not world up —
        // so a fixed world-space heading→roll formula only looks right from directly overhead.
        // Instead, project the current horizontal velocity onto the camera's actual screen-space
        // right/up axes each frame, and derive roll from that projected 2D angle. This stays
        // correct regardless of camera pitch/yaw.
        double velX = this.xd;
        double velZ = this.zd;
        double horizLenSq = velX * velX + velZ * velZ;
        if (horizLenSq > 1.0E-8D) {
            Vector3f camUp = camera.getUpVector();
            Vector3f camLeft = camera.getLeftVector();

            // camLeft points opposite of screen-right, so negate to get a right-handed screen basis
            float screenRight = (float) -(velX * camLeft.x() + velZ * camLeft.z());
            float screenUp = (float) (velX * camUp.x() + velZ * camUp.z());

            float screenAngle = (float) Mth.atan2(screenUp, screenRight);
            // art has head pointing "up" in the texture; ROLL_OFFSET rotates from
            // atan2's zero-angle (pointing screen-right) to match that art orientation.
            this.roll = screenAngle + ROLL_OFFSET;
            this.oRoll = this.roll;
        }

        super.render(buffer, camera, partialTicks);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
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
            return new ButterflyParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, this.sprites);
        }
    }
}