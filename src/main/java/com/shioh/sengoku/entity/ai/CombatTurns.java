package com.shioh.sengoku.entity.ai;

import com.shioh.sengoku.entity.IronMongerEntity;
import com.shioh.sengoku.entity.ShinobiLordEntity;
import com.shioh.sengoku.entity.WarlordEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

/** One attacker at a time per player. Everyone else holds a ring and waits. */
public final class CombatTurns {
    private static final double GROUP_RADIUS = 10.0D;
    private static final double CLAIM_RADIUS = 6.0D;
    private static final double RING_MIN = 3.5D;
    private static final double RING_MAX = 5.0D;
    private static final int ENGAGED_MEMORY_TICKS = 40;
    private static final int TURN_TIMEOUT_TICKS = 60;
    private static final int GAP_TICKS = 14;          // breather between attackers
    private static final int REPEAT_DELAY_TICKS = 30; // lets someone else go next
    public static final int GROUP_MIN_WINDUP = 12;

    private static final Map<Mob, Long> ENGAGED = new WeakHashMap<>();
    private static final Map<UUID, Turn> TURNS = new HashMap<>();

    private static final class Turn {
        Mob holder;
        Mob last;
        long refreshed;
        long swingUntil;
        long freeAt;
    }

    private CombatTurns() {}

    public static boolean isGrouped(Mob mob, LivingEntity target) {
        long now = mob.level().getGameTime();
        for (Map.Entry<Mob, Long> entry : ENGAGED.entrySet()) {
            Mob other = entry.getKey();
            if (other != mob && other.isAlive() && other.level() == mob.level()
                    && now - entry.getValue() <= ENGAGED_MEMORY_TICKS
                    && other.getTarget() == target
                    && other.distanceToSqr(target) <= GROUP_RADIUS * GROUP_RADIUS) {
                return true;
            }
        }
        return false;
    }

    public static boolean mustWait(Mob mob, LivingEntity target) {
        if (!(target instanceof Player)) return false;
        long now = mob.level().getGameTime();
        ENGAGED.put(mob, now);
        if (!isGrouped(mob, target)) return false; // duels are unchanged

        Turn turn = TURNS.computeIfAbsent(target.getUUID(), id -> new Turn());
        if (turn.freeAt - now > GAP_TICKS) turn.freeAt = 0; // stale after a world reload
        if (turn.holder != null && (!turn.holder.isAlive() || turn.holder.getTarget() != target
                || now - turn.refreshed > TURN_TIMEOUT_TICKS)) {
            release(turn, now);
        }
        if (turn.holder == mob) return false;

        // Bosses never wait; adds hold back for them
        boolean boss = mob instanceof WarlordEntity || mob instanceof ShinobiLordEntity
                || mob instanceof IronMongerEntity;
        // Hitting a waiting enemy pulls its turn, unless someone is mid-swing
        boolean provoked = mob.hurtTime > 0 && mob.distanceToSqr(target) <= 9.0D && now > turn.swingUntil;

        if (!boss && !provoked) {
            if (turn.holder != null || now < turn.freeAt) return true;
            if (mob == turn.last && now < turn.freeAt + REPEAT_DELAY_TICKS) return true;
            if (mob.distanceToSqr(target) > CLAIM_RADIUS * CLAIM_RADIUS) return true;
        }
        turn.holder = mob;
        turn.refreshed = now;
        return false;
    }

    public static void swinging(Mob mob, LivingEntity target, int windupTicks) {
        Turn turn = TURNS.get(target.getUUID());
        if (turn != null && turn.holder == mob) {
            turn.refreshed = mob.level().getGameTime();
            turn.swingUntil = turn.refreshed + windupTicks;
        }
    }

    public static void endTurn(Mob mob, LivingEntity target) {
        Turn turn = TURNS.get(target.getUUID());
        if (turn != null && turn.holder == mob) release(turn, mob.level().getGameTime());
    }

    private static void release(Turn turn, long now) {
        turn.last = turn.holder;
        turn.holder = null;
        turn.swingUntil = 0;
        turn.freeAt = now + GAP_TICKS;
    }

    public static void holdBack(Mob mob, LivingEntity target) {
        mob.setAggressive(false);
        mob.lookAt(target, 30.0F, 30.0F);
        mob.setYBodyRot(mob.getYRot());
        double dist = mob.distanceTo(target);
        if (dist > RING_MAX) {
            // Don't re-path every tick when no full path exists (ledges)
            if (mob.tickCount % 10 == 0) mob.getNavigation().moveTo(target, 1.0D);
            return;
        }
        mob.getNavigation().stop();
        if (!mob.onGround() || mob.hurtTime > 0) return; // keep knockback intact

        double toX = target.getX() - mob.getX();
        double toZ = target.getZ() - mob.getZ();
        double len = Math.sqrt(toX * toX + toZ * toZ);
        if (len < 1.0E-4D) return;
        toX /= len;
        toZ /= len;

        double back = dist < RING_MIN ? -1.0D : 0.0D;
        double side = (mob.getId() & 1) == 0 ? 1.0D : -1.0D;
        // Try the preferred circle direction, then the other; otherwise stand still
        if (!tryStep(mob, toX * back - toZ * side, toZ * back + toX * side)) {
            tryStep(mob, toX * back + toZ * side, toZ * back - toX * side);
        }
    }

    private static boolean tryStep(Mob mob, double dirX, double dirZ) {
        double len = Math.sqrt(dirX * dirX + dirZ * dirZ);
        double x = dirX / len;
        double z = dirZ / len;

        // Body must fit, and there must be ground under the centre of the next spot
        double nextX = mob.getX() + x * 0.7D;
        double nextZ = mob.getZ() + z * 0.7D;
        net.minecraft.world.phys.AABB ground = new net.minecraft.world.phys.AABB(
                nextX - 0.05D, mob.getY() - 1.1D, nextZ - 0.05D,
                nextX + 0.05D, mob.getY(), nextZ + 0.05D);
        if (!mob.level().noCollision(mob, mob.getBoundingBox().move(x * 0.7D, 0.01D, z * 0.7D))) return false;
        if (mob.level().noCollision(mob, ground)) return false;

        mob.setDeltaMovement(x * 0.08D, mob.getDeltaMovement().y, z * 0.08D);
        return true;
    }
}