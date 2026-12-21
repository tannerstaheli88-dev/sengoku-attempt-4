package com.shioh.sengoku.ai;

import com.shioh.sengoku.mixin.MobAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.entity.animal.horse.TraderLlama;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

/**
 * Deer behavior for llamas: ALERT (freeze and stare) -> FLEE -> LOOK_BACK.
 * Players holding wheat and not sprinting or riding can tempt them.
 */
public class LlamaCautiousTemptGoal extends Goal {
    private enum State { ALERT, FLEE, LOOK_BACK, TEMPT, DONE }

    // How far away the deer notices you
    private static final double NOTICE_SPRINT = 24.0;
    private static final double NOTICE_WALK = 16.0;
    private static final double NOTICE_SNEAK = 9.0;

    // How close you can get before it bolts
    private static final double BOLT_SPRINT = 18.0;
    private static final double BOLT_WALK = 10.0;
    private static final double BOLT_SNEAK = 5.0;

    private static final double TEMPT_DISTANCE = 10.0;
    private static final double MIN_DISTANCE = 1.5;
    private static final double SAFE_DISTANCE_MIN = 32.0;
    private static final int SAFE_DISTANCE_VARIANCE = 9;
    private static final int MIN_FLEE_TICKS = 60;
    private static final int MAX_ALERT_TICKS = 120;
    private static final double HERD_RADIUS = 14.0;

    private final Llama llama;
    private final double fleeSpeed;
    private final double approachSpeed;

    private Player threat;
    private State state = State.DONE;
    private int stateTicks;
    private int lookBackTicks;
    private int repathTicks;
    private double safeDistance;

    private Player herdThreat;
    private long herdAlarmTime = -1000L;
    private int herdDelay = -1;
    private int lastHurtStamp = 0;

