package com.shioh.sengoku.entity.ai;

import com.shioh.sengoku.entity.BanditEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;

import java.util.EnumSet;

/**
 * Custom melee attack goal for bandits using custom weapons.
 * Simplified version that extends Goal directly.
 */
public class BanditMeleeAttackGoal extends Goal {
    
    private final BanditEntity bandit;
    private final double speedModifier;
    private final boolean pauseWhenMobIdle;
    private int ticksUntilNextAttack;
    private int windupTicks;
    private static final int ATTACK_WINDUP_TICKS = 12; // reaction window between voice and hit
    private static final int SWEEP_LEAD_TICKS = 6; // swipe cue this many ticks before the hit

    private void playSweepTelegraph() {
        this.bandit.playSound(net.minecraft.sounds.SoundEvents.PLAYER_ATTACK_SWEEP, 0.7F, 1.15F);
        if (this.bandit.level() instanceof net.minecraft.server.level.ServerLevel level) {
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.SWEEP_ATTACK,
                    this.bandit.getX(), this.bandit.getY() + this.bandit.getEyeHeight() * 0.5D, this.bandit.getZ(),
                    1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
    }
    
    public BanditMeleeAttackGoal(BanditEntity bandit, double speedModifier, boolean pauseWhenMobIdle) {
        this.bandit = bandit;
        this.speedModifier = speedModifier;
        this.pauseWhenMobIdle = pauseWhenMobIdle;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }
    
    @Override
    public boolean canUse() {
        LivingEntity target = this.bandit.getTarget();
        if (target == null || !target.isAlive()) {
            return false;
        }
        
        return this.hasValidMeleeWeapon();
    }
    
    @Override
    public boolean canContinueToUse() {
        LivingEntity target = this.bandit.getTarget();
        if (target == null || !target.isAlive()) {
            return false;
        }
        
        return this.hasValidMeleeWeapon() &&
               (!this.pauseWhenMobIdle || !this.bandit.getNavigation().isDone());
    }
    
    private boolean hasValidMeleeWeapon() {
        ItemStack mainHand = this.bandit.getMainHandItem();
        ItemStack offHand = this.bandit.getOffhandItem();
        
        return this.bandit.isMeleeWeapon(mainHand) || this.bandit.isMeleeWeapon(offHand);
    }
    
    @Override
    public void start() {
        this.bandit.setAggressive(true);
    }
    
    @Override
    public void stop() {
        this.windupTicks = 0;
        this.bandit.setArmRaised(false);
        LivingEntity target = this.bandit.getTarget();
        if (target == null || !target.isAlive()) {
            this.bandit.setAggressive(false);
        }
        this.bandit.getNavigation().stop();
    }
    
    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }
    
    @Override
    public void tick() {
        LivingEntity target = this.bandit.getTarget();
        if (target == null) return;
        
        if (WeaponBlockGoal.isPoiseBroken(this.bandit)) {
            this.windupTicks = 0; // a posture break cancels the swing
            this.bandit.setArmRaised(false);
            this.bandit.getNavigation().stop();
            return;
        }

        double distance = this.bandit.distanceTo(target);
        boolean canSeeTarget = this.bandit.getSensing().hasLineOfSight(target);

        if (this.windupTicks == 0 && CombatTurns.mustWait(this.bandit, target)) {
            this.ticksUntilNextAttack = Math.max(this.ticksUntilNextAttack - 1, 0);
            CombatTurns.holdBack(this.bandit, target);
            return;
        }

        // start() only runs once, so restore this if something cleared it mid-fight.
        // Range-limited so it doesn't fight PatrolCautiousEngagementGoal at a distance.
        if (distance <= 4.0D && !this.bandit.isAggressive()) {
            this.bandit.setAggressive(true);
        }
        
        // Look at target
        this.bandit.getLookControl().setLookAt(target, 30.0F, 30.0F);
        
        // Move toward target if not in attack range
        if (distance > 1.5D) {
            this.bandit.getNavigation().moveTo(target, this.speedModifier);
        } else {
            this.bandit.getNavigation().stop();
        }
        
        // Handle attack timing
        this.ticksUntilNextAttack = Math.max(this.ticksUntilNextAttack - 1, 0);
        
        // Attack if close enough and can see target
        if (this.windupTicks > 0) {
            --this.windupTicks;
            if (this.windupTicks == SWEEP_LEAD_TICKS) {
                this.playSweepTelegraph();
            }
            if (this.windupTicks == 0) {
                this.performAttack(target);
            }
            // Raise the arm only for the last few ticks before the hit
            this.bandit.setArmRaised(this.windupTicks > 0 && this.windupTicks <= 6);
        } else if (distance <= 1.5D && canSeeTarget && this.ticksUntilNextAttack <= 0) {
            this.windupTicks = ATTACK_WINDUP_TICKS;
            CombatTurns.swinging(this.bandit, target, ATTACK_WINDUP_TICKS);
            this.bandit.playWindupVoice();
        }
    }
    
    private void performAttack(LivingEntity target) {
        this.bandit.swing(this.bandit.getUsedItemHand());
        if (this.bandit.distanceTo(target) <= 2.5D && this.bandit.getSensing().hasLineOfSight(target)) {
            this.bandit.doHurtTarget(target);
        }
        this.ticksUntilNextAttack = 20; // 1 second cooldown
        CombatTurns.endTurn(this.bandit, target);
    }
}