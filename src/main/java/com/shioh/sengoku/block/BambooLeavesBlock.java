package com.shioh.sengoku.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class BambooLeavesBlock extends LeavesBlock {
    public static final MapCodec<BambooLeavesBlock> CODEC = simpleCodec(BambooLeavesBlock::new);
    private static final int DECAY_AT = 3;

    public BambooLeavesBlock(Properties properties) {
        super(properties);
    }

    @Override
    public MapCodec<BambooLeavesBlock> codec() {
        return CODEC;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        level.setBlock(pos, updateBambooDistance(state, level, pos), 3);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        level.scheduleTick(pos, this, 1);
        return state;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return updateBambooDistance(super.getStateForPlacement(context), context.getLevel(), context.getClickedPos());
    }

    private static BlockState updateBambooDistance(BlockState state, LevelAccessor level, BlockPos pos) {
        int distance = 7;
        for (Direction direction : Direction.values()) {
            BlockState neighbor = level.getBlockState(pos.relative(direction));
            if (neighbor.is(Blocks.BAMBOO)) {
                distance = 1;
            } else if (neighbor.getBlock() instanceof BambooLeavesBlock) {
                distance = Math.min(distance, neighbor.getValue(DISTANCE) + 1);
            }
        }
        // 7 is the value vanilla leaves decay at
        return state.setValue(DISTANCE, distance >= DECAY_AT ? 7 : distance);
    }
}