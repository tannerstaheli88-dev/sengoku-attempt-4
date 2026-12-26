package com.shioh.sengoku.entity;

import com.shioh.sengoku.entity.ai.BanditMeleeAttackGoal;
import com.shioh.sengoku.entity.ai.BanditBowAttackGoal;
import com.shioh.sengoku.entity.ai.PatrolCautiousEngagementGoal;
import com.shioh.sengoku.registry.WeaponRegistry;
import com.shioh.sengoku.registry.SoundRegistry;
import com.shioh.sengoku.struct.WeaponType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Bandit entity that can use either melee or ranged weapons (but not both).
 * Like piglins - they spawn with either a bow OR a melee weapon.
 */
public class BanditEntity extends AbstractIllager implements RangedAttackMob, com.shioh.sengoku.bounty.BountyMob {
    private static final net.minecraft.network.syncher.EntityDataAccessor<Integer> DATA_BOUNTY_TEXTURE =
            net.minecraft.network.syncher.SynchedEntityData.defineId(BanditEntity.class,
                    net.minecraft.network.syncher.EntityDataSerializers.INT);
    private com.shioh.sengoku.bounty.BountyTarget sengoku$bounty;

    private static final net.minecraft.network.syncher.EntityDataAccessor<Boolean> DATA_ARM_RAISED =
            net.minecraft.network.syncher.SynchedEntityData.defineId(BanditEntity.class,
                    net.minecraft.network.syncher.EntityDataSerializers.BOOLEAN);

    public void setArmRaised(boolean raised) {
        this.entityData.set(DATA_ARM_RAISED, raised);
    }

    // The client only uses this for the arm pose; the server keeps the normal aggro flag
    @Override
    public boolean isAggressive() {
        return this.level().isClientSide ? this.entityData.get(DATA_ARM_RAISED) : super.isAggressive();
    }

