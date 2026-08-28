package com.shioh.sengoku.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class FireflyBiomeTags {

    public static final TagKey<Biome> FIREFLY = TagKey.create(
            Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath("shioh", "collections/firefly")
    );
}