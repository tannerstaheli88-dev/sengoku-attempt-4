package com.shioh.sengoku.network;

import com.shioh.sengoku.sengokuFabric;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record MobPosturePayload(int entityId, int damage, int max) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<MobPosturePayload> TYPE =
        new CustomPacketPayload.Type<>(sengokuFabric.asId("mob_posture"));

    public static final StreamCodec<FriendlyByteBuf, MobPosturePayload> CODEC = StreamCodec.of(
        (buf, payload) -> {
            buf.writeVarInt(payload.entityId());
            buf.writeVarInt(payload.damage());
            buf.writeVarInt(payload.max());
        },
        buf -> new MobPosturePayload(buf.readVarInt(), buf.readVarInt(), buf.readVarInt())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}