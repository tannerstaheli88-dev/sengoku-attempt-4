package com.shioh.sengoku.util;

import com.shioh.sengoku.registry.ModEntities;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.raid.Raider;

import java.util.ArrayList;
import java.util.List;

/** The "armies" a mini raid can field: the bandit/ronin outlaws, or one of the three clans. */
public final class RaidArmy {
    public static final String BANDIT = "bandit";
    public static final String KOBAYAKAWA = "kobayakawa";
    public static final String SATOMI = "satomi";
    public static final String TAKEDA = "takeda";

    public static final String[] ALL = {BANDIT, KOBAYAKAWA, SATOMI, TAKEDA};
    private static final String[] CLANS = {KOBAYAKAWA, SATOMI, TAKEDA};

    private RaidArmy() {}

    public static boolean isClan(String army) {
        return KOBAYAKAWA.equals(army) || SATOMI.equals(army) || TAKEDA.equals(army);
    }

    public static EntityType<? extends Raider> ashigaru(String army) {
        return switch (army) {
            case KOBAYAKAWA -> ModEntities.KOBAYAKAWA_ASHIGARU;
            case SATOMI -> ModEntities.SATOMI_ASHIGARU;
            case TAKEDA -> ModEntities.TAKEDA_ASHIGARU;
            default -> throw new IllegalArgumentException("Not a clan army: " + army);
        };
    }

    public static EntityType<? extends Raider> samurai(String army) {
        return switch (army) {
            case KOBAYAKAWA -> ModEntities.KOBAYAKAWA_SAMURAI;
            case SATOMI -> ModEntities.SATOMI_SAMURAI;
            case TAKEDA -> ModEntities.TAKEDA_SAMURAI;
            default -> throw new IllegalArgumentException("Not a clan army: " + army);
        };
    }

    public static EntityType<? extends Raider> sohei(String army) {
        return switch (army) {
            case KOBAYAKAWA -> ModEntities.KOBAYAKAWA_SOHEI;
            case SATOMI -> ModEntities.SATOMI_SOHEI;
            case TAKEDA -> ModEntities.TAKEDA_SOHEI;
            default -> throw new IllegalArgumentException("Not a clan army: " + army);
        };
    }

    /** True if this entity type is a soldier of the given clan army. */
    public static boolean belongsTo(EntityType<?> type, String army) {
        if (!isClan(army)) return false;
        return type == ashigaru(army) || type == samurai(army) || type == sohei(army);
    }

    /** True if this entity type is a soldier of any clan. */
    public static boolean isClanType(EntityType<?> type) {
        for (String clan : CLANS) {
            if (belongsTo(type, clan)) return true;
        }
        return false;
    }

    /** Same advancement ClanHostileTargetGoal uses to make a clan hostile to a player. */
    public static boolean playerQualifies(ServerPlayer player, String army) {
        try {
            var holder = player.server.getAdvancements().get(
                ResourceLocation.fromNamespaceAndPath("shioh", "main/kill_" + army + "_sohei"));
            return holder != null && player.getAdvancements().getOrStartProgress(holder).isDone();
        } catch (Throwable t) {
            return false;
        }
    }

    /** Random army among bandits plus every clan this player has earned the aggro of. */
    public static String pickFor(ServerPlayer player, RandomSource random) {
        List<String> eligible = new ArrayList<>();
        eligible.add(BANDIT);
        for (String clan : CLANS) {
            if (playerQualifies(player, clan)) {
                eligible.add(clan);
            }
        }
        return eligible.get(random.nextInt(eligible.size()));
    }
}