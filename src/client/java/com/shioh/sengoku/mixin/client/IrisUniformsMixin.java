package com.shioh.sengoku.mixin.client;

import com.shioh.sengoku.client.SengokuShaderState;
import net.irisshaders.iris.gl.uniform.FloatSupplier;
import net.irisshaders.iris.gl.uniform.UniformHolder;
import net.irisshaders.iris.gl.uniform.UniformUpdateFrequency;
import net.irisshaders.iris.shaderpack.properties.PackDirectives;
import net.irisshaders.iris.uniforms.FrameUpdateNotifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "net.irisshaders.iris.uniforms.CommonUniforms", remap = false)
public class IrisUniformsMixin {

    @Inject(method = "generalCommonUniforms", at = @At("TAIL"), remap = false, require = 0)
    private static void sengoku$addUniforms(UniformHolder uniforms, FrameUpdateNotifier notifier,
                                            PackDirectives directives, CallbackInfo ci) {
        uniforms.uniform1f(UniformUpdateFrequency.PER_FRAME, "sgMist",
            (FloatSupplier) SengokuShaderState::mist);
        uniforms.uniform1f(UniformUpdateFrequency.PER_FRAME, "sgWither",
            (FloatSupplier) SengokuShaderState::wither);
    }
}