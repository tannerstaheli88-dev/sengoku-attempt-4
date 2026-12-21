package com.shioh.sengoku.mixin;

import com.shioh.sengoku.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * customServerAiStep is declared on Mob, not overridden by Raider, so it doesn't
 * exist in Raider's own class bytecode - injecting @Mixin(Raider.class) against it
 * fails at class-load time ("could not find any targets"). Targeting Mob directly
 * and guarding with an instanceof check achieves the same result: this only acts
 * on Raider instances, which covers vanilla Pillager/Vindicator/Evoker/Witch/Ravager
 * as well as BanditEntity and RoninEntity (both extend AbstractIllager -> Raider).
 *
 * Behavior:
 *  - While part of an active Raid, biases pathing toward the raid center whenever
 *    the raider has no combat target, so they don't idle wherever their last goal
 *    left them.
 *  - Regardless of raid status, detects genuinely stuck raiders (tree canopies,
 *    cave dead-ends, terrain snags) and relocates them. This matters a lot for
 *    Bandit/Ronin, which spend most of their time roaming as standalone hostiles
 *    outside of any Raid object, where a raid-only check would never trigger.
 */
@Mixin(Mob.class)
public abstract class RaiderCenterFocusMixin {

    @Unique
    private BlockPos sengoku$lastPos = null;

    @Unique
    private int sengoku$stuckTicks = 0;

    @Unique
    private int sengoku$repathCooldown = 0;

    // Distance from center (in blocks) inside which we back off and let vanilla goals take over
    @Unique
    private static final double SENGOKU$ARRIVAL_RADIUS_SQR = 12.0 * 12.0;

    // How many ticks of near-zero movement before we consider the raider stuck
    @Unique
    private static final int SENGOKU$STUCK_THRESHOLD = 60;

    // true = only mini raids glow, false = every raid's members glow
    @Unique
    private static final boolean SENGOKU$GLOW_MINI_RAIDS_ONLY = false;

    // Glow turns off inside GLOW_OFF_DIST of a player and back on beyond GLOW_ON_DIST
    @Unique
    private static final double SENGOKU$GLOW_OFF_DIST = 13.0D;
    @Unique
    private static final double SENGOKU$GLOW_ON_DIST = 20.0D;
    @Unique
    private boolean sengoku$glowOn = true;

    // How many ticks between forced re-path / recovery attempts
    @Unique
    private static final int SENGOKU$REPATH_INTERVAL = 40;

