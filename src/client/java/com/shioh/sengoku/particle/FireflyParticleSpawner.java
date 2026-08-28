package com.shioh.sengoku.particle;

import com.shioh.sengoku.registry.ParticleRegistry;
import com.shioh.sengoku.tag.FireflyBiomeTags;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * Client-side ambient spawner: periodically attempts to place a small cluster of
 * firefly particles near the player, close to the ground, colored biome-tag gated,
 * and restricted to nighttime only. Mirrors ButterflyParticleSpawner's structure,
 * inverted for night and with a single particle variant.
 */
public final class FireflyParticleSpawner {

    private static final int ATTEMPTS_PER_TICK = 1;
    private static final int SPAWN_CHANCE_DENOMINATOR = 250; // 1-in-N baseline chance per attempt
    private static final int HORIZONTAL_RADIUS = 16;
    private static final int MIN_HORIZONTAL_RADIUS = 4;
    private static final double GROUND_HOVER_MIN = 0.3D;
    private static final double GROUND_HOVER_MAX = 1.4D;

    // cluster size when a spawn attempt succeeds
    private static final int MIN_CLUSTER_SIZE = 3;
    private static final int MAX_CLUSTER_SIZE = 8;
    private static final double CLUSTER_SCATTER_RADIUS = 3.0D;

    // hard cap on concurrent fireflies for performance
    private static final int MAX_ACTIVE_FIREFLIES = 80;

    private FireflyParticleSpawner() {}

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(FireflyParticleSpawner::onClientTick);
    }

    private static void onClientTick(Minecraft client) {
        ClientLevel level = client.level;
        LocalPlayer player = client.player;
        if (level == null || player == null) {
            return;
        }

        if (!isNightTime(level)) {
            return;
        }

        if (FireflyParticle.getActiveCount() >= MAX_ACTIVE_FIREFLIES) {
            return;
        }

        for (int i = 0; i < ATTEMPTS_PER_TICK; i++) {
            trySpawn(level, player);
        }
    }

    private static void trySpawn(ClientLevel level, LocalPlayer player) {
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

        // fireflies hang out at ground level near vegetation — skip open water/underground
        BlockState belowState = level.getBlockState(surfacePos.below());
        if (!belowState.getFluidState().isEmpty()) {
            return;
        }

        if (level.random.nextInt(SPAWN_CHANCE_DENOMINATOR) != 0) {
            return;
        }

        if (!resolveBiomeMatch(level, surfacePos)) {
            return; // biome not tagged for fireflies
        }

        int remainingBudget = MAX_ACTIVE_FIREFLIES - FireflyParticle.getActiveCount();
        if (remainingBudget <= 0) {
            return;
        }

        int clusterSize = MIN_CLUSTER_SIZE + level.random.nextInt(MAX_CLUSTER_SIZE - MIN_CLUSTER_SIZE + 1);
        clusterSize = Math.min(clusterSize, remainingBudget);

        for (int i = 0; i < clusterSize; i++) {
            double px = x + 0.5D + (level.random.nextDouble() - 0.5D) * CLUSTER_SCATTER_RADIUS;
            double py = surfaceY + GROUND_HOVER_MIN
                    + level.random.nextDouble() * (GROUND_HOVER_MAX - GROUND_HOVER_MIN);
            double pz = z + 0.5D + (level.random.nextDouble() - 0.5D) * CLUSTER_SCATTER_RADIUS;

            level.addParticle(ParticleRegistry.FIREFLY, px, py, pz, 0.0D, 0.0D, 0.0D);
        }
    }

    private static boolean resolveBiomeMatch(ClientLevel level, BlockPos pos) {
        Holder<Biome> biome = level.getBiome(pos);
        return biome.is(FireflyBiomeTags.FIREFLY);
    }

    private static boolean isNightTime(ClientLevel level) {
        long dayTime = level.getDayTime() % 24000L;
        return dayTime >= 13000L && dayTime < 23000L;
    }
}