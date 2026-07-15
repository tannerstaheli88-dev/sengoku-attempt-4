package com.shioh.sengoku.util;

import com.shioh.sengoku.registry.ModEntities;
import com.shioh.sengoku.sengokuFabric;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;

import java.util.Set;

public final class RaidSpawnSuppressionUtil {
    private RaidSpawnSuppressionUtil() {}

    // Entity types exempt from suppression - these are the raid's own combatants
    // and must still be able to spawn normally while a raid is active.
    private static final Set<EntityType<?>> RAID_PARTICIPANT_TYPES = Set.of(
            EntityType.PILLAGER,
            EntityType.VINDICATOR,
            EntityType.EVOKER,
            EntityType.RAVAGER,
            EntityType.WITCH,
            EntityType.ILLUSIONER,
            ModEntities.BANDIT,
            ModEntities.RONIN
    );

    // Radius (in blocks) around the raid center within which normal hostile
    // spawns are suppressed while a raid is active. Widened from 64 to 96 -
    // raid.getCenter() is fixed at the village origin, but the fight itself can
    // drift, so a tight radius can miss legitimate in-progress raid combat.
    private static final double SUPPRESSION_RADIUS_SQR = 96.0 * 96.0;

    /**
     * Returns false to block a normal hostile spawn near an active raid.
     * Raid participant types always return true (never suppressed).
     * Everything else returns true unless within SUPPRESSION_RADIUS_SQR of an
     * active raid's center.
     */
    public static boolean allowedDuringRaid(LevelAccessor level, BlockPos pos, EntityType<?> type) {
        if (RAID_PARTICIPANT_TYPES.contains(type)) {
            return true;
        }

        if (!(level instanceof ServerLevelAccessor sla) || !(sla.getLevel() instanceof ServerLevel serverLevel)) {
            sengokuFabric.LOGGER.debug("[sengoku] raidSuppression: not a ServerLevel, allowing {}", type);
            return true;
        }

        Raid raid = serverLevel.getRaidAt(pos);
        if (raid == null) {
            // Verbose - fires on every monster spawn check when no raid is nearby. Uncomment to trace:
            // sengokuFabric.LOGGER.debug("[sengoku] raidSuppression: no raid found near {}, allowing {}", pos, type);
            return true;
        }
        if (!raid.isActive()) {
            sengokuFabric.LOGGER.debug("[sengoku] raidSuppression: raid at {} found but not active, allowing {}", pos, type);
            return true;
        }

        double distSqr = pos.distSqr(raid.getCenter());
        boolean suppressed = distSqr <= SUPPRESSION_RADIUS_SQR;

        sengokuFabric.LOGGER.debug("[sengoku] raidSuppression: type={} pos={} raidCenter={} distSqr={} threshold={} suppressed={}",
                type, pos, raid.getCenter(), distSqr, SUPPRESSION_RADIUS_SQR, suppressed);

        return !suppressed;
    }
}