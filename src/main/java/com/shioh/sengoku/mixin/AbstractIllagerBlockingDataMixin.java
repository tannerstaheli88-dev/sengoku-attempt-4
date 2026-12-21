package com.shioh.sengoku.mixin;

import com.shioh.sengoku.entity.SengokuBlockingPoseEntity;
import com.shioh.sengoku.entity.SengokuWindupPoseEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Gives every Mob reliable synced "blocking pose" and "windup pose" flags.
 * Windup pose has a minimum visible hold time (WINDUP_POSE_MIN_HOLD_TICKS)
 * independent of actual strike timing, since a static arm-rotation change is
 * far less perceptible than the sweep sound/particle at very short durations
 * — short windups (Ronin can roll as low as 2 ticks) were otherwise showing
 * the pose for a single frame or two, well below the threshold of notice.
 */
@Mixin(Mob.class)
public abstract class AbstractIllagerBlockingDataMixin extends LivingEntity
        implements SengokuBlockingPoseEntity, SengokuWindupPoseEntity {

    private static final int WINDUP_POSE_MIN_HOLD_TICKS = 6; // ~0.3s at 20 TPS

    private static final EntityDataAccessor<Boolean> SENGOKU_BLOCKING_POSE =
        SynchedEntityData.defineId(Mob.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SENGOKU_WINDUP_POSE =
        SynchedEntityData.defineId(Mob.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SENGOKU_WINDUP_HOLD_UNTIL =
        SynchedEntityData.defineId(Mob.class, EntityDataSerializers.INT);

    protected AbstractIllagerBlockingDataMixin(EntityType<? extends LivingEntity> type, Level level) { super(type, level); }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void sengoku$defineData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(SENGOKU_BLOCKING_POSE, false);
        builder.define(SENGOKU_WINDUP_POSE, false);
        builder.define(SENGOKU_WINDUP_HOLD_UNTIL, 0);
    }

    @Override
    public void sengoku$setBlockingPose(boolean blocking) {
        this.getEntityData().set(SENGOKU_BLOCKING_POSE, blocking);
    }

    @Override
    public boolean sengoku$isBlockingPose() {
        return this.getEntityData().get(SENGOKU_BLOCKING_POSE);
    }

    @Override
    public void sengoku$setWindupPose(boolean windingUp) {
        this.getEntityData().set(SENGOKU_WINDUP_POSE, windingUp);
        if (windingUp) {
            int holdUntil = (int) (this.level().getGameTime() + WINDUP_POSE_MIN_HOLD_TICKS);
            this.getEntityData().set(SENGOKU_WINDUP_HOLD_UNTIL, holdUntil);
        }
    }

    @Override
    public boolean sengoku$isWindupPose() {
        if (this.getEntityData().get(SENGOKU_WINDUP_POSE)) return true;
        int holdUntil = this.getEntityData().get(SENGOKU_WINDUP_HOLD_UNTIL);
        return this.level().getGameTime() < holdUntil;
    }
}