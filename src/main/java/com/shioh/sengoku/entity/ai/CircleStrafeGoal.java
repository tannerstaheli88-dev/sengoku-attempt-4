package com.shioh.sengoku.entity.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

/**
 * AI Goal that makes entities circle around their target similar to skeletons.
 * Uses proper strafe mechanics for smooth circling movement during combat.
 * This goal is designed to work alongside AdvancedMeleeAttackGoal by not claiming MOVE flag.
 */
public class CircleStrafeGoal extends Goal {
    private final Mob mob;
    private final double speedModifier;

    // Strafing variables like RangedBowAttackGoal
    private boolean strafingClockwise;
    private boolean strafingBackwards;
    private int strafingTime = -1;
    // New phased behaviour: alternate between rest (guard) and strafe bursts
    private boolean resting = false;
    private int phaseTime = 0; // counts down current phase
    private static final int MIN_REST_TICKS = 30; // 1.5s
    private static final int MAX_REST_TICKS = 60; // 3s
    private static final int MIN_STRAFE_TICKS = 40; // 2s
    private static final int MAX_STRAFE_TICKS = 80; // 4s

    public CircleStrafeGoal(Mob mob, double speedModifier) {
        this.mob = mob;
        this.speedModifier = speedModifier;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    public CircleStrafeGoal(Mob mob) {
        this(mob, 1.0D);
    }

    @Override
    public boolean canUse() {
        if (this.mob.isPassenger()) return false;
        LivingEntity target = this.mob.getTarget();
        if (target == null || !target.isAlive()) return false;
        if (target instanceof net.minecraft.world.entity.npc.Villager || target instanceof net.minecraft.world.entity.npc.WanderingTrader) return false;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.mob.isPassenger()) return false;
        LivingEntity target = this.mob.getTarget();
        if (target == null || !target.isAlive()) return false;
        if (target instanceof net.minecraft.world.entity.npc.Villager || target instanceof net.minecraft.world.entity.npc.WanderingTrader) return false;
        return true;
    }

    @Override
    public void start() {
        super.start();
        this.strafingClockwise = this.mob.getRandom().nextBoolean();
        this.strafingBackwards = this.mob.getRandom().nextBoolean();
        this.strafingTime = 0;
        this.resting = true;
        this.phaseTime = MIN_REST_TICKS + this.mob.getRandom().nextInt(MAX_REST_TICKS - MIN_REST_TICKS + 1);
    }

    @Override
    public void stop() {
        this.strafingTime = -1;
    }

    @Override
    public void tick() {
        LivingEntity target = this.mob.getTarget();
        if (target == null) {
            return;
        }
        if (target instanceof net.minecraft.world.entity.npc.Villager || target instanceof net.minecraft.world.entity.npc.WanderingTrader) { stop(); return; }
        if (this.mob.isPassenger()) { stop(); return; }

        double distSq = this.mob.distanceToSqr(target.getX(), target.getY(), target.getZ());
        boolean canSeeTarget = this.mob.getSensing().hasLineOfSight(target);

        if (canSeeTarget) {
            ++this.strafingTime;
        } else {
            this.strafingTime = 0;
        }

        if (this.strafingTime >= 20) {
            if (this.mob.getRandom().nextDouble() < 0.3) {
                this.strafingClockwise = !this.strafingClockwise;
            }
            if (this.mob.getRandom().nextDouble() < 0.3) {
                this.strafingBackwards = !this.strafingBackwards;
            }
            this.strafingTime = 0;
        }

        if (this.phaseTime > 0) {
            this.phaseTime--;
        }
        if (this.phaseTime <= 0) {
            this.resting = !this.resting;
            if (this.resting) {
                this.phaseTime = MIN_REST_TICKS + this.mob.getRandom().nextInt(MAX_REST_TICKS - MIN_REST_TICKS + 1);
            } else {
                this.phaseTime = MIN_STRAFE_TICKS + this.mob.getRandom().nextInt(MAX_STRAFE_TICKS - MIN_STRAFE_TICKS + 1);
                this.strafingClockwise = this.mob.getRandom().nextBoolean();
                this.strafingBackwards = this.mob.getRandom().nextBoolean();
            }
        }

        // Face the target first each tick — body rotation chases head rotation on its own,
        // and strafe() below moves relative to that same up-to-date rotation, which is what
        // keeps the mob's body aligned with the target instead of turning toward a waypoint.
        this.mob.getLookControl().setLookAt(target, 30.0F, 30.0F);

        if (this.resting) {
            if (distSq < 4.0D) {
                this.mob.getMoveControl().strafe(-0.2F, 0.0F);
            }
            return;
        }

        if (distSq < 49.0D && distSq > 9.0D) {
            this.mob.getMoveControl().strafe(
                this.strafingBackwards ? -0.5F : 0.5F,
                this.strafingClockwise ? 0.5F : -0.5F
            );
        }
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }
}