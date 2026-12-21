package com.shioh.sengoku.mixin;

import com.shioh.sengoku.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.levelgen.Heightmap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.Set;

/**
 * Mixin to add custom Bandit and Ronin entities to village raids.
 * Injects into the Raid.tick() method to spawn our custom raiders alongside vanilla ones.
 */
@Mixin(Raid.class)
public abstract class RaidWaveSpawnMixin {
    
    @Shadow
    private int groupsSpawned;
    
    @Shadow
    private boolean started;
    
    @Shadow
    private long ticksActive;
    
    @Shadow
    private ServerLevel level;
    
    @Shadow
    private BlockPos center;
    
    @Shadow
    private boolean active;
    
    // Track which waves we've already spawned for to avoid duplicates
    private static final Set<String> spawnedWaves = new HashSet<>();
    
    // Track the last groupsSpawned value to detect when a new wave starts
    private int lastGroupsSpawned = 0;

    // Reachable spawn candidates for the current wave (computed once per wave)
    @org.spongepowered.asm.mixin.Unique
    private final java.util.List<BlockPos> sengoku$spawnPoints = new java.util.ArrayList<>();
    @org.spongepowered.asm.mixin.Unique
    private int sengoku$spawnPointsWave = -1;

    private BlockPos sengoku$pickReachableSpawn(ServerLevel level, BlockPos center, int wave, Raid raid, BlockPos fallbackXZ) {
        if (this.sengoku$spawnPointsWave != wave) {
            boolean mini = ((com.shioh.sengoku.util.MiniRaidAccess) raid).sengoku$isMini();
            int minDist = mini ? 28 : 50;
            int maxDist = mini ? 46 : 80;
            this.sengoku$spawnPoints.clear();
            this.sengoku$spawnPoints.addAll(sengoku$findReachableSpawns(level, center, minDist, maxDist));
            this.sengoku$spawnPointsWave = wave;
        }
        if (!this.sengoku$spawnPoints.isEmpty()) {
            return this.sengoku$spawnPoints.get(level.random.nextInt(this.sengoku$spawnPoints.size()));
        }
        // Nothing reachable found: old behavior
        return level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, fallbackXZ);
    }

    /**
     * Flood-fills walkable ground outward from the raid center (cells within 12 blocks are the
     * seeds; neighbors connect if the surface height differs by at most 1 and it isn't water).
     * Cliffs, islands, water, tree/roof tops and anything not connected to the home are never
     * reached, so they never become spawn points. Returns up to 64 random valid spots in the
     * [minDist, maxDist] ring.
     */
    private static java.util.List<BlockPos> sengoku$findReachableSpawns(ServerLevel level, BlockPos center, int minDist, int maxDist) {
        final int radius = maxDist + 4;
        final int size = radius * 2 + 1;
        final int originX = center.getX() - radius;
        final int originZ = center.getZ() - radius;
        final int blocked = Integer.MIN_VALUE;
        final int[] surface = new int[size * size];
        final BlockPos.MutableBlockPos m = new BlockPos.MutableBlockPos();

        for (int dz = 0; dz < size; dz++) {
            for (int dx = 0; dx < size; dx++) {
                int x = originX + dx;
                int z = originZ + dz;
                int idx = dz * size + dx;
                if (!level.hasChunkAt(m.set(x, center.getY(), z))) {
                    surface[idx] = blocked;
                    continue;
                }
                int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
                if (y <= level.getMinBuildHeight() || !level.getFluidState(m.set(x, y - 1, z)).isEmpty()) {
                    surface[idx] = blocked;
                    continue;
                }
                surface[idx] = y;
            }
        }

        final boolean[] visited = new boolean[size * size];
        final int[] queue = new int[size * size];
        int head = 0;
        int tail = 0;
        final int seedRadiusSq = 12 * 12;
        for (int dz = 0; dz < size; dz++) {
            for (int dx = 0; dx < size; dx++) {
                int idx = dz * size + dx;
                int ox = dx - radius;
                int oz = dz - radius;
                if (surface[idx] != blocked && ox * ox + oz * oz <= seedRadiusSq) {
                    visited[idx] = true;
                    queue[tail++] = idx;
                }
            }
        }

        final int[] stepX = {1, -1, 0, 0};
        final int[] stepZ = {0, 0, 1, -1};
        while (head < tail) {
            int cur = queue[head++];
            int cx = cur % size;
            int cz = cur / size;
            for (int k = 0; k < 4; k++) {
                int nx = cx + stepX[k];
                int nz = cz + stepZ[k];
                if (nx < 0 || nz < 0 || nx >= size || nz >= size) continue;
                int n = nz * size + nx;
                if (visited[n] || surface[n] == blocked) continue;
                if (Math.abs(surface[n] - surface[cur]) > 1) continue;
                visited[n] = true;
                queue[tail++] = n;
            }
        }

        final java.util.List<BlockPos> ring = new java.util.ArrayList<>();
        final int minSq = minDist * minDist;
        final int maxSq = maxDist * maxDist;
        for (int idx = 0; idx < visited.length; idx++) {
            if (!visited[idx]) continue;
            int ox = (idx % size) - radius;
            int oz = (idx / size) - radius;
            int d2 = ox * ox + oz * oz;
            if (d2 >= minSq && d2 <= maxSq) {
                ring.add(new BlockPos(originX + (idx % size), surface[idx], originZ + (idx / size)));
            }
        }
        java.util.Collections.shuffle(ring, new java.util.Random(level.random.nextLong()));

        final java.util.List<BlockPos> result = new java.util.ArrayList<>();
        for (BlockPos p : ring) {
            if (result.size() >= 64) break;
            BlockPos below = p.below();
            boolean solidFloor = level.getBlockState(below).isFaceSturdy(level, below, net.minecraft.core.Direction.UP);
            boolean feetClear = level.getBlockState(p).getCollisionShape(level, p).isEmpty();
            boolean headClear = level.getBlockState(p.above()).getCollisionShape(level, p.above()).isEmpty();
            if (solidFloor && feetClear && headClear) {
                result.add(p);
            }
        }
        return result;
    }
    
    /**
     * Inject right after a wave spawns to add our custom raiders.
     * This runs during Raid.tick() after the vanilla spawning logic.
     */
    @Inject(method = "tick", at = @At("TAIL"))
    private void spawnCustomRaiders(CallbackInfo ci) {
        Raid raid = (Raid) (Object) this;
        
        // Only spawn if raid is active and a wave has spawned
        if (!active || !started || groupsSpawned <= 0) {
            return;
        }
        
        // Only spawn when groupsSpawned changes (new wave started)
        if (groupsSpawned == lastGroupsSpawned) {
            return; // No new wave
        }
        
        // Update last wave counter
        lastGroupsSpawned = groupsSpawned;
        
        // Create unique key for this raid and wave
        String waveKey = System.identityHashCode(raid) + "_" + groupsSpawned;
        
        // Skip if we've already spawned for this wave (extra safety)
        if (spawnedWaves.contains(waveKey)) {
            return;
        }
        
        // Mark this wave as spawned
        spawnedWaves.add(waveKey);
        
        // Clean up old entries (keep last 100)
        if (spawnedWaves.size() > 100) {
            spawnedWaves.clear();
        }
        
        int wave = groupsSpawned;
        
        // Wave counts (1-indexed for groupsSpawned)
        // Wave 1 = index 0, Wave 2 = index 1, etc.
        int[] banditCounts = {1, 1, 2, 1, 2, 2, 3, 3};  // Waves 1-8
        int[] roninCounts = {1, 1, 1, 2, 2, 2, 3, 3};   // Waves 1-8

        // Mini raid (started by /miniraid): 3 waves, bandit/ronin only
        if (((com.shioh.sengoku.util.MiniRaidAccess) raid).sengoku$isMini()) {
            int tier = ((com.shioh.sengoku.util.MiniRaidAccess) raid).sengoku$getTier();

            // Clan army: that clan's soldiers replace bandits/ronin/vindicators/evokers
            String army = ((com.shioh.sengoku.util.MiniRaidAccess) raid).sengoku$getArmy();
            if (com.shioh.sengoku.util.RaidArmy.isClan(army)) {
                int ashigaru = 2 + (wave + tier) / 2;
                int samurai = 1 + (wave + tier) / 3 + (tier >= 2 ? (wave + tier - 1) / 3 : 0);
                int sohei = (tier >= 3 && wave >= 3) ? ((tier >= 5 && wave >= 5) ? 2 : 1) : 0;
                for (int i = 0; i < ashigaru; i++) {
                    spawnCustomRaider(com.shioh.sengoku.util.RaidArmy.ashigaru(army), raid, level, center, wave);
                }
                for (int i = 0; i < samurai; i++) {
                    spawnCustomRaider(com.shioh.sengoku.util.RaidArmy.samurai(army), raid, level, center, wave);
                }
                for (int i = 0; i < sohei; i++) {
                    spawnCustomRaider(com.shioh.sengoku.util.RaidArmy.sohei(army), raid, level, center, wave);
                }
                return;
            }

            banditCounts = new int[8];
            roninCounts = new int[8];
            for (int w = 1; w <= 8; w++) {
                banditCounts[w - 1] = 2 + (w + tier) / 2;
                roninCounts[w - 1] = 1 + (w + tier) / 3;
            }

            // Vanilla raiders: vindicators from tier 2, evokers from tier 3 (wave 3+)
            int vindicators = tier >= 2 ? (wave + tier - 1) / 3 : 0;
            int evokers = (tier >= 3 && wave >= 3) ? ((tier >= 5 && wave >= 5) ? 2 : 1) : 0;
            for (int i = 0; i < vindicators; i++) {
                spawnCustomRaider(EntityType.VINDICATOR, raid, level, center, wave);
            }
            for (int i = 0; i < evokers; i++) {
                spawnCustomRaider(EntityType.EVOKER, raid, level, center, wave);
            }
        }
        
        int waveIndex = wave - 1;
        if (waveIndex < 0 || waveIndex >= banditCounts.length) {
            return;
        }
        
        // Spawn bandits
        for (int i = 0; i < banditCounts[waveIndex]; i++) {
            spawnCustomRaider(ModEntities.BANDIT, raid, level, center, wave);
        }
        
        // Spawn ronin
        for (int i = 0; i < roninCounts[waveIndex]; i++) {
            spawnCustomRaider(ModEntities.RONIN, raid, level, center, wave);
        }
    }
    
    /**
     * Spawn a custom raider entity and properly add it to the raid.
     * Spawns them far from the village center (50-80 blocks away).
     */
    private void spawnCustomRaider(EntityType<? extends Raider> entityType, Raid raid, ServerLevel level, BlockPos center, int wave) {
        // Create the raider
        Raider raider = entityType.create(level);
        if (raider == null) return;
        
        // Find a random spawn position far from the raid center (50-80 blocks away)
        int distance = 50 + level.random.nextInt(31); // Random distance between 50-80 blocks
        double angle = level.random.nextDouble() * Math.PI * 2; // Random angle
        
        int offsetX = (int) (Math.cos(angle) * distance);
        int offsetZ = (int) (Math.sin(angle) * distance);
        
        BlockPos spawnPos = center.offset(offsetX, 0, offsetZ);
        
        // Find ground level at this position
        BlockPos groundPos = sengoku$pickReachableSpawn(level, center, wave, raid, spawnPos);
        
        // Set the raider's position
        raider.moveTo(groundPos.getX() + 0.5, groundPos.getY(), groundPos.getZ() + 0.5, 
                     level.random.nextFloat() * 360F, 0.0F);
        
        // Ensure they spawn with weapons by calling finalizeSpawn
        raider.finalizeSpawn(level, level.getCurrentDifficultyAt(groundPos), 
                           MobSpawnType.EVENT, null);
        
        // Add to the world and raid
        level.addFreshEntityWithPassengers(raider);
        raid.joinRaid(wave, raider, groundPos, true);
    }
}
