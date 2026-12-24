package com.shioh.sengoku.bounty;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.network.Filterable;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Where a target was last seen: a biome, a structure, or both. */
public record BountyLead(Optional<ResourceLocation> biome, Optional<ResourceLocation> structure) {

    public static final Codec<BountyLead> CODEC = RecordCodecBuilder.create(i -> i.group(
            ResourceLocation.CODEC.optionalFieldOf("biome").forGetter(BountyLead::biome),
            ResourceLocation.CODEC.optionalFieldOf("structure").forGetter(BountyLead::structure)
    ).apply(i, BountyLead::new));

    /** Seeded by the contract, so the preview and the accepted lead always match. */
    public static BountyLead roll(ServerLevel level, BountyTarget target) {
        RandomSource random = RandomSource.create(target.contract().getLeastSignificantBits());
        ResourceLocation tag = ResourceLocation.fromNamespaceAndPath("sengoku", "bounty/" + target.typeName());
        TagKey<Biome> BIOMES = TagKey.create(Registries.BIOME, tag);
        TagKey<Structure> STRUCTURES = TagKey.create(Registries.STRUCTURE, tag);
        List<Holder<Biome>> biomes = new ArrayList<>();
        level.registryAccess().registryOrThrow(Registries.BIOME).getTag(BIOMES)
                .ifPresent(set -> set.forEach(biomes::add));
        List<Holder.Reference<Structure>> structures = new ArrayList<>();
        level.registryAccess().registryOrThrow(Registries.STRUCTURE).getTag(STRUCTURES)
                .ifPresent(set -> set.forEach(h -> structures.add((Holder.Reference<Structure>) h)));

        int type = random.nextInt(2); // 0 = biome, 1 = structure
        if (structures.isEmpty()) type = 0;
        else if (biomes.isEmpty()) type = 1;

        if (type == 0) {
            if (biomes.isEmpty()) return new BountyLead(Optional.empty(), Optional.empty());
            return new BountyLead(Optional.of(id(biomes.get(random.nextInt(biomes.size())))), Optional.empty());
        }

        Holder.Reference<Structure> structure = structures.get(random.nextInt(structures.size()));
        return new BountyLead(Optional.empty(), Optional.of(structure.key().location()));
    }

    private static ResourceLocation id(Holder<?> holder) {
        return holder.unwrapKey().orElseThrow().location();
    }

    public ItemStack book(BountyTarget target) {
        Component name = target.displayName();
        Component biomeName = biome.map(b -> (Component) Component.translatable(Util.makeDescriptionId("biome", b))).orElse(null);
        Component structureName = structure.map(s -> (Component) Component.translatable(Util.makeDescriptionId("structure", s))).orElse(null);

        Component page;
        if (biomeName != null) {
            page = Component.translatable("book.sengoku.leads.biome", name, biomeName);
        } else if (structureName != null) {
            page = Component.translatable("book.sengoku.leads.structure", name, structureName);
        } else {
            page = Component.translatable("book.sengoku.leads.none", name);
        }

        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        book.set(DataComponents.WRITTEN_BOOK_CONTENT, new WrittenBookContent(
                Filterable.passThrough(""), "", 0, List.of(Filterable.passThrough(page)), true));
        book.set(DataComponents.ITEM_NAME, Component.translatable("book.sengoku.leads.title"));
        return book;
    }
}