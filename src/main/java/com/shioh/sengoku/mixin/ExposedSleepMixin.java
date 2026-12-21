package com.shioh.sengoku.mixin;

import com.mojang.datafixers.util.Either;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public abstract class ExposedSleepMixin {

    // Columns sampled around the bed: (2 * RADIUS + 1)^2 total (25 for radius 2)
    @Unique private static final int SENGOKU_CHECK_RADIUS = 2;
    // Sleeping is blocked if MORE than this many sampled columns see the sky
    @Unique private static final int SENGOKU_MAX_EXPOSED_COLUMNS = 6;

    @Inject(method = "startSleepInBed", at = @At("HEAD"), cancellable = true)
    private void sengoku$blockExposedSleep(BlockPos bedPos,
            CallbackInfoReturnable<Either<Player.BedSleepingProblem, Unit>> cir) {
        ServerPlayer self = (ServerPlayer) (Object) this;
        ServerLevel level = self.serverLevel();

        if (!level.dimensionType().hasSkyLight()) {
            return;
        }

        int exposed = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int dx = -SENGOKU_CHECK_RADIUS; dx <= SENGOKU_CHECK_RADIUS; dx++) {
            for (int dz = -SENGOKU_CHECK_RADIUS; dz <= SENGOKU_CHECK_RADIUS; dz++) {
                pos.set(bedPos.getX() + dx, bedPos.getY() + 1, bedPos.getZ() + dz);
                if (level.canSeeSky(pos)) {
                    exposed++;
                }
            }
        }

        if (exposed > SENGOKU_MAX_EXPOSED_COLUMNS) {
            self.displayClientMessage(
                    Component.translatable("message.sengoku.too_exposed_to_sleep"), true);
            // OTHER_PROBLEM has a null message, so vanilla won't overwrite ours
            cir.setReturnValue(Either.left(Player.BedSleepingProblem.OTHER_PROBLEM));
        }
    }
}