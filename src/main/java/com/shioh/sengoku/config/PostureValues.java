package com.shioh.sengoku.config;

import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

/**
 * Central place to configure posture (poise) damage for all weapons.
 *
 * ─────────────────────────────────────────────────────────────────────────────
 * HOW TO USE
 * ─────────────────────────────────────────────────────────────────────────────
 * Just change the numbers here — every weapon that references these constants
 * will automatically pick up the new values on the next build.
 *
 * Sections:
 *   WEAPON TYPE DEFAULTS  — iron-tier base values; lower tiers scale down,
 *                           higher tiers scale up automatically.
 *   TIER MULTIPLIERS      — how much each tier multiplies the base. Edit here
 *                           to change the gap between tiers globally.
 *   KENSEI (SPECIAL)      — diamond / netherite overrides for unique boss weapons
 *   VANILLA WEAPONS       — computed values shown on vanilla swords/axes/trident/mace
 * ─────────────────────────────────────────────────────────────────────────────
 */
public final class PostureValues {

    private PostureValues() {}

    // =========================================================================
    // WEAPON TYPE DEFAULTS  (iron-tier baseline)
    // Lower tiers automatically scale down; higher tiers scale up. 
    // Use getScaledPosture() in registry code — don't hard-code tier values.
    // =========================================================================

    /** Tanto — fast, light dagger. */
    public static final int TANTO     = 15;

    /** Tetsubo — heavy club. */
    public static final int TETSUBO   = 29;

    /** Kanabo — massive iron club. */
    public static final int KANABO    = 35;

    /** Naginata — two-handed polearm. */
    public static final int NAGINATA  = 24;

    /** Yari — spear, moderate posture. */
    public static final int YARI      = 22;

    /** Odachi — great sword, highest modded posture. */
    public static final int ODACHI    = 35;

    // =========================================================================
    // TIER MULTIPLIERS
    // Applied on top of the iron-tier base value above.
    // Example: iron naginata = 35, diamond naginata = round(35 * 1.25) = 44
    // =========================================================================

    /** Wood and Gold tiers — lighter / weaker materials. */
    public static final double TIER_WOOD_GOLD  = 0.35;

    /** Stone tier. */
    public static final double TIER_STONE      = 0.55;

    /** Iron tier — the baseline (1.0 = no scaling). */
    public static final double TIER_IRON       = 0.85;

    /** Diamond tier. */
    public static final double TIER_DIAMOND    = 1.0;

    /** Netherite tier. */
    public static final double TIER_NETHERITE  = 1.20;

    /**
     * Returns posture damage for a weapon type at a given tier.
     * Uses the multipliers above. Unknown/modpack tiers fall back to the iron base.
     *
     * @param ironBase  the iron-tier posture constant from this class
     * @param tier      the material tier of the item being registered
     */
    public static int getScaledPosture(int ironBase, Tier tier) {
        double multiplier;
        if (tier == Tiers.WOOD || tier == Tiers.GOLD)  multiplier = TIER_WOOD_GOLD;
        else if (tier == Tiers.STONE)                   multiplier = TIER_STONE;
        else if (tier == Tiers.DIAMOND)                 multiplier = TIER_DIAMOND;
        else if (tier == Tiers.NETHERITE)               multiplier = TIER_NETHERITE;
        else                                            multiplier = TIER_IRON; // bronze / custom
        return Math.max(1, (int) Math.round(ironBase * multiplier));
    }

    // =========================================================================
    // VANILLA WEAPONS  —  base values needed by both tooltips AND Kensei below
    // ─────────────────────────────────────────────────────────────────────────
    public static final int VANILLA_WOOD_GOLD_BASE   = 12;
    public static final int VANILLA_STONE_BASE       = 18;
    public static final int VANILLA_IRON_BASE        = 24;
    public static final int VANILLA_DIAMOND_BASE     = 30;
    public static final int VANILLA_NETHERITE_BASE   = 36;

    /** Extra posture axes gain on top of their tier base. */
    public static final int VANILLA_AXE_BONUS        = 6;

