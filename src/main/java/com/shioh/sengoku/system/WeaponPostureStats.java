package com.shioh.sengoku.system;

import com.shioh.sengoku.item.KanaboItem;
import com.shioh.sengoku.item.NaginataItem;
import com.shioh.sengoku.item.OdachiItem;
import com.shioh.sengoku.item.TantoItem;
import com.shioh.sengoku.item.TetsuboItem;
import com.shioh.sengoku.item.YariItem;
import com.shioh.sengoku.config.PostureValues;
import com.shioh.sengoku.struct.WeaponType;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.Tiers;

public final class WeaponPostureStats {
    private static final int DEFAULT_POSTURE = 36;
    private static final int MIN_POSTURE = 0;
    private static final int MAX_POSTURE = 50;
    // Lowered base so low-HP mobs (Ronin, ~20hp) start closer to MIN_MOB_HEALTH_MULTIPLIER
    // instead of already being 87% of the way to max multiplier before HP is even factored in.
    private static final float MOB_HEALTH_SCALE_BASE = 1.85F;
    // Smaller divisor = HP swings the multiplier harder — a 200hp boss now clearly
    // outscales a 20hp Ronin instead of both landing near the same value.
    private static final float MOB_HEALTH_SCALE_DIVISOR = 50.0F;
    private static final float MIN_MOB_HEALTH_MULTIPLIER = 0.8F;
    private static final float MAX_MOB_HEALTH_MULTIPLIER = 4.0F;

    // Armor scaling: vanilla armor points typically range 0 (naked) to ~20 (full netherite + shield).
    // Each armor point adds a small percentage to posture max, capped so heavily-armored
    // elites don't become unstaggerable.
    private static final float ARMOR_SCALE_PER_POINT = 0.035F;
    private static final float MIN_ARMOR_MULTIPLIER = 1.0F;
    private static final float MAX_ARMOR_MULTIPLIER = 3.7F;

    /**
     * Absolute ceiling for a mob's posture bar after ALL multipliers
     * (health scaling, WeaponBlockGoal's global buff, and any per-entity
     * override in PostureOverrides) have been applied. No mob should ever
     * exceed this — enforced at the very end of the pipeline in
     * WeaponBlockGoal.getOrCreatePosture().
     */
    public static final int HARD_MAX_MOB_POSTURE = 220;

    private WeaponPostureStats() {
    }

    public static int getMaxPosture(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return DEFAULT_POSTURE;
        }

        float base = resolveTypeBase(stack);
        float materialMultiplier = resolveTierMultiplier(stack);
        int computed = Math.round(base * materialMultiplier);
        return Math.max(MIN_POSTURE, Math.min(MAX_POSTURE, computed));
    }

    public static int getMobMaxPosture(ItemStack stack, float maxHealth) {
        return getMobMaxPosture(stack, maxHealth, 0.0F);
    }

    /**
     * @param armorValue the mob's current ARMOR attribute value (0 = naked, ~20 = max vanilla armor)
     */
    public static int getMobMaxPosture(ItemStack stack, float maxHealth, float armorValue) {
        int weaponPosture = getMaxPosture(stack);
        float healthMultiplier = MOB_HEALTH_SCALE_BASE + (Math.max(1.0F, maxHealth) / MOB_HEALTH_SCALE_DIVISOR);
        healthMultiplier = Math.max(MIN_MOB_HEALTH_MULTIPLIER, Math.min(MAX_MOB_HEALTH_MULTIPLIER, healthMultiplier));

        float armorMultiplier = 1.0F + (Math.max(0.0F, armorValue) * ARMOR_SCALE_PER_POINT);
        armorMultiplier = Math.max(MIN_ARMOR_MULTIPLIER, Math.min(MAX_ARMOR_MULTIPLIER, armorMultiplier));

        int computed = Math.round(weaponPosture * healthMultiplier * armorMultiplier);
        // Note: this is NOT the final value — WeaponBlockGoal still applies its global
        // buff and any PostureOverrides on top, then clamps to HARD_MAX_MOB_POSTURE.
        return Math.max(MIN_POSTURE, computed);
    }

    private static float resolveTypeBase(ItemStack stack) {
        Item item = stack.getItem();
        String itemId = item.toString().toLowerCase();

        if (item instanceof TantoItem || itemId.contains("tanto")) {
            return PostureValues.TANTO;
        }
        if (item instanceof TetsuboItem || itemId.contains("tetsubo")) {
            return PostureValues.TETSUBO;
        }
        if (item instanceof KanaboItem || itemId.contains("kanabo")) {
            return PostureValues.KANABO;
        }
        if (item instanceof MaceItem || itemId.contains("mace")) {
            return PostureValues.VANILLA_MACE;
        }
        if (item instanceof NaginataItem || itemId.contains("naginata")) {
            return PostureValues.NAGINATA;
        }
        if (item instanceof YariItem || itemId.contains("yari") || itemId.contains("spear")) {
            return PostureValues.YARI;
        }
        if (item instanceof OdachiItem || itemId.contains("odachi")) {
            return PostureValues.ODACHI;
        }
        if (item instanceof AxeItem || itemId.contains("axe")) {
            return PostureValues.VANILLA_IRON_BASE + PostureValues.VANILLA_AXE_BONUS;
        }
        if (item instanceof TridentItem || itemId.contains("trident")) {
            return PostureValues.VANILLA_TRIDENT;
        }
        if (item instanceof SwordItem || itemId.contains("sword") || itemId.contains("katana") || itemId.contains("blade")) {
            return PostureValues.VANILLA_IRON_BASE;
        }

        return DEFAULT_POSTURE;
    }

    private static float resolveTierMultiplier(ItemStack stack) {
        Tier tier = null;
        if (stack.getItem() instanceof TieredItem tieredItem) {
            tier = tieredItem.getTier();
        }

        if (tier == null) {
            String itemId = stack.getItem().toString().toLowerCase();
            if (itemId.contains("wood") || itemId.contains("wooden")) {
                tier = Tiers.WOOD;
            } else if (itemId.contains("gold")) {
                tier = Tiers.GOLD;
            } else if (itemId.contains("stone")) {
                tier = Tiers.STONE;
            } else if (itemId.contains("diamond")) {
                tier = Tiers.DIAMOND;
            } else if (itemId.contains("netherite")) {
                tier = Tiers.NETHERITE;
            } else {
                tier = Tiers.IRON;
            }
        }

        if (tier == Tiers.WOOD || tier == Tiers.GOLD) {
            return (float) PostureValues.TIER_WOOD_GOLD;
        }
        if (tier == Tiers.STONE) {
            return (float) PostureValues.TIER_STONE;
        }
        if (tier == Tiers.DIAMOND) {
            return (float) PostureValues.TIER_DIAMOND;
        }
        if (tier == Tiers.NETHERITE) {
            return (float) PostureValues.TIER_NETHERITE;
        }

        return (float) PostureValues.TIER_IRON;
    }

    private static float baseFromType(WeaponType type) {
        return type.getBasePoise() * 0.5F;
    }
}