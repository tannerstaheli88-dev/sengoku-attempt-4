package com.shioh.sengoku.raid;

import com.shioh.sengoku.config.SengokuConfig;
import com.shioh.sengoku.util.MiniRaidAccess;
import com.shioh.sengoku.util.RaidArmy;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.PoiTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.phys.AABB;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Starts mini raids (from /miniraid or after a player sleeps through the night) and
 * enforces the safety rules: never near a village, never on peaceful, never twice in a row.
 */
public final class MiniRaidManager {

    // --- tuning ---
    private static final int MIN_TIER = 1;                 // needs at least iron smelted
    private static final float CHANCE_PER_TIER = 0.05f;    // added to config base chance
    private static final float MAX_CHANCE = 0.60f;
    private static final long COOLDOWN_TICKS = 3L * 24000L; // 3 in-game days per player
    private static final int VILLAGE_BUFFER = 128;          // no raids with a village this close

    // Ordered progression markers; tier = how many of these a player has completed
    private static final String[] PROGRESSION = {
        "story/smelt_iron",
        "story/mine_diamond",
        "story/shiny_gear",
        "story/enter_the_nether",
        "story/enter_the_end"
    };

    // game time of each player's last mini raid (resets on server restart)
    private static final Map<UUID, Long> LAST_RAID = new HashMap<>();

    private MiniRaidManager() {}

    public record Result(String error, int tier, String army) {
        public boolean ok() {
            return error == null;
        }
    }

    public static void register() {
        EntitySleepEvents.STOP_SLEEPING.register(MiniRaidManager::onStopSleeping);
    }

    // ---------------------------------------------------------------- sleep trigger

    private static void onStopSleeping(LivingEntity entity, BlockPos sleepingPos) {
        if (!(entity instanceof ServerPlayer player) || player.level().isClientSide) return;

        ServerLevel level = player.serverLevel();
        if (level.dimension() != Level.OVERWORLD) return;

        SengokuConfig config = SengokuConfig.getInstance();
        if (!config.miniRaidsEnabled) return;

        // Only when they slept through the night (time was skipped to morning)
        if (level.getDayTime() % 24000L > 1000L) return;

        long now = level.getGameTime();
        Long last = LAST_RAID.get(player.getUUID());
        if (last != null && now - last < COOLDOWN_TICKS) return;

        int tier = tierOf(player);
        if (tier < MIN_TIER) return;

        float chance = config.miniRaidBaseChance >= 1.0f
            ? 1.0f
            : Math.min(MAX_CHANCE, config.miniRaidBaseChance + CHANCE_PER_TIER * tier);
        if (level.random.nextFloat() >= chance) return;

        // Result is ignored on purpose: if a safety check fails, the player just gets a quiet morning
        start(level, player, sleepingPos, null);
    }

    // ---------------------------------------------------------------- start

    /** Starts a mini raid at {@code home}. Returns an error message in the result if it can't. */
    public static Result start(ServerLevel level, ServerPlayer target, BlockPos home, String forcedArmy) {
        if (level.getDifficulty() == Difficulty.PEACEFUL) {
            return fail("Raids can't run on Peaceful difficulty");
        }
        if (level.getGameRules().getBoolean(GameRules.RULE_DISABLE_RAIDS)) {
            return fail("The disableRaids gamerule is on");
        }
        String villageReason = villageReason(level, home);
        if (villageReason != null) {
            return fail("Village guard tripped by " + villageReason + " within " + VILLAGE_BUFFER + " blocks - mini raids never happen near villages");
        }

        Raid existing = level.getRaidAt(home);
        if (existing != null && existing.isStarted()) {
            return fail("A raid is already underway here");
        }

        Raid raid = level.getRaids().createOrExtendRaid(target, home);
        if (raid == null) {
            return fail("Could not start a raid here");
        }

        MiniRaidAccess access = (MiniRaidAccess) raid;
        access.sengoku$setMini(true);

        int tier = progressionTier(level, raid.getCenter(), target);
        access.sengoku$setTier(tier);

        String army = forcedArmy != null ? forcedArmy.toLowerCase(Locale.ROOT) : RaidArmy.pickFor(target, level.random);
        if (!Arrays.asList(RaidArmy.ALL).contains(army)) {
            army = RaidArmy.BANDIT;
        }
        access.sengoku$setArmy(army);

        LAST_RAID.put(target.getUUID(), level.getGameTime());
        return new Result(null, tier, army);
    }

    private static Result fail(String message) {
        return new Result(message, 0, null);
    }

    // ---------------------------------------------------------------- village guard

    /** True if any village-ish thing is within VILLAGE_BUFFER blocks of pos. */
    public static boolean isNearVillage(ServerLevel level, BlockPos pos) {
        return villageReason(level, pos) != null;
    }

    /** Returns what tripped the village guard (for messages), or null if the area is clear. */
    public static String villageReason(ServerLevel level, BlockPos pos) {
        // 1. Villagers
        if (!level.getEntitiesOfClass(Villager.class, new AABB(pos).inflate(VILLAGE_BUFFER)).isEmpty()) {
            return "a villager";
        }

        // Job sites and bells are deliberately NOT checked: player bases and mod structures use them freely.

        // 3. Village structures (backstop for abandoned/empty villages), sampled around the home
        try {
            var registry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
            List<Structure> villages = new ArrayList<>();
            for (String tagId : new String[]{"minecraft:village", "minecraft:village_music"}) {
                for (Holder<Structure> holder : registry.getTagOrEmpty(
                        TagKey.create(Registries.STRUCTURE, ResourceLocation.parse(tagId)))) {
                    villages.add(holder.value());
                }
            }
            if (!villages.isEmpty()) {
                var structureManager = level.structureManager();
                for (BlockPos sample : samplePoints(pos)) {
                    if (!level.hasChunkAt(sample)) continue;
                    int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING, sample.getX(), sample.getZ());
                    BlockPos surface = new BlockPos(sample.getX(), y, sample.getZ());
                    for (Structure structure : villages) {
                        StructureStart start = structureManager.getStructureAt(surface, structure);
                        if (start != null && start.isValid()) {
                            return "structure " + registry.getKey(structure);
                        }
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    private static List<BlockPos> samplePoints(BlockPos center) {
        List<BlockPos> points = new ArrayList<>();
        points.add(center);
        int[] radii = {48, VILLAGE_BUFFER};
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        for (int r : radii) {
            for (int[] d : dirs) {
                points.add(center.offset(d[0] * r, 0, d[1] * r));
            }
        }
        return points;
    }

    // ---------------------------------------------------------------- progression

    /** Highest progression tier among the target and any player within 96 blocks of the raid center. */
    public static int progressionTier(ServerLevel level, BlockPos center, ServerPlayer target) {
        int best = tierOf(target);
        for (ServerPlayer p : level.players()) {
            if (p.distanceToSqr(center.getX() + 0.5, center.getY(), center.getZ() + 0.5) <= 96.0 * 96.0) {
                best = Math.max(best, tierOf(p));
            }
        }
        return best;
    }

    public static int tierOf(ServerPlayer player) {
        int tier = 0;
        for (String path : PROGRESSION) {
            try {
                var holder = player.server.getAdvancements().get(
                    ResourceLocation.fromNamespaceAndPath("minecraft", path));
                if (holder != null && player.getAdvancements().getOrStartProgress(holder).isDone()) {
                    tier++;
                }
            } catch (Throwable ignored) {
            }
        }
        return tier;
    }
}