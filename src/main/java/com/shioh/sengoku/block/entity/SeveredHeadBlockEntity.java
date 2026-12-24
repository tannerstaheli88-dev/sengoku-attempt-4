package com.shioh.sengoku.block.entity;

import com.shioh.sengoku.init.BountyItemReg;
import com.shioh.sengoku.item.SeveredHeadData;
import com.shioh.sengoku.registry.ModDataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/** Holds the owner name + description of a placed Wrapped Severed Head. */
public class SeveredHeadBlockEntity extends BlockEntity {
    private SeveredHeadData data = new SeveredHeadData("", "");

    public SeveredHeadBlockEntity(BlockPos pos, BlockState state) {
        super(BountyItemReg.SEVERED_HEAD_BLOCK_ENTITY, pos, state);
    }

    public SeveredHeadData getData() {
        return this.data;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putString("owner", this.data.owner());
        tag.putString("description", this.data.description());
        this.data.minor().ifPresent(m -> SeveredHeadData.Minor.CODEC
                .encodeStart(net.minecraft.nbt.NbtOps.INSTANCE, m)
                .result().ifPresent(t -> tag.put("minor", t)));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        java.util.Optional<SeveredHeadData.Minor> minor = tag.contains("minor")
                ? SeveredHeadData.Minor.CODEC.parse(net.minecraft.nbt.NbtOps.INSTANCE, tag.get("minor")).result()
                : java.util.Optional.empty();
        this.data = new SeveredHeadData(tag.getString("owner"), tag.getString("description"), minor);
    }

    // item -> block entity (on placement)
    @Override
    protected void applyImplicitComponents(BlockEntity.DataComponentInput input) {
        super.applyImplicitComponents(input);
        SeveredHeadData d = input.get(ModDataComponents.SEVERED_HEAD);
        if (d != null) {
            this.data = d;
        }
    }

    // block entity -> item (loot table copy_components, pick block)
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder builder) {
        super.collectImplicitComponents(builder);
        builder.set(ModDataComponents.SEVERED_HEAD, this.data);
    }

    @Override
    public void removeComponentsFromTag(CompoundTag tag) {
        tag.remove("owner");
        tag.remove("description");
        tag.remove("minor");
    }

    // sync to clients so the renderer can see the owner
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }
}