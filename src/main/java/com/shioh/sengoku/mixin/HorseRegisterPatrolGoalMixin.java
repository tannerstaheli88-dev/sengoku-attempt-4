package com.shioh.sengoku.mixin;

import com.shioh.sengoku.entity.ai.HorsePatrolFollowGoal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractHorse.class)
public abstract class HorseRegisterPatrolGoalMixin {

    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void sengoku$registerPatrolFollowGoal(CallbackInfo ci) {
        AbstractHorse self = (AbstractHorse) (Object) this;
        MobAccessor accessor = (MobAccessor) self;
        accessor.getGoalSelector().addGoal(0, new HorsePatrolFollowGoal(self, 0.7));
    }
}