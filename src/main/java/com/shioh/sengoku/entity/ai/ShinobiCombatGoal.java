package com.shioh.sengoku.entity.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Composite combat goal for the shinobi-reimagined Illusioner.
 *
 * Switches between close-quarters melee (AdvancedMeleeAttackGoal) and
 * ranged kunai throwing (IllusionerKunaiAttackGoal) depending on distance
 * to the target and a periodic mode timer.
 *
 * - Within ENGAGE_MELEE_DIST  : always switches to MELEE
 * - Beyond DISENGAGE_DIST     : always switches to RANGED
 * - Mid-range                 : sticks with current mode until the timer
 *                               expires, then randomly picks a new mode
 */
public class ShinobiCombatGoal extends Goal {

    private enum CombatMode { MELEE, RANGED }

    // Distance thresholds (blocks)
    private static final double ENGAGE_MELEE_DIST = 5.0;   // switch to melee within this range
    private static final double DISENGAGE_DIST    = 10.0;  // switch to ranged beyond this range

    // How long to hold a mode before reconsidering in mid-range (ticks)
    private static final int MODE_DURATION_MIN = 160;
    private static final int MODE_DURATION_MAX = 320;

    private final Mob shinobi;
    private final AdvancedMeleeAttackGoal meleeGoal;
    private final IllusionerKunaiAttackGoal kunaiGoal;

    private CombatMode currentMode = CombatMode.RANGED;
    private int modeSwitchTimer = 0;

    // Rare weakness-splash-potion throw while in ranged mode
    private static final int WEAKNESS_COOLDOWN_MIN = 400;  // 20s
    private static final int WEAKNESS_COOLDOWN_MAX = 700;  // 35s
    private static final float WEAKNESS_THROW_CHANCE = 0.015F; // small per-tick roll once cooldown is up
    private static final double WEAKNESS_MIN_RANGE = 4.0D;
    private static final double WEAKNESS_MAX_RANGE = 18.0D;
    // Splash potions apply 50% of listed duration on direct hit; 400 ticks -> 200 ticks (10s) applied.
    private static final int WEAKNESS_BASE_DURATION_TICKS = 400;
    private int weaknessCooldown = 0;

    /** UUIDs of mobs that should be forced into RANGED mode on next evaluateMode() tick. */
    private static final Set<UUID> FORCE_RANGED_ENTITIES = new HashSet<>();

    /** Called externally (e.g. after a teleport) to guarantee a switch to ranged on next tick. */
    public static void requestRangedMode(Mob mob) {
        FORCE_RANGED_ENTITIES.add(mob.getUUID());
    }

    public ShinobiCombatGoal(Mob shinobi) {
        this.shinobi = shinobi;
        this.meleeGoal  = new AdvancedMeleeAttackGoal(shinobi, 0.65D, false);
        this.kunaiGoal  = new IllusionerKunaiAttackGoal(shinobi, 0.55D, 40, 20.0F);
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        this.weaknessCooldown = randomWeaknessCooldown();
    }

    @Override
    public boolean canUse() {
        LivingEntity target = shinobi.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = shinobi.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        currentMode = chooseModeFromDistance();
        modeSwitchTimer = randomDuration();
        if (weaknessCooldown <= 0) {
            weaknessCooldown = randomWeaknessCooldown();
        }
        startSubGoal(currentMode);
    }

    @Override
    public void stop() {
        stopSubGoal(currentMode);
    }

    @Override
    public void tick() {
        LivingEntity target = shinobi.getTarget();
        if (target == null) return;

        if (modeSwitchTimer > 0) modeSwitchTimer--;

        CombatMode desired = evaluateMode(target);
        if (desired != currentMode) {
            stopSubGoal(currentMode);
            currentMode = desired;
            modeSwitchTimer = randomDuration();
            startSubGoal(currentMode);
        }

        if (currentMode == CombatMode.MELEE) {
            meleeGoal.tick();
        } else {
            kunaiGoal.tick();
            tryThrowWeaknessPotion(target);
        }
    }

