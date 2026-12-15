package com.shioh.sengoku.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Giant;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.pathfinder.Path;

/**
 * Summons skeletons when the Giant has a target it cannot path to
 * (player inside a roofed house, on a tower, etc.). Sets no goal flags,
 * so it never interferes with the Giant's normal movement goals.
 */
public class GiantSummonMinionsGoal extends Goal {

    public static final String MINION_TAG = "sengoku_giant_minion";

    private static final long CHECK_INTERVAL = 10L;           // ticks between reachability checks
    private static final int UNREACHABLE_CHECKS_NEEDED = 4;   // consecutive failed checks (~2s)
    private static final long RESUMMON_DELAY = 100L;          // minimum ticks between summons (5s)
    private static final double MAX_TARGET_DISTANCE = 48.0D;  // only summon if the target is this close
    private static final int SKELETONS_PER_SUMMON = 3;

    private final Giant giant;
    private long lastCheck;
    private long nextSummonTime;
    private int unreachableChecks;

    public GiantSummonMinionsGoal(Giant giant) {
        this.giant = giant;
    }

    @Override
    public boolean canUse() {
        if (!(giant.level() instanceof ServerLevel level)) return false;

        long now = level.getGameTime();
        if (now - lastCheck < CHECK_INTERVAL) return false;
        lastCheck = now;

        LivingEntity target = giant.getTarget();
        if (target == null || !target.isAlive() || !giant.onGround()
                || giant.distanceToSqr(target) > MAX_TARGET_DISTANCE * MAX_TARGET_DISTANCE) {
            unreachableChecks = 0;
            return false;
        }

        Path path = giant.getNavigation().createPath(target, 1);
        if (path != null && path.canReach()) {
            unreachableChecks = 0;
            return false;
        }

        unreachableChecks = Math.min(unreachableChecks + 1, UNREACHABLE_CHECKS_NEEDED);
        if (unreachableChecks < UNREACHABLE_CHECKS_NEEDED || now < nextSummonTime) return false;

        // Wave-based: only summon again once every previous minion is dead
        return countAliveMinions(level) == 0;
    }

    private int countAliveMinions(ServerLevel level) {
        return level.getEntitiesOfClass(Skeleton.class, giant.getBoundingBox().inflate(80.0D),
                s -> s.isAlive() && s.getTags().contains(MINION_TAG)).size();
    }

    @Override
    public boolean canContinueToUse() {
        return false; // one-shot: summon in start(), then end
    }

    @Override
    public void start() {
        if (!(giant.level() instanceof ServerLevel level)) return;
        LivingEntity target = giant.getTarget();
        if (target == null) return;

        nextSummonTime = level.getGameTime() + RESUMMON_DELAY;
        // unreachableChecks is intentionally NOT reset: if the target is still unreachable
        // when this wave dies, the next summon happens as soon as the delay passes.

        int spawned = 0;
        for (int i = 0; i < SKELETONS_PER_SUMMON; i++) {
            BlockPos pos = findSpawnPos(level);
            if (pos == null) continue;

            Skeleton skeleton = EntityType.SKELETON.spawn(level, pos, MobSpawnType.MOB_SUMMONED);
            if (skeleton == null) continue;

            skeleton.addTag(MINION_TAG);
            skeleton.getAttribute(Attributes.FOLLOW_RANGE).setBaseValue(MAX_TARGET_DISTANCE + 16.0D);
            skeleton.setTarget(target);

            // Skeletons burn in daylight; a helmet stops that (no drop)
            if (level.isDay()) {
                skeleton.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.LEATHER_HELMET));
                skeleton.setDropChance(EquipmentSlot.HEAD, 0.0F);
            }

            level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME,
                    pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                    12, 0.3, 0.5, 0.3, 0.02);
            spawned++;
        }

        if (spawned > 0) {
            level.playSound(null, giant.blockPosition(), SoundEvents.EVOKER_PREPARE_SUMMON,
                    SoundSource.HOSTILE, 4.0F, 0.6F);
        }
    }

    /** Finds a standable spot in a ring around the Giant, or null if none found. */
    private BlockPos findSpawnPos(ServerLevel level) {
        for (int attempt = 0; attempt < 10; attempt++) {
            double angle = giant.getRandom().nextDouble() * Math.PI * 2.0;
            double radius = 5.0 + giant.getRandom().nextDouble() * 4.0;
            int x = Mth.floor(giant.getX() + Math.cos(angle) * radius);
            int z = Mth.floor(giant.getZ() + Math.sin(angle) * radius);

            for (int y = giant.getBlockY() + 2; y >= giant.getBlockY() - 4; y--) {
                BlockPos pos = new BlockPos(x, y, z);
                if (level.getBlockState(pos).isAir()
                        && level.getBlockState(pos.above()).isAir()
                        && level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP)) {
                    return pos;
                }
            }
        }
        return null;
    }
}