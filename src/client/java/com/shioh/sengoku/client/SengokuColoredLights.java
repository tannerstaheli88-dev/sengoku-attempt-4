package com.shioh.sengoku.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector4f;

import java.util.*;

public final class SengokuColoredLights {
    public static final int MAX = 8;
    private static final int RANGE = 24, HEIGHT = 12, CELL = 6;
    private static final float GREEN = 1.0F, RED = 2.0F;

    private static List<Source> sources = List.of();
    private static int ticks = 0;

    private record Key(int x, int y, int z, float type) {}

    private static final class Source {
        double x, y, z;
        int count;
        int level;
        float type;
    }

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(SengokuColoredLights::tick);
    }

    private static float typeOf(BlockState state) {
        if (state.getLightEmission() == 0) return 0.0F;
        return switch (BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString()) {
            case "sengoku:yako_take", "sengoku:yako_take_block" -> GREEN;
            case "sengoku:red_light_district_lantern", "sengoku:soul_paper_lantern" -> RED;
            default -> 0.0F;
        };
    }

    private static void tick(Minecraft mc) {
        if (mc.level == null || mc.player == null) {
            sources = List.of();
            return;
        }
        if (++ticks % 20 != 0) return;

        BlockPos center = mc.player.blockPosition();
        Map<Key, Source> found = new HashMap<>();

        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-RANGE, -HEIGHT, -RANGE),
                                                   center.offset(RANGE, HEIGHT, RANGE))) {
            float type = typeOf(mc.level.getBlockState(pos));
            if (type == 0.0F) continue;

            Key key = new Key(Math.floorDiv(pos.getX(), CELL), Math.floorDiv(pos.getY(), CELL),
                              Math.floorDiv(pos.getZ(), CELL), type);
            Source s = found.computeIfAbsent(key, k -> new Source());
            s.x += pos.getX() + 0.5;
            s.y += pos.getY() + 0.5;
            s.z += pos.getZ() + 0.5;
            s.count++;
            s.type = type;
            s.level = Math.max(s.level, mc.level.getBlockState(pos).getLightEmission());
        }

        List<Source> list = new ArrayList<>(found.values());
        for (Source s : list) {
            s.x /= s.count;
            s.y /= s.count;
            s.z /= s.count;
        }
        Vec3 eye = mc.player.position();
        list.sort(Comparator.comparingDouble(s -> eye.distanceToSqr(s.x, s.y, s.z)));
        sources = List.copyOf(list.subList(0, Math.min(MAX, list.size())));
    }

    /** xyz = position relative to the camera, w = color type (0 = unused). */
    public static Vector4f get(int index) {
        if (index >= sources.size()) return new Vector4f();
        Source s = sources.get(index);
        Vec3 cam = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        return new Vector4f((float) (s.x - cam.x), (float) (s.y - cam.y), (float) (s.z - cam.z), s.type * 100.0F + s.level);
    }
}