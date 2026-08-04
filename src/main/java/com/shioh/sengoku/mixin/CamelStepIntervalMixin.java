package com.shioh.sengoku.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.camel.Camel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Vanilla's default nextStep() is "(int) moveDist + 1" — a step sound fires
 * roughly once per 1.0 unit of accumulated moveDist, regardless of how fast
 * the entity is actually moving. Camel (and AbstractHorse) never override
 * this, so a Camel-based entity with a much higher movement speed than
 * normal crosses that threshold far more often per second than a real horse
 * would, making footsteps sound rapid-fire instead of horse-like.
 *
 * This widens the interval specifically for Camel instances so the step
 * cadence stays natural even at higher speed. Tune STEP_INTERVAL_MULTIPLIER
 * to taste — 1.0 matches vanilla, higher values space steps out further.
 */
@Mixin(Entity.class)
public abstract class CamelStepIntervalMixin {

    private static final float STEP_INTERVAL_MULTIPLIER = 3.0F;

    @Inject(method = "nextStep", at = @At("HEAD"), cancellable = true)
    private void sengoku$widenCamelStepInterval(CallbackInfoReturnable<Float> cir) {
        if ((Object) this instanceof Camel) {
            Entity self = (Entity) (Object) this;
            cir.setReturnValue(((int) self.moveDist) + STEP_INTERVAL_MULTIPLIER);
        }
    }
}