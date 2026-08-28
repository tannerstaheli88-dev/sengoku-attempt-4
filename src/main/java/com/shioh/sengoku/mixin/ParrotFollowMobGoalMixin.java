package com.shioh.sengoku.mixin;

import net.minecraft.world.entity.ai.goal.FollowMobGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.animal.Parrot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Parrot.class)
public abstract class ParrotFollowMobGoalMixin {

    @Redirect(
        method = "registerGoals",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/ai/goal/GoalSelector;addGoal(ILnet/minecraft/world/entity/ai/goal/Goal;)V"
        )
    )
    private void sengoku$skipFollowMobGoal(GoalSelector selector, int priority, Goal goal) {
        if (goal instanceof FollowMobGoal) {
            // Don't register it — this stops parrots from chasing
            // nearby mobs (including ones in/near water) and getting stuck.
            return;
        }
        selector.addGoal(priority, goal);
    }
}