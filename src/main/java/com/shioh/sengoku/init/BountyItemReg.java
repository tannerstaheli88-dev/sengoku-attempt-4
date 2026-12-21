package com.shioh.sengoku.init;

import com.shioh.sengoku.block.SeveredHeadBlock;
import com.shioh.sengoku.block.WallSeveredHeadBlock;
import com.shioh.sengoku.block.entity.SeveredHeadBlockEntity;
import com.shioh.sengoku.item.SeveredHeadData;
import com.shioh.sengoku.item.WrappedSeveredHeadItem;
import com.shioh.sengoku.registry.ModDataComponents;
import com.shioh.sengoku.screen.BountyBoardMenu;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

public final class BountyItemReg {

    private BountyItemReg() {}

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath("sengoku", path);
    }

    // Order matters: blocks, then block entity type, then the item that uses them.
    public static final Block WRAPPED_SEVERED_HEAD_BLOCK = Registry.register(
            BuiltInRegistries.BLOCK, id("wrapped_severed_head"),
            new SeveredHeadBlock(BlockBehaviour.Properties.of()
                    .strength(1.0F).sound(SoundType.WOOL).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final Block WRAPPED_SEVERED_HEAD_WALL_BLOCK = Registry.register(
            BuiltInRegistries.BLOCK, id("wrapped_severed_head_wall"),
            new WallSeveredHeadBlock(BlockBehaviour.Properties.of()
                    .strength(1.0F).sound(SoundType.WOOL).noOcclusion().pushReaction(PushReaction.DESTROY)
                    .dropsLike(WRAPPED_SEVERED_HEAD_BLOCK)));

    public static final BlockEntityType<SeveredHeadBlockEntity> SEVERED_HEAD_BLOCK_ENTITY = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE, id("wrapped_severed_head"),
            BlockEntityType.Builder.of(SeveredHeadBlockEntity::new,
                    WRAPPED_SEVERED_HEAD_BLOCK, WRAPPED_SEVERED_HEAD_WALL_BLOCK).build(null));

    public static final Item WRAPPED_SEVERED_HEAD = Registry.register(
            BuiltInRegistries.ITEM, id("wrapped_severed_head"),
            new WrappedSeveredHeadItem(WRAPPED_SEVERED_HEAD_BLOCK, WRAPPED_SEVERED_HEAD_WALL_BLOCK,
                    new Item.Properties().stacksTo(16)));

    public static ItemStack makeHead(String owner, String description) {
        ItemStack stack = new ItemStack(WRAPPED_SEVERED_HEAD);
        stack.set(ModDataComponents.SEVERED_HEAD, new SeveredHeadData(owner, description));
        return stack;
    }

    public static void registerItems() {
        // Creative tab: one ready-made head per bounty so they are easy to test
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            for (BountyBoardMenu.Bounty b : BountyBoardMenu.BOUNTIES) {
                entries.accept(makeHead(b.owner(), "Placeholder description for " + b.owner() + ". Wanted dead or alive."));
            }
        });
    }
}