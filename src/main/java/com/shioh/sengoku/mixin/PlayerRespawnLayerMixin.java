package com.shioh.sengoku.mixin;

import com.shioh.sengoku.block.GrassBedBlock;
import com.shioh.sengoku.util.ModAttachments;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Unit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(Player.class)
public abstract class PlayerRespawnLayerMixin {

    @Unique
    private boolean sengoku$sleptInGrassBed = false;

    @Inject(method = "startSleepInBed", at = @At("HEAD"))
    private void sengoku$captureBedType(BlockPos pos, CallbackInfoReturnable<Either<Player.BedSleepingProblem, Unit>> cir) {
        ServerPlayer self = (ServerPlayer)(Object)this;
        this.sengoku$sleptInGrassBed = self.level().getBlockState(pos).getBlock() instanceof GrassBedBlock;
    }

    @Inject(method = "startSleepInBed", at = @At("RETURN"))
    private void sengoku$layerRespawn(BlockPos pos, CallbackInfoReturnable<Either<Player.BedSleepingProblem, Unit>> cir) {
        ServerPlayer self = (ServerPlayer)(Object)this;
        if (cir.getReturnValue().left().isPresent()) return;
        BlockPos respawnPos = self.getRespawnPosition();
        if (respawnPos == null) return;

        if (!this.sengoku$sleptInGrassBed) {
            GlobalPos fallback = GlobalPos.of(self.getRespawnDimension(), respawnPos);
            self.setAttached(ModAttachments.FALLBACK_SPAWN, fallback);
        }
    }
}