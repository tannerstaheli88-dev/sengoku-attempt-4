package com.shioh.sengoku.client;

import com.shioh.sengoku.registry.ParticleRegistry;
import com.shioh.sengoku.system.MistWeatherSystem;
import com.shioh.sengoku.config.SengokuConfig;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;

/**
 * Handles the mist weather volumetric fog particle system: the particle class/provider,
 * the per-tick spawn logic, and replacement-particle backfilling when a particle fades
 * early. Split out of sengokuClient so it can be edited independently.
 */
public final class MistWeatherClientHandler {

    private MistWeatherClientHandler() {}

    // Sampled entity-load cache used to scale mist weather volumetric fog spawns.
    private static int cachedMistRenderableEntityCount = 0;
    private static int cachedMistRenderableEntitySampleTick = -1000;
    // Motion tracking for mist weather volumetric fog so the cloud keeps up with player movement.
    private static double mistLastPlayerX = Double.NaN;
    private static double mistLastPlayerZ = Double.NaN;

    // Base cap on simultaneously active FOG_MIST particles before the density slider is applied.
    // Overdraw from large translucent quads is the single biggest cost in this system, so this
    // cap matters more than spawn rate.
    private static final int BASE_MAX_ACTIVE_MIST_PARTICLES = 90;
    private static final java.util.concurrent.atomic.AtomicInteger ACTIVE_MIST_COUNT =
        new java.util.concurrent.atomic.AtomicInteger(0);

    private static int getMaxActiveMistParticles(SengokuConfig cfg) {
        double mult = Math.max(0.1, Math.min(3.0, cfg.mistFogDensityMultiplier));
        return Math.max(5, (int) Math.round(BASE_MAX_ACTIVE_MIST_PARTICLES * mult));
    }

    private static int tickCounter = 0;

    /** Call once from onInitializeClient() to register the FOG_MIST particle factory. */
    public static void registerParticleFactory() {
        ParticleFactoryRegistry.getInstance().register(
            ParticleRegistry.FOG_MIST,
            MistWeatherFogParticleProvider::new
        );
    }

    /** Call once per client tick (e.g. from ClientTickEvents.END_CLIENT_TICK). */
    public static void clientTick() {
        // Run spawn logic every other tick — halves heightmap query volume with no
        // visible density loss since particles have long lifetimes (100-320 ticks).
        tickCounter++;
        if (tickCounter % 2 != 0) return;

        Minecraft client = Minecraft.getInstance();
        SengokuConfig cfg0 = SengokuConfig.getInstance();
        // Allow users to toggle off mist/fog particle rendering in visuals config
        if (!cfg0.fogParticlesEnabled) return;

        // Don't spawn particles when game is paused or player is alt-tabbed
        if (client.isPaused()) return;

        LocalPlayer player = client.player;
        if (player == null) return;

        double playerX = player.getX();
        double playerZ = player.getZ();

        double horizontalSpeed = 0.0D;
        if (!Double.isNaN(mistLastPlayerX) && !Double.isNaN(mistLastPlayerZ)) {
            double mdx = playerX - mistLastPlayerX;
            double mdz = playerZ - mistLastPlayerZ;
            horizontalSpeed = Math.sqrt(mdx * mdx + mdz * mdz);
        }
        mistLastPlayerX = playerX;
        mistLastPlayerZ = playerZ;

        if (player.level().dimension() != Level.OVERWORLD) {
            return;
        }

        // Check if mist weather is active
        if (!MistWeatherSystem.isMisty(player.level())) {
            return;
        }

        ClientLevel level = (ClientLevel) player.level();
        BlockPos playerPos = player.blockPosition();

        // Existing flat ground-fog layer (preserved as requested)
        final int radius = 48;
        final int stride = 12; // widened from 8: fewer getHeight() calls per pass, tick now runs 2x as often anyway
        final int maxParticlesPerTick = 14;

        int particlesSpawned = 0;

        for (int dx = -radius; dx <= radius; dx += stride) {
            for (int dz = -radius; dz <= radius; dz += stride) {
                if (particlesSpawned >= maxParticlesPerTick) break;

                if (level.random.nextFloat() > 0.1f) continue;

                int x = playerPos.getX() + dx;
                int z = playerPos.getZ() + dz;

                int surfaceY = level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, x, z);

                BlockPos surfacePos = new BlockPos(x, surfaceY - 1, z);
                net.minecraft.world.level.block.state.BlockState state = level.getBlockState(surfacePos);
                if (state.isAir() || !state.getFluidState().isEmpty()) {
                    continue;
                }

                double px = x + level.random.nextFloat();
                double py = surfaceY + level.random.nextFloat();
                double pz = z + level.random.nextFloat();
                BlockPos centerChk = new BlockPos((int) Math.floor(px), (int) Math.floor(py), (int) Math.floor(pz));
                try {
                    boolean foundLeaves = false;
                    for (int dy = -1; dy <= 3; dy++) {
                        net.minecraft.world.level.block.state.BlockState bs = level.getBlockState(centerChk.offset(0, dy, 0));
                        if (bs.is(BlockTags.LEAVES) || bs.getBlock() instanceof LeavesBlock) { foundLeaves = true; break; }
                    }
                    if (foundLeaves) continue;
                } catch (Throwable ignored) {}

                level.addParticle(ParticleRegistry.FOG_FLAT, true, px, py, pz, 0.0, 0.0, 0.0);
                particlesSpawned++;
            }
            if (particlesSpawned >= maxParticlesPerTick) break;
        }

