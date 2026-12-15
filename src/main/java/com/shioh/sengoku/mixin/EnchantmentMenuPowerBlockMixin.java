package com.shioh.sengoku.mixin;

import com.shioh.sengoku.enchant.TablePowerBonus;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.EnchantmentMenu;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnchantmentMenu.class)
public abstract class EnchantmentMenuPowerBlockMixin {

    @Shadow @Final private Container enchantSlots;
    @Shadow @Final private ContainerLevelAccess access;

    @Inject(method = "slotsChanged", at = @At("HEAD"))
    private void sengoku$stashPowerBonus(Container container, CallbackInfo ci) {
        TablePowerBonus.clear();
        if (container != this.enchantSlots) return;
        this.access.execute((level, tablePos) ->
                TablePowerBonus.set(TablePowerBonus.compute(level, tablePos)));
    }

    @Inject(method = "slotsChanged", at = @At("TAIL"))
    private void sengoku$clearPowerBonus(Container container, CallbackInfo ci) {
        TablePowerBonus.clear();
    }
}