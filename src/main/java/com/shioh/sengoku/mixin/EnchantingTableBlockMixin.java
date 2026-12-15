package com.shioh.sengoku.mixin;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EnchantingTableBlock;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantingTableBlock.class)
public abstract class EnchantingTableBlockMixin {

    // Vanilla: ring 2 only, y 0..1
    @Unique private static final int SENGOKU_MIN_RING = 1;
    @Unique private static final int SENGOKU_MAX_RING = 2;
    @Unique private static final int SENGOKU_MAX_Y = 2;

    @Shadow @Final @Mutable
    public static List<BlockPos> BOOKSHELF_OFFSETS;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void sengoku$expandBookshelfOffsets(CallbackInfo ci) {
        List<BlockPos> offsets = new ArrayList<>();
        for (int y = 0; y <= SENGOKU_MAX_Y; y++) {
            for (int x = -SENGOKU_MAX_RING; x <= SENGOKU_MAX_RING; x++) {
                for (int z = -SENGOKU_MAX_RING; z <= SENGOKU_MAX_RING; z++) {
                    int ring = Math.max(Math.abs(x), Math.abs(z));
                    if (ring >= SENGOKU_MIN_RING && ring <= SENGOKU_MAX_RING) {
                        offsets.add(new BlockPos(x, y, z));
                    }
                }
            }
        }
        BOOKSHELF_OFFSETS = List.copyOf(offsets);
    }

    // Vanilla checks the block halfway between table and shelf for air. For
    // adjacent shelves that midpoint is the table itself, so it would always fail.
    @Inject(method = "isValidBookShelf", at = @At("HEAD"), cancellable = true)
    private static void sengoku$allowAdjacentShelves(Level level, BlockPos tablePos, BlockPos offset,
                                                      CallbackInfoReturnable<Boolean> cir) {
        if (Math.abs(offset.getX()) <= 1 && Math.abs(offset.getZ()) <= 1) {
            cir.setReturnValue(level.getBlockState(tablePos.offset(offset))
                    .is(BlockTags.ENCHANTMENT_POWER_PROVIDER));
        }
    }
}