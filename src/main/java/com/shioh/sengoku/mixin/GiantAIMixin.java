package com.shioh.sengoku.mixin;

import com.shioh.sengoku.entity.ai.GiantSummonMinionsGoal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Giant;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

@Mixin(Giant.class)
public class GiantAIMixin {

    // Applied to the Giant's default attributes instead of mutating each instance.
    @Inject(method = "createAttributes", at = @At("RETURN"))
    private static void sengoku$buffAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        cir.getReturnValue()
            .add(Attributes.ATTACK_DAMAGE, 13.0D)
            .add(Attributes.ATTACK_KNOCKBACK, 6.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.35D)
            .add(Attributes.FOLLOW_RANGE, 60.0D) // extended aggro range
            .add(Attributes.STEP_HEIGHT, 2.0D); // default 0.6; lets the Giant climb terrain
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void addBuffedAI(EntityType<? extends Giant> entityType, net.minecraft.world.level.Level world, CallbackInfo ci) {
        Giant giant = (Giant) (Object) this;
        MobAccessor accessor = (MobAccessor) giant;

        // Clear default AI goals
        accessor.getGoalSelector().getAvailableGoals().clear();
        accessor.getTargetSelector().getAvailableGoals().clear();

        // Combat + chasing AI
        accessor.getGoalSelector().addGoal(1, new com.shioh.sengoku.entity.ai.GiantMeleeAttackGoal(giant, 1.2D, false));
        accessor.getGoalSelector().addGoal(2, new GiantSummonMinionsGoal(giant)); // summons skeletons when it can't reach the player
        accessor.getGoalSelector().addGoal(3, new WaterAvoidingRandomStrollGoal(giant, 1.0D));
        accessor.getGoalSelector().addGoal(4, new LookAtPlayerGoal(giant, Player.class, 8.0F));
        accessor.getGoalSelector().addGoal(5, new RandomLookAroundGoal(giant));

        // Targeting
        // Only target players who are in survival/adventure (not creative/spectator)
        accessor.getTargetSelector().addGoal(1, new NearestAttackableTargetGoal<>(giant, Player.class, 10, true, false,
            (entity) -> {
                if (!(entity instanceof Player)) return false;
                Player p = (Player) entity;
                return !p.isSpectator() && !p.isCreative();
            }
        ));
        accessor.getTargetSelector().addGoal(2, new HurtByTargetGoal(giant));


    }
}
