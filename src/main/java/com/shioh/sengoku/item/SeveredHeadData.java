package com.shioh.sengoku.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.UUIDUtil;

import java.util.Optional;
import java.util.UUID;

/** Data stored on a Wrapped Severed Head (component "sengoku:severed_head"). */
public record SeveredHeadData(String owner, String description, Optional<Minor> minor) {

    /** Only on heads from minor bounties. */
    public record Minor(UUID contract, UUID holder, int name, int title) {
        public static final Codec<Minor> CODEC = RecordCodecBuilder.create(i -> i.group(
                UUIDUtil.CODEC.fieldOf("contract").forGetter(Minor::contract),
                UUIDUtil.CODEC.fieldOf("holder").forGetter(Minor::holder),
                Codec.INT.fieldOf("name").forGetter(Minor::name),
                Codec.INT.fieldOf("title").forGetter(Minor::title)
        ).apply(i, Minor::new));
    }

    public SeveredHeadData(String owner, String description) {
        this(owner, description, Optional.empty());
    }

    public static final Codec<SeveredHeadData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("owner").forGetter(SeveredHeadData::owner),
            Codec.STRING.optionalFieldOf("description", "").forGetter(SeveredHeadData::description),
            Minor.CODEC.optionalFieldOf("minor").forGetter(SeveredHeadData::minor)
    ).apply(instance, SeveredHeadData::new));
}