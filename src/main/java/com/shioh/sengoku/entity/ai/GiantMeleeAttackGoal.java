package com.shioh.sengoku.entity.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class GiantMeleeAttackGoal extends MeleeAttackGoal {
    private static final int ATTACK_GAP_TICKS = 50; // 2.5 seconds; vanilla is 1

    private int nextAttackTick;

    public GiantMeleeAttackGoal(PathfinderMob mob, double speedModifier, boolean followUnseen) {
        super(mob, speedModifier, followUnseen);
    }

    @Override
    protected boolean canPerformAttack(LivingEntity target) {
        return this.mob.tickCount >= this.nextAttackTick && super.canPerformAttack(target);
    }

    @Override
    protected void resetAttackCooldown() {
        super.resetAttackCooldown();
        this.nextAttackTick = this.mob.tickCount + ATTACK_GAP_TICKS;
    }
}