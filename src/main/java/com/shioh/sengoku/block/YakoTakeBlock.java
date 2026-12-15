package com.shioh.sengoku.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.util.Mth;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GlowLichenBlock;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

import java.util.Optional;

public class YakoTakeBlock extends GlowLichenBlock {
    private static final ResourceKey<ConfiguredFeature<?, ?>> GIANT_YAKO_TAKE = ResourceKey.create(
            Registries.CONFIGURED_FEATURE,
            ResourceLocation.fromNamespaceAndPath("shioh", "misc/giant_yako_take"));

    public static final IntegerProperty COUNT = IntegerProperty.create("count", 1, 4);

    public static int lightLevel(BlockState state) {
        if (!hasAnyFace(state)) return 0;
        return 5 + 2 * state.getValue(COUNT);
    }

    public YakoTakeBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(COUNT);
    }

    private static boolean canStack(BlockState state, BlockPlaceContext context) {
        return state.getValue(COUNT) < 4
                && MultifaceBlock.hasFace(state, context.getClickedFace().getOpposite())
                && !context.isSecondaryUseActive()
                && context.getItemInHand().is(state.getBlock().asItem());
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return canStack(state, context) || super.canBeReplaced(state, context);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState existing = context.getLevel().getBlockState(context.getClickedPos());
        if (existing.is(this) && canStack(existing, context)) {
            return existing.setValue(COUNT, existing.getValue(COUNT) + 1);
        }
        BlockState result = super.getStateForPlacement(context);
        if (result != null && !existing.is(this)) {
            // player-placed: always start at 1 (super's random count is for worldgen/spreading)
            result = result.setValue(COUNT, 1);
        }
        return result;
    }

    @Override
    public BlockState getStateForPlacement(BlockState currentState, BlockGetter level, BlockPos pos, Direction lookingDirection) {
        BlockState result = super.getStateForPlacement(currentState, level, pos, lookingDirection);
        if (result != null && !currentState.is(this)) {
            // fresh block from worldgen/spreading: random 1-4, seeded by position so it's stable
            RandomSource random = RandomSource.create(Mth.getSeed(pos));
            result = result.setValue(COUNT, 1 + random.nextInt(4));
        }
        return result;
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return MultifaceBlock.hasFace(state, Direction.DOWN) || super.isValidBonemealTarget(level, pos, state);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return !MultifaceBlock.hasFace(state, Direction.DOWN) || random.nextFloat() < 0.4F;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if (MultifaceBlock.hasFace(state, Direction.DOWN) && growGiant(level, random, pos, state)) {
            return;
        }
        super.performBonemeal(level, random, pos, state);
    }

    private static boolean growGiant(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        Optional<Holder.Reference<ConfiguredFeature<?, ?>>> holder = level.registryAccess()
                .registryOrThrow(Registries.CONFIGURED_FEATURE)
                .getHolder(GIANT_YAKO_TAKE);
        if (holder.isEmpty()) return false;

        level.removeBlock(pos, false);
        if (holder.get().value().place(level, level.getChunkSource().getGenerator(), random, pos)) {
            return true;
        }
        level.setBlock(pos, state, 3);
        return false;
    }
}