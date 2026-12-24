package com.shioh.sengoku.bounty;

import com.shioh.sengoku.entity.IronMongerEntity;
import com.shioh.sengoku.registry.ModDataComponents;
import com.shioh.sengoku.registry.ModEntities;
import com.shioh.sengoku.util.ModAttachments;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Spawns the Iron Monger at his structure for players who have accepted his bounty. */
public final class IronMongerSpawner {
    private static final int BOUNTY_INDEX = 0; // his position in BountyBoardMenu.BOUNTIES
    private static final long RESPAWN_DELAY = 24000L;
    private static final TagKey<Structure> STRUCTURES = TagKey.create(Registries.STRUCTURE,
            ResourceLocation.fromNamespaceAndPath("sengoku", "has_iron_monger"));

    private static final Map<UUID, IronMongerEntity> LIVE = new HashMap<>();  // player -> boss
    private static final Map<UUID, Long> KILLED_UNTIL = new HashMap<>();      // player -> game time

    private static final String GUARD_TAG = "sengoku_monger_guard";
    private static final double GUARD_RANGE = 6.0D;   // idle guards walk back past this
    private static final double GUARD_LEASH = 24.0D;  // fighting guards give up past this
    private static final Map<IronMongerEntity, java.util.List<Mob>> GUARDS = new HashMap<>();

    private IronMongerSpawner() {}

    public static void clearCooldown(UUID player) {
        KILLED_UNTIL.remove(player);
    }

