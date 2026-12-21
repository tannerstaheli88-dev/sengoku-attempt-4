package com.shioh.sengoku.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/** Data stored on a Wrapped Severed Head (component "sengoku:severed_head"). */
public record SeveredHeadData(String owner, String description) {
    public static final Codec<SeveredHeadData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("owner").forGetter(SeveredHeadData::owner),
            Codec.STRING.optionalFieldOf("description", "").forGetter(SeveredHeadData::description)
    ).apply(instance, SeveredHeadData::new));
}