    // =========================================================================
    // KENSEI (SPECIAL) WEAPONS  —  diamond / netherite boss drops
    // ─────────────────────────────────────────────────────────────────────────
    // These are still plain constants (item registration code needs compile-time
    // constants, not method calls), BUT each one is now COMPUTED from
    // getScaledPosture() + a flat bonus at class-init time instead of being an
    // independently hand-picked number. This makes it structurally impossible for
    // a Kensei value to silently fall behind the regular scaled value again when
    // TIER_DIAMOND/TIER_NETHERITE get retuned — the bonus is always added on top
    // of whatever the current tier multiplier produces.
    //
    // DO NOT hand-edit these numbers directly. If you want Kensei weapons to hit
    // harder/softer, change KENSEI_BONUS_DIAMOND / KENSEI_BONUS_NETHERITE below,
    // or change the weapon's iron-tier base constant above (TANTO, TETSUBO, etc.)
    // — both flow through automatically.
    // =========================================================================

    /** Flat posture bonus Kensei weapons get on top of normal diamond-tier scaling. */
    public static final int KENSEI_BONUS_DIAMOND   = 8;

    /** Flat posture bonus Kensei weapons get on top of normal netherite-tier scaling. */
    public static final int KENSEI_BONUS_NETHERITE = 12;

    /**
     * Returns posture damage for a Kensei (special/boss) weapon at diamond or
     * netherite tier. Always guaranteed >= getScaledPosture() for the same
     * ironBase/tier, since it's built from that value plus a flat bonus.
     */
    public static int getKenseiScaledPosture(int ironBase, Tier tier) {
        int scaled = getScaledPosture(ironBase, tier);
        if (tier == Tiers.DIAMOND)   return scaled + KENSEI_BONUS_DIAMOND;
        if (tier == Tiers.NETHERITE) return scaled + KENSEI_BONUS_NETHERITE;
        return scaled;
    }

    public static final int KENSEI_SWORD_DIAMOND      = getKenseiScaledPosture(VANILLA_IRON_BASE, Tiers.DIAMOND);
    public static final int KENSEI_SWORD_NETHERITE    = getKenseiScaledPosture(VANILLA_IRON_BASE, Tiers.NETHERITE);

    public static final int KENSEI_AXE_DIAMOND        = getKenseiScaledPosture(VANILLA_IRON_BASE + VANILLA_AXE_BONUS, Tiers.DIAMOND);
    public static final int KENSEI_AXE_NETHERITE      = getKenseiScaledPosture(VANILLA_IRON_BASE + VANILLA_AXE_BONUS, Tiers.NETHERITE);

    public static final int KENSEI_TANTO_DIAMOND      = getKenseiScaledPosture(TANTO, Tiers.DIAMOND);
    public static final int KENSEI_TANTO_NETHERITE    = getKenseiScaledPosture(TANTO, Tiers.NETHERITE);

    public static final int KENSEI_TETSUBO_DIAMOND    = getKenseiScaledPosture(TETSUBO, Tiers.DIAMOND);
    public static final int KENSEI_TETSUBO_NETHERITE  = getKenseiScaledPosture(TETSUBO, Tiers.NETHERITE);

    public static final int KENSEI_KANABO_DIAMOND     = getKenseiScaledPosture(KANABO, Tiers.DIAMOND);
    public static final int KENSEI_KANABO_NETHERITE   = getKenseiScaledPosture(KANABO, Tiers.NETHERITE);

    public static final int KENSEI_NAGINATA_DIAMOND   = getKenseiScaledPosture(NAGINATA, Tiers.DIAMOND);
    public static final int KENSEI_NAGINATA_NETHERITE = getKenseiScaledPosture(NAGINATA, Tiers.NETHERITE);

    public static final int KENSEI_YARI_DIAMOND       = getKenseiScaledPosture(YARI, Tiers.DIAMOND);
    public static final int KENSEI_YARI_NETHERITE     = getKenseiScaledPosture(YARI, Tiers.NETHERITE);

    public static final int KENSEI_ODACHI_DIAMOND     = getKenseiScaledPosture(ODACHI, Tiers.DIAMOND);
    public static final int KENSEI_ODACHI_NETHERITE   = getKenseiScaledPosture(ODACHI, Tiers.NETHERITE);

    /** Trident (flat value, not tier-based). */
    public static final int VANILLA_TRIDENT          = 34;

    /** Mace (flat value, not tier-based). */
    public static final int VANILLA_MACE             = 58;
}
