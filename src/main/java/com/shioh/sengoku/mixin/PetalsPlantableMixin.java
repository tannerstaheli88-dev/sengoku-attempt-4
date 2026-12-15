package com.shioh.sengoku.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.PinkPetalsBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BushBlock.class)
public class PetalsPlantableMixin {
    @Unique
    private static final TagKey<Block> sengoku$PETALS_PLANTABLE_ON = TagKey.create(Registries.BLOCK,
        ResourceLocation.fromNamespaceAndPath("sengoku", "petals_plantable_on"));

    @Inject(method = "mayPlaceOn", at = @At("HEAD"), cancellable = true)
    private void sengoku$petalsPlantableOn(BlockState state, BlockGetter level, BlockPos pos,
                                           CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof PinkPetalsBlock && state.is(sengoku$PETALS_PLANTABLE_ON)) {
            cir.setReturnValue(true);
        }
    }
}