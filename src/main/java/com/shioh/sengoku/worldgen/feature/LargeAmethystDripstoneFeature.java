package com.shioh.sengoku.worldgen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.LargeDripstoneConfiguration;
import net.minecraft.world.level.material.Fluids;

import java.util.OptionalInt;

public class LargeAmethystDripstoneFeature extends Feature<LargeDripstoneConfiguration> {

    // last N layers of a column get this instead of the "body" block,
    // so the tip is a living bud face rather than a hard stop
    private static final BlockState TIP_STATE = Blocks.BUDDING_AMETHYST.defaultBlockState();
    private static final BlockState BODY_STATE = Blocks.BUDDING_AMETHYST.defaultBlockState();

    public LargeAmethystDripstoneFeature(Codec<LargeDripstoneConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<LargeDripstoneConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        LargeDripstoneConfiguration cfg = context.config();

        OptionalInt floorY = findSurface(level, origin, cfg.floorToCeilingSearchRange, Direction.DOWN);
        OptionalInt ceilingY = findSurface(level, origin, cfg.floorToCeilingSearchRange, Direction.UP);
        if (floorY.isEmpty() || ceilingY.isEmpty()) return false;

        int floor = floorY.getAsInt();
        int ceiling = ceilingY.getAsInt();
        int gap = ceiling - floor;
        if (gap < 4) return false;

        float radius = cfg.columnRadius.sample(random);
        float maxRadiusForGap = gap * cfg.maxColumnRadiusToCaveHeightRatio;
        radius = Math.min(radius, maxRadiusForGap);
        if (radius < 1.0F) return false;

        float heightScale = cfg.heightScale.sample(random);
        float stalactiteBluntness = cfg.stalactiteBluntness.sample(random);
        float stalagmiteBluntness = cfg.stalagmiteBluntness.sample(random);
        float windSpeed = cfg.windSpeed.sample(random);
        boolean applyWind = radius >= cfg.minRadiusForWind && Math.max(stalactiteBluntness, stalagmiteBluntness) >= cfg.minBluntnessForWind;

        int cx = origin.getX();
        int cz = origin.getZ();
        int r = Mth.ceil(radius);

        // How far (in Y) each cone reaches from its anchor before tapering to nothing.
        float floorReach = Math.max(1.0F, gap * heightScale);
        float ceilingReach = Math.max(1.0F, gap * heightScale);

        // Bluntness controls the shape exponent of the cone: low bluntness (~0)
        // gives a sharp, pointed cone (p=2, like a real icicle); high bluntness
        // (~1) gives a blunt, more cylindrical/rounded-off shape (p=6). Either
        // way the falloff is a single continuous curve — no flat-stepped rings.
        float floorP = Mth.lerp(stalagmiteBluntness, 2.0F, 6.0F);
        float ceilingP = Mth.lerp(stalactiteBluntness, 2.0F, 6.0F);

        int topOfFloorCone = Math.min(ceiling, floor + Mth.ceil(floorReach));
        int bottomOfCeilingCone = Math.max(floor, ceiling - Mth.ceil(ceilingReach));

        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {

                // Stalagmite rising from the floor.
                for (int y = floor; y <= topOfFloorCone; y++) {
                    float hf = (y - floor) / floorReach;
                    if (hf > 1.0F) continue;

                    float windX = 0, windZ = 0;
                    if (applyWind) {
                        float wind = (y - floor) * windSpeed;
                        windX = (float) Math.sin(wind) * radius * 0.3F;
                        windZ = (float) Math.cos(wind) * radius * 0.3F;
                    }
                    float rd = (float) Math.sqrt((dx - windX) * (dx - windX) + (dz - windZ) * (dz - windZ)) / radius;
                    if (rd > 1.0F) continue;

                    float value = (float) (Math.pow(rd, floorP) + Math.pow(hf, floorP));
                    if (value > 1.0F) continue;

                    BlockState state = hf > 0.75F ? TIP_STATE : BODY_STATE;
                    placeIfReplaceable(level, cx + dx, y, cz + dz, state);
                }

                // Stalactite hanging from the ceiling.
                for (int y = ceiling; y >= bottomOfCeilingCone; y--) {
                    float hf = (ceiling - y) / ceilingReach;
                    if (hf > 1.0F) continue;

                    float windX = 0, windZ = 0;
                    if (applyWind) {
                        float wind = (ceiling - y) * windSpeed;
                        windX = (float) Math.sin(wind) * radius * 0.3F;
                        windZ = (float) Math.cos(wind) * radius * 0.3F;
                    }
                    float rd = (float) Math.sqrt((dx - windX) * (dx - windX) + (dz - windZ) * (dz - windZ)) / radius;
                    if (rd > 1.0F) continue;

                    float value = (float) (Math.pow(rd, ceilingP) + Math.pow(hf, ceilingP));
                    if (value > 1.0F) continue;

                    BlockState state = hf > 0.75F ? TIP_STATE : BODY_STATE;
                    placeIfReplaceable(level, cx + dx, y, cz + dz, state);
                }
            }
        }

        // Root the wide part of each cone into the actual local terrain in
        // case the single origin-sampled floor/ceiling height doesn't match
        // the real surface within the footprint (a dip or bump nearby).
        anchorToLocalSurface(level, cx, floor, cz, radius, Direction.DOWN, BODY_STATE, 6);
        anchorToLocalSurface(level, cx, ceiling, cz, radius, Direction.UP, BODY_STATE, 6);

        return true;
    }

    private static void placeIfReplaceable(WorldGenLevel level, int x, int y, int z, BlockState state) {
        BlockPos pos = new BlockPos(x, y, z);
        BlockState current = level.getBlockState(pos);
        if (current.isAir() || current.getFluidState().is(Fluids.WATER) || current.canBeReplaced()) {
            level.setBlock(pos, state, 2);
        }
    }

    /**
     * For every column within {@code radius} of (cx, cz) at height {@code y},
     * extends blocks in {@code dir} (DOWN for the floor anchor, UP for the
     * ceiling anchor) until solid ground is hit, up to {@code maxExtra}
     * blocks. This "roots" the wide base of the column into the real local
     * terrain instead of leaving it floating over a dip/bump that the single
     * origin-sampled floor/ceiling height didn't account for.
     */
    private static void anchorToLocalSurface(WorldGenLevel level, int cx, int y, int cz, float radius, Direction dir, BlockState state, int maxExtra) {
        int r = Mth.ceil(radius);
        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
                if (dx * dx + dz * dz > radius * radius) continue;
                BlockPos.MutableBlockPos pos = new BlockPos(cx + dx, y, cz + dz).mutable();
                for (int i = 0; i < maxExtra; i++) {
                    pos.move(dir);
                    BlockState current = level.getBlockState(pos);
                    if (!current.isAir() && !current.canBeReplaced() && !current.getFluidState().is(Fluids.WATER)) {
                        break; // hit real solid ground — already anchored, stop
                    }
                    level.setBlock(pos, state, 2);
                }
            }
        }
    }

    private static OptionalInt findSurface(WorldGenLevel level, BlockPos origin, int range, Direction dir) {
        BlockPos.MutableBlockPos mutable = origin.mutable();
        for (int i = 0; i < range; i++) {
            mutable.move(dir);
            BlockState state = level.getBlockState(mutable);
            if (!state.isAir() && !state.getFluidState().is(Fluids.WATER) && !state.canBeReplaced()) {
                // step back one to get the position adjacent to the surface
                return OptionalInt.of(mutable.getY() - dir.getStepY());
            }
        }
        return OptionalInt.empty();
    }
}