    @Override
    protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_BOUNTY_TEXTURE, 0);
        builder.define(DATA_ARM_RAISED, false);
    }

    /** Call after finalizeSpawn so it overrides the normal gear. */
    @Override
    public void sengoku$applyBounty(com.shioh.sengoku.bounty.BountyTarget bounty) {
        this.sengoku$bounty = bounty;
        this.entityData.set(DATA_BOUNTY_TEXTURE, bounty.texture());
        this.setCustomName(bounty.displayName());
        this.setCanJoinRaid(false);

        int tier = net.minecraft.util.Mth.clamp(bounty.tier(), 0, 3);
        double[] health = {24.0D, 30.0D, 38.0D, 46.0D};
        double[] armor = {2.0D, 4.0D, 8.0D, 12.0D};
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(health[tier]);
        this.getAttribute(Attributes.ARMOR).setBaseValue(armor[tier]);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(2.0D + tier);
        this.setHealth(this.getMaxHealth());

        // Bow bandits keep their bow; melee bandits get a better weapon
        if (!this.hasRangedWeapon()) {
            Tiers material = tier == 0 ? Tiers.WOOD : tier == 1 ? Tiers.STONE : Tiers.IRON;
            var ofMaterial = WeaponRegistry.getItemsByMaterial(material);
            var choices = java.util.stream.Stream.of(
                            WeaponType.YARI, WeaponType.NAGINATA, WeaponType.KANABO, WeaponType.TANTO)
                    .flatMap(type -> WeaponRegistry.getItemsByType(type).stream())
                    .filter(ofMaterial::contains)
                    .toList();
            if (!choices.isEmpty()) {
                this.setItemSlot(EquipmentSlot.MAINHAND,
                        new ItemStack(choices.get(this.random.nextInt(choices.size()))));
            }
        }
        this.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
    }

    @Override
    public com.shioh.sengoku.bounty.BountyTarget sengoku$getBounty() {
        return this.sengoku$bounty;
    }

    public int sengoku$getBountyTexture() {
        return this.entityData.get(DATA_BOUNTY_TEXTURE);
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recentlyHit) {
        super.dropCustomDeathLoot(level, source, recentlyHit);
        if (this.sengoku$bounty != null) this.spawnAtLocation(this.sengoku$bounty.makeHead());
    }

    @Override
    public boolean shouldBeSaved() {
        return this.sengoku$bounty == null && super.shouldBeSaved();
    }

    @Override
    public boolean removeWhenFarAway(double distanceSqr) {
        if (this.sengoku$bounty != null) return distanceSqr > 96.0D * 96.0D;
        return super.removeWhenFarAway(distanceSqr);
    }
    
    public BanditEntity(EntityType<? extends BanditEntity> type, Level level) {
        super(type, level);
        this.xpReward = 5;
    }
    
    @Override
    protected void registerGoals() {
        super.registerGoals();
        
        // Basic AI goals
        this.goalSelector.addGoal(0, new FloatGoal(this));
        
        // Patrol gating goal - makes patrols cautious and watch from distance
        this.goalSelector.addGoal(1, new PatrolCautiousEngagementGoal(this));
        
        // Combat AI goals - only one will be active based on equipment
        this.goalSelector.addGoal(2, new com.shioh.sengoku.entity.ai.WeaponBlockGoal(this));
        this.goalSelector.addGoal(2, new BanditBowAttackGoal(this, 1.0, 20, 15.0F));
        this.goalSelector.addGoal(3, new BanditMeleeAttackGoal(this, 1.0, false));
        
        // Movement and patrol
        this.goalSelector.addGoal(8, new RandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 15.0F, 1.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 15.0F));
        
        // Targeting
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());  // Removed AbstractIllager.class so it retaliates against ALL attackers
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
        
        // Target all clan samurai/ashigaru/sohei using entity type tags
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, net.minecraft.world.entity.Mob.class, 10, true, false, 
            (entity) -> {
                EntityType<?> type = entity.getType();
                // Target any clan
                return type.is(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("sengoku", "takeda_clan"))) ||
                       type.is(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("sengoku", "satomi_clan"))) ||
                       type.is(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("sengoku", "kobayakawa_clan")));
            }));
    }
    
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MOVEMENT_SPEED, 0.35)
            .add(Attributes.FOLLOW_RANGE, 32.0)
            .add(Attributes.MAX_HEALTH, 12.0)  // Reduced from 16
            .add(Attributes.ATTACK_DAMAGE, 2.0)  // Reduced from 3.0
            .add(Attributes.ARMOR, 2.0);
    }
    
    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
        // 50/50 chance of being ranged or melee
        if (random.nextBoolean()) {
            // Ranged bandit - bow only
            this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.BOW));
        } else {
            // Melee bandit - custom weapon only
            equipMeleeWeapon(random);
        }
        
        // Random light armor - bandits wear leather armor
        if (random.nextFloat() < 0.3f) {
            this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.LEATHER_HELMET));
        }
        if (random.nextFloat() < 0.5f) {
            this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.LEATHER_CHESTPLATE));
        }
    }
    
    private void equipMeleeWeapon(RandomSource random) {
        // Pick a random weapon type that bandits would use
        WeaponType[] banditWeapons = {
            WeaponType.YARI, WeaponType.NAGINATA, WeaponType.KANABO, WeaponType.TANTO
        };
        
        WeaponType chosenType = banditWeapons[random.nextInt(banditWeapons.length)];
        List<net.minecraft.world.item.Item> weapons = WeaponRegistry.getItemsByType(chosenType);
        
        if (!weapons.isEmpty()) {
            // Bandits only use WOOD tier weapons
            var woodWeapons = WeaponRegistry.getItemsByMaterial(Tiers.WOOD);
            var availableWeapon = weapons.stream()
                .filter(weapon -> woodWeapons.contains(weapon))
                .findFirst()
                .orElse(null);
            
            if (availableWeapon != null) {
                this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(availableWeapon));
            }
        }
    }
    
    public boolean hasRangedWeapon() {
        return this.getMainHandItem().getItem() == Items.BOW;
    }
    
    public boolean hasMeleeWeapon() {
        return this.isMeleeWeapon(this.getMainHandItem());
    }
    
    public boolean isMeleeWeapon(ItemStack stack) {
        // Check if it's one of our custom weapons
        for (WeaponType type : WeaponType.values()) {
            if (WeaponRegistry.getItemsByType(type).stream()
                .anyMatch(weapon -> weapon == stack.getItem())) {
                return true;
            }
        }
        return false;
    }
    
    // RangedAttackMob implementation
    @Override
    public void performRangedAttack(LivingEntity target, float distanceFactor) {
        ItemStack bow = this.getMainHandItem();
        if (bow.getItem() == Items.BOW) {
            // Create arrow like other mobs do
            net.minecraft.world.entity.projectile.Arrow arrow = new net.minecraft.world.entity.projectile.Arrow(this.level(), this, Items.ARROW.getDefaultInstance(), null);
            double deltaX = target.getX() - this.getX();
            double deltaY = target.getY(0.3333333333333333D) - arrow.getY();
            double deltaZ = target.getZ() - this.getZ();
            double distance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
            
            arrow.shoot(deltaX, deltaY + distance * 0.20000000298023224D, deltaZ, 1.6F, 14 - this.level().getDifficulty().getId() * 4);
            this.playSound(SoundEvents.SKELETON_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
            this.playAttackVoice();
            this.level().addFreshEntity(arrow);
        }
    }
    
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!this.level().isClientSide
                && com.shioh.sengoku.entity.ai.WeaponBlockGoal.isCurrentlyBlocking(this)
                && !source.is(net.minecraft.tags.DamageTypeTags.BYPASSES_SHIELD)
                && !source.is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            this.playSound(SoundEvents.SHIELD_BLOCK, 1.0F, 0.8F + this.random.nextFloat() * 0.4F);
            com.shioh.sengoku.entity.ai.WeaponBlockGoal.spawnBlockFeedbackParticles(this, amount);

            LivingEntity attacker = source.getEntity() instanceof LivingEntity living ? living : null;
            if (attacker != null) {
                net.minecraft.world.phys.Vec3 dir = this.position().subtract(attacker.position()).normalize();
                this.setDeltaMovement(this.getDeltaMovement().add(dir.scale(0.25)));
                this.hurtMarked = true;
                this.setTarget(attacker);
            }

            com.shioh.sengoku.entity.ai.WeaponBlockGoal.onSuccessfulBlock(this, attacker);
            return false;
        }

        return super.hurt(source, amount);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return com.shioh.sengoku.registry.SoundRegistry.BANDIT_AMBIENT;
    }
    
    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.PILLAGER_DEATH;
    }
    
    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.PILLAGER_HURT;
    }

    @Override
    public void playAmbientSound() {
        try {
            if (this.getTarget() == null && !this.isAggressive() && this.random.nextInt(2) == 0) {
                super.playAmbientSound();
            }
        } catch (Throwable ignored) {}
    }

    private static final int NOTICE_DELAY_TICKS = 10;
    private static final int NOTICE_RESET_TICKS = 200;
    private static final int AGGRO_LINE_MIN_TICKS = 80;
    private static final int AGGRO_LINE_VARIANCE_TICKS = 80;
    private static final float ATTACK_VOICE_CHANCE = 1.0F;

    private boolean hasNoticedPlayer = false;
    private int noPlayerTargetTicks = 0;
    private int noticeDelay = -1;
    private int aggroLineTimer = AGGRO_LINE_MIN_TICKS;
    private int voiceBusyTicks = 0;

    private void playVoice(SoundEvent sound, int busyTicks) {
        this.playSound(sound, 1.0F, 0.9F + this.random.nextFloat() * 0.2F);
        this.voiceBusyTicks = busyTicks;
    }

    public void playWindupVoice() {
        if (!this.level().isClientSide) {
            playVoice(SoundRegistry.BANDIT_ATTACK, 10);
        }
    }

    public void playAttackVoice() {
        if (this.level().isClientSide || this.voiceBusyTicks > 0) return;
        if (this.random.nextFloat() < ATTACK_VOICE_CHANCE) {
            playVoice(SoundRegistry.BANDIT_ATTACK, 10);
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();

        if (this.voiceBusyTicks > 0) this.voiceBusyTicks--;

        LivingEntity target = this.getTarget();
        if (target instanceof Player && target.isAlive()) {
            this.noPlayerTargetTicks = 0;
            if (!this.hasNoticedPlayer) {
                this.hasNoticedPlayer = true;
                this.noticeDelay = NOTICE_DELAY_TICKS;
            }
        } else if (this.hasNoticedPlayer && ++this.noPlayerTargetTicks > NOTICE_RESET_TICKS) {
            this.hasNoticedPlayer = false;
        }

        if (this.noticeDelay >= 0 && this.noticeDelay-- == 0 && target != null) {
            playVoice(SoundRegistry.BANDIT_NOTICE, 30);
            this.aggroLineTimer = AGGRO_LINE_MIN_TICKS;
        }

        if (target != null && target.isAlive() && this.isAggressive()
                && !com.shioh.sengoku.entity.ai.WeaponBlockGoal.isPoiseBroken(this)) {
            if (--this.aggroLineTimer <= 0 && this.voiceBusyTicks <= 0) {
                playVoice(SoundRegistry.BANDIT_AMBIENT_AGGRO, 30);
                this.aggroLineTimer = AGGRO_LINE_MIN_TICKS + this.random.nextInt(AGGRO_LINE_VARIANCE_TICKS);
            }
        }
    }

    @Override
    public void awardKillScore(Entity killed, int score, DamageSource source) {
        super.awardKillScore(killed, score, source);
        if (!this.level().isClientSide && this.isAlive() && killed instanceof Player) {
            playVoice(SoundRegistry.BANDIT_CELEBRATE, 40);
        }
    }
    
    @Override
    public IllagerArmPose getArmPose() {
        try {
            if (com.shioh.sengoku.entity.ai.WeaponBlockGoal.isCurrentlyBlocking(this)) {
                return IllagerArmPose.ATTACKING;
            }
        } catch (Throwable ignored) {}

        if (this.isUsingItem() && this.hasRangedWeapon()) {
            return IllagerArmPose.BOW_AND_ARROW;
        }
        if (this.hasRangedWeapon()) {
            return IllagerArmPose.CROSSBOW_HOLD;
        }
        if (this.isAggressive() && this.hasMeleeWeapon()) {
            return IllagerArmPose.ATTACKING;
        }
        return IllagerArmPose.NEUTRAL;
    }
    
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, 
                                       MobSpawnType reason, @Nullable SpawnGroupData spawnData) {
        this.populateDefaultEquipmentSlots(level.getRandom(), difficulty);
        this.populateDefaultEquipmentEnchantments(level, level.getRandom(), difficulty);
        if (!this.isPatrolling() && reason == MobSpawnType.PATROL) {
            this.findPatrolTarget();
        }
        return super.finalizeSpawn(level, difficulty, reason, spawnData);
    }
    
    @Override
    public boolean canFireProjectileWeapon(ProjectileWeaponItem weapon) {
        return weapon == Items.BOW;
    }
    
    // Required Raider abstract methods
    @Override
    public void applyRaidBuffs(ServerLevel level, int wave, boolean unusedFalse) {
        // Apply enchantments based on difficulty
        this.populateDefaultEquipmentEnchantments(level, level.getRandom(), level.getCurrentDifficultyAt(this.blockPosition()));
    }
    
    @Override
    public SoundEvent getCelebrateSound() {
        return SoundRegistry.BANDIT_CELEBRATE;
    }
}