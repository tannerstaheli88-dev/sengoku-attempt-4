package com.shioh.sengoku.mixin;

import net.minecraft.world.entity.projectile.SpectralArrow;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Makes spectral arrows fly much faster and farther like bullets
 */
@Mixin(SpectralArrow.class)
public class SpectralArrowVelocityMixin {

    private static final double DEFLECTION_THRESHOLD = 4.0; // If velocity drops below this, arrow was deflected
    // Realistic mode uses a near-real-life bullet multiplier; balanced mode is config-driven
    // and tuned for gameplay (avoids one-shotting everything).
    private static final double REALISTIC_GUNS_MULTIPLIER = 8.0D;
    private boolean wasDeflected = false;
    private boolean hasBoosted = false; // tickCount starts at 1 on first real tick, not 0 — use our own flag instead    
    @Inject(method = "tick", at = @At("HEAD"))
    private void increaseBulletSpeed(CallbackInfo ci) {
        SpectralArrow arrow = (SpectralArrow)(Object)this;
        AbstractArrowAccessor accessor = (AbstractArrowAccessor)arrow;

        // On the first tick, multiply the velocity to make it go much faster.
        // Note: tickCount is already 1 (not 0) by the time this HEAD injection runs,
        // so we track our own "have we boosted yet" flag instead of relying on tickCount.
        if (!hasBoosted) {
            hasBoosted = true;

            com.shioh.sengoku.config.SengokuConfig config = com.shioh.sengoku.config.SengokuConfig.getInstance();
            double multiplier = config.realisticGunsMode
                    ? REALISTIC_GUNS_MULTIPLIER
                    : config.spectralBulletMultiplier;

            // Pillagers fired via vanilla's crossbow aim math, which adds upward pitch
            // to compensate for gravity drop — but our bullets have no gravity, so that
            // compensation overshoots. If this is a Pillager's shot, recompute a level,
            // direct-aim trajectory instead of scaling vanilla's arced velocity.
            net.minecraft.world.entity.Entity owner = arrow.getOwner();
            net.minecraft.world.entity.LivingEntity ownerTarget = null;
            if (owner instanceof net.minecraft.world.entity.monster.Pillager pillagerOwner) {
                ownerTarget = pillagerOwner.getTarget();
            } else if (owner instanceof com.shioh.sengoku.entity.BanditChiefEntity chiefOwner) {
                ownerTarget = chiefOwner.getTarget();
            }

            if (ownerTarget != null) {
                double dx = ownerTarget.getX() - arrow.getX();
                double dy = (ownerTarget.getY() + ownerTarget.getBbHeight() * 0.5) - arrow.getY();
                double dz = ownerTarget.getZ() - arrow.getZ();
                double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (dist > 1.0E-4) {
                    double speed = arrow.getDeltaMovement().length() * multiplier;
                    arrow.setDeltaMovement(new Vec3(dx / dist * speed, dy / dist * speed, dz / dist * speed));
                }
            } else {
                arrow.setDeltaMovement(arrow.getDeltaMovement().scale(multiplier));
            }
            
            // Remove gravity for bullet-like trajectory
            arrow.setNoGravity(true);
            
            // Reset life counter to give it maximum range
            accessor.setLife(0);
        }
        
        // Check if arrow was deflected (by shield, etc.)
        double currentSpeed = arrow.getDeltaMovement().length();
        
        // If arrow suddenly has low velocity after being fast, it was deflected
        if (arrow.tickCount > 1 && currentSpeed < DEFLECTION_THRESHOLD && !wasDeflected && !accessor.isInGround()) {
            // Arrow was deflected! Restore gravity and boost speed
            arrow.setNoGravity(false);
            wasDeflected = true;
            
            // Restore some speed to the deflected arrow (keep it dangerous)
            if (currentSpeed > 0.01) {
                arrow.setDeltaMovement(arrow.getDeltaMovement().normalize().scale(1.5));
            }
        }
        
        // Prevent arrows from despawning while in flight, but allow stuck arrows to despawn
        if (!accessor.isInGround() && arrow.getDeltaMovement().lengthSqr() > 0.01 && !wasDeflected) {
            // Only reset life counter if arrow is actually moving and not deflected
            // This prevents stuck/floating arrows from staying forever
            accessor.setLife(0);
        }
        
        // Safety check: if arrow is not in ground and has zero velocity for too long, let it despawn
        if (!accessor.isInGround() && arrow.getDeltaMovement().lengthSqr() < 0.001 && accessor.getLife() > 100) {
            // Arrow is stuck floating with no velocity, allow it to despawn naturally
            // Don't reset the life counter so it can despawn on its own
        }
    }
}
