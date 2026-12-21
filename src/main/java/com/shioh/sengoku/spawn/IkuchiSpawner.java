package com.shioh.sengoku.spawn;

import com.shioh.sengoku.entity.IkuchiEntity;
import com.shioh.sengoku.registry.ModEntities;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class IkuchiSpawner {

    private static final TagKey<Biome> IKUCHI_SPAWNABLE = TagKey.create(
        Registries.BIOME,
        ResourceLocation.fromNamespaceAndPath("sengoku", "ikuchi_spawnable")
    );

    private static final int INTERVAL_TICKS = 2400; // how often we check for a spawn opportunity
    private static final int COOLDOWN_TICKS = 24000; // minimum time between successful spawns (40 min)
    private static final int MIN_RADIUS = 32;
    private static final int MAX_RADIUS = 96;
    private static final int MAX_NEARBY_IKUCHI = 1;
    private static final int SINGLE_INSTANCE_CHECK_RADIUS = 300;
    private static final int MIN_WATER_DEPTH = 8;

    // Tracks the last successful spawn time per dimension so cooldown survives an Ikuchi being killed/despawned.
    private static final Map<ResourceKey<Level>, Long> lastSpawnTime = new ConcurrentHashMap<>();

    private IkuchiSpawner() {}

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            server.getAllLevels().forEach(level -> {
                try {
                    if (level.dimension() != Level.OVERWORLD) return;

                    ServerLevel slevel = (ServerLevel) level;

                    if (slevel.getGameTime() % INTERVAL_TICKS != 0) return;

                    trySpawn(slevel);

                } catch (Throwable ignored) {
                }
            });
        });
    }

    private static void trySpawn(ServerLevel level) {
        if (!level.getGameRules().getBoolean(GameRules.RULE_DOMOBSPAWNING)) {
            return;
        }

        if (isOnCooldown(level)) {
            return;
        }

        List<ServerPlayer> players = level.getPlayers(p -> !p.isSpectator());
        if (players.isEmpty()) {
            return;
        }

        RandomSource rand = level.getRandom();
        ServerPlayer player = players.get(rand.nextInt(players.size()));

        if (hasActiveIkuchiNearAnyPlayer(level, players)) {
            return;
        }

        BlockPos spawnPos = findOceanSpawn(level, player, rand);
        if (spawnPos == null) {
            return;
        }

        if (!isAllowedBiome(level, spawnPos)) {
            return;
        }

        AABB nearbyBox = new AABB(spawnPos).inflate(120.0D, 60.0D, 120.0D);
        int existing = level.getEntitiesOfClass(
            IkuchiEntity.class,
            nearbyBox,
            Entity::isAlive
        ).size();

        if (existing >= MAX_NEARBY_IKUCHI) {
            return;
        }

        if (spawnIkuchi(level, spawnPos)) {
            lastSpawnTime.put(level.dimension(), level.getGameTime());
        }
    }

    private static boolean isOnCooldown(ServerLevel level) {
        Long last = lastSpawnTime.get(level.dimension());
        if (last == null) return false;
        return (level.getGameTime() - last) < COOLDOWN_TICKS;
    }

    private static boolean hasActiveIkuchiNearAnyPlayer(ServerLevel level, List<ServerPlayer> players) {
        for (ServerPlayer player : players) {
            AABB box = new AABB(player.blockPosition()).inflate(
                SINGLE_INSTANCE_CHECK_RADIUS,
                64.0D,
                SINGLE_INSTANCE_CHECK_RADIUS
            );

            if (!level.getEntitiesOfClass(IkuchiEntity.class, box, Entity::isAlive).isEmpty()) {
                return true;
            }
        }

        return false;
    }

    private static BlockPos findOceanSpawn(ServerLevel level, ServerPlayer player, RandomSource rand) {
        for (int attempt = 0; attempt < 40; attempt++) {
            double angle = rand.nextDouble() * Math.PI * 2.0;
            double radius = MIN_RADIUS + rand.nextDouble() * (MAX_RADIUS - MIN_RADIUS);

            int x = (int) Math.floor(player.getX() + Math.cos(angle) * radius);
            int z = (int) Math.floor(player.getZ() + Math.sin(angle) * radius);

            // Find actual world surface
            int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
            BlockPos surface = new BlockPos(x, surfaceY - 1, z);

            // Must actually be water here
            if (!level.getFluidState(surface).is(FluidTags.WATER)) continue;

            // Scan downward until hitting ocean floor
            int floorY = surface.getY();

            for (int y = surface.getY(); y >= level.getMinBuildHeight() + 2; y--) {
                BlockPos check = new BlockPos(x, y, z);

                if (!level.getFluidState(check).is(FluidTags.WATER)) {
                    floorY = y + 1;
                    break;
                }
            }

            int waterDepth = surface.getY() - floorY;

            // Require deep enough water
            if (waterDepth < MIN_WATER_DEPTH) continue;

            // Spawn low in the water column
            int spawnY = floorY + 2 + rand.nextInt(Math.max(1, waterDepth / 2));
            BlockPos spawnPos = new BlockPos(x, spawnY, z);

            if (!level.getFluidState(spawnPos).is(FluidTags.WATER)) continue;
            if (!level.getFluidState(spawnPos.below()).is(FluidTags.WATER)) continue;

            return spawnPos;
        }

        return null;
    }

    private static boolean isAllowedBiome(ServerLevel level, BlockPos pos) {
        return level.getBiome(pos).is(IKUCHI_SPAWNABLE);
    }

    private static boolean spawnIkuchi(ServerLevel level, BlockPos pos) {
        if (!level.getGameRules().getBoolean(GameRules.RULE_DOMOBSPAWNING)) {
            return false;
        }

        Entity entity = ModEntities.IKUCHI.create(level);

        if (!(entity instanceof IkuchiEntity ikuchi)) {
            return false;
        }

        ikuchi.moveTo(
            pos.getX() + 0.5D,
            pos.getY() + 0.5D,
            pos.getZ() + 0.5D,
            level.getRandom().nextFloat() * 360.0F,
            0.0F
        );

        ikuchi.finalizeSpawn(
            level,
            level.getCurrentDifficultyAt(pos),
            MobSpawnType.NATURAL,
            null
        );

        return level.addFreshEntity(ikuchi);
    }
}