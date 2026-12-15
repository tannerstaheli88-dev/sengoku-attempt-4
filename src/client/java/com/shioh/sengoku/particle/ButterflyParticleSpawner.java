package com.shioh.sengoku.particle;

import com.shioh.sengoku.registry.ParticleRegistry;
import com.shioh.sengoku.tag.ButterflyBiomeTags;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.ArrayList;
import java.util.List;

/**
 * Client-side ambient spawner: periodically attempts to place a small flock of
 * butterfly particles near the player, on the surface, colored according to the
 * biome tag(s) at the chosen position. Purely visual — no server involvement;
 * despawn (range-based) lives on ButterflyParticle itself. Total concurrent
 * butterflies are capped via ButterflyParticle.getActiveCount() for performance.
 */
public final class ButterflyParticleSpawner {

    private static final int ATTEMPTS_PER_TICK = 1;
    private static final int SPAWN_CHANCE_DENOMINATOR = 900; // 1-in-N baseline chance per attempt
    private static final int FLOWER_SPAWN_CHANCE_DENOMINATOR = 360; // 1-in-N chance when a flower is nearby
    private static final int FLOWER_SEARCH_RADIUS = 4;
    private static final int HORIZONTAL_RADIUS = 20;
    private static final int MIN_HORIZONTAL_RADIUS = 6;
    private static final double SURFACE_HOVER_HEIGHT = 1.0D;

    // flock size when a spawn attempt succeeds
    private static final int MIN_FLOCK_SIZE = 2;
    private static final int MAX_FLOCK_SIZE = 5;
    private static final double FLOCK_SCATTER_RADIUS = 2.5D;

    // hard cap on concurrent butterflies (across all colors) for performance
    private static final int MAX_ACTIVE_BUTTERFLIES = 60;

    // Gate whole in-game days on/off for butterfly spawning so density doesn't feel oversaturated.
    // Re-rolled once per day (1-in-3 chance the day is "active") and cached until the day changes.
    private static long cachedDayNumber = Long.MIN_VALUE;
    private static boolean cachedDayIsActive = false;

    private ButterflyParticleSpawner() {}

