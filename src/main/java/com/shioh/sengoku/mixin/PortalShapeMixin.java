package com.shioh.sengoku.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.shioh.sengoku.item.DeathlyGoheiItem;

import net.minecraft.world.level.portal.PortalShape;

@Mixin(PortalShape.class)
public abstract class PortalShapeMixin {

    @Inject(method = "createPortalBlocks", at = @At("HEAD"), cancellable = true)
    private void sengoku$onlyGoheiLightsPortals(CallbackInfo ci) {
        if (!DeathlyGoheiItem.allowPortalCreation) {
            ci.cancel();
        }
    }
}