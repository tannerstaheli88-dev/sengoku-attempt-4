package com.shioh.sengoku.mixin;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.RangedCrossbowAttackGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Pillager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RangedCrossbowAttackGoal.class)
public abstract class RangedCrossbowAttackGoalMixin {

    // Vanilla pillagers construct this goal with ~15.0F attack radius (attackRadiusSqr = 225).
    // We override it post-construction so pillagers hold much further back before shooting.
    private static final float SENGOKU_PILLAGER_ATTACK_RADIUS = 24.0F;
    // Max degrees the body can rotate per tick when standing still and aiming.
    private static final float BODY_TURN_SPEED = 12.0F;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void sengoku$widenPillagerRange(CallbackInfo ci) {
        RangedCrossbowAttackGoalAccessor self = (RangedCrossbowAttackGoalAccessor) this;
        Monster mobObj = self.sengoku$getMob();
        if (mobObj instanceof Pillager) {
            float radius = SENGOKU_PILLAGER_ATTACK_RADIUS;
            self.sengoku$setAttackRadiusSqr(radius * radius);
        }
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void sengoku$forceFaceTarget(CallbackInfo ci) {
        RangedCrossbowAttackGoalAccessor self = (RangedCrossbowAttackGoalAccessor) this;
        Monster mobObj = self.sengoku$getMob();
        if (!(mobObj instanceof Pillager)) {
            return;
        }

        LivingEntity target = mobObj.getTarget();
        if (target == null) {
            return;
        }

        // lookControl only turns the head; body rotation normally comes from movement.
        // Since a widened attack radius means pillagers often stand still while shooting,
        // force the body to track the target directly so shots actually aim correctly.
        double dx = target.getX() - mobObj.getX();
        double dz = target.getZ() - mobObj.getZ();
        float desiredYaw = (float) (Mth.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0F;

        float currentYaw = mobObj.getYRot();
        float delta = Mth.wrapDegrees(desiredYaw - currentYaw);
        float clampedDelta = Mth.clamp(delta, -BODY_TURN_SPEED, BODY_TURN_SPEED);
        float newYaw = currentYaw + clampedDelta;

        mobObj.setYRot(newYaw);
        mobObj.yBodyRot = newYaw;
        mobObj.yHeadRot = newYaw;
    }
}