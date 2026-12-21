package com.shioh.sengoku.system;

import com.shioh.sengoku.entity.SarugamiEntity;
import com.shioh.sengoku.entity.UmiNyoboEntity;
import com.shioh.sengoku.entity.WarlordEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.AbstractSkeleton;

/**
 * Single source of truth for per-entity posture-max overrides.
 * Applied AFTER the base weapon/health calculation in WeaponPostureStats,
 * but BEFORE the final hard clamp in WeaponBlockGoal.getOrCreatePosture().
 *
 * If you need to add a new override, add it here — nowhere else.
 */
public final class PostureOverrides {

    private PostureOverrides() {}

    /**
     * @param base the posture value computed by WeaponPostureStats.getMobMaxPosture()
     * @return the posture value after applying this mob's override, if any
     */
    public static int apply(Mob mob, int base) {
        if (mob instanceof WarlordEntity) {
            return clampLocal(Math.round(base * 4.0F), 48, 80);
        }
        if (mob instanceof UmiNyoboEntity) {
            return clampLocal(Math.round(base * 3.6F), base, 64);
        }
        if (mob instanceof AbstractSkeleton) {
            return Math.min(base, 16);
        }
        if (mob instanceof com.shioh.sengoku.entity.BanditEntity) {
            return 14; // same pool as an armed Sarugami
        }
        if (mob instanceof SarugamiEntity) {
            // Beneath Ronin tier — a stone sword's base posture pool is trimmed down
            // so Sarugami's guard breaks faster than an actual Ronin's would.
            return clampLocal(Math.round(base * 0.75F), 6, 14);
        }
        return base;
    }

    private static int clampLocal(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}