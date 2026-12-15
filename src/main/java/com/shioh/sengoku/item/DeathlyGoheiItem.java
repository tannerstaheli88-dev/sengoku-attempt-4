package com.shioh.sengoku.item;

import java.util.Optional;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.portal.PortalShape;

public class DeathlyGoheiItem extends TooltipItem {

    /** True only while the gohei is lighting a portal; checked by PortalShapeMixin. */
    public static volatile boolean allowPortalCreation = false;

    public DeathlyGoheiItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        BlockPos target = context.getClickedPos().relative(context.getClickedFace());

        // 1) Nether portal frame
        Optional<PortalShape> portal = findPortal(level, target);
        if (portal.isPresent()) {
            if (!level.isClientSide()) {
                allowPortalCreation = true;
                try {
                    portal.get().createPortalBlocks();
                } finally {
                    allowPortalCreation = false;
                }
                playUseSound(level, target);
                damage(context, player);
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }

        // 2) Soul fire
        BlockState soulFire = Blocks.SOUL_FIRE.defaultBlockState();
        if (level.getBlockState(target).isAir() && soulFire.canSurvive(level, target)) {
            if (!level.isClientSide()) {
                playUseSound(level, target);
                level.setBlock(target, soulFire, Block.UPDATE_ALL_IMMEDIATE);
                level.gameEvent(player, GameEvent.BLOCK_PLACE, target);
                if (player instanceof ServerPlayer serverPlayer) {
                    CriteriaTriggers.PLACED_BLOCK.trigger(serverPlayer, target, context.getItemInHand());
                }
                damage(context, player);
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }

        return InteractionResult.FAIL;
    }

    public static Optional<PortalShape> findPortal(Level level, BlockPos pos) {
        // Same dimensions vanilla fire allows portals in. Add your own keys here if needed.
        if (level.dimension() != Level.OVERWORLD && level.dimension() != Level.NETHER) {
            return Optional.empty();
        }
        Optional<PortalShape> shape = PortalShape.findEmptyPortalShape(level, pos, Direction.Axis.X);
        if (shape.isPresent()) {
            return shape;
        }
        return PortalShape.findEmptyPortalShape(level, pos, Direction.Axis.Z);
    }

    private static void playUseSound(Level level, BlockPos pos) {
        level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS,
                1.0F, level.getRandom().nextFloat() * 0.4F + 0.8F);
    }

    private static void damage(UseOnContext context, Player player) {
        if (player != null) {
            context.getItemInHand().hurtAndBreak(1, player, LivingEntity.getSlotForHand(context.getHand()));
        }
    }
}