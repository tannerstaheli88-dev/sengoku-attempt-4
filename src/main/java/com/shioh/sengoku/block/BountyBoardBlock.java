package com.shioh.sengoku.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * 2 long x 2 tall x thin decorative board. Four block entries:
 * UPPER = top row, RIGHT = right column as seen by someone looking at the front face.
 * The placed block is the bottom-left (anchor); the board extends to the placer's right.
 * No support requirement (intentional, for now).
 */
public class BountyBoardBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty UPPER = BooleanProperty.create("upper");
    public static final BooleanProperty RIGHT = BooleanProperty.create("right");
    public static final BooleanProperty VILLAGE = BooleanProperty.create("village");

    private static final VoxelShape SHAPE_NORTH_SOUTH = Block.box(0.0D, 0.0D, 7.0D, 16.0D, 16.0D, 9.0D);
    private static final VoxelShape SHAPE_EAST_WEST = Block.box(7.0D, 0.0D, 0.0D, 9.0D, 16.0D, 16.0D);

    public BountyBoardBlock(BlockBehaviour.Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(UPPER, false)
                .setValue(RIGHT, false)
                .setValue(VILLAGE, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, UPPER, RIGHT, VILLAGE);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Direction dir = state.getValue(FACING);
        return (dir == Direction.NORTH || dir == Direction.SOUTH) ? SHAPE_NORTH_SOUTH : SHAPE_EAST_WEST;
    }

    /** Position of the bottom-left (anchor) part for any part of the board. */
    private static BlockPos anchorOf(BlockPos pos, BlockState state) {
        BlockPos p = state.getValue(UPPER) ? pos.below() : pos;
        if (state.getValue(RIGHT)) {
            p = p.relative(state.getValue(FACING).getClockWise());
        }
        return p;
    }

    private static BlockPos[] partsOf(BlockPos anchor, Direction facing) {
        BlockPos right = anchor.relative(facing.getCounterClockWise());
        return new BlockPos[] { anchor, anchor.above(), right, right.above() };
    }

    @Override
    protected net.minecraft.world.InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, net.minecraft.world.phys.BlockHitResult hit) {
        if (!level.isClientSide) {
            if (player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
                com.shioh.sengoku.bounty.BountyLog.refresh(serverPlayer, (net.minecraft.server.level.ServerLevel) level,
                        anchorOf(pos, state), state.getValue(VILLAGE));
            }
            player.openMenu(new net.minecraft.world.SimpleMenuProvider(
                    (id, inv, p) -> {
                        var menu = new com.shioh.sengoku.screen.BountyBoardMenu(id, inv, net.minecraft.world.inventory.ContainerLevelAccess.create(level, pos));
                        menu.setBoard(com.shioh.sengoku.bounty.BountyLog.boardKey(
                                (net.minecraft.server.level.ServerLevel) level, anchorOf(pos, state)));
                        return menu;
                    },
                    net.minecraft.network.chat.Component.translatable("container.sengoku.bounty_board")));
        }
        return net.minecraft.world.InteractionResult.sidedSuccess(level.isClientSide);
    }

    private static boolean isAnchor(BlockState state) {
        return !state.getValue(UPPER) && !state.getValue(RIGHT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Level level = ctx.getLevel();
        BlockPos pos = ctx.getClickedPos();
        Direction facing = ctx.getHorizontalDirection().getOpposite(); // front face points at the player
        BlockPos rightPos = pos.relative(facing.getCounterClockWise());

        if (pos.getY() >= level.getMaxBuildHeight() - 1) return null;
        if (!level.getBlockState(pos.above()).canBeReplaced(ctx)) return null;
        if (!level.getBlockState(rightPos).canBeReplaced(ctx)) return null;
        if (!level.getBlockState(rightPos.above()).canBeReplaced(ctx)) return null;

        return this.defaultBlockState()
                .setValue(FACING, facing)
                .setValue(UPPER, false)
                .setValue(RIGHT, false)
                .setValue(VILLAGE, ctx.getPlayer() == null || ctx.getPlayer().isCreative());
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        BlockPos rightPos = pos.relative(state.getValue(FACING).getCounterClockWise());
        level.setBlock(pos.above(), state.setValue(UPPER, true), 3);
        level.setBlock(rightPos, state.setValue(RIGHT, true), 3);
        level.setBlock(rightPos.above(), state.setValue(UPPER, true).setValue(RIGHT, true), 3);
    }

    /** Loot table only drops from the anchor, so pop the item manually when a survival player breaks another part. */
    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide && !player.isCreative() && !isAnchor(state)) {
            Block.popResource(level, pos, new ItemStack(this));
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    /** Removing any part (player, explosion, etc.) clears the other three without extra drops. */
    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.is(newState.getBlock()) && !level.isClientSide) {
            Direction facing = state.getValue(FACING);
            for (BlockPos other : partsOf(anchorOf(pos, state), facing)) {
                if (other.equals(pos)) continue;
                BlockState otherState = level.getBlockState(other);
                if (otherState.is(this) && otherState.getValue(FACING) == facing) {
                    level.removeBlock(other, false);
                }
            }
        }
        super.onRemove(state, level, pos, newState, moved);
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        if (mirror == Mirror.NONE) return state;
        // mirroring swaps left/right columns
        return state.rotate(mirror.getRotation(state.getValue(FACING))).cycle(RIGHT);
    }
}