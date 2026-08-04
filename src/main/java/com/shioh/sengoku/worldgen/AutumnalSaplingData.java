package com.shioh.sengoku.worldgen;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;

public final class AutumnalSaplingData {

    // single-sapling growth, gated behind the autumnal biome tag
    public static final Map<Block, ResourceLocation> AUTUMNAL_OVERRIDES = Map.of(
        Blocks.OAK_SAPLING, ResourceLocation.parse("sengoku:autumnal_oak"),
        Blocks.BIRCH_SAPLING, ResourceLocation.parse("sengoku:autumnal_birch"),
        Blocks.SPRUCE_SAPLING, ResourceLocation.parse("sengoku:autumnal_spruce"),
        Blocks.ACACIA_SAPLING, ResourceLocation.parse("sengoku:autumnal_keyaki"),
        Blocks.JUNGLE_SAPLING, ResourceLocation.parse("sengoku:autumnal_kiso"),
        Blocks.DARK_OAK_SAPLING, ResourceLocation.parse("sengoku:autumnal_dark_cedar")
    );

    // 2x2 sapling cluster growth, gated behind the autumnal biome tag
    public static final Map<Block, ResourceLocation> AUTUMNAL_MEGA_OVERRIDES = Map.of(
        Blocks.JUNGLE_SAPLING, ResourceLocation.parse("sengoku:autumnal_mega_kiso"),
        Blocks.SPRUCE_SAPLING, ResourceLocation.parse("sengoku:autumnal_mega_pine"),
        Blocks.DARK_OAK_SAPLING, ResourceLocation.parse("sengoku:autumnal_mega_dark_cedar")
    );

    // single-sapling growth that applies everywhere, no biome tag check
    public static final Map<Block, ResourceLocation> GLOBAL_OVERRIDES = Map.of(
        Blocks.DARK_OAK_SAPLING, ResourceLocation.parse("sengoku:dark_cedar")
    );

    private AutumnalSaplingData() {}
}