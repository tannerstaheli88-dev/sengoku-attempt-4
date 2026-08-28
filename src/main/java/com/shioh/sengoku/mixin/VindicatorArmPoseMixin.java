package com.shioh.sengoku.mixin;

import com.shioh.sengoku.entity.SengokuBlockingPoseEntity;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.Vindicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Vindicator.class)
public abstract class VindicatorArmPoseMixin {

    @Inject(method = "getArmPose", at = @At("HEAD"), cancellable = true)
    private void sengoku$blockingArmPose(CallbackInfoReturnable<AbstractIllager.IllagerArmPose> cir) {
        if ((Object) this instanceof SengokuBlockingPoseEntity blockable && blockable.sengoku$isBlockingPose()) {
            cir.setReturnValue(AbstractIllager.IllagerArmPose.ATTACKING);
        }
    }
}