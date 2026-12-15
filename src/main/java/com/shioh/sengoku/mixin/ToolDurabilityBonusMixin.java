package com.shioh.sengoku.mixin;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ToolDurabilityBonusMixin {

    // Flat durability multipliers per tier. Change as desired.
    private static float multiplierFor(Tier tier) {
        if (tier == Tiers.WOOD) return 1.0f;
        if (tier == Tiers.STONE) return 1.0f;
        if (tier == Tiers.IRON) return 2.0f;
        if (tier == Tiers.GOLD) return 1.0f;
        if (tier == Tiers.DIAMOND) return 1.0f;
        if (tier == Tiers.NETHERITE) return 1.0f;
        return 1.0f;
    }

    @Inject(method = "getMaxDamage", at = @At("RETURN"), cancellable = true)
    private void sengoku$boostDurability(CallbackInfoReturnable<Integer> cir) {
        Integer original = cir.getReturnValue();
        if (original == null || original <= 0) return;

        ItemStack stack = (ItemStack) (Object) this;
        Item item = stack.getItem();
        if (!(item instanceof TieredItem tiered)) return;

        float multiplier = multiplierFor(tiered.getTier());
        if (multiplier == 1.0f) return;

        int boosted = Math.max(1, Math.round(original * multiplier));
        cir.setReturnValue(boosted);
    }
}