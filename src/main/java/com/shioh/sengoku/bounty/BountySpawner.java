package com.shioh.sengoku.bounty;

import com.shioh.sengoku.registry.ModDataComponents;
import com.shioh.sengoku.registry.ModEntities;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Spawns each player's active bounty target. Nothing here is saved to disk. */
public final class BountySpawner {
    private static final int CHECK_INTERVAL = 200;
    private static final float SPAWN_CHANCE = 0.25F;
    private static final long RESPAWN_DELAY = 24000L; // after a kill

    private static final Map<UUID, Mob> LIVE = new HashMap<>();          // contract -> target
    private static final Map<UUID, Long> KILLED_UNTIL = new HashMap<>(); // contract -> game time

    private BountySpawner() {}

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 20 == 0) removeStale(server);
            if (server.getTickCount() % CHECK_INTERVAL == 0) {
                for (ServerPlayer player : server.getPlayerList().getPlayers()) trySpawn(player);
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
            if (entity instanceof BountyMob mob && mob.sengoku$getBounty() != null) {
                UUID contract = mob.sengoku$getBounty().contract();
                if (LIVE.remove(contract, entity)) {
                    KILLED_UNTIL.put(contract, entity.level().getGameTime() + RESPAWN_DELAY);
                }
            }
        });
    }

    /** Drops targets that unloaded, and removes ones whose contract is gone. */
    private static void removeStale(MinecraftServer server) {
        LIVE.values().removeIf(mob -> {
            if (mob.isRemoved()) return true;
            BountyTarget bounty = ((BountyMob) mob).sengoku$getBounty();
            ServerPlayer holder = server.getPlayerList().getPlayer(bounty.holder());
            boolean valid = holder != null && holder.level() == mob.level()
                    && BountyLog.get(holder).active()
                    .map(a -> a.target().contract().equals(bounty.contract())).orElse(false);
            if (!valid) mob.discard();
            return !valid;
        });
    }

    public static Mob create(ServerLevel level, BountyTarget target) {
        return target.type() == 1 ? ModEntities.BANDIT.create(level) : ModEntities.RONIN.create(level);
    }

    private static void trySpawn(ServerPlayer player) {
        if (player.isSpectator() || !player.isAlive()) return;
        var active = BountyLog.get(player).active().orElse(null);
        if (active == null) return;

        ServerLevel level = player.serverLevel();
        BountyTarget target = active.target();
        if (LIVE.containsKey(target.contract())) return;
        if (level.getGameTime() < KILLED_UNTIL.getOrDefault(target.contract(), 0L)) return;
        if (carriesHead(player, target.contract())) return;
        if (!inLeadArea(level, player.blockPosition(), active.lead())) return;
        if (player.getRandom().nextFloat() >= SPAWN_CHANCE) return;

        Mob mob = create(level, target);
        if (mob == null) return;
        BlockPos pos = findSpot(level, player.blockPosition(), mob, active.lead());
        if (pos == null) return;

        mob.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null);
        ((BountyMob) mob).sengoku$applyBounty(target);
        level.addFreshEntity(mob);
        LIVE.put(target.contract(), mob);
        spawnGuards(level, pos, target.tier() - 1);
    }

    private static boolean carriesHead(ServerPlayer player, UUID contract) {
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            var data = inventory.getItem(i).get(ModDataComponents.SEVERED_HEAD);
            if (data != null && data.minor().map(m -> m.contract().equals(contract)).orElse(false)) return true;
        }
        return false;
    }

    private static boolean inBiome(ServerLevel level, BlockPos pos, BountyLead lead) {
        return lead.biome().map(id -> level.getBiome(pos).is(id)).orElse(true);
    }

    private static boolean inLeadArea(ServerLevel level, BlockPos pos, BountyLead lead) {
        if (!inBiome(level, pos, lead)) return false;
        if (lead.structure().isEmpty()) return true;
        Structure structure = level.registryAccess().registryOrThrow(Registries.STRUCTURE)
                .get(lead.structure().get());
        return structure != null && level.structureManager().getStructureAt(pos, structure).isValid();
    }

    /** A dry, solid spot with headroom near the player's height, or null. */
    private static BlockPos findSpot(ServerLevel level, BlockPos center, Mob mob, BountyLead lead) {
        var random = level.random;
        for (int attempt = 0; attempt < 24; attempt++) {
            double angle = random.nextDouble() * Math.PI * 2.0D;
            int distance = 16 + random.nextInt(17);
            int x = center.getX() + (int) (Math.cos(angle) * distance);
            int z = center.getZ() + (int) (Math.sin(angle) * distance);

            for (int y = center.getY() + 10; y >= center.getY() - 10; y--) {
                BlockPos pos = new BlockPos(x, y, z);
                if (!level.isLoaded(pos) || !inBiome(level, pos, lead)) continue;
                if (!level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP)) continue;
                if (!level.getFluidState(pos).isEmpty()) continue;
                mob.moveTo(x + 0.5D, y, z + 0.5D, random.nextFloat() * 360.0F, 0.0F);
                if (level.noCollision(mob)) return pos;
            }
        }
        return null;
    }

    private static void spawnGuards(ServerLevel level, BlockPos pos, int count) {
        for (int i = 0; i < count; i++) {
            var guard = ModEntities.BANDIT.create(level);
            if (guard == null) continue;
            guard.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, level.random.nextFloat() * 360.0F, 0.0F);
            guard.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null);
            level.addFreshEntity(guard);
        }
    }
}