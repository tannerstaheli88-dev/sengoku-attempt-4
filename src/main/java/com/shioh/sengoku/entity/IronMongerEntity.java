package com.shioh.sengoku.entity;

import com.shioh.sengoku.entity.ai.AdvancedMeleeAttackGoal;
import com.shioh.sengoku.entity.ai.CircleStrafeGoal;
import com.shioh.sengoku.entity.ai.WeaponBlockGoal;
import com.shioh.sengoku.registry.SoundRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.monster.Vindicator;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;
import java.util.List;
import java.util.UUID;

/**
 * Iron Monger - early-game bounty mob. Warlord-style dormant idling, wields an Iron Yari.
 *
 * Stays put and rests (regen, greets passers-by) until either:
 *   - something hurts it, or
 *   - its nearby bandits/ronin were fighting a player and have all been killed.
 * Once engaged it locks onto its target and does NOT disengage until it dies or the
 * target dies / leaves the world (no distance give-up like the Warlord).
 */
public class IronMongerEntity extends Vindicator implements SengokuBlockingPoseEntity {

    private static final EntityDataAccessor<Boolean> DATA_ACTIVE =
        SynchedEntityData.defineId(IronMongerEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_BLOCKING =
        SynchedEntityData.defineId(IronMongerEntity.class, EntityDataSerializers.BOOLEAN);

    // --- tuning ---
    private static final int AMBIENT_SOUND_INTERVAL = 20;        // 1-in-N chance each time vanilla asks for an idle sound
    private static final int AGGRO_VOICE_COOLDOWN_TICKS = 200;
    private static final double GREET_RANGE = 10.0D;
    private static final int GREET_COOLDOWN_TICKS = 1200;
    private static final double OUTLAW_ASSIST_RADIUS = 24.0D;    // bandits/ronin within this of the Monger count
    private static final int OUTLAW_SCAN_INTERVAL_TICKS = 10;
    private static final int RECENT_ATTACK_TICKS = 100;
    private static final double ACTIVATION_RANGE = 10.0D;         // alone with a player this close -> fight
    private static final double PENDING_ENGAGE_RANGE = 48.0D;    // player must still be this close when the last minion dies
    private static final int HEAL_INTERVAL_TICKS = 30;
    private static final float HEAL_AMOUNT = 2.0F;

    private boolean active = false;
    private UUID lockedTargetId = null;
    private UUID pendingFoeId = null; // player the minions were fighting; we step in once they're all dead
    private int healTimer = 0;
    private int lastAggroVoiceTick = -AGGRO_VOICE_COOLDOWN_TICKS;
    private int lastGreetTick = -GREET_COOLDOWN_TICKS;
    private boolean greetArmed = true;

    public IronMongerEntity(EntityType<? extends IronMongerEntity> type, Level level) {
        super(type, level);
        // Equip immediately so spawners that skip finalizeSpawn still get the yari
        try {
            this.setItemSlot(EquipmentSlot.MAINHAND, createIronYari());
            this.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
        } catch (Throwable ignored) {}
    }

    protected ItemStack createIronYari() { // weapon hook - Bandit Chief overrides this to return an iron axe
        Item yari = BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("sengoku", "iron_yari"));
        if (yari != null && yari != Items.AIR) return new ItemStack(yari);
        return new ItemStack(Items.IRON_SWORD);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Vindicator.createAttributes()
            .add(Attributes.MAX_HEALTH, 60.0D)
            .add(Attributes.ATTACK_DAMAGE, 3.0D)
            .add(Attributes.ARMOR, 6.0D)
            .add(Attributes.ARMOR_TOUGHNESS, 1.0D)
            .add(Attributes.KNOCKBACK_RESISTANCE, 0.4D)
            .add(Attributes.FOLLOW_RANGE, 128.0D); // long leash so it can chase "until death"
    }

