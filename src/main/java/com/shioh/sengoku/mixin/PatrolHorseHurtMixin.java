package com.shioh.sengoku.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractHorse.class)
public abstract class PatrolHorseHurtMixin {

    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void sengoku$blockPlayerDamageToMobRiddenHorse(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        AbstractHorse self = (AbstractHorse) (Object) this;

        Entity attacker = source.getEntity();
        Entity controller = self.getControllingPassenger();

        if (attacker instanceof Player && controller instanceof Mob && !(controller instanceof Player)) {
            cir.setReturnValue(false);
        }
    }
}