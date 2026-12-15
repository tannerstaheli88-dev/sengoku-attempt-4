package com.shioh.sengoku.mixin.client;

import com.shioh.sengoku.client.render.SengokuSkyRenderer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FogType;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Replaces the sky with the mist skybox during mist weather
 */
@Mixin(LevelRenderer.class)
public class MistWeatherSkyMixin {

    @Inject(method = "renderSky", at = @At("HEAD"), cancellable = true)
    private void sengoku$renderMistSky(Matrix4f frustumMatrix, Matrix4f projectionMatrix, float partialTick,
                                       Camera camera, boolean isFoggy, Runnable skyFogSetup, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null
                || mc.level.dimension() != Level.OVERWORLD
                || !com.shioh.sengoku.system.MistWeatherSystem.isMisty(mc.level)) {
            return;
        }

        ci.cancel();

        // No sky while the camera is in water, lava or powder snow
        if (camera.getFluidInCamera() == FogType.NONE) {
            SengokuSkyRenderer.renderMist(frustumMatrix, mc.level, partialTick);
        }
    }
}