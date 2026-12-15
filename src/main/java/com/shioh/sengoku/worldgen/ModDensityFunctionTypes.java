package com.shioh.sengoku.worldgen;

import com.shioh.sengoku.sengokuFabric;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public final class ModDensityFunctionTypes {
    private ModDensityFunctionTypes() {
    }

    public static void init() {
        Registry.register(
            BuiltInRegistries.DENSITY_FUNCTION_TYPE,
            ResourceLocation.fromNamespaceAndPath(sengokuFabric.MODID, "volcano_cone"),
            VolcanoConeFunction.CODEC.codec()
        );
    }
}