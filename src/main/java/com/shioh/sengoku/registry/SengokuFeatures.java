package com.shioh.sengoku.registry;

import com.shioh.sengoku.sengokuFabric;
import com.shioh.sengoku.worldgen.feature.LargeAmethystDripstoneFeature;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.LargeDripstoneConfiguration;

public class SengokuFeatures {
    public static Feature<LargeDripstoneConfiguration> LARGE_AMETHYST_DRIPSTONE;

    public static void register() {
        LARGE_AMETHYST_DRIPSTONE = Registry.register(
            BuiltInRegistries.FEATURE,
            sengokuFabric.asId("large_amethyst_dripstone"),
            new LargeAmethystDripstoneFeature(LargeDripstoneConfiguration.CODEC)
        );
    }
}