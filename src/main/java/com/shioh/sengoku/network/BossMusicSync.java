package com.shioh.sengoku.network;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;

/**
 * Generic boss music. A mob calls setActive(this, true) when its fight starts and
 * setActive(this, false) when it ends; players within RADIUS of any active boss hear boss music.
 */
public class BossMusicSync {
    private static final Set<Mob> ACTIVE = Collections.newSetFromMap(new WeakHashMap<>());
    private static final Map<UUID, Boolean> LAST_SENT = new HashMap<>();
    private static final int INTERVAL = 20; // once per second
    private static final double RADIUS = 96.0D;
    private static int tickCounter = 0;

    public static void setActive(Mob mob, boolean active) {
        if (mob == null) return;
        if (active) ACTIVE.add(mob); else ACTIVE.remove(mob);
    }

    public static void serverTick(MinecraftServer server) {
        if ((tickCounter = (tickCounter + 1) % INTERVAL) != 0) return;
        try {
            ACTIVE.removeIf(m -> m.isRemoved() || !m.isAlive());

            Set<UUID> online = new HashSet<>();
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                online.add(player.getUUID());

                boolean active = false;
                for (Mob boss : ACTIVE) {
                    if (boss.level() != player.level()) continue;
                    if (boss.distanceToSqr(player) <= RADIUS * RADIUS) {
                        active = true;
                        break;
                    }
                }

                Boolean last = LAST_SENT.get(player.getUUID());
                if (last == null || last.booleanValue() != active) {
                    LAST_SENT.put(player.getUUID(), active);
                    ServerPlayNetworking.send(player, new BossMusicPayload(active));
                }
            }
            LAST_SENT.keySet().retainAll(online);
        } catch (Throwable ignored) {}
    }
}