    private static boolean isButterflyDayActive(ClientLevel level) {
        long dayNumber = level.getDayTime() / 24000L;
        if (dayNumber != cachedDayNumber) {
            cachedDayNumber = dayNumber;
            cachedDayIsActive = level.random.nextInt(3) == 0;
        }
        return cachedDayIsActive;
    }

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(ButterflyParticleSpawner::onClientTick);
    }

    private static void onClientTick(Minecraft client) {
        ClientLevel level = client.level;
        LocalPlayer player = client.player;
        if (level == null || player == null) {
            return;
        }

        if (!com.shioh.sengoku.config.SengokuConfig.getInstance().butterflyParticlesEnabled) {
            return;
        }

        if (ButterflyParticle.getActiveCount() >= MAX_ACTIVE_BUTTERFLIES) {
            return;
        }

        for (int i = 0; i < ATTEMPTS_PER_TICK; i++) {
            trySpawn(level, player);
        }
    }

    private static void trySpawn(ClientLevel level, LocalPlayer player) {
        // no new butterflies or moths during rain or thunderstorms
        if (level.isRaining()) {
            return;
        }

        if (!isButterflyDayActive(level)) {
            return;
        }

        int dx = MIN_HORIZONTAL_RADIUS + level.random.nextInt(HORIZONTAL_RADIUS - MIN_HORIZONTAL_RADIUS);
        int dz = MIN_HORIZONTAL_RADIUS + level.random.nextInt(HORIZONTAL_RADIUS - MIN_HORIZONTAL_RADIUS);
        if (level.random.nextBoolean()) dx = -dx;
        if (level.random.nextBoolean()) dz = -dz;

        int x = (int) Math.floor(player.getX()) + dx;
        int z = (int) Math.floor(player.getZ()) + dz;

        if (!level.hasChunk(x >> 4, z >> 4)) {
            return;
        }

        int surfaceY = level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z);
        BlockPos surfacePos = new BlockPos(x, surfaceY, z);

        // must have sky access and not be underwater/underground
        if (!level.canSeeSky(surfacePos)) {
            return;
        }
        BlockState belowState = level.getBlockState(surfacePos.below());
        if (!belowState.getFluidState().isEmpty()) {
            return;
        }
        if (level.getBrightness(LightLayer.SKY, surfacePos) < 8) {
            return;
        }

        boolean nearFlower = hasNearbyFlower(level, surfacePos);
        int baseDenominator = nearFlower ? FLOWER_SPAWN_CHANCE_DENOMINATOR : SPAWN_CHANCE_DENOMINATOR;

        double rateMultiplier = com.shioh.sengoku.config.SengokuConfig.getInstance().butterflySpawnRateMultiplier;
        if (rateMultiplier <= 0.0D) {
            return; // effectively disabled via the slider without touching the master toggle
        }
        int chanceDenominator = Math.max(1, (int) Math.round(baseDenominator / rateMultiplier));

        if (level.random.nextInt(chanceDenominator) != 0) {
            return;
        }

        SimpleParticleType particleType = resolveParticleType(level, surfacePos, isNightTime(level));
        if (particleType == null) {
            return; // biome not tagged for any species active at this time of day
        }

        int remainingBudget = MAX_ACTIVE_BUTTERFLIES - ButterflyParticle.getActiveCount();
        if (remainingBudget <= 0) {
            return;
        }

        int flockSize = MIN_FLOCK_SIZE + level.random.nextInt(MAX_FLOCK_SIZE - MIN_FLOCK_SIZE + 1);
        flockSize = Math.min(flockSize, remainingBudget);

        for (int i = 0; i < flockSize; i++) {
            double px = x + 0.5D + (level.random.nextDouble() - 0.5D) * FLOCK_SCATTER_RADIUS;
            double py = surfaceY + SURFACE_HOVER_HEIGHT + (level.random.nextDouble() - 0.5D) * 1.0D;
            double pz = z + 0.5D + (level.random.nextDouble() - 0.5D) * FLOCK_SCATTER_RADIUS;

            level.addParticle(particleType, px, py, pz, 0.0D, 0.0D, 0.0D);
        }
    }

    private static boolean isNightTime(ClientLevel level) {
        long dayTime = level.getDayTime() % 24000L;
        // vanilla night is roughly 13000 (sky starts darkening) through 23000 (dawn begins)
        return dayTime >= 13000L && dayTime < 23000L;
    }

    private static boolean hasNearbyFlower(ClientLevel level, BlockPos center) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int ox = -FLOWER_SEARCH_RADIUS; ox <= FLOWER_SEARCH_RADIUS; ox++) {
            for (int oz = -FLOWER_SEARCH_RADIUS; oz <= FLOWER_SEARCH_RADIUS; oz++) {
                for (int oy = -1; oy <= 1; oy++) {
                    cursor.set(center.getX() + ox, center.getY() + oy, center.getZ() + oz);
                    BlockState state = level.getBlockState(cursor);
                    if (state.is(BlockTags.FLOWERS)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Resolves which species/color to spawn for a biome and time of day. Butterflies (all
     * colors) are daytime-only; moths are nighttime-only. If a biome carries more than one
     * matching tag for the current time of day, one is picked at random each call rather than
     * always favoring whichever tag is checked first.
     */
    private static SimpleParticleType resolveParticleType(ClientLevel level, BlockPos pos, boolean isNight) {
        Holder<Biome> biome = level.getBiome(pos);

        List<SimpleParticleType> candidates = new ArrayList<>(5);

        if (isNight) {
            if (biome.is(ButterflyBiomeTags.MOTH)) {
                candidates.add(ParticleRegistry.MOTH);
            }
        } else {
            if (biome.is(ButterflyBiomeTags.BUTTERFLY_YELLOW)) {
                candidates.add(ParticleRegistry.BUTTERFLY_YELLOW);
            }
            if (biome.is(ButterflyBiomeTags.BUTTERFLY_ORANGE)) {
                candidates.add(ParticleRegistry.BUTTERFLY_ORANGE);
            }
            if (biome.is(ButterflyBiomeTags.BUTTERFLY_BLACK)) {
                candidates.add(ParticleRegistry.BUTTERFLY_BLACK);
            }
            if (biome.is(ButterflyBiomeTags.BUTTERFLY_BLUE)) {
                candidates.add(ParticleRegistry.BUTTERFLY_BLUE);
            }
        }

        if (candidates.isEmpty()) {
            return null;
        }
        if (candidates.size() == 1) {
            return candidates.get(0);
        }
        return candidates.get(level.random.nextInt(candidates.size()));
    }
}