package com.shioh.sengoku.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public abstract class FreeMaterialRepairMixin {

    @Inject(method = "onTake", at = @At("HEAD"))
    private void sengoku$freeMaterialRepair(Player player, ItemStack stack, CallbackInfo ci) {
        AnvilMenu self = (AnvilMenu) (Object) this;
        ItemStack left = self.getSlot(0).getItem();
        ItemStack right = self.getSlot(1).getItem();

        if (left.isEmpty() || right.isEmpty() || !left.isDamageableItem()) return;

        boolean sameItem = left.getItem() == right.getItem();
        boolean isEnchantedBook = right.getItem() == Items.ENCHANTED_BOOK;

        // Only refund XP when repairing with plain material (e.g. iron ingot on an iron tool).
        // Combining two of the same item (which can merge enchantments) still costs XP.
        if (!sameItem && !isEnchantedBook && !player.getAbilities().instabuild) {
            player.giveExperienceLevels(self.getCost());
        }
    }
}