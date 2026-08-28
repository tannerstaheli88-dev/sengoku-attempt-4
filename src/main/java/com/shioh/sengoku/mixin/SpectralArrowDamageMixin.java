package com.shioh.sengoku.mixin;

import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.SpectralArrow;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Scales hit damage for spectral "bullet" arrows independently of their speed boost.
 * onHitEntity() reads the private `baseDamage` field directly (this.baseDamage) rather
 * than calling getBaseDamage(), so a getter-based @Inject never fires during real combat.
 * We intercept the local variable `d` right after it's assigned from that field instead.
 */
@Mixin(AbstractArrow.class)
public abstract class SpectralArrowDamageMixin {

    @ModifyVariable(method = "onHitEntity", at = @At("STORE"), ordinal = 0)
    private double sengoku$scaleSpectralDamage(double d) {
        if (!((Object) this instanceof SpectralArrow)) {
            return d;
        }
        com.shioh.sengoku.config.SengokuConfig config = com.shioh.sengoku.config.SengokuConfig.getInstance();
        return d * config.spectralBulletDamageMultiplier;
    }
}