package com.shioh.sengoku.mixin;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Slightly widens spider (and cave spider, via inheritance) melee attack reach
 * beyond the vanilla Mob default. getAttackBoundingBox() is the actual method
 * MeleeAttackGoal's isWithinMeleeAttackRange() checks against — there is no
 * separate "range" method in this version, just an inflated AABB.
 */
@Mixin(Mob.class)
public abstract class MobAttackRangeMixin {

    // Extra reach added on top of vanilla, in blocks.
    private static final double SENGOKU_SPIDER_EXTRA_REACH = 0.5D;

    @Inject(method = "getAttackBoundingBox", at = @At("RETURN"), cancellable = true)
    private void sengoku$widenSpiderAttackRange(CallbackInfoReturnable<AABB> cir) {
        if ((Object) this instanceof Spider) {
            cir.setReturnValue(cir.getReturnValue().inflate(SENGOKU_SPIDER_EXTRA_REACH, 0.0D, SENGOKU_SPIDER_EXTRA_REACH));
        }
    }
}