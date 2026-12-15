package com.shioh.sengoku.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.shioh.sengoku.registry.ModEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "com.seibel.distanthorizons.common.commonMixins.MixinVanillaFogCommon", remap = false)
public class DistantHorizonsMistFogMixin {

    @ModifyExpressionValue(
        method = "NEW_METHOD_NAME_FROM_JAVAP",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z",
            remap = true
        ),
        require = 0
    )
    private static boolean sengoku$alsoTriggerOnMist(boolean original, Entity entity) {
        if (original) return true;
        return entity instanceof LivingEntity living && living.hasEffect(ModEffects.MIST);
    }
}