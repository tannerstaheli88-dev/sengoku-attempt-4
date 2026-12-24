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
import com.shioh.sengoku.registry.ModDataComponents;
import com.shioh.sengoku.init.TamahaganeItemReg;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

public final class BountyItemReg {

    private BountyItemReg() {}

    public static final net.minecraft.world.level.GameRules.Key<net.minecraft.world.level.GameRules.BooleanValue> FOREIGN_BRASS_DROPS =
            net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry.register("sengokuForeignBrassDrops",
                    net.minecraft.world.level.GameRules.Category.DROPS,
                    net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory.createBooleanRule(false));

    public static final net.minecraft.world.level.GameRules.Key<net.minecraft.world.level.GameRules.BooleanValue> TAMAHAGANE_TEMPLATE_DROPS =
            net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry.register("sengokuTamahaganeTemplateDrops",
                    net.minecraft.world.level.GameRules.Category.DROPS,
                    net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory.createBooleanRule(false));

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

    /** True if a player within 64 blocks has accepted, and not finished, the bounty for this name. */
    public static boolean hasActiveContract(net.minecraft.world.entity.Entity target, String owner) {
        for (var player : target.level().players()) {
            if (player.distanceToSqr(target) > 64.0D * 64.0D) continue;
            int active = player.getAttachedOrElse(com.shioh.sengoku.util.ModAttachments.ACCEPTED_BOUNTIES, 0)
                    & ~player.getAttachedOrElse(com.shioh.sengoku.util.ModAttachments.COMPLETED_BOUNTIES, 0);
            for (int i = 0; i < BountyBoardMenu.BOUNTIES.size(); i++) {
                if ((active & (1 << i)) != 0 && BountyBoardMenu.BOUNTIES.get(i).owner().equals(owner)) return true;
            }
        }
        return false;
    }

    public static ItemStack makeHead(String owner, String description) {
        ItemStack stack = new ItemStack(WRAPPED_SEVERED_HEAD);
        stack.set(ModDataComponents.SEVERED_HEAD, new SeveredHeadData(owner, description));
        return stack;
    }

    public static void registerItems() {
        // Boss deaths unlock world-wide drops from their vanilla counterparts
        net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
            if (!(entity.level() instanceof net.minecraft.server.level.ServerLevel level)) return;
            var rules = level.getGameRules();
            var type = entity.getType();

            // Gashadokuro's head, for his mainline bounty
            if (type == net.minecraft.world.entity.EntityType.GIANT && hasActiveContract(entity, "Gashadokuro")) {
                entity.spawnAtLocation(makeHead("Gashadokuro", "head.sengoku.gashadokuro.description"));
            }

            if (type == com.shioh.sengoku.registry.ModEntities.BANDIT_CHIEF) {
                rules.getRule(FOREIGN_BRASS_DROPS).set(true, level.getServer());
            } else if (type == com.shioh.sengoku.registry.ModEntities.IRON_MONGER) {
                rules.getRule(TAMAHAGANE_TEMPLATE_DROPS).set(true, level.getServer());
            }

            if (!(source.getEntity() instanceof net.minecraft.world.entity.player.Player)) return;

            if (type == net.minecraft.world.entity.EntityType.PILLAGER
                    && rules.getBoolean(FOREIGN_BRASS_DROPS)
                    && entity.getRandom().nextFloat() < 0.15F) {
                entity.spawnAtLocation(new ItemStack(SeigunItemReg.FOREIGN_BRASS));
            } else if (type == net.minecraft.world.entity.EntityType.VINDICATOR
                    && rules.getBoolean(TAMAHAGANE_TEMPLATE_DROPS)
                    && entity.getRandom().nextFloat() < 0.05F) {
                entity.spawnAtLocation(new ItemStack(TamahaganeItemReg.TAMAHAGANE_UPGRADE_TEMPLATE));
            }
        });

        // Creative tab: one ready-made head per bounty so they are easy to test
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            for (BountyBoardMenu.Bounty b : BountyBoardMenu.BOUNTIES) {
                entries.accept(makeHead(b.owner(), "Placeholder description for " + b.owner() + ". Wanted dead or alive."));
            }
        });
    }
}