package com.shioh.sengoku.mixin;

import com.shioh.sengoku.enchant.TablePowerBonus;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(EnchantmentHelper.class)
public abstract class EnchantmentHelperPowerBonusMixin {

    // Params are (RandomSource, int enchantNum, int power, ItemStack): power is the 2nd int (ordinal 1).
    // Vanilla clamps power to 15 inside this method, after we add, so the 30-level max is unchanged.
    @ModifyVariable(method = "getEnchantmentCost", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private static int sengoku$addTagPower(int power) {
        return power + TablePowerBonus.get();
    }
}