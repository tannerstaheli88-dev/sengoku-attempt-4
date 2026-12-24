package com.shioh.sengoku.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Mob.class)
public abstract class NoWornWeaponDropMixin {

    @WrapOperation(
            method = "dropCustomDeathLoot",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Mob;getEquipmentDropChance(Lnet/minecraft/world/entity/EquipmentSlot;)F"
            )
    )
    private float sengoku$noWornWeaponDrops(Mob mob, EquipmentSlot slot, Operation<Float> original) {
        float chance = original.call(mob, slot);

        // Above 1.0 means a guaranteed, undamaged drop (e.g. picked-up items)
        if (chance <= 1.0F
                && slot.getType() == EquipmentSlot.Type.HAND
                && mob.getItemBySlot(slot).isDamageableItem()) {
            return 0.0F;
        }

        return chance;
    }
}