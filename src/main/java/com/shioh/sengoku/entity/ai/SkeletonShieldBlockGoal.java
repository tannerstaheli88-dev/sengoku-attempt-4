package com.shioh.sengoku.entity.ai;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * AI Goal that makes skeletons block incoming attacks with a shield held in their off-hand
 * (matching vanilla weapon-in-mainhand/shield-in-offhand equip convention). Feeds into the shared
 * posture system (via WeaponBlockGoal's public posture API) but uses plain vanilla shield
 * block sound/feedback only — no parry particles or custom sounds.
 */
public class SkeletonShieldBlockGoal extends Goal {
    private final Mob mob;
    private LivingEntity target;

    private static final double BLOCK_RANGE = 4.0D;
    private static final int BLOCK_COOLDOWN = 6;
    private int blockCooldown = 0;
    private int blockDuration = 0;
    private static final int AFK_BREAK_THRESHOLD = 50;

    private static final int BASE_POSTURE_DAMAGE = 4;
    private static final float POSTURE_DAMAGE_MULTIPLIER = 1.1F;

    private static final Map<Mob, Long> DISABLED_BLOCKING_EXPIRY = new WeakHashMap<>();

    public SkeletonShieldBlockGoal(Mob mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (!(this.mob instanceof Skeleton)) return false;
        if (this.mob.isPassenger()) return false;
        if (isBlockingDisabled(this.mob)) return false;
        if (WeaponBlockGoal.isPoiseBroken(this.mob)) return false;

        if (blockCooldown > 0) {
            blockCooldown--;
            return false;
        }

        if (!isHoldingShield(this.mob)) return false;

        LivingEntity target = this.mob.getTarget();
        if (target == null || !target.isAlive()) return false;

        if (target instanceof net.minecraft.world.entity.npc.Villager
                || target instanceof net.minecraft.world.entity.npc.WanderingTrader) return false;

        double distSq = this.mob.distanceToSqr(target);
        if (distSq > BLOCK_RANGE * BLOCK_RANGE) return false;

        double dist = Math.sqrt(distSq);
        if (dist < 1.4D) return false;

        return this.mob.getRandom().nextFloat() < 0.6F;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.mob.isPassenger()) return false;
        if (this.target == null || !this.target.isAlive()) return false;
        if (isBlockingDisabled(this.mob)) return false;
        if (WeaponBlockGoal.isPoiseBroken(this.mob)) return false;
        if (!isHoldingShield(this.mob)) return false;
        if (!this.mob.isUsingItem()) return false;
        return this.mob.distanceToSqr(this.target) <= BLOCK_RANGE * BLOCK_RANGE;
    }

    @Override
    public void start() {
        this.target = this.mob.getTarget();
        this.blockDuration = 0;
        this.mob.startUsingItem(InteractionHand.OFF_HAND);
    }

    @Override
    public void stop() {
        this.mob.stopUsingItem();
        this.target = null;
        this.blockCooldown = BLOCK_COOLDOWN;
        this.blockDuration = 0;
    }

    @Override
    public void tick() {
        if (this.target == null) return;
        this.blockDuration++;
        this.mob.getLookControl().setLookAt(this.target, 30.0F, 30.0F);

        double distSq = this.mob.distanceToSqr(this.target);
        if (distSq > (BLOCK_RANGE * BLOCK_RANGE * 0.6)) {
            try {
                this.mob.getNavigation().moveTo(this.target, 0.4D);
            } catch (Throwable ignored) {}
        }

        // Periodically break out of a long, uninterrupted block so the skeleton doesn't
        // get stuck turtling forever — mirrors WeaponBlockGoal's afk-break logic.
        if (this.blockDuration > AFK_BREAK_THRESHOLD && this.blockDuration % 20 == 0) {
            if (this.mob.getRandom().nextFloat() < 0.5F) {
                disableBlockingFor(this.mob, 6);
                if (this.target != null) this.mob.setTarget(this.target);
            }
        }
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    private static boolean isHoldingShield(Mob mob) {
        ItemStack stack = mob.getOffhandItem();
        return !stack.isEmpty() && stack.getItem() instanceof ShieldItem;
    }

    /**
     * Call this from wherever incoming damage is intercepted (e.g. a hurt-event mixin) to check
     * whether a skeleton is actively blocking with its shield.
     */
    public static boolean isCurrentlyBlocking(Mob mob) {
        if (mob == null || !(mob instanceof Skeleton)) return false;
        if (!mob.isUsingItem()) return false;
        if (isBlockingDisabled(mob)) return false;
        if (WeaponBlockGoal.isPoiseBroken(mob)) return false;
        if (!isHoldingShield(mob)) return false;

        LivingEntity target = mob.getTarget();
        if (target == null || !target.isAlive()) return false;
        return mob.distanceToSqr(target) <= BLOCK_RANGE * BLOCK_RANGE;
    }

    /**
     * Handles a successful shield block: applies posture damage (scaled off the attacker's
     * weapon, same as WeaponBlockGoal) via the shared posture system so players can still break
     * the skeleton's posture, plays the vanilla shield block sound, and spawns item-texture
     * particles using the shield's own icon — no custom parry sounds/particles.
     *
     * @return true if the block broke the skeleton's posture (caller may want to react, e.g. skip damage reduction)
     */
    public static boolean onSuccessfulShieldBlock(Mob mob, LivingEntity attacker, int fallbackPostureDamage) {
        if (mob == null) return false;

        playVanillaBlockSound(mob);
        spawnItemBlockParticles(mob);
        applyBlockPushback(mob, attacker);

        int scaledDamage = estimatePostureDamage(attacker, fallbackPostureDamage);
        boolean broke = WeaponBlockGoal.applyDirectPostureDamage(mob, scaledDamage, attacker);
        if (broke) {
            disableBlockingFor(mob, 100);
        }
        return broke;
    }

    private static void applyBlockPushback(Mob mob, LivingEntity attacker) {
        if (attacker == null || mob.level() == null || mob.level().isClientSide) return;
        try {
            Vec3 dir = mob.position().subtract(attacker.position());
            if (dir.lengthSqr() < 1.0E-4) return;
            dir = dir.normalize();
            mob.setDeltaMovement(mob.getDeltaMovement().add(dir.x * 0.18D, 0.02D, dir.z * 0.18D));
            mob.hurtMarked = true;
        } catch (Throwable ignored) {}
    }

    private static int estimatePostureDamage(LivingEntity attacker, int fallback) {
        if (attacker == null) return fallback;
        try {
            double atk = attacker.getAttributeValue(Attributes.ATTACK_DAMAGE);
            int est = Math.max(1, (int) Math.round(atk * POSTURE_DAMAGE_MULTIPLIER));
            return Math.max(fallback, est);
        } catch (Throwable ignored) {
            return fallback;
        }
    }

    private static void playVanillaBlockSound(Mob mob) {
        if (mob.level() instanceof ServerLevel serverLevel) {
            serverLevel.playSound(null, mob.blockPosition(), SoundEvents.SHIELD_BLOCK, SoundSource.HOSTILE, 1.0F, 1.0F);
        }
    }

    private static void spawnItemBlockParticles(Mob mob) {
        if (!(mob.level() instanceof ServerLevel serverLevel)) return;
        try {
            ItemStack shield = mob.getOffhandItem();
            if (shield.isEmpty()) return;
            serverLevel.sendParticles(
                new ItemParticleOption(ParticleTypes.ITEM, shield),
                mob.getX(), mob.getY() + mob.getEyeHeight() * 0.6D, mob.getZ(),
                14, 0.3D, 0.3D, 0.3D, 0.12D
            );
        } catch (Throwable ignored) {}
        try {
            serverLevel.sendParticles(
                ParticleTypes.CRIT,
                mob.getX(), mob.getY() + mob.getEyeHeight() * 0.6D, mob.getZ(),
                10, 0.3D, 0.3D, 0.3D, 0.15D
            );
        } catch (Throwable ignored) {}
    }

    private static void disableBlockingFor(Mob mob, int ticks) {
        if (mob == null || ticks <= 0) return;
        try {
            if (mob.level() != null) {
                DISABLED_BLOCKING_EXPIRY.put(mob, mob.level().getGameTime() + (long) ticks);
                mob.stopUsingItem();
            }
        } catch (Throwable ignored) {}
    }

    private static boolean isBlockingDisabled(Mob mob) {
        Long expiry = DISABLED_BLOCKING_EXPIRY.get(mob);
        if (expiry == null) return false;
        try {
            long now = mob.level() != null ? mob.level().getGameTime() : 0L;
            if (now > expiry) {
                DISABLED_BLOCKING_EXPIRY.remove(mob);
                return false;
            }
            return true;
        } catch (Throwable ignored) {
            return true;
        }
    }
}