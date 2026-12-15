package com.shioh.sengoku.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.portal.PortalShape;

@Mixin(BaseFireBlock.class)
public abstract class BaseFireBlockMixin {

    @WrapOperation(
        method = "onPlace",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/portal/PortalShape;findEmptyPortalShape(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction$Axis;)Ljava/util/Optional;")
    )
    private Optional<PortalShape> sengoku$noFirePortalOnPlace(LevelAccessor level, BlockPos pos, Direction.Axis axis,
                                                              Operation<Optional<PortalShape>> original) {
        return Optional.empty();
    }

    @WrapOperation(
        method = "isPortal",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/portal/PortalShape;findEmptyPortalShape(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction$Axis;)Ljava/util/Optional;")
    )
    private static Optional<PortalShape> sengoku$noFirePortalCheck(LevelAccessor level, BlockPos pos, Direction.Axis axis,
                                                                   Operation<Optional<PortalShape>> original) {
        return Optional.empty();
    }
}