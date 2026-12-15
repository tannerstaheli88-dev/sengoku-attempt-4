package com.shioh.sengoku.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

/**
 * Makes a horse follow its rider's patrol target when ridden by a non-player
 * PatrollingMonster, instead of relying on the horse's own default wander AI
 * (which otherwise ignores the rider entirely while mounted).
 */
public class HorsePatrolFollowGoal extends Goal {
    private static final int NAVIGATION_FAILED_COOLDOWN = 200;

    private final AbstractHorse horse;
    private final double speedModifier;
    private long cooldownUntil = -1L;

    public HorsePatrolFollowGoal(AbstractHorse horse, double speedModifier) {
        this.horse = horse;
        this.speedModifier = speedModifier;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    private PatrollingMonster getPatrollingRider() {
        Entity controller = this.horse.getControllingPassenger();
        if (controller instanceof PatrollingMonster patrollingMonster && !(controller instanceof Player)) {
            return patrollingMonster;
        }
        return null;
    }

    @Override
    public boolean canUse() {
        PatrollingMonster rider = getPatrollingRider();
        if (rider == null || !rider.hasPatrolTarget()) {
            return false;
        }
        boolean onCooldown = this.horse.level().getGameTime() < this.cooldownUntil;
        // Defer to combat: if the rider (a Mob) has a live target, let combat AI drive instead.
        LivingEntity riderTarget = ((Mob) rider).getTarget();
        return riderTarget == null && !onCooldown;
    }

    @Override
    public boolean canContinueToUse() {
        return canUse();
    }

    @Override
    public void start() {
        // Nothing to initialize; tick() drives movement each cycle.
    }

    @Override
    public void stop() {
        this.horse.getNavigation().stop();
    }

    @Override
    public void tick() {
        PatrollingMonster rider = getPatrollingRider();
        if (rider == null || !rider.hasPatrolTarget()) {
            return;
        }

        if (this.horse.getNavigation().isDone()) {
            BlockPos target = rider.getPatrolTarget();
            Vec3 targetVec = Vec3.atBottomCenterOf(target);
            Vec3 horsePos = this.horse.position();
            Vec3 offset = horsePos.subtract(targetVec);
            targetVec = offset.yRot(90.0F).scale(0.4).add(targetVec);
            Vec3 approach = targetVec.subtract(horsePos).normalize().scale(10.0).add(horsePos);
            BlockPos movePos = BlockPos.containing(approach);
            movePos = this.horse.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, movePos);

            if (!this.horse.getNavigation().moveTo(movePos.getX(), movePos.getY(), movePos.getZ(), this.speedModifier)) {
                this.cooldownUntil = this.horse.level().getGameTime() + NAVIGATION_FAILED_COOLDOWN;
            }
        }
    }
}