package com.shioh.sengoku.network;

import com.shioh.sengoku.sengokuFabric;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/**
 * S2C payload: true while any generic "boss music" mob is actively fighting near the player.
 */
public record BossMusicPayload(boolean active) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<BossMusicPayload> TYPE = new CustomPacketPayload.Type<>(sengokuFabric.asId("boss_music"));

    public static final StreamCodec<FriendlyByteBuf, BossMusicPayload> CODEC = StreamCodec.of(
        (buf, payload) -> buf.writeBoolean(payload.active()),
        buf -> new BossMusicPayload(buf.readBoolean())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}