    public LlamaCautiousTemptGoal(Llama llama, double fleeSpeed, double approachSpeed) {
        this.llama = llama;
        this.fleeSpeed = fleeSpeed;
        this.approachSpeed = approachSpeed;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    private boolean isWild() {
        return !llama.isTamed() && llama.getOwnerUUID() == null
                && !llama.isVehicle() && !llama.isLeashed();
    }

    private static boolean isValidThreat(Player p) {
        return p != null && p.isAlive() && !p.isCreative() && !p.isSpectator();
    }

    private static boolean isLoud(Player p) {
        return p.isSprinting() || p.isPassenger();
    }

    private static boolean isOfferingFood(Player p) {
        return !isLoud(p) && (p.getMainHandItem().is(Items.WHEAT) || p.getOffhandItem().is(Items.WHEAT));
    }

    private double noticeRange(Player p) {
        double range = isLoud(p) ? NOTICE_SPRINT : p.isCrouching() ? NOTICE_SNEAK : NOTICE_WALK;
        return llama.hasLineOfSight(p) ? range : range * 0.5;
    }

    private static double boltRange(Player p) {
        return isLoud(p) ? BOLT_SPRINT : p.isCrouching() ? BOLT_SNEAK : BOLT_WALK;
    }

    private Player newAttacker() {
        int stamp = llama.getLastHurtByMobTimestamp();
        if (stamp == lastHurtStamp) return null;
        lastHurtStamp = stamp;
        LivingEntity attacker = llama.getLastHurtByMob();
        return attacker instanceof Player p && isValidThreat(p) ? p : null;
    }

    private void alarm(Player p) {
        this.herdThreat = p;
        this.herdAlarmTime = llama.level().getGameTime();
        this.herdDelay = 3 + llama.getRandom().nextInt(13);
    }

    private void alertHerd() {
        for (Llama other : llama.level().getEntitiesOfClass(Llama.class,
                llama.getBoundingBox().inflate(HERD_RADIUS),
                l -> l != llama && l.isAlive() && !(l instanceof TraderLlama))) {
            for (WrappedGoal wrapped : ((MobAccessor) other).getGoalSelector().getAvailableGoals()) {
                if (wrapped.getGoal() instanceof LlamaCautiousTemptGoal goal
                        && goal.state != State.FLEE && goal.isWild()) {
                    goal.alarm(threat);
                }
            }
        }
    }

    @Override
    public boolean canUse() {
        if (!isWild()) return false;

        Player attacker = newAttacker();
        if (attacker != null) {
            threat = attacker;
            state = State.FLEE;
            return true;
        }

        if (isValidThreat(herdThreat) && llama.level().getGameTime() - herdAlarmTime < 40) {
            threat = herdThreat;
            state = State.ALERT;
            return true;
        }
        herdThreat = null;
        herdDelay = -1;

        Player p = llama.level().getNearestPlayer(llama.getX(), llama.getY(), llama.getZ(), NOTICE_SPRINT, true);
        if (!isValidThreat(p)) return false;

        double distance = llama.distanceTo(p);
        if (isOfferingFood(p) && distance < TEMPT_DISTANCE) {
            threat = p;
            state = State.TEMPT;
            return true;
        }
        if (distance < noticeRange(p)) {
            threat = p;
            state = State.ALERT;
            return true;
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        return state != State.DONE && isWild() && isValidThreat(threat)
                && threat.level() == llama.level();
    }

    @Override
    public void start() {
        State initial = state;
        enter(initial);
        if (initial == State.FLEE) alertHerd();
    }

    @Override
    public void stop() {
        state = State.DONE;
        threat = null;
        herdThreat = null;
        herdDelay = -1;
        llama.getNavigation().stop();
    }

    private void enter(State next) {
        state = next;
        stateTicks = 0;
        repathTicks = 0;
        llama.getNavigation().stop();
        if (next == State.FLEE) {
            safeDistance = SAFE_DISTANCE_MIN + llama.getRandom().nextInt(SAFE_DISTANCE_VARIANCE);
            herdThreat = null;
            herdDelay = -1;
        } else if (next == State.LOOK_BACK) {
            lookBackTicks = 50 + llama.getRandom().nextInt(50);
        }
    }

    private void bolt() {
        enter(State.FLEE);
        alertHerd();
    }

    @Override
    public void tick() {
        stateTicks++;

        Player attacker = newAttacker();
        if (attacker != null) {
            threat = attacker;
            if (state != State.FLEE) bolt();
        }

        double distance = llama.distanceTo(threat);

        switch (state) {
            case ALERT -> {
                look();
                if (herdDelay >= 0) {
                    if (herdDelay-- == 0) enter(State.FLEE);
                } else if (isOfferingFood(threat) && distance < TEMPT_DISTANCE) {
                    enter(State.TEMPT);
                } else if (distance < boltRange(threat) || stateTicks > MAX_ALERT_TICKS) {
                    bolt();
                } else if (distance > noticeRange(threat) + 3.0) {
                    state = State.DONE;
                }
            }
            case FLEE -> {
                if (stateTicks > MIN_FLEE_TICKS && distance > safeDistance) {
                    enter(State.LOOK_BACK);
                } else if (--repathTicks <= 0 || llama.getNavigation().isDone()) {
                    pickFleePath();
                }
            }
            case LOOK_BACK -> {
                look();
                if (distance < Math.max(boltRange(threat), 16.0) && !isOfferingFood(threat)) {
                    bolt();
                } else if (stateTicks > lookBackTicks) {
                    state = State.DONE;
                }
            }
            case TEMPT -> {
                look();
                if (!isOfferingFood(threat)) {
                    enter(State.ALERT);
                } else if (distance > TEMPT_DISTANCE + 2.0) {
                    state = State.DONE;
                } else if (distance <= MIN_DISTANCE) {
                    llama.getNavigation().stop();
                } else if (--repathTicks <= 0) {
                    repathTicks = 10;
                    llama.getNavigation().moveTo(threat, approachSpeed);
                }
            }
            case DONE -> { }
        }
    }

    private void look() {
        llama.getLookControl().setLookAt(threat, 30.0F, 30.0F);
    }

    private void pickFleePath() {
        Vec3 target = LandRandomPos.getPosAway(llama, 16, 7, threat.position());
        if (target == null) {
            // Cornered: take any way out
            target = DefaultRandomPos.getPos(llama, 10, 7);
        }
        if (target == null) {
            repathTicks = 5;
            return;
        }
        llama.getNavigation().moveTo(target.x, target.y, target.z, fleeSpeed);
        repathTicks = 20 + llama.getRandom().nextInt(20);
    }
}