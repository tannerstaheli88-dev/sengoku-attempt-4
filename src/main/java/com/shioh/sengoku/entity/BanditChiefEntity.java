package com.shioh.sengoku.entity;

import com.shioh.sengoku.registry.SoundRegistry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.level.Level;

import java.util.EnumSet;

/**
 * Bandit Chief - same bounty-boss behavior as the Iron Monger (dormant, waits for his
 * bandits/ronin to fall, locks on until death, boss music), but with his own voices,
 * an iron axe, and an occasional spectral-arrow crossbow shot at the player.
 */
public class BanditChiefEntity extends IronMongerEntity {

    // ---- Crossbow tuning ----
    private static final double SHOT_MIN_DIST = 3.0;
    private static final double SHOT_MAX_DIST = 20.0;
    private static final int DRAW_TICKS = 20;      // crossbow comes out, then "charges"
    private static final int FIRE_TICK = 30;       // arrow leaves the bow
    private static final int END_TICK = 42;        // swap back to the axe
    private static final int COOLDOWN_MIN = 120;   // 6s
    private static final int COOLDOWN_RANDOM = 100; // +0-5s
    private static final float ARROW_SPEED = 1.6F;
    private static final float ARROW_INACCURACY = 3.0F;

    private boolean rangedMode = false;
    private ItemStack meleeWeapon = ItemStack.EMPTY;
    private long nextShotTick = 0L;
    private boolean finisherPending = false;
    private long finisherExpireTick = 0L;

    /** Called by AdvancedMeleeAttackGoal when a landed combo ends: queue a point-blank gun shot. */
    public void requestGunFinisher() {
        if (this.rangedMode) return;
        this.finisherPending = true;
        this.finisherExpireTick = this.level().getGameTime() + 10; // don't fire a stale finisher later
    }

    public BanditChiefEntity(EntityType<? extends BanditChiefEntity> type, Level level) {
        super(type, level);
    }