    @Inject(method = "customServerAiStep", at = @At("TAIL"))
    private void sengoku$forceReturnToRaidCenter(CallbackInfo ci) {
        Mob self = (Mob) (Object) this;

        // Guard, since this now runs for every Mob - only act on Raiders
        // (covers vanilla raiders plus BanditEntity/RoninEntity via AbstractIllager).
        if (!(self instanceof Raider)) {
            return;
        }
        Raider raiderSelf = (Raider) self;

        if (self.level().isClientSide || !self.isAlive()) {
            return;
        }

        // Raid members: never patrol-cautious (it freezes them), and keep them highlighted
        Raid memberRaid = raiderSelf.getCurrentRaid();
        if (memberRaid != null && memberRaid.isActive()) {
            if (self.getTags().contains("sengoku_patrol")) {
                self.removeTag("sengoku_patrol");
            }
            boolean glowAllowed = !SENGOKU$GLOW_MINI_RAIDS_ONLY
                    || ((com.shioh.sengoku.util.MiniRaidAccess) memberRaid).sengoku$isMini();
            if (glowAllowed && self.tickCount % 10 == 0) {
                Player nearestForGlow = self.level().getNearestPlayer(self, 128.0D);
                if (nearestForGlow != null) {
                    double glowDist = self.distanceTo(nearestForGlow);
                    if (glowDist < SENGOKU$GLOW_OFF_DIST) {
                        sengoku$glowOn = false;
                    } else if (glowDist > SENGOKU$GLOW_ON_DIST) {
                        sengoku$glowOn = true;
                    } // between the two: keep whatever state it was in
                } else {
                    sengoku$glowOn = true;
                }

                if (sengoku$glowOn) {
                    self.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                            net.minecraft.world.effect.MobEffects.GLOWING, 30, 0, false, false, false));
                } else if (self.hasEffect(net.minecraft.world.effect.MobEffects.GLOWING)) {
                    self.removeEffect(net.minecraft.world.effect.MobEffects.GLOWING);
                }
            }
        }

        // If actively fighting, don't interfere - combat goals take priority
        if (self.getTarget() != null) {
            sengoku$stuckTicks = 0;
            return;
        }

        // Bandit/Ronin that are part of an active raid (including wandering patrols that joined it)
        // must take part: drop patrol behavior and hunt the nearest player instead of idling.
        Raid joinedRaid = raiderSelf.getCurrentRaid();
        if (joinedRaid != null && joinedRaid.isActive()
                && (self.getType() == ModEntities.BANDIT || self.getType() == ModEntities.RONIN
                    || com.shioh.sengoku.util.RaidArmy.isClanType(self.getType()))) {
            if (self.getTags().contains("sengoku_patrol")) {
                self.removeTag("sengoku_patrol"); // otherwise PatrolCautiousEngagementGoal holds them back
            }
            if (self.tickCount % 20 == 0 && self.level() instanceof ServerLevel huntLevel) {
                Player prey = huntLevel.getNearestPlayer(
                        self.getX(), self.getY(), self.getZ(), 96.0D, EntitySelector.NO_CREATIVE_OR_SPECTATOR);
                if (prey != null) {
                    self.setTarget(prey);
                    sengoku$stuckTicks = 0;
                    return;
                }
            }
        }

        // Raid center is only a valid objective while actively participating in a raid.
        // Bandit/Ronin roam as standalone hostiles most of the time, so this will
        // frequently be null here - stuck-recovery below still applies regardless.
        Raid raid = raiderSelf.getCurrentRaid();
        BlockPos center = raid != null ? raid.getCenter() : null;
        BlockPos current = self.blockPosition();

        if (center != null) {
            double distSqr = current.distSqr(center);

            // Close enough to the village - let normal raid goals (patrol, interact, etc.) handle it
            if (distSqr < SENGOKU$ARRIVAL_RADIUS_SQR) {
                sengoku$stuckTicks = 0;
                sengoku$lastPos = current;
                return;
            }
        }

        // Track movement to detect stuck states - runs regardless of raid status
        if (sengoku$lastPos != null && current.distSqr(sengoku$lastPos) < 4.0) {
            sengoku$stuckTicks++;
        } else {
            sengoku$stuckTicks = 0;
        }
        sengoku$lastPos = current;

        if (sengoku$repathCooldown > 0) {
            sengoku$repathCooldown--;
            return;
        }

        if (center != null) {
            // In a raid - actively bias pathing toward the center
            boolean navigationIdle = self.getNavigation().isDone();

            if (navigationIdle || sengoku$stuckTicks >= SENGOKU$STUCK_THRESHOLD) {
                boolean pathed = self.getNavigation().moveTo(
                        center.getX() + 0.5, center.getY(), center.getZ() + 0.5, 1.0D);

                // Pathfinding failed outright, or they've been stuck for a while despite
                // repeated attempts - treat as a genuine snag and relocate them.
                if (!pathed || sengoku$stuckTicks >= SENGOKU$STUCK_THRESHOLD * 2) {
                    sengoku$recoverStuckRaider(self, center);
                    sengoku$stuckTicks = 0;
                }

                sengoku$repathCooldown = SENGOKU$REPATH_INTERVAL;
            }
        }
        // No raid: do nothing. A mob standing still is idle, not stuck, so never teleport it.
    }

    /**
     * Relocates a raider that appears to be genuinely stuck. Distinguishes between
     * being perched above the true ground (tree canopy) and being wedged in terrain,
     * and picks a safe nearby point to drop them at. When center is null (no active
     * raid), picks a random horizontal direction instead of biasing toward a target.
     */
    @Unique
    private void sengoku$recoverStuckRaider(Mob self, BlockPos center) {
        if (!(self.level() instanceof ServerLevel level)) {
            return;
        }

        BlockPos pos = self.blockPosition();
        BlockPos groundBelow = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos);

        // Perched well above true ground - likely landed in/on a tree canopy
        if (pos.getY() - groundBelow.getY() > 3) {
            self.teleportTo(groundBelow.getX() + 0.5, groundBelow.getY(), groundBelow.getZ() + 0.5);
            return;
        }

        // Otherwise assume they're wedged in terrain (cave dead-end, fence maze, etc.)
        // Nudge them a short distance - toward the raid center if we have one,
        // otherwise in a random horizontal direction.
        Vec3 dir;
        if (center != null) {
            dir = new Vec3(center.getX() - pos.getX(), 0, center.getZ() - pos.getZ());
            if (dir.lengthSqr() < 1.0E-4) {
                return;
            }
            dir = dir.normalize();
        } else {
            double angle = self.getRandom().nextDouble() * Math.PI * 2.0;
            dir = new Vec3(Math.cos(angle), 0, Math.sin(angle));
        }

        BlockPos nudgeTarget = pos.offset((int) Math.round(dir.x * 6), 0, (int) Math.round(dir.z * 6));
        BlockPos nudgeGround = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, nudgeTarget);

        // Only relocate if the landing spot looks safe (solid footing below, open space at feet)
        boolean solidFooting = level.getBlockState(nudgeGround.below()).isSolidRender(level, nudgeGround.below());
        boolean openAtFeet = level.getBlockState(nudgeGround).isAir();

        if (solidFooting && openAtFeet) {
            self.teleportTo(nudgeGround.getX() + 0.5, nudgeGround.getY(), nudgeGround.getZ() + 0.5);
        }
    }
}