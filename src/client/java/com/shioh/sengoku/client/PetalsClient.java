package com.shioh.sengoku.client;

import com.shioh.sengoku.registry.SengokuBlocks;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Block;

public class PetalsClient {
    public static void init() {
        Block[] petals = {
            SengokuBlocks.WHITE_PETALS,
            SengokuBlocks.RED_PETALS,
            SengokuBlocks.YELLOW_PETALS
        };

        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(), petals);

        ColorProviderRegistry.BLOCK.register((state, level, pos, tintIndex) -> {
            if (tintIndex == 0) return -1;
            return level != null && pos != null
                ? BiomeColors.getAverageGrassColor(level, pos)
                : GrassColor.getDefaultColor();
        }, petals);
    }
}