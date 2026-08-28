package com.shioh.sengoku.mixin;

import net.minecraft.world.level.levelgen.SurfaceSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SurfaceSystem.class)
public class SurfaceSystemMixin {
    @Inject(method = "frozenOceanExtension", at = @At("HEAD"), cancellable = true)
    private void sengoku$disableIcebergExtension(int minSurfaceLevel, net.minecraft.world.level.biome.Biome biome,
            net.minecraft.world.level.chunk.BlockColumn blockColumn, net.minecraft.core.BlockPos.MutableBlockPos topWaterPos,
            int x, int z, int height, CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "erodedBadlandsExtension", at = @At("HEAD"), cancellable = true)
    private void sengoku$disableErodedBadlandsPillars(net.minecraft.world.level.chunk.BlockColumn blockColumn,
            int x, int z, int height, net.minecraft.world.level.LevelHeightAccessor heightAccessor, CallbackInfo ci) {
        ci.cancel();
    }
}