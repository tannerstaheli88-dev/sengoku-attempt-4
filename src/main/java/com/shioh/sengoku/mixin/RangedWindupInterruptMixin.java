package com.shioh.sengoku.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BowItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * Interrupts a mob's bow/crossbow draw when it's hit by a melee attack.
 * Ranged (projectile/explosion) damage does not interrupt the windup.
 * Forces a brief "hands down" cooldown so the mob can't instantly re-draw.
 */
@Mixin(LivingEntity.class)
public class RangedWindupInterruptMixin {

    @Unique
    private static final Map<Mob, Integer> sengoku$windupLockoutTicks = new WeakHashMap<>();

    @Unique
    private static final int LOCKOUT_DURATION = 20; // 1 second of visibly lowered hands

    @Inject(method = "hurt", at = @At("HEAD"), require = 0)
    private void sengoku$interruptWindupOnMelee(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity self = (LivingEntity)(Object)this;

        if (!(self instanceof Mob mob)) return;

        // Only interrupt for direct melee hits (attacker is a living entity, not a projectile)
        boolean isMelee = source.getDirectEntity() instanceof LivingEntity
            && !(source.getDirectEntity() instanceof net.minecraft.world.entity.projectile.Projectile);
        if (!isMelee) return;

        if (mob.isUsingItem()) {
            ItemStack activeItem = mob.getUseItem();
            if (activeItem.getItem() instanceof BowItem || activeItem.getItem() instanceof CrossbowItem) {
                mob.stopUsingItem();
            }
        }

        // Lock out re-drawing for a short window regardless, so the interrupt is visible
        sengoku$windupLockoutTicks.put(mob, LOCKOUT_DURATION);
    }

    @Inject(method = "aiStep", at = @At("TAIL"), require = 0)
    private void sengoku$enforceWindupLockout(CallbackInfo ci) {
        LivingEntity self = (LivingEntity)(Object)this;
        if (!(self instanceof Mob mob)) return;

        Integer ticks = sengoku$windupLockoutTicks.get(mob);
        if (ticks == null) return;

        if (ticks > 0) {
            if (mob.isUsingItem()) {
                ItemStack activeItem = mob.getUseItem();
                if (activeItem.getItem() instanceof BowItem || activeItem.getItem() instanceof CrossbowItem) {
                    mob.stopUsingItem();
                }
            }
            sengoku$windupLockoutTicks.put(mob, ticks - 1);
        } else {
            sengoku$windupLockoutTicks.remove(mob);
        }
    }
}