package com.shioh.sengoku.block;

import net.minecraft.core.BlockPos;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import java.util.List;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A shinkyo (sacred mirror): a single thin, free-standing plate centered in the block.
 */
public class ShinkyoBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    // One box per model element: {minX, minY, minZ, maxX, maxY, maxZ}
    private static final double[][] BOXES = {
        {6.5, 0.0, 1.0, 9.5, 2.0, 15.0},   // base
        {7.5, 2.0, 2.0, 8.5, 4.0, 14.0},   // neck
        {7.0, 4.0, 9.0, 9.0, 7.0, 15.0},   // stand (front)
        {7.5, 5.0, 4.0, 8.5, 13.0, 12.0},  // mirror plate
        {7.0, 4.0, 1.0, 9.0, 7.0, 7.0}     // stand (back)
    };
    private static final VoxelShape SHAPE_NORTH_SOUTH = buildShape(false);
    private static final VoxelShape SHAPE_EAST_WEST = buildShape(true);

    private static VoxelShape buildShape(boolean swapXZ) {
        VoxelShape shape = Shapes.empty();
        for (double[] b : BOXES) {
            shape = swapXZ
                ? Shapes.or(shape, Block.box(b[2], b[1], b[0], b[5], b[4], b[3]))
                : Shapes.or(shape, Block.box(b[0], b[1], b[2], b[3], b[4], b[5]));
        }
        return shape.optimize();
    }

    public ShinkyoBlock(BlockBehaviour.Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.sengoku.shinkyo").withStyle(ChatFormatting.GRAY));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Direction dir = state.getValue(FACING);
        return (dir == Direction.NORTH || dir == Direction.SOUTH) ? SHAPE_NORTH_SOUTH : SHAPE_EAST_WEST;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        // Same convention as FishingNet: flat face points at the player
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getClockWise());
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }
}