    private static void spawnGuards(ServerLevel level, IronMongerEntity boss) {
        java.util.List<Mob> guards = new java.util.ArrayList<>();
        GUARDS.put(boss, guards); // before spawning, so the load check knows about them
        for (int i = 0; i < 4; i++) {
            Mob guard = i < 3 ? ModEntities.BANDIT.create(level)
                    : net.minecraft.world.entity.EntityType.VINDICATOR.create(level);
            if (guard == null) continue;

            BlockPos pos = boss.blockPosition();
            for (int attempt = 0; attempt < 12; attempt++) {
                BlockPos test = boss.blockPosition().offset(level.random.nextInt(7) - 3, 0, level.random.nextInt(7) - 3);
                guard.moveTo(test.getX() + 0.5D, test.getY(), test.getZ() + 0.5D, 0.0F, 0.0F);
                if (level.getBlockState(test.below()).isFaceSturdy(level, test.below(), Direction.UP)
                        && level.noCollision(guard)) {
                    pos = test;
                    break;
                }
            }
            guard.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, level.random.nextFloat() * 360.0F, 0.0F);
            guard.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null);
            guard.setPersistenceRequired();
            if (guard instanceof net.minecraft.world.entity.raid.Raider raider) raider.setCanJoinRaid(false);
            guard.addTag(GUARD_TAG);
            guards.add(guard);
            level.addFreshEntity(guard);
        }
    }

    private static void tickGuards() {
        GUARDS.entrySet().removeIf(entry -> {
            IronMongerEntity boss = entry.getKey();
            if (boss.isDeadOrDying()) {
                entry.getValue().forEach(g -> g.removeTag(GUARD_TAG)); // survivors become normal mobs
                return true;
            }
            if (boss.isRemoved()) {
                entry.getValue().forEach(Mob::discard);
                return true;
            }
            for (Mob guard : entry.getValue()) {
                if (!guard.isAlive()) continue;
                double distance = guard.distanceToSqr(boss);
                if (distance > GUARD_LEASH * GUARD_LEASH) guard.setTarget(null);
                if (guard.getTarget() == null) {
                    if (boss.getTarget() != null && distance <= GUARD_LEASH * GUARD_LEASH) {
                        guard.setTarget(boss.getTarget());
                    } else if (distance > GUARD_RANGE * GUARD_RANGE) {
                        var path = guard.getNavigation().createPath(boss, 3); // stop 3 blocks short
                        if (path != null) guard.getNavigation().moveTo(path, 1.0D);
                    }
                }
            }
            return false;
        });
    }

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 20 != 0) return;

            LIVE.entrySet().removeIf(entry -> {
                IronMongerEntity boss = entry.getValue();
                if (boss.isRemoved()) return true;
                ServerPlayer holder = server.getPlayerList().getPlayer(entry.getKey());
                boolean valid = holder != null && holder.level() == boss.level()
                        && holder.distanceToSqr(boss) <= 128.0D * 128.0D && wantsBoss(holder);
                if (!valid) boss.discard();
                return !valid;
            });

            tickGuards();
            for (ServerPlayer player : server.getPlayerList().getPlayers()) trySpawn(player);
        });

        // Remove guards left over from an encounter that no longer exists (saved with an unloaded chunk)
        net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity.getTags().contains(GUARD_TAG)
                    && GUARDS.values().stream().noneMatch(list -> list.contains(entity))) {
                world.getServer().execute(entity::discard);
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> LIVE.entrySet().removeIf(entry -> {
            if (entry.getValue() != entity) return false;
            KILLED_UNTIL.put(entry.getKey(), entity.level().getGameTime() + RESPAWN_DELAY);
            return true;
        }));
    }

    /** Accepted, not completed, and not already carrying the head. */
    private static boolean wantsBoss(ServerPlayer player) {
        int accepted = player.getAttachedOrElse(ModAttachments.ACCEPTED_BOUNTIES, 0);
        int completed = player.getAttachedOrElse(ModAttachments.COMPLETED_BOUNTIES, 0);
        if ((accepted >> BOUNTY_INDEX & 1) == 0 || (completed >> BOUNTY_INDEX & 1) != 0) return false;

        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            var head = inventory.getItem(i).get(ModDataComponents.SEVERED_HEAD);
            if (head != null && head.owner().equals("Iron Monger")) return false;
        }
        return true;
    }

    private static void trySpawn(ServerPlayer player) {
        if (player.isSpectator() || !player.isAlive() || LIVE.containsKey(player.getUUID())) return;
        ServerLevel level = player.serverLevel();
        if (level.getGameTime() < KILLED_UNTIL.getOrDefault(player.getUUID(), 0L)) return;
        if (!wantsBoss(player)) return;

        var tag = level.registryAccess().registryOrThrow(Registries.STRUCTURE).getTag(STRUCTURES).orElse(null);
        if (tag == null) return;

        for (var structure : tag) {
            StructureStart start = level.structureManager().getStructureAt(player.blockPosition(), structure.value());
            if (!start.isValid()) continue;

            BoundingBox box = start.getBoundingBox();
            // another player's Iron Monger is already here
            boolean occupied = LIVE.values().stream()
                    .anyMatch(b -> b.level() == level && box.isInside(b.blockPosition()));
            if (occupied) return;

            IronMongerEntity boss = ModEntities.IRON_MONGER.create(level);
            if (boss == null) return;
            BlockPos pos = findSpot(level, box, boss);
            if (pos == null) return;

            boss.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null);
            boss.sengoku$bountySpawned = true;
            level.addFreshEntity(boss);
            LIVE.put(player.getUUID(), boss);
            spawnGuards(level, boss);
            return;
        }
    }

    /** Lowest standable spot, searching outward from the middle of the structure. */
    private static BlockPos findSpot(ServerLevel level, BoundingBox box, Mob mob) {
        BlockPos center = box.getCenter();
        for (int radius = 0; radius <= 12; radius++) {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (Math.max(Math.abs(dx), Math.abs(dz)) != radius) continue;
                    for (int y = box.minY() + 1; y <= box.maxY(); y++) {
                        BlockPos pos = new BlockPos(center.getX() + dx, y, center.getZ() + dz);
                        if (!level.isLoaded(pos)) break;
                        if (!level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP)) continue;
                        if (!level.getFluidState(pos).isEmpty()) continue;
                        mob.moveTo(pos.getX() + 0.5D, y, pos.getZ() + 0.5D, 0.0F, 0.0F);
                        if (level.noCollision(mob)) return pos;
                    }
                }
            }
        }
        return null;
    }
}