package com.shioh.sengoku.mixin;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds a server->client synced "weapon blocking" flag to every Mob.
 * WeaponBlockGoal already reflectively calls sengoku$setWeaponBlocking/isWeaponBlocking;
 * this mixin is what actually backs those calls, since Mob#getTarget() is server-only
 * and unusable for client-side rendering checks (setupAnim/render run on the client entity,
 * which never has target synced).
 */
@Mixin(Mob.class)
public abstract class MobWeaponBlockingMixin {

    @Unique
    private static final EntityDataAccessor<Boolean> sengoku$WEAPON_BLOCKING =
            SynchedEntityData.defineId(Mob.class, EntityDataSerializers.BOOLEAN);

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void sengoku$defineWeaponBlocking(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(sengoku$WEAPON_BLOCKING, false);
    }

    @Unique
    public boolean sengoku$isWeaponBlocking() {
        return ((Mob) (Object) this).getEntityData().get(sengoku$WEAPON_BLOCKING);
    }

    @Unique
    public void sengoku$setWeaponBlocking(boolean value) {
        ((Mob) (Object) this).getEntityData().set(sengoku$WEAPON_BLOCKING, value);
    }
}