    private void tryThrowWeaknessPotion(LivingEntity target) {
        if (weaknessCooldown > 0) {
            weaknessCooldown--;
            return;
        }
        if (!(shinobi.level() instanceof ServerLevel serverLevel)) return;

        double distSq = shinobi.distanceToSqr(target);
        if (distSq < WEAKNESS_MIN_RANGE * WEAKNESS_MIN_RANGE || distSq > WEAKNESS_MAX_RANGE * WEAKNESS_MAX_RANGE) {
            return;
        }

        if (shinobi.getRandom().nextFloat() > WEAKNESS_THROW_CHANCE) {
            return;
        }

        try {
            ItemStack splashPotion = new ItemStack(Items.SPLASH_POTION);
            splashPotion.set(net.minecraft.core.component.DataComponents.POTION_CONTENTS,
                new PotionContents(java.util.Optional.empty(), java.util.Optional.empty(),
                    java.util.List.of(new MobEffectInstance(MobEffects.WEAKNESS, WEAKNESS_BASE_DURATION_TICKS, 0))));

            ThrownPotion thrownPotion = new ThrownPotion(shinobi.level(), shinobi);
            thrownPotion.setItem(splashPotion);
            thrownPotion.setPos(shinobi.getX(), shinobi.getEyeY() - 0.1D, shinobi.getZ());

            double dx = target.getX() - shinobi.getX();
            double dy = target.getY(0.4D) - thrownPotion.getY();
            double dz = target.getZ() - shinobi.getZ();
            thrownPotion.shoot(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.2D, dz, 0.75F, 8.0F);

            shinobi.level().addFreshEntity(thrownPotion);
            shinobi.playSound(SoundEvents.WITCH_THROW, 1.0F, 0.9F + shinobi.getRandom().nextFloat() * 0.2F);
            shinobi.swing(net.minecraft.world.InteractionHand.OFF_HAND);
        } catch (Throwable ignored) {}

        weaknessCooldown = randomWeaknessCooldown();
    }

    private int randomWeaknessCooldown() {
        return WEAKNESS_COOLDOWN_MIN + shinobi.getRandom().nextInt(WEAKNESS_COOLDOWN_MAX - WEAKNESS_COOLDOWN_MIN + 1);
    }

    // ---- helpers ----

    private CombatMode evaluateMode(LivingEntity target) {
        double distSq = shinobi.distanceToSqr(target);

        // Forced ranged (e.g. after a teleport)
        if (FORCE_RANGED_ENTITIES.remove(shinobi.getUUID())) {
            modeSwitchTimer = randomDuration(); // hold ranged for a full duration
            kunaiGoal.forceImmediateAttack();   // fire one kunai straight away
            return CombatMode.RANGED;
        }

        // Hard distance overrides
        if (distSq < ENGAGE_MELEE_DIST * ENGAGE_MELEE_DIST) {
            return CombatMode.MELEE;
        }
        if (distSq > DISENGAGE_DIST * DISENGAGE_DIST) {
            return CombatMode.RANGED;
        }

        // Mid-range: hold current mode until timer expires, then randomly pick
        if (modeSwitchTimer <= 0) {
            return shinobi.getRandom().nextBoolean() ? CombatMode.MELEE : CombatMode.RANGED;
        }
        return currentMode;
    }

    private CombatMode chooseModeFromDistance() {
        LivingEntity target = shinobi.getTarget();
        if (target == null) return CombatMode.RANGED;
        double distSq = shinobi.distanceToSqr(target);
        return distSq < ENGAGE_MELEE_DIST * ENGAGE_MELEE_DIST ? CombatMode.MELEE : CombatMode.RANGED;
    }

    private void startSubGoal(CombatMode mode) {
        if (mode == CombatMode.MELEE) meleeGoal.start();
        else                          kunaiGoal.start();
    }

    private void stopSubGoal(CombatMode mode) {
        if (mode == CombatMode.MELEE) meleeGoal.stop();
        else                          kunaiGoal.stop();
    }

    private int randomDuration() {
        return MODE_DURATION_MIN + shinobi.getRandom().nextInt(MODE_DURATION_MAX - MODE_DURATION_MIN + 1);
    }
}
