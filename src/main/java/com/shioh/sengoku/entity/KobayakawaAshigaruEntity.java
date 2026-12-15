package com.shioh.sengoku.entity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Pillager;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Evoker;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.level.Level;

/**
 * Kobayakawa Ashigaru - Exact copy of Pillager but attacks other clans and shoots spectral arrows.
 */
public class KobayakawaAshigaruEntity extends Pillager {
    
    public KobayakawaAshigaruEntity(EntityType<? extends Pillager> type, Level level) {
        super(type, level);
        // Give full stack of spectral arrows in offhand for crossbow projectile
        this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.OFFHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.SPECTRAL_ARROW, 1));
    }

    @Override
    public net.minecraft.world.entity.SpawnGroupData finalizeSpawn(net.minecraft.world.level.ServerLevelAccessor level, net.minecraft.world.DifficultyInstance difficulty, net.minecraft.world.entity.MobSpawnType spawnType, net.minecraft.world.entity.SpawnGroupData spawnGroupData) {
        net.minecraft.world.entity.SpawnGroupData data = super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
        if (!this.isPatrolling() && spawnType == net.minecraft.world.entity.MobSpawnType.PATROL) {
            this.findPatrolTarget();
        }
        return data;
    }

    @Override
    protected net.minecraft.sounds.SoundEvent getAmbientSound() {
        return com.shioh.sengoku.registry.SoundRegistry.ASHIGARU_AMBIENT;
    }

    @Override
    protected net.minecraft.sounds.SoundEvent getHurtSound(net.minecraft.world.damagesource.DamageSource damageSource) {
        return com.shioh.sengoku.registry.SoundRegistry.ASHIGARU_HURT;
    }

    @Override
    protected net.minecraft.sounds.SoundEvent getDeathSound() {
        return com.shioh.sengoku.registry.SoundRegistry.ASHIGARU_DEATH;
    }

    @Override
    public void setAggressive(boolean aggressive) {
        boolean was = this.isAggressive();
        super.setAggressive(aggressive);
        if (!was && aggressive && !this.level().isClientSide) {
            this.playSound(com.shioh.sengoku.registry.SoundRegistry.ASHIGARU_AMBIENT_AGGRO, 1.0F, 1.0F);
        }
    }

    @Override
    public void tick() {
        super.tick();
        // Refill spectral arrows if they run out
        net.minecraft.world.item.ItemStack offhand = this.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.OFFHAND);
        if (offhand.isEmpty() || offhand.getCount() < 1 || offhand.getItem() != net.minecraft.world.item.Items.SPECTRAL_ARROW) {
            this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.OFFHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.SPECTRAL_ARROW, 1));
        }
    }
    
    // Note: We DON'T override performRangedAttack - vanilla Pillager/CrossbowItem handles it
    // CrossbowItemMixin forces spectral arrows and SpectralArrowVelocityMixin makes them fast
    
    @Override
    public boolean isAlliedTo(Entity other) {
        if (other == null) return false;
        // Treat iron golems as allies so they won't attack clan mobs
        if (other instanceof IronGolem) return true;
        if (other instanceof KobayakawaSamuraiEntity || other instanceof KobayakawaAshigaruEntity || other instanceof KobayakawaSoheiEntity) {
            return true;
        }
        if (other instanceof AbstractIllager) {
            return false;
        }
        return super.isAlliedTo(other);
    }

    @Override
    protected void registerGoals() {
        // DON'T call super.registerGoals() - we need to override vanilla targeting completely
        
        // Copy vanilla Pillager goals but WITHOUT the ones that target other illagers
        this.goalSelector.addGoal(0, new net.minecraft.world.entity.ai.goal.FloatGoal(this));
        this.goalSelector.addGoal(3, new net.minecraft.world.entity.ai.goal.RangedCrossbowAttackGoal<>(this, 1.0, 8.0F));
        this.goalSelector.addGoal(8, new net.minecraft.world.entity.ai.goal.RandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(8, new com.shioh.sengoku.ai.GuardStructureRegenGoal(this));
        this.goalSelector.addGoal(9, new net.minecraft.world.entity.ai.goal.LookAtPlayerGoal(this, net.minecraft.world.entity.player.Player.class, 15.0F, 1.0F));
        this.goalSelector.addGoal(10, new net.minecraft.world.entity.ai.goal.LookAtPlayerGoal(this, net.minecraft.world.entity.Mob.class, 15.0F));
        
        // Target only OTHER clans (not Kobayakawa) and players
        // HurtByTargetGoal - retaliate when attacked
        this.targetSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal(this));
        // Assist nearby allies of same clan when they are attacked
        this.targetSelector.addGoal(1, new com.shioh.sengoku.ai.DefendAlliesTargetGoal<>(this, 16));
        // Proactively target monsters that are targeting this mob
        this.targetSelector.addGoal(1, new com.shioh.sengoku.ai.DefendFromTargetedMonsterGoal(this, 16.0));
        
        // NEW: Clan hostility check - become hostile if player is in clan guard structure or killed clan member
        this.targetSelector.addGoal(2, new com.shioh.sengoku.ai.ClanHostileTargetGoal(this, "kobayakawa"));
        
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, net.minecraft.world.entity.animal.IronGolem.class, true));
        
        // Target other clans and outlaws using entity type tags
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, net.minecraft.world.entity.Mob.class, 10, true, false, 
            (entity) -> {
                EntityType<?> type = entity.getType();
                // Target Takeda clan
                if (type.is(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("sengoku", "takeda_clan")))) {
                    return true;
                }
                // Target Satomi clan
                if (type.is(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("sengoku", "satomi_clan")))) {
                    return true;
                }
                // Target outlaws (vanilla illagers, ronin, bandits)
                if (type.is(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("sengoku", "outlaws")))) {
                    return true;
                }
                return false;
            }));
        
        // Explicitly target vanilla illagers to override faction behavior
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Pillager.class, 10, true, false, (target) -> !(target instanceof KobayakawaAshigaruEntity)));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, net.minecraft.world.entity.monster.Vindicator.class, 10, true, false, (target) -> !(target instanceof KobayakawaSamuraiEntity)));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, net.minecraft.world.entity.monster.Evoker.class, 10, true, false, (target) -> !(target instanceof KobayakawaSoheiEntity)));
    }
    
    @Override
    public boolean canAttack(net.minecraft.world.entity.LivingEntity target) {
        // Override the vanilla illager faction check completely
        if (target instanceof KobayakawaSamuraiEntity || target instanceof KobayakawaAshigaruEntity || target instanceof KobayakawaSoheiEntity) {
            return false;
        }
        if (target instanceof net.minecraft.world.entity.player.Player player) {
            if (player.isCreative() || player.isSpectator()) {
                return false;
            }
        }
        return target.isAlive();
    }
}
