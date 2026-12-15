package com.shioh.sengoku.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.shioh.sengoku.item.DeathlyGoheiItem;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

@Mixin(FlintAndSteelItem.class)
public abstract class FlintAndSteelItemMixin {

    @Inject(method = "useOn", at = @At("HEAD"), cancellable = true)
    private void sengoku$portalNeedsGohei(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        Level level = context.getLevel();
        BlockPos target = context.getClickedPos().relative(context.getClickedFace());

        if (DeathlyGoheiItem.findPortal(level, target).isPresent()) {
            Player player = context.getPlayer();
            if (player != null && !level.isClientSide()) {
                player.displayClientMessage(Component.translatable("message.sengoku.portal_needs_gohei"), true);
            }
            cir.setReturnValue(InteractionResult.FAIL);
        }
    }
}