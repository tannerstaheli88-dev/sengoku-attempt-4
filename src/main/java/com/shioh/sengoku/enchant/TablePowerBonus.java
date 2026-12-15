package com.shioh.sengoku.enchant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EnchantingTableBlock;

public final class TablePowerBonus {
    /** How many bookshelves' worth of power each tagged block provides (vanilla shelf = 1). */
    public static final int POWER_PER_BLOCK = 2;

    public static final TagKey<Block> POWER_PROVIDER = TagKey.create(
            Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath("sengoku", "sengoku_enchantment_power_provider"));

    private static final ThreadLocal<Integer> EXTRA = ThreadLocal.withInitial(() -> 0);

    private TablePowerBonus() {}

    public static int get() { return EXTRA.get(); }
    public static void set(int value) { EXTRA.set(value); }
    public static void clear() { EXTRA.set(0); }

    /** Total power contributed by tagged blocks around the table. Same layout and air-gap rule as shelves. */
    public static int compute(Level level, BlockPos tablePos) {
        int total = 0;
        for (BlockPos offset : EnchantingTableBlock.BOOKSHELF_OFFSETS) {
            if (!level.getBlockState(tablePos.offset(offset)).is(POWER_PROVIDER)) continue;

            boolean adjacent = Math.abs(offset.getX()) <= 1 && Math.abs(offset.getZ()) <= 1;
            if (adjacent || level.getBlockState(tablePos.offset(
                    offset.getX() / 2, offset.getY(), offset.getZ() / 2))
                    .is(BlockTags.ENCHANTMENT_POWER_TRANSMITTER)) {
                total += POWER_PER_BLOCK;
            }
        }
        return total;
    }
}