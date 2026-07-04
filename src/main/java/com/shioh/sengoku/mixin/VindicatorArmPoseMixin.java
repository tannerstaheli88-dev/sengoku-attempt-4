package com.shioh.sengoku.mixin;

import com.shioh.sengoku.entity.ai.WeaponBlockGoal;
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
        Vindicator self = (Vindicator) (Object) this;
        boolean blocking = false;
        try {
            java.lang.reflect.Method m = self.getClass().getMethod("sengoku$isWeaponBlocking");
            Object o = m.invoke(self);
            if (o instanceof Boolean && (Boolean) o) blocking = true;
        } catch (Throwable ignored) {}
        if (!blocking) {
            try { blocking = WeaponBlockGoal.isCurrentlyBlocking(self); } catch (Throwable ignored) {}
        }
        if (blocking) {
            cir.setReturnValue(AbstractIllager.IllagerArmPose.ATTACKING);
        }
    }
}