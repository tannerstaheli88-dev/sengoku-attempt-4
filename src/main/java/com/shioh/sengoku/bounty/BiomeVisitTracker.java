package com.shioh.sengoku.util;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

import java.util.ArrayList;
import java.util.List;

public final class BiomeVisitTracker {
    private BiomeVisitTracker() {}

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 40 != 0) return; // every 2 seconds
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                if (!player.isSpectator()) record(player);
            }
        });
    }

    private static void record(ServerPlayer player) {
        player.level().getBiome(player.blockPosition()).unwrapKey().ifPresent(key -> {
            List<ResourceLocation> visited = player.getAttachedOrElse(ModAttachments.VISITED_BIOMES, List.of());
            if (visited.contains(key.location())) return;
            List<ResourceLocation> updated = new ArrayList<>(visited);
            updated.add(key.location());
            player.setAttached(ModAttachments.VISITED_BIOMES, List.copyOf(updated));
        });
    }

    /** True if the player has been in any biome carrying this tag. */
    public static boolean hasVisited(ServerPlayer player, TagKey<Biome> tag) {
        var registry = player.server.registryAccess().registryOrThrow(Registries.BIOME);
        return player.getAttachedOrElse(ModAttachments.VISITED_BIOMES, List.<ResourceLocation>of()).stream()
            .anyMatch(id -> registry.getHolder(ResourceKey.create(Registries.BIOME, id))
                .map(holder -> holder.is(tag))
                .orElse(false));
    }
}