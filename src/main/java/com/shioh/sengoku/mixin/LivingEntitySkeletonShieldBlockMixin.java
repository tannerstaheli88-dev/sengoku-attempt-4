package com.shioh.sengoku.mixin;

import com.shioh.sengoku.entity.ai.SkeletonShieldBlockGoal;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Global hurt hook: if a skeleton is blocking with a shield, cancel the damage entirely
 * (same pattern as LivingEntityVindicatorParryMixin) so the hurt animation/sound never
 * plays, and route the hit through the posture system with vanilla-only feedback.
 */
@Mixin(LivingEntity.class)
public abstract class LivingEntitySkeletonShieldBlockMixin {
    private static final int SKELETON_SHIELD_POSTURE_DAMAGE = 4;

    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void sengoku$skeletonShieldBlock(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (!(self instanceof AbstractSkeleton skeleton)) return;
        if (!SkeletonShieldBlockGoal.isCurrentlyBlocking(skeleton)) return;

        Entity attackerE = source.getEntity();
        LivingEntity attacker = attackerE instanceof LivingEntity ? (LivingEntity) attackerE : null;

        try {
            SkeletonShieldBlockGoal.onSuccessfulShieldBlock(skeleton, attacker, SKELETON_SHIELD_POSTURE_DAMAGE);
        } catch (Throwable ignored) {}

        cir.setReturnValue(false);
    }
}