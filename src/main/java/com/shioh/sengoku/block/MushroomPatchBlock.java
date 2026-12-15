package com.shioh.sengoku.block;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import com.shioh.sengoku.registry.SengokuBlocks;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GlowLichenBlock;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class MushroomPatchBlock extends GlowLichenBlock {
    public static final IntegerProperty COUNT = IntegerProperty.create("count", 1, 4);

    private final Item stackItem;

    public MushroomPatchBlock(BlockBehaviour.Properties properties, Item stackItem) {
        super(properties);
        this.stackItem = stackItem;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(COUNT);
    }

    // Fresh blocks from worldgen/spreading get a random count of 1-4 (stable per position)
    @Override
    public BlockState getStateForPlacement(BlockState currentState, BlockGetter level, BlockPos pos, Direction lookingDirection) {
        BlockState result = super.getStateForPlacement(currentState, level, pos, lookingDirection);
        if (result != null && !currentState.is(this)) {
            RandomSource random = RandomSource.create(Mth.getSeed(pos));
            result = result.setValue(COUNT, 1 + random.nextInt(4));
        }
        return result;
    }

    // Holding a vanilla mushroom and clicking the side or underside of a block places a patch there
    private static InteractionResult tryPlaceOnSurface(Player player, Level level, BlockHitResult hit, ItemStack held) {
        MushroomPatchBlock target;
        if (held.is(Items.RED_MUSHROOM)) target = (MushroomPatchBlock) SengokuBlocks.RED_MUSHROOM_PATCH;
        else if (held.is(Items.BROWN_MUSHROOM)) target = (MushroomPatchBlock) SengokuBlocks.BROWN_MUSHROOM_PATCH;
        else return InteractionResult.PASS;

        Direction face = hit.getDirection();
        if (face == Direction.UP) return InteractionResult.PASS; // floor placement stays vanilla

        BlockPos placePos = hit.getBlockPos().relative(face);
        if (!player.mayUseItemAt(placePos, face, held)) return InteractionResult.PASS;

        BlockState current = level.getBlockState(placePos);
        if (!current.is(target) && !current.canBeReplaced()) return InteractionResult.PASS;

        BlockState placed = target.getStateForPlacement(current, level, placePos, face.getOpposite());
        if (placed == null) return InteractionResult.PASS;
        if (!current.is(target)) placed = placed.setValue(COUNT, 1);

        if (!level.isClientSide) {
            level.setBlock(placePos, placed, 3);
            level.playSound(null, placePos, placed.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0F, 1.0F);
            if (!player.getAbilities().instabuild) held.shrink(1);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    // Pick-block gives the vanilla mushroom
    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(stackItem);
    }

    // Holding the vanilla mushroom and clicking the open side of an existing face adds one to the stack
    public static void registerStacking() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (player.isSpectator() || player.isSecondaryUseActive()) return InteractionResult.PASS;

            BlockPos pos = hit.getBlockPos();
            BlockState state = level.getBlockState(pos);
            ItemStack held = player.getItemInHand(hand);

            if (!(state.getBlock() instanceof MushroomPatchBlock patch)) {
                return tryPlaceOnSurface(player, level, hit, held);
            }
            if (!held.is(patch.stackItem)) return InteractionResult.PASS;
            if (state.getValue(COUNT) >= 4) return InteractionResult.PASS;
            if (!MultifaceBlock.hasFace(state, hit.getDirection().getOpposite())) return InteractionResult.PASS;

            if (!level.isClientSide) {
                level.setBlock(pos, state.setValue(COUNT, state.getValue(COUNT) + 1), 3);
                level.playSound(null, pos, state.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0F, 1.0F);
                if (!player.getAbilities().instabuild) held.shrink(1);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        });
    }
}