    /** Same as the Iron Monger, but tougher: 80 max health. */
    public static net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder createAttributes() {
        return IronMongerEntity.createAttributes()
                .add(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH, 80.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        // Priority 0 so it takes MOVE/LOOK from the melee goals while a shot is in progress
        this.goalSelector.addGoal(0, new CrossbowShotGoal(this));
        this.goalSelector.addGoal(0, new GunFinisherGoal(this));
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        // Safety net: crossbow in hand but not mid-shot (e.g. world reloaded mid-draw) -> restore axe
        if (!this.rangedMode && this.getMainHandItem().is(Items.CROSSBOW)) {
            this.setItemSlot(EquipmentSlot.MAINHAND, this.createIronYari());
        }
    }

    @Override
    protected void dropCustomDeathLoot(net.minecraft.server.level.ServerLevel level, DamageSource source, boolean recentlyHit) {
        super.dropCustomDeathLoot(level, source, recentlyHit);
        this.spawnAtLocation(com.shioh.sengoku.init.BountyItemReg.makeHead(
                "Bandit Chief", "head.sengoku.bandit_chief.description"));
        this.spawnAtLocation(new ItemStack(com.shioh.sengoku.init.SeigunItemReg.FOREIGN_BRASS));
    }

    @Override
    public void die(DamageSource source) {
        // Make sure he drops his axe, not the crossbow
        this.endRanged();
        super.die(source);
    }

    private void beginRanged() {
        if (this.rangedMode) return;
        if (this.isUsingItem()) this.stopUsingItem();
        this.meleeWeapon = this.getMainHandItem().copy();
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.CROSSBOW));
        this.rangedMode = true;
    }

    private void endRanged() {
        if (!this.rangedMode) return;
        this.rangedMode = false;
        this.setItemSlot(EquipmentSlot.MAINHAND,
                this.meleeWeapon.isEmpty() ? this.createIronYari() : this.meleeWeapon);
        this.meleeWeapon = ItemStack.EMPTY;
    }

    private void showChargedCrossbow() {
        ItemStack bow = this.getMainHandItem();
        if (bow.is(Items.CROSSBOW)) {
            bow.set(DataComponents.CHARGED_PROJECTILES,
                    ChargedProjectiles.of(new ItemStack(Items.SPECTRAL_ARROW)));
        }
    }

    private void fireSpectralArrow(LivingEntity target) {
        ItemStack bow = this.getMainHandItem();
        if (!bow.is(Items.CROSSBOW)) return;

        // Must be loaded (spectral arrow) or vanilla fires nothing
        if (bow.getOrDefault(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY).isEmpty()) {
            this.showChargedCrossbow();
        }

        // Vanilla firing path - this is what triggers CrossbowItemMixin (musket smoke,
        // gunfire flash, muzzle light, 2x velocity, no gravity) and SpectralArrowVelocityMixin.
        // It also empties the crossbow and plays the crossbow shot sound.
        ((CrossbowItem) Items.CROSSBOW).performShooting(
                this.level(), this, InteractionHand.MAIN_HAND, bow,
                ARROW_SPEED, ARROW_INACCURACY, target);
    }

    // ------------------------------------------------------------------

    private static class GunFinisherGoal extends Goal {
        private static final int FIRE_TICK = 6;
        private static final int END_TICK = 14;
        private final BanditChiefEntity chief;
        private int timer;

        GunFinisherGoal(BanditChiefEntity chief) {
            this.chief = chief;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (!chief.finisherPending) return false;
            if (chief.level().getGameTime() > chief.finisherExpireTick) {
                chief.finisherPending = false;
                return false;
            }
            LivingEntity t = chief.getTarget();
            return t != null && t.isAlive() && !chief.rangedMode;
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity t = chief.getTarget();
            return timer < END_TICK && t != null && t.isAlive();
        }

        @Override
        public void start() {
            chief.finisherPending = false;
            timer = 0;
            chief.getNavigation().stop();
            chief.beginRanged();
            chief.showChargedCrossbow(); // already loaded - this is a quick-draw
            chief.playSound(SoundEvents.CROSSBOW_LOADING_END.value(), 1.0F, 1.0F);
        }

        @Override
        public void tick() {
            LivingEntity target = chief.getTarget();
            if (target == null) return;

            chief.getNavigation().stop();
            chief.getLookControl().setLookAt(target, 30.0F, 30.0F);

            double fdx = target.getX() - chief.getX();
            double fdz = target.getZ() - chief.getZ();
            float desiredYaw = (float) (net.minecraft.util.Mth.atan2(fdz, fdx) * (180.0 / Math.PI)) - 90.0F;
            float curYaw = chief.getYRot();
            float newYaw = curYaw + net.minecraft.util.Mth.clamp(
                    net.minecraft.util.Mth.wrapDegrees(desiredYaw - curYaw), -40.0F, 40.0F);
            chief.setYRot(newYaw);
            chief.yBodyRot = newYaw;
            chief.yHeadRot = newYaw;

            timer++;
            if (timer == FIRE_TICK - 3) {
                chief.playSound(SoundRegistry.BANDIT_CHIEF_FIRE, 1.0F, 1.0F);
            } else if (timer == FIRE_TICK) {
                chief.fireSpectralArrow(target);
            }
        }

        @Override
        public void stop() {
            chief.endRanged();
            // don't immediately follow the finisher with a normal ranged shot
            chief.nextShotTick = Math.max(chief.nextShotTick, chief.level().getGameTime() + 60);
            timer = 0;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    private static class CrossbowShotGoal extends Goal {
        private final BanditChiefEntity chief;
        private int timer;

        CrossbowShotGoal(BanditChiefEntity chief) {
            this.chief = chief;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        private static boolean isValidPlayer(LivingEntity t) {
            return t instanceof Player p && p.isAlive() && !p.isCreative() && !p.isSpectator();
        }

        @Override
        public boolean canUse() {
            LivingEntity target = chief.getTarget();
            if (!isValidPlayer(target)) return false;
            if (chief.level().getGameTime() < chief.nextShotTick) return false;
            if (chief.isUsingItem()) return false; // mid-block, don't interrupt

            double distSq = chief.distanceToSqr(target);
            if (distSq < SHOT_MIN_DIST * SHOT_MIN_DIST || distSq > SHOT_MAX_DIST * SHOT_MAX_DIST) return false;
            if (!chief.hasLineOfSight(target)) return false;

            // Once off cooldown, ~1-in-10 per tick (about half a second on average)
            return chief.getRandom().nextInt(10) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return timer < END_TICK && isValidPlayer(chief.getTarget());
        }

        @Override
        public void start() {
            timer = 0;
            chief.getNavigation().stop();
            chief.beginRanged();
        }

        @Override
        public void tick() {
            LivingEntity target = chief.getTarget();
            if (target == null) return;

            chief.getNavigation().stop();
            chief.getLookControl().setLookAt(target, 30.0F, 30.0F);

            // Body/head must actually face the target or the muzzle smoke fires sideways
            double fdx = target.getX() - chief.getX();
            double fdz = target.getZ() - chief.getZ();
            float desiredYaw = (float) (net.minecraft.util.Mth.atan2(fdz, fdx) * (180.0 / Math.PI)) - 90.0F;
            float curYaw = chief.getYRot();
            float newYaw = curYaw + net.minecraft.util.Mth.clamp(
                    net.minecraft.util.Mth.wrapDegrees(desiredYaw - curYaw), -20.0F, 20.0F);
            chief.setYRot(newYaw);
            chief.yBodyRot = newYaw;
            chief.yHeadRot = newYaw;
            timer++;

            if (timer == 1) {
                chief.playSound(SoundEvents.CROSSBOW_LOADING_START.value(), 1.0F, 1.0F);
            } else if (timer == DRAW_TICKS / 2) {
                chief.playSound(SoundEvents.CROSSBOW_LOADING_MIDDLE.value(), 1.0F, 1.0F);
            } else if (timer == DRAW_TICKS) {
                chief.playSound(SoundEvents.CROSSBOW_LOADING_END.value(), 1.0F, 1.0F);
                chief.showChargedCrossbow();
            } else if (timer == FIRE_TICK - 4) {
                // His "fire" voice, right before the shot
                chief.playSound(SoundRegistry.BANDIT_CHIEF_FIRE, 1.0F, 1.0F);
            } else if (timer == FIRE_TICK) {
                chief.fireSpectralArrow(target);
            }
        }

        @Override
        public void stop() {
            chief.endRanged();
            chief.nextShotTick = chief.level().getGameTime()
                    + COOLDOWN_MIN + chief.getRandom().nextInt(COOLDOWN_RANDOM);
            timer = 0;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    /** Gun arm pose while the crossbow is out (draw, then hold once loaded). */
    @Override
    public IllagerArmPose getArmPose() {
        ItemStack held = this.getMainHandItem();
        if (held.is(Items.CROSSBOW)) {
            boolean loaded = !held.getOrDefault(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY).isEmpty();
            return loaded ? IllagerArmPose.CROSSBOW_HOLD : IllagerArmPose.CROSSBOW_CHARGE;
        }
        return super.getArmPose();
    }

    // ---- Voices / weapon (unchanged) ----

    @Override
    protected ItemStack createIronYari() {
        return new ItemStack(Items.IRON_AXE);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundRegistry.BANDIT_CHIEF_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundRegistry.BANDIT_CHIEF_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundRegistry.BANDIT_CHIEF_DEATH;
    }

    @Override
    public SoundEvent getCelebrateSound() {
        return SoundRegistry.BANDIT_CHIEF_CELEBRATE;
    }

    @Override
    protected SoundEvent getAggroSound() {
        return SoundRegistry.BANDIT_CHIEF_AMBIENT_AGGRO;
    }

    @Override
    protected SoundEvent getGreetSound() {
        return SoundRegistry.BANDIT_CHIEF_GREET;
    }

    @Override
    public SoundEvent getAttackSound() {
        return SoundRegistry.BANDIT_CHIEF_ATTACK;
    }
}