package com.shioh.sengoku.client;

import com.shioh.sengoku.system.MistWeatherSystem;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.Level;

public final class SengokuShaderState {
    private static final float FADE_MS = 4000.0F;
    private static float mist = 0.0F;
    private static long lastTime = Util.getMillis();

    private static float wither = 0.0F;
    private static long witherLastTime = Util.getMillis();
    private static long witherLastScan = 0L;
    private static boolean witherNearby = false;

    public static float wither() {
        Minecraft mc = Minecraft.getInstance();
        long now = Util.getMillis();
        float step = (now - witherLastTime) / 3000.0F;
        witherLastTime = now;

        if (now - witherLastScan > 250L) {
            witherLastScan = now;
            witherNearby = false;
            if (mc.level != null && mc.player != null) {
                for (net.minecraft.world.entity.Entity e : mc.level.entitiesForRendering()) {
                    if (e instanceof net.minecraft.world.entity.boss.wither.WitherBoss boss
                            && boss.isAlive() && boss.distanceToSqr(mc.player) < 64 * 64) {
                        witherNearby = true;
                        break;
                    }
                }
            }
        }

        wither = witherNearby ? Math.min(1.0F, wither + step) : Math.max(0.0F, wither - step);
        return wither;
    }

    public static float mist() {
        Minecraft mc = Minecraft.getInstance();
        long now = Util.getMillis();
        float step = (now - lastTime) / FADE_MS;
        lastTime = now;

        boolean active = mc.level != null
            && mc.level.dimension() == Level.OVERWORLD
            && MistWeatherSystem.isMisty(mc.level);

        mist = active ? Math.min(1.0F, mist + step) : Math.max(0.0F, mist - step);
        return mist;
    }
}