        // Additional mist volume layer using non-flat fog particles.
        SengokuConfig cfg = cfg0;
        if (!cfg.mistFogParticlesEnabled) {
            return;
        }

        int maxActive = getMaxActiveMistParticles(cfg);

        // Don't even attempt spawning if we're already at the active-particle cap —
        // avoids wasted getHeight() calls under heavy mist coverage.
        if (ACTIVE_MIST_COUNT.get() >= maxActive) {
            return;
        }

        final int minRadius = 24;
        int configuredMax = Math.max(8, Math.min(64, cfg.mistFogMaxRange));
        final int maxRadius = Math.max(minRadius + 2, configuredMax);
        int fogPerTick = 8;

        try {
            net.minecraft.client.ParticleStatus p = client.options.particles().get();
            if (p == net.minecraft.client.ParticleStatus.DECREASED) {
                fogPerTick = 5;
            } else if (p == net.minecraft.client.ParticleStatus.MINIMAL) {
                fogPerTick = 2;
            }
        } catch (Throwable ignored) {}

        int renderEntityCount = getApproxRenderableEntityCount(client, level, player);
        float entityScale = 1.0f;
        if (renderEntityCount >= 220) {
            entityScale = 0.25f;
        } else if (renderEntityCount >= 160) {
            entityScale = 0.40f;
        } else if (renderEntityCount >= 100) {
            entityScale = 0.60f;
        } else if (renderEntityCount >= 60) {
            entityScale = 0.80f;
        }
        fogPerTick = Math.max(1, Math.round(fogPerTick * entityScale));

        int movementBoost = 0;
        if (horizontalSpeed > 0.02D) {
            movementBoost = Math.min(5, (int) Math.floor((horizontalSpeed - 0.02D) * 24.0D));
        }
        fogPerTick = Math.min(10, fogPerTick + movementBoost);
        // Density slider also scales per-tick spawn rate, not just the cap, so lowering it
        // actually thins the mist rather than just capping an already-thick cloud later.
        fogPerTick = Math.max(1, (int) Math.round(fogPerTick * Math.max(0.1, Math.min(3.0, cfg.mistFogDensityMultiplier))));

