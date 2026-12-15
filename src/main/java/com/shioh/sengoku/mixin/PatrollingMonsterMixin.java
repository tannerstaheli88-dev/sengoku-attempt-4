package com.shioh.sengoku.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PatrollingMonster.class)
public abstract class PatrollingMonsterMixin {

    @Shadow
    private BlockPos patrolTarget;

    @Shadow
    private boolean patrolling;

    private static final int SENGOKU_MAX_REROLLS = 12;

    @Inject(method = "findPatrolTarget", at = @At("HEAD"), cancellable = true)
    private void sengoku$avoidWaterPatrolTarget(CallbackInfo ci) {
        PatrollingMonster self = (PatrollingMonster) (Object) this;

        BlockPos chosen = null;
        BlockPos lastCandidate = null;

        for (int attempt = 0; attempt < SENGOKU_MAX_REROLLS; attempt++) {
            BlockPos candidate = self.blockPosition().offset(
                -500 + self.getRandom().nextInt(1000),
                0,
                -500 + self.getRandom().nextInt(1000)
            );
            lastCandidate = candidate;

            BlockPos surfacePos = self.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, candidate);
            FluidState fluidAtSurface = self.level().getFluidState(surfacePos);
            FluidState fluidBelowSurface = self.level().getFluidState(surfacePos.below());

            // Reject if the resolved surface position is water (ocean/lake floor under the heightmap top)
            if (fluidAtSurface.isEmpty() && fluidBelowSurface.isEmpty()) {
                chosen = candidate;
                break;
            }
        }

        // If every reroll landed on water (e.g. entity is deep in an ocean biome), fall back
        // to the last rolled candidate rather than leaving patrolTarget null.
        this.patrolTarget = chosen != null ? chosen : lastCandidate;
        this.patrolling = true;
        ci.cancel();
    }
}