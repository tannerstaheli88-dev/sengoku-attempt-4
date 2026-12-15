package com.shioh.sengoku.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.shioh.sengoku.client.render.SengokuSkyRenderer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FogType;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public abstract class SengokuSkyMixin {

    @Shadow
    private void renderEndSky(PoseStack poseStack) {}

    // End: draw the whole sky ourselves from the start of renderSky
    @Inject(method = "renderSky", at = @At("HEAD"), cancellable = true, require = 1)
    private void sengoku$endSky(Matrix4f frustumMatrix, Matrix4f projectionMatrix, float partialTick,
                                Camera camera, boolean isFoggy, Runnable skyFogSetup, CallbackInfo ci) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || level.dimension() != Level.END) return;

        ci.cancel();

        FogType fluid = camera.getFluidInCamera();
        if (fluid == FogType.LAVA || fluid == FogType.POWDER_SNOW) return;

        PoseStack poseStack = new PoseStack();
        poseStack.mulPose(frustumMatrix);

        renderEndSky(poseStack); // vanilla End static underneath
        SengokuSkyRenderer.renderEnd(frustumMatrix, level, partialTick);

        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
    }

    // Overworld: after the sunset colours, before the sun and moon
    @Inject(method = "renderSky", require = 1,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F", ordinal = 0))
    private void sengoku$overworldSky(Matrix4f frustumMatrix, Matrix4f projectionMatrix, float partialTick,
                                      Camera camera, boolean isFoggy, Runnable skyFogSetup, CallbackInfo ci) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || level.dimension() != Level.OVERWORLD) return;

        SengokuSkyRenderer.renderOverworld(frustumMatrix, level, partialTick);

        // Put back the blend mode vanilla uses for the sun and moon
        RenderSystem.blendFuncSeparate(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ONE, DestFactor.ZERO);
    }

    // Vanilla fades the sun and moon with rain, so reuse that for the boss sky
    @ModifyExpressionValue(method = "renderSky", require = 1,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F", ordinal = 0))
    private float sengoku$hideSunMoonDuringBoss(float rain) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || level.dimension() != Level.OVERWORLD) return rain;
        return Math.max(rain, SengokuSkyRenderer.bossStrength());
    }

    // Your star textures replace the vanilla stars
    @ModifyExpressionValue(method = "renderSky", require = 1,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getStarBrightness(F)F"))
    private float sengoku$hideVanillaStars(float original) {
        ClientLevel level = Minecraft.getInstance().level;
        return level != null && level.dimension() == Level.OVERWORLD ? 0.0F : original;
    }
}