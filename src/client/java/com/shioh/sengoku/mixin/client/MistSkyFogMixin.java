package com.shioh.sengoku.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import com.shioh.sengoku.config.SengokuConfig;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DimensionSpecialEffects.OverworldEffects.class)
public class MistSkyFogMixin {

    @Inject(method = "isFoggyAt", at = @At("HEAD"), cancellable = true)
    private void sengoku$mistForcesFoggySky(int x, int z, CallbackInfoReturnable<Boolean> cir) {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
    if (level != null
        && level.dimension() == Level.OVERWORLD
        && !SengokuConfig.getInstance().mistDistantHorizonsMode
        && com.shioh.sengoku.system.MistWeatherSystem.isMisty(level)) {
            cir.setReturnValue(true);
        }
    }
}