    // ---------------------------------------------------------------- synched data / blocking pose

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_ACTIVE, false);
        builder.define(DATA_BLOCKING, false);
    }

    @Override
    public void sengoku$setBlockingPose(boolean blocking) {
        try { this.entityData.set(DATA_BLOCKING, blocking); } catch (Throwable ignored) {}
    }

    @Override
    public boolean sengoku$isBlockingPose() {
        try { return this.entityData.get(DATA_BLOCKING); } catch (Throwable ignored) { return false; }
    }

    // ---------------------------------------------------------------- goals

    @Override
    protected void registerGoals() {
        // Deliberately NOT calling super: vanilla Vindicator would auto-target players.
        // Targets only ever get set through engage().
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(0, new DormantGoal());
        this.goalSelector.addGoal(1, new WeaponBlockGoal(this));
        this.goalSelector.addGoal(2, new AdvancedMeleeAttackGoal(this, 1.0, false));
        this.goalSelector.addGoal(3, new CircleStrafeGoal(this));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 15.0F, 1.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 15.0F));
    }

    /** Holds the Monger in place while resting. Only claims MOVE so it can still look around. */
    private class DormantGoal extends Goal {
        DormantGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return !IronMongerEntity.this.active && IronMongerEntity.this.isAlive();
        }

        @Override
        public void start() {
            try { IronMongerEntity.this.getNavigation().stop(); } catch (Throwable ignored) {}
        }

        @Override
        public void tick() {
            try { IronMongerEntity.this.getNavigation().stop(); } catch (Throwable ignored) {}
        }
    }

    // ---------------------------------------------------------------- engagement

    private static boolean isEngageablePlayer(Player p) {
        return p != null && p.isAlive() && !p.isCreative() && !p.isSpectator();
    }

    private LivingEntity currentLock() {
        if (this.lockedTargetId == null || !(this.level() instanceof ServerLevel serverLevel)) return null;
        Entity e = serverLevel.getEntity(this.lockedTargetId);
        return e instanceof LivingEntity le ? le : null;
    }

    /** Lock onto a target and enter combat. No-op if already fighting a living player. */
    private void engage(LivingEntity target) {
        if (this.level().isClientSide) return;
        if (target == null || target == this || !target.isAlive()) return;
        if (target instanceof Player p && !isEngageablePlayer(p)) return;
        if (this.isAlliedTo(target)) return;

        if (this.active) {
            LivingEntity current = currentLock();
            if (current != null && current.isAlive()) {
                // Already in a fight: only swap if the current lock isn't a player and the new one is
                if (current instanceof Player || !(target instanceof Player)) return;
            }
        }

        this.lockedTargetId = target.getUUID();
        this.setTarget(target);
        this.setActive(true);
    }

    private void setActive(boolean flag) {
        if (this.active == flag) return;
        this.active = flag;
        try { this.entityData.set(DATA_ACTIVE, flag); } catch (Throwable ignored) {}
        com.shioh.sengoku.network.BossMusicSync.setActive(this, flag);
        this.pendingFoeId = null;
        com.shioh.sengoku.network.BossMusicSync.setWatching(this, null);

        if (flag) {
            this.playAggroVoice();
        } else {
            this.lockedTargetId = null;
            this.healTimer = HEAL_INTERVAL_TICKS;
            try { this.getNavigation().stop(); } catch (Throwable ignored) {}
            try { this.setTarget(null); } catch (Throwable ignored) {}
            try { this.setAggressive(false); } catch (Throwable ignored) {}
        }
    }

    public boolean isActive() {
        try {
            return this.level() != null && this.level().isClientSide ? this.entityData.get(DATA_ACTIVE) : this.active;
        } catch (Throwable ignored) {
            return this.active;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        if (this.active) {
            tickCombat();
        } else {
            tickIdle();
        }
    }

    private void tickCombat() {
        LivingEntity locked = currentLock();

        // Combat only ends when the locked target is dead/gone (or the Monger dies).
        if (locked == null || !locked.isAlive()) {
            boolean playerKilled = locked instanceof Player;
            if (playerKilled) {
                try { this.playSound(this.getCelebrateSound(), 1.0F, 0.95F + this.random.nextFloat() * 0.1F); } catch (Throwable ignored) {}
            }
            this.setActive(false);
            return;
        }
        if (locked instanceof Player p && !isEngageablePlayer(p)) {
            // Switched to creative/spectator mid-fight - nothing left to fight
            this.setActive(false);
            return;
        }

        // Re-assert every tick so other mixins/goals can't clear the target
        if (this.getTarget() != locked) {
            this.setTarget(locked);
        }
    }

    private void tickIdle() {
        if (this.getTarget() != null) this.setTarget(null);
        if (this.isAggressive()) this.setAggressive(false);

        // Passive regen while resting
        if (this.isAlive() && this.getHealth() < this.getMaxHealth()) {
            if (this.healTimer-- <= 0) {
                this.healTimer = HEAL_INTERVAL_TICKS;
                this.heal(HEAL_AMOUNT);
            }
        } else {
            this.healTimer = 0;
        }

        tickGreeting();
        if (this.tickCount % OUTLAW_SCAN_INTERVAL_TICKS == 0) {
            scanForOutlawFight();
            com.shioh.sengoku.network.BossMusicSync.setWatching(this, this.pendingFoeId);
        }
    }

    /** Plays the greet voice once when a player walks up; re-arms after they leave. */
    private void tickGreeting() {
        if (this.tickCount % 10 != 0) return;
        Player nearby = this.level().getNearestPlayer(this, GREET_RANGE);
        if (!isEngageablePlayer(nearby) || !this.hasLineOfSight(nearby)) {
            if (this.level().getNearestPlayer(this, GREET_RANGE + 8.0D) == null) {
                this.greetArmed = true;
            }
            return;
        }
        if (this.greetArmed && this.tickCount - this.lastGreetTick >= GREET_COOLDOWN_TICKS) {
            this.greetArmed = false;
            this.lastGreetTick = this.tickCount;
            this.playSound(this.getGreetSound(), 1.0F, 0.95F + this.random.nextFloat() * 0.1F);
        }
    }

    /** Watches nearby bandits/ronin; once a player has killed them all, steps in against that player. */
    private void scanForOutlawFight() {
        List<Mob> outlaws = this.level().getEntitiesOfClass(
            Mob.class,
            this.getBoundingBox().inflate(OUTLAW_ASSIST_RADIUS),
            m -> m != this && m.isAlive() && (m instanceof BanditEntity || m instanceof RoninEntity
                    || m.getTags().contains("sengoku_monger_guard"))
        );

        Player best = null;
        double bestDist = Double.MAX_VALUE;
        for (Mob outlaw : outlaws) {
            Player foe = outlawPlayerFoe(outlaw);
            if (foe == null) continue;
            double d = this.distanceToSqr(foe);
            if (d < bestDist) {
                bestDist = d;
                best = foe;
            }
        }
        // Don't join yet - just remember who the minions are fighting.
        if (best != null) {
            this.pendingFoeId = best.getUUID();
        }

        // Step in only once every bandit/ronin nearby is down.
        if (this.pendingFoeId != null) {
            Player pending = this.level().getPlayerByUUID(this.pendingFoeId);
            if (pending == null || !isEngageablePlayer(pending)
                    || this.distanceToSqr(pending) > PENDING_ENGAGE_RANGE * PENDING_ENGAGE_RANGE) {
                this.pendingFoeId = null; // player died, left, or wandered off
            } else if (outlaws.isEmpty()) {
                this.pendingFoeId = null;
                engage(pending);
            }
        }

        // Alone (no minions around, none pending): a player walking up to it starts the fight.
        if (this.pendingFoeId == null && outlaws.isEmpty()) {
            Player near = this.level().getNearestPlayer(this, ACTIVATION_RANGE);
            if (isEngageablePlayer(near)) {
                engage(near);
            }
        }
    }

    private static Player outlawPlayerFoe(Mob outlaw) {
        LivingEntity t = outlaw.getTarget();
        if (t instanceof Player p && isEngageablePlayer(p)) return p;
        LivingEntity hurtBy = outlaw.getLastHurtByMob();
        if (hurtBy instanceof Player p && isEngageablePlayer(p)
                && outlaw.tickCount - outlaw.getLastHurtByMobTimestamp() < RECENT_ATTACK_TICKS) {
            return p;
        }
        return null;
    }

    // ---------------------------------------------------------------- loot

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recentlyHit) {
        super.dropCustomDeathLoot(level, source, recentlyHit);
        // Subclasses (Bandit Chief) have their own drops
        if (this.getType() != com.shioh.sengoku.registry.ModEntities.IRON_MONGER) return;

        this.spawnAtLocation(com.shioh.sengoku.init.BountyItemReg.makeHead(
                "Iron Monger", "head.sengoku.iron_monger.description"));
        this.spawnAtLocation(new ItemStack(
                com.shioh.sengoku.init.TamahaganeItemReg.TAMAHAGANE_UPGRADE_TEMPLATE,
                1 + this.random.nextInt(3)));
    }

    // ---------------------------------------------------------------- combat hooks

    @Override
    public boolean hurt(DamageSource source, float amount) {
        LivingEntity attacker = source.getEntity() instanceof LivingEntity le ? le : null;

        if (WeaponBlockGoal.isCurrentlyBlocking(this)) {
            this.playSound(amount >= 6.0F ? SoundRegistry.PARTIAL_PARRY : SoundRegistry.WEAPON_PARRY, 1.0F, 0.8F + this.random.nextFloat() * 0.4F);
            WeaponBlockGoal.spawnBlockFeedbackParticles(this, amount);

            if (!this.level().isClientSide && attacker != null) {
                Vec3 dir = this.position().subtract(attacker.position()).normalize();
                this.setDeltaMovement(this.getDeltaMovement().add(dir.scale(0.25)));
                this.hurtMarked = true;
            }
            if (attacker != null) {
                engage(attacker);
                this.setAggressive(true);
            }
            try { WeaponBlockGoal.onSuccessfulBlock(this, attacker); } catch (Throwable ignored) {}
            return false;
        }

        boolean hurt = super.hurt(source, amount);
        if (hurt && attacker != null) {
            engage(attacker);
            try { this.setLastHurtByMob(attacker); } catch (Throwable ignored) {}
        }
        return hurt;
    }

    // His guards can't shove him, and he doesn't shove them
    @Override
    public void push(Entity entity) {
        if (entity.getTags().contains("sengoku_monger_guard")) return;
        super.push(entity);
    }

    @Override
    protected void doPush(Entity entity) {
        if (entity.getTags().contains("sengoku_monger_guard")) return;
        super.doPush(entity);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        this.swing(InteractionHand.MAIN_HAND);
        boolean result = super.doHurtTarget(target);
        if (!this.level().isClientSide && result && target instanceof LivingEntity living && living.isUsingItem()) {
            ItemStack stack = living.getUseItem();
            if (stack.getItem() instanceof net.minecraft.world.item.SwordItem
                    || stack.getItem() instanceof net.minecraft.world.item.TridentItem) {
                Vec3 dir = this.position().subtract(living.position()).normalize();
                this.setDeltaMovement(this.getDeltaMovement().add(dir.scale(0.30)));
                this.hurtMarked = true;
                try { WeaponBlockGoal.resetConsecutiveBlocks(this); } catch (Throwable ignored) {}
            }
        }
        return result;
    }

    @Override
    public IllagerArmPose getArmPose() {
        if (this.sengoku$isBlockingPose()) {
            return IllagerArmPose.ATTACKING;
        }
        if (this.isAggressive()) {
            return IllagerArmPose.ATTACKING;
        }
        return IllagerArmPose.NEUTRAL;
    }

    // ---------------------------------------------------------------- voices

    private void playAggroVoice() {
        if (this.level().isClientSide) return;
        if (this.tickCount - this.lastAggroVoiceTick < AGGRO_VOICE_COOLDOWN_TICKS) return;
        this.lastAggroVoiceTick = this.tickCount;
        try {
            this.playSound(this.getAggroSound(), 1.0F, 0.95F + this.random.nextFloat() * 0.1F);
        } catch (Throwable ignored) {}
    }

    @Override
    public void setAggressive(boolean aggressive) {
        boolean was = this.isAggressive();
        super.setAggressive(aggressive);
        if (aggressive && !was) {
            this.playAggroVoice();
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundRegistry.IRON_MONGER_AMBIENT;
    }

    @Override
    public void playAmbientSound() {
        // Idle voice only while resting; combat has its own voices
        if (this.active) return;
        try {
            if (this.random.nextInt(AMBIENT_SOUND_INTERVAL) == 0) {
                super.playAmbientSound();
            }
        } catch (Throwable ignored) {}
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundRegistry.IRON_MONGER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundRegistry.IRON_MONGER_DEATH;
    }

    @Override
    public SoundEvent getCelebrateSound() {
        return SoundRegistry.IRON_MONGER_CELEBRATE;
    }

    /** Voice hooks - Bandit Chief (and any future subclass) overrides these. */
    protected SoundEvent getAggroSound() {
        return SoundRegistry.IRON_MONGER_AMBIENT_AGGRO;
    }

    protected SoundEvent getGreetSound() {
        return SoundRegistry.IRON_MONGER_GREET;
    }

    public SoundEvent getAttackSound() {
        return SoundRegistry.IRON_MONGER_ATTACK;
    }

    // ---------------------------------------------------------------- equipment / spawn / persistence

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
        try {
            this.setItemSlot(EquipmentSlot.MAINHAND, createIronYari());
            this.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
        } catch (Throwable ignored) {}
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, SpawnGroupData spawnGroupData) {
        SpawnGroupData data = super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
        this.setPersistenceRequired();
        return data;
    }

    /** Set by IronMongerSpawner. These aren't saved, so they respawn if lost. */
    public boolean sengoku$bountySpawned = false;

    @Override
    public boolean shouldBeSaved() {
        return !this.sengoku$bountySpawned && super.shouldBeSaved();
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false; // named bounty target - never despawns
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("SengokuActive", this.active);
        if (this.lockedTargetId != null) {
            compound.putUUID("SengokuLockedTarget", this.lockedTargetId);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.active = compound.getBoolean("SengokuActive");
        this.lockedTargetId = compound.hasUUID("SengokuLockedTarget") ? compound.getUUID("SengokuLockedTarget") : null;
        try { this.entityData.set(DATA_ACTIVE, this.active); } catch (Throwable ignored) {}
        com.shioh.sengoku.network.BossMusicSync.setActive(this, this.active);
    }
}