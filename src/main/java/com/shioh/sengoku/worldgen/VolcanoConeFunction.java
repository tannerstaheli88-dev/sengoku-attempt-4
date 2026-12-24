package com.shioh.sengoku.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.DensityFunction;

/**
 * Outputs a perfectly circular cone "strength" field: one isolated volcano per grid cell (with some chance),
 * strength * cos(pi/2 * dist/radius) inside the circle, 0 outside. A volcano only exists if its center and
 * rim are all "inland". Radial weathering runs down the flanks, and inside crater_u (fraction of the radius)
 * the summit is dished by crater_depth (in strength units). With crater_mask=true it instead outputs a
 * 0..1 mask of the crater interior (for biome selection).
 */
public final class VolcanoConeFunction implements DensityFunction.SimpleFunction {
    public static final MapCodec<VolcanoConeFunction> MAP_CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        DensityFunction.NoiseHolder.CODEC.fieldOf("noise").forGetter(f -> f.noise),
        Codec.doubleRange(512.0, 100000.0).fieldOf("cell_size").forGetter(f -> f.cellSize),
        Codec.doubleRange(16.0, 20000.0).fieldOf("radius_min").forGetter(f -> f.radiusMin),
        Codec.doubleRange(16.0, 20000.0).fieldOf("radius_max").forGetter(f -> f.radiusMax),
        Codec.doubleRange(0.0, 1.0).fieldOf("chance").forGetter(f -> f.chance),
        Codec.doubleRange(0.0, 2.0).fieldOf("strength_min").forGetter(f -> f.strengthMin),
        Codec.doubleRange(0.0, 2.0).fieldOf("strength_max").forGetter(f -> f.strengthMax),
        DensityFunction.HOLDER_HELPER_CODEC.fieldOf("inland").forGetter(f -> f.inland),
        Codec.doubleRange(-2.0, 2.0).fieldOf("min_inland").forGetter(f -> f.minInland),
        Codec.doubleRange(1.0, 3.0).fieldOf("coast_margin").forGetter(f -> f.coastMargin),
        DensityFunction.NoiseHolder.CODEC.fieldOf("weather_noise").forGetter(f -> f.weatherNoise),
        Codec.doubleRange(0.0, 0.3).fieldOf("weather_amount").forGetter(f -> f.weatherAmount),
        Codec.doubleRange(0.5, 20.0).fieldOf("weather_ridges").forGetter(f -> f.weatherRidges),
        Codec.doubleRange(0.0, 0.5).fieldOf("crater_u").forGetter(f -> f.craterU),
        Codec.doubleRange(0.0, 0.05).fieldOf("crater_depth").forGetter(f -> f.craterDepth),
        Codec.BOOL.optionalFieldOf("crater_mask", false).forGetter(f -> f.craterMask)
    ).apply(i, VolcanoConeFunction::new));
    public static final KeyDispatchDataCodec<VolcanoConeFunction> CODEC = KeyDispatchDataCodec.of(MAP_CODEC);

    /** Strength of the extra low-slope weathering, in cone-strength units (at weather_amount 0.03). */
    private static final double LOWER_WEATHER = 0.09;

    private record InlandResult(long key, boolean ok) {
    }

    private final DensityFunction.NoiseHolder noise;
    private final double cellSize;
    private final double radiusMin;
    private final double radiusMax;
    private final double chance;
    private final double strengthMin;
    private final double strengthMax;
    private final DensityFunction inland;
    private final double minInland;
    private final double coastMargin;
    private final DensityFunction.NoiseHolder weatherNoise;
    private final double weatherAmount;
    private final double weatherRidges;
    private final double craterU;
    private final double craterDepth;
    private final boolean craterMask;
    private volatile InlandResult lastResult;

    public VolcanoConeFunction(DensityFunction.NoiseHolder noise, double cellSize, double radiusMin, double radiusMax,
                               double chance, double strengthMin, double strengthMax,
                               DensityFunction inland, double minInland, double coastMargin,
                               DensityFunction.NoiseHolder weatherNoise, double weatherAmount, double weatherRidges,
                               double craterU, double craterDepth, boolean craterMask) {
        this.noise = noise;
        this.cellSize = cellSize;
        this.radiusMin = radiusMin;
        this.radiusMax = radiusMax;
        this.chance = chance;
        this.strengthMin = strengthMin;
        this.strengthMax = strengthMax;
        this.inland = inland;
        this.minInland = minInland;
        this.coastMargin = coastMargin;
        this.weatherNoise = weatherNoise;
        this.weatherAmount = weatherAmount;
        this.weatherRidges = weatherRidges;
        this.craterU = craterU;
        this.craterDepth = craterDepth;
        this.craterMask = craterMask;
    }

    private static long mix(long z) {
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    /** Deterministic per-world random in [0,1) for a cell, using the world's seeded noise as the source. */
    private double rand(int cx, int cz, int salt) {
        double v = this.noise.getValue(cx * 91.7 + salt * 13.3, salt * 7.1 + 0.37, cz * 91.7 - salt * 5.9);
        long bits = Double.doubleToLongBits(v)
            ^ ((long) cx * 0x9E3779B97F4A7C15L)
            ^ ((long) cz * 0xC2B2AE3D27D4EB4FL)
            ^ ((long) salt * 0x165667B19E3779F9L);
        return (mix(bits) >>> 11) * 0x1.0p-53;
    }

    private boolean isInland(double x, double z) {
        double v = this.inland.compute(new DensityFunction.SinglePointContext((int) Math.floor(x), 0, (int) Math.floor(z)));
        return v >= this.minInland;
    }

    private boolean footprintInland(int cx, int cz, double centerX, double centerZ, double radius) {
        long key = ((long) cx << 32) ^ (cz & 0xFFFFFFFFL);
        InlandResult last = this.lastResult;
        if (last != null && last.key() == key) {
            return last.ok();
        }
        boolean ok = isInland(centerX, centerZ);
        if (ok) {
            double r = radius * this.coastMargin;
            for (int k = 0; k < 8 && ok; k++) {
                double a = k * (Math.PI / 4.0);
                ok = isInland(centerX + Math.cos(a) * r, centerZ + Math.sin(a) * r);
            }
        }
        this.lastResult = new InlandResult(key, ok);
        return ok;
    }

    @Override
    public double compute(DensityFunction.FunctionContext ctx) {
        double x = ctx.blockX() + 0.5;
        double z = ctx.blockZ() + 0.5;
        int cx = (int) Math.floor(x / this.cellSize);
        int cz = (int) Math.floor(z / this.cellSize);

        if (rand(cx, cz, 0) >= this.chance) {
            return 0.0;
        }
        double radius = Mth.lerp(rand(cx, cz, 1), this.radiusMin, this.radiusMax);
        double room = Math.max(0.0, this.cellSize - 2.0 * radius);
        double centerX = cx * this.cellSize + radius + rand(cx, cz, 2) * room;
        double centerZ = cz * this.cellSize + radius + rand(cx, cz, 3) * room;

        double dx = x - centerX;
        double dz = z - centerZ;
        double dist = Math.sqrt(dx * dx + dz * dz);
        if (dist >= radius) {
            return 0.0;
        }
        if (!footprintInland(cx, cz, centerX, centerZ, radius)) {
            return 0.0;
        }
        double u = dist / radius;

        if (this.craterMask) {
            // 1 in the middle of the crater, fading to 0 before the rim.
            double t = Mth.clamp((u - 0.04) / 0.03, 0.0, 1.0);
            return 1.0 - t * t * (3.0 - 2.0 * t);
        }

        double strength = Mth.lerp(rand(cx, cz, 4), this.strengthMin, this.strengthMax);
        double n = strength * Math.cos(Math.PI * 0.5 * u);

        if (u < this.craterU) {
            // Dish the summit: rim ring keeps the full height, the center sits crater_depth lower.
            double nRim = strength * Math.cos(Math.PI * 0.5 * this.craterU);
            double q = u / this.craterU;
            return nRim - this.craterDepth * (1.0 - q * q);
        }

        if (this.weatherAmount > 0.0 && dist > 1.0e-3) {
            double cosA = dx / dist;
            double sinA = dz / dist;
            double off = rand(cx, cz, 5) * 200.0;
            double k = this.weatherRidges;
            double f1 = this.weatherNoise.getValue(cosA * k + off, u * 0.9, sinA * k + off);
            double f2 = this.weatherNoise.getValue(cosA * k * 2.3 - off, u * 2.0 + 7.7, sinA * k * 2.3 + off) * 0.5;
            double f = Mth.clamp(f1 + f2, -1.0, 1.0);
            // Envelope: zero at the foot, and eased in after the crater rim so the rim stays crisp.
            double fade = Mth.clamp((u - this.craterU) / 0.12, 0.0, 1.0);
            double envelope = Math.sin(Math.PI * u) * fade * fade * (3.0 - 2.0 * fade);
            n *= 1.0 + this.weatherAmount * f * envelope;

            // Extra weathering for the lower slopes, where the cone is too gentle for the multiplier to show.
            double lowIn = Mth.clamp((u - 0.55) / 0.2, 0.0, 1.0);
            double lowOut = Mth.clamp((1.0 - u) / 0.06, 0.0, 1.0);
            double lower = lowIn * lowIn * (3.0 - 2.0 * lowIn) * lowOut * lowOut * (3.0 - 2.0 * lowOut);
            n += LOWER_WEATHER * (this.weatherAmount / 0.03) * f * lower;
            if (n < 0.0) {
                n = 0.0;
            }
        }
        return n;
    }

    @Override
    public DensityFunction mapAll(DensityFunction.Visitor visitor) {
        return visitor.apply(new VolcanoConeFunction(
            visitor.visitNoise(this.noise), this.cellSize, this.radiusMin, this.radiusMax,
            this.chance, this.strengthMin, this.strengthMax,
            this.inland.mapAll(visitor), this.minInland, this.coastMargin,
            visitor.visitNoise(this.weatherNoise), this.weatherAmount, this.weatherRidges,
            this.craterU, this.craterDepth, this.craterMask));
    }

    @Override
    public double minValue() {
        return 0.0;
    }

    @Override
    public double maxValue() {
        return this.craterMask ? 1.0 : Math.max(this.strengthMin, this.strengthMax) * (1.0 + this.weatherAmount);
    }

    @Override
    public KeyDispatchDataCodec<? extends DensityFunction> codec() {
        return CODEC;
    }
}