        int roomLeft = maxActive - ACTIVE_MIST_COUNT.get();
        fogPerTick = Math.min(fogPerTick, roomLeft);

        final double minSeparation = 4.0D;
        final double minSeparationSq = minSeparation * minSeparation;
        java.util.List<double[]> chosenSpawns = new java.util.ArrayList<>();

        int fogSpawned = 0;
        int attempts = 0;
        int maxAttempts = fogPerTick * 4; // reduced from *6: fewer failed getHeight() probes

        net.minecraft.world.phys.Vec3 velocity = player.getDeltaMovement();
        double velLen = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);
        double leadScale = Math.min(10.0D, Math.max(0.0D, velLen * 18.0D));
        double leadX = velLen > 1.0E-4D ? (velocity.x / velLen) * leadScale : 0.0D;
        double leadZ = velLen > 1.0E-4D ? (velocity.z / velLen) * leadScale : 0.0D;
        double centerX = playerX + leadX;
        double centerZ = playerZ + leadZ;

        final double nearMin = 20.0D;
        final double nearMax = Math.max(nearMin + 4.0D, Math.min(maxRadius * 0.6D, 48.0D));
        final double nearChance = 0.65D;

        while (fogSpawned < fogPerTick && attempts < maxAttempts) {
            attempts++;

            boolean nearSample = level.random.nextDouble() < nearChance;
            double ringMin = nearSample ? nearMin : minRadius;
            double ringMax = nearSample ? nearMax : maxRadius;
            double r = ringMin + (ringMax - ringMin) * Math.sqrt(level.random.nextDouble());
            double a = level.random.nextDouble() * (Math.PI * 2.0);
            double px = centerX + Math.cos(a) * r;
            double pz = centerZ + Math.sin(a) * r;

            int surfaceY = level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING,
                (int) Math.floor(px), (int) Math.floor(pz));
            BlockPos groundCheck = new BlockPos((int) Math.floor(px), surfaceY - 1, (int) Math.floor(pz));
            net.minecraft.world.level.block.state.BlockState groundState = level.getBlockState(groundCheck);
            boolean isWaterSurface = !groundState.getFluidState().isEmpty()
                && level.getFluidState(groundCheck.above()).isEmpty();
            if (groundState.isAir() || (!groundState.getFluidState().isEmpty() && !isWaterSurface)) {
                continue;
            }

            double py = surfaceY + level.random.nextDouble() * 4.0;

            boolean tooClose = false;
            for (double[] other : chosenSpawns) {
                double dx = px - other[0];
                double dy = py - other[1];
                double dz = pz - other[2];
                if (dx * dx + dy * dy + dz * dz < minSeparationSq) {
                    tooClose = true;
                    break;
                }
            }
            if (tooClose) continue;

            chosenSpawns.add(new double[]{px, py, pz});
            level.addParticle(ParticleRegistry.FOG_MIST, true, px, py, pz, 0.0, 0.0, 0.0);
            ACTIVE_MIST_COUNT.incrementAndGet();
            fogSpawned++;
        }
    }

    /**
     * Spawns a single replacement mist particle out near the player's mist range,
     * used to backfill density when a particle fades early due to being too
     * close/too far.
     */
    public static void spawnReplacementMistParticle(ClientLevel level, LocalPlayer player) {
        if (level == null || player == null) return;

        SengokuConfig cfg = SengokuConfig.getInstance();
        if (ACTIVE_MIST_COUNT.get() >= getMaxActiveMistParticles(cfg)) return;
        if (!cfg.mistFogParticlesEnabled || !cfg.fogParticlesEnabled) return;
        if (!MistWeatherSystem.isMisty(player.level())) return;

        int configuredMax = Math.max(8, Math.min(128, cfg.mistFogMaxRange));
        final int minRadius = 24;
        final int maxRadius = Math.max(minRadius + 2, configuredMax);

        double px = player.getX();
        double pz = player.getZ();

        net.minecraft.world.phys.Vec3 velocity = player.getDeltaMovement();
        double velLen = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);
        double leadScale = Math.min(10.0D, Math.max(0.0D, velLen * 18.0D));
        double leadX = velLen > 1.0E-4D ? (velocity.x / velLen) * leadScale : 0.0D;
        double leadZ = velLen > 1.0E-4D ? (velocity.z / velLen) * leadScale : 0.0D;
        double centerX = px + leadX;
        double centerZ = pz + leadZ;

        final double nearMin = 20.0D;
        final double nearMax = Math.max(nearMin + 4.0D, Math.min(maxRadius * 0.6D, 48.0D));

        int attempts = 0;
        int maxAttempts = 6;
        while (attempts < maxAttempts) {
            attempts++;
            double r = nearMin + (nearMax - nearMin) * Math.sqrt(level.random.nextDouble());
            double a = level.random.nextDouble() * (Math.PI * 2.0);
            double spawnX = centerX + Math.cos(a) * r;
            double spawnZ = centerZ + Math.sin(a) * r;

            int surfaceY = level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING,
                (int) Math.floor(spawnX), (int) Math.floor(spawnZ));
            BlockPos groundCheck = new BlockPos((int) Math.floor(spawnX), surfaceY - 1, (int) Math.floor(spawnZ));
            net.minecraft.world.level.block.state.BlockState groundState = level.getBlockState(groundCheck);
            boolean isWaterSurface = !groundState.getFluidState().isEmpty()
                && level.getFluidState(groundCheck.above()).isEmpty();
            if (groundState.isAir() || (!groundState.getFluidState().isEmpty() && !isWaterSurface)) {
                continue;
            }

            double spawnY = surfaceY + level.random.nextDouble() * 4.0;
            level.addParticle(ParticleRegistry.FOG_MIST, true, spawnX, spawnY, spawnZ, 0.0, 0.0, 0.0);
            ACTIVE_MIST_COUNT.incrementAndGet();
            return;
        }
    }

    private static int getApproxRenderableEntityCount(Minecraft client, ClientLevel level, LocalPlayer player) {
        int tickNow = player.tickCount;
        if (tickNow - cachedMistRenderableEntitySampleTick < 20) {
            return cachedMistRenderableEntityCount;
        }

        cachedMistRenderableEntitySampleTick = tickNow;
        int count = 0;

        double renderRangeBlocks = Math.max(8, client.options.getEffectiveRenderDistance()) * 16.0;
        double renderRangeSq = renderRangeBlocks * renderRangeBlocks;

        try {
            for (net.minecraft.world.entity.Entity entity : level.entitiesForRendering()) {
                if (entity == null || entity.isRemoved() || entity == player) continue;
                if (player.distanceToSqr(entity) > renderRangeSq) continue;
                count++;
                if (count >= 400) break;
            }
        } catch (Throwable ignored) {
        }

        cachedMistRenderableEntityCount = count;
        return count;
    }

    // ============================================================
    // Mist Weather Fog Particle (volumetric, no fade-dither)
    // ============================================================
    public static class MistWeatherFogParticle extends TextureSheetParticle {
        private final SpriteSet sprites;
        private float targetOpacity;
        private static final int FADE_TICKS = 30;
        private static final int CLOSE_FADE_TICKS = 10;
        private boolean replacementSpawned = false;
        private int activeFadeWindow = FADE_TICKS;
        private int animTicker = 0;
        private static final int ANIM_DELAY = 8;

        protected MistWeatherFogParticle(ClientLevel world, double x, double y, double z,
                                         double velocityX, double velocityY, double velocityZ,
                                         SpriteSet spriteSet) {
            super(world, x, y, z, 0, 0, 0);
            this.sprites = spriteSet;

            this.y = ((int) y) + this.random.nextFloat();
            this.gravity = -0.005F;
            this.lifetime = 220 + this.random.nextInt(100);

            float size = 8.0F + this.random.nextFloat() * 8.0F;
            this.quadSize = size;

            this.targetOpacity = 0.55F + this.random.nextFloat() * 0.15F;
            this.alpha = 0;

            this.animTicker = this.random.nextInt(ANIM_DELAY);
            this.setSpriteFromAge(spriteSet);

            BlockPos pos = BlockPos.containing(x, y, z);
            java.awt.Color color = new java.awt.Color(world.getBiome(pos).value().getFogColor());
            this.rCol = color.getRed() / 255F;
            this.gCol = color.getGreen() / 255F;
            this.bCol = color.getBlue() / 255F;

            this.roll = (float) (Math.PI / 2) * world.random.nextInt(4);
            this.oRoll = this.roll;
            this.xd = (this.random.nextFloat() - 0.5F) * 0.01F;
            this.zd = (this.random.nextFloat() - 0.5F) * 0.01F;
            this.yd = 0.002F;
        }

        @Override
        public void tick() {
            super.tick();

            this.animTicker++;
            if (this.animTicker % ANIM_DELAY == 0) {
                this.setSpriteFromAge(sprites);
            }

            int remaining = lifetime - age;
            if (age < FADE_TICKS && remaining >= activeFadeWindow) {
                this.alpha = ((float) age / FADE_TICKS) * targetOpacity;
            } else if (remaining < activeFadeWindow) {
                this.alpha = ((float) remaining / activeFadeWindow) * targetOpacity;
            } else {
                this.alpha = targetOpacity;
            }

            // Distance-to-player check is the expensive part (Minecraft.getInstance() + config
            // lookup + math). Particles live 220-320 ticks and the player rarely closes distance
            // fast enough for a 5-tick delay to matter visually.
            if (this.age % 5 != 0) {
                return;
            }

            try {
                Minecraft mc = Minecraft.getInstance();
                LocalPlayer pl = mc.player;
                if (pl != null) {
                    double dx = this.x - pl.getX();
                    double dz = this.z - pl.getZ();
                    double horizDist2 = dx * dx + dz * dz;

                    double closeRadius = this.quadSize * 0.9D;

                    int configuredMax = Math.max(8, Math.min(128,
                        SengokuConfig.getInstance().mistFogMaxRange));
                    double farRadius = configuredMax + 12.0D;

                    boolean tooClose = horizDist2 < closeRadius * closeRadius;
                    boolean tooFar = horizDist2 > farRadius * farRadius;

                    if (tooClose && this.lifetime - this.age > CLOSE_FADE_TICKS) {
                        this.lifetime = this.age + CLOSE_FADE_TICKS;
                        this.activeFadeWindow = CLOSE_FADE_TICKS;
                        if (!replacementSpawned) {
                            replacementSpawned = true;
                            MistWeatherClientHandler.spawnReplacementMistParticle((ClientLevel) this.level, pl);
                        }
                    } else if (tooFar && this.lifetime - this.age > FADE_TICKS) {
                        this.lifetime = this.age + FADE_TICKS;
                        this.activeFadeWindow = FADE_TICKS;
                        if (!replacementSpawned) {
                            replacementSpawned = true;
                            MistWeatherClientHandler.spawnReplacementMistParticle((ClientLevel) this.level, pl);
                        }
                    }
                }
            } catch (Throwable ignored) {}
        }

        @Override
        public void remove() {
            super.remove();
            ACTIVE_MIST_COUNT.decrementAndGet();
        }

        @Override
        public ParticleRenderType getRenderType() {
            return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
        }
    }

    public static class MistWeatherFogParticleProvider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public MistWeatherFogParticleProvider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel world,
                                       double x, double y, double z,
                                       double velocityX, double velocityY, double velocityZ) {
            return new MistWeatherFogParticle(world, x, y, z, velocityX, velocityY, velocityZ, spriteSet);
        }
    }
}