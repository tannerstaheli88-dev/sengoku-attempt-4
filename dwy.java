/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.Optional;
import java.util.OptionalLong;

public final class dwy
extends Record {
    private final OptionalLong l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final boolean p;
    private final double q;
    private final boolean r;
    private final boolean s;
    private final int t;
    private final int u;
    private final int v;
    private final awu<dfy> w;
    private final akr x;
    private final float y;
    private final a z;
    public static final int a = jd.d;
    public static final int b = 16;
    public static final int c = (1 << a) - 32;
    public static final int d = (c >> 1) - 1;
    public static final int e = d - c + 1;
    public static final int f = d << 4;
    public static final int g = e << 4;
    public static final Codec<dwy> h = axw.c(RecordCodecBuilder.create($$0 -> $$0.group((App)axw.a((MapCodec<Optional<Long>>)Codec.LONG.lenientOptionalFieldOf("fixed_time")).forGetter(dwy::f), (App)Codec.BOOL.fieldOf("has_skylight").forGetter(dwy::g), (App)Codec.BOOL.fieldOf("has_ceiling").forGetter(dwy::h), (App)Codec.BOOL.fieldOf("ultrawarm").forGetter(dwy::i), (App)Codec.BOOL.fieldOf("natural").forGetter(dwy::j), (App)Codec.doubleRange((double)1.0E-5f, (double)3.0E7).fieldOf("coordinate_scale").forGetter(dwy::k), (App)Codec.BOOL.fieldOf("bed_works").forGetter(dwy::l), (App)Codec.BOOL.fieldOf("respawn_anchor_works").forGetter(dwy::m), (App)Codec.intRange((int)e, (int)d).fieldOf("min_y").forGetter(dwy::n), (App)Codec.intRange((int)16, (int)c).fieldOf("height").forGetter(dwy::o), (App)Codec.intRange((int)0, (int)c).fieldOf("logical_height").forGetter(dwy::p), (App)awu.b(lu.f).fieldOf("infiniburn").forGetter(dwy::q), (App)akr.a.fieldOf("effects").orElse((Object)dww.e).forGetter(dwy::r), (App)Codec.FLOAT.fieldOf("ambient_light").forGetter(dwy::s), (App)dwy$a.a.forGetter(dwy::t)).apply((Applicative)$$0, dwy::new)));
    public static final yx<wk, jm<dwy>> i = yv.b(lu.aK);
    private static final int A = 8;
    public static final float[] j = new float[]{1.0f, 0.75f, 0.5f, 0.25f, 0.0f, 0.25f, 0.5f, 0.75f};
    public static final Codec<jm<dwy>> k = akn.a(lu.aK, h);

    public dwy(OptionalLong $$0, boolean $$1, boolean $$2, boolean $$3, boolean $$4, double $$5, boolean $$6, boolean $$7, int $$8, int $$9, int $$10, awu<dfy> $$11, akr $$12, float $$13, a $$14) {
        if ($$9 < 16) {
            throw new IllegalStateException("height has to be at least 16");
        }
        if ($$8 + $$9 > d + 1) {
            throw new IllegalStateException("min_y + height cannot be higher than: " + (d + 1));
        }
        if ($$10 > $$9) {
            throw new IllegalStateException("logical_height cannot be higher than height");
        }
        if ($$9 % 16 != 0) {
            throw new IllegalStateException("height has to be multiple of 16");
        }
        if ($$8 % 16 != 0) {
            throw new IllegalStateException("min_y has to be a multiple of 16");
        }
        this.l = $$0;
        this.m = $$1;
        this.n = $$2;
        this.o = $$3;
        this.p = $$4;
        this.q = $$5;
        this.r = $$6;
        this.s = $$7;
        this.t = $$8;
        this.u = $$9;
        this.v = $$10;
        this.w = $$11;
        this.x = $$12;
        this.y = $$13;
        this.z = $$14;
    }

    @Deprecated
    public static DataResult<akq<dcw>> a(Dynamic<?> $$0) {
        Optional $$1 = $$0.asNumber().result();
        if ($$1.isPresent()) {
            int $$2 = ((Number)$$1.get()).intValue();
            if ($$2 == -1) {
                return DataResult.success(dcw.i);
            }
            if ($$2 == 0) {
                return DataResult.success(dcw.h);
            }
            if ($$2 == 1) {
                return DataResult.success(dcw.j);
            }
        }
        return dcw.g.parse($$0);
    }

    public static double a(dwy $$0, dwy $$1) {
        double $$2 = $$0.k();
        double $$3 = $$1.k();
        return $$2 / $$3;
    }

    public static Path a(akq<dcw> $$0, Path $$1) {
        if ($$0 == dcw.h) {
            return $$1;
        }
        if ($$0 == dcw.j) {
            return $$1.resolve("DIM1");
        }
        if ($$0 == dcw.i) {
            return $$1.resolve("DIM-1");
        }
        return $$1.resolve("dimensions").resolve($$0.a().b()).resolve($$0.a().a());
    }

    public boolean a() {
        return this.l.isPresent();
    }

    public float a(long $$0) {
        double $$1 = ayo.e((double)this.l.orElse($$0) / 24000.0 - 0.25);
        double $$2 = 0.5 - Math.cos($$1 * Math.PI) / 2.0;
        return (float)($$1 * 2.0 + $$2) / 3.0f;
    }

    public int b(long $$0) {
        return (int)($$0 / 24000L % 8L + 8L) % 8;
    }

    public boolean b() {
        return this.z.a();
    }

    public boolean c() {
        return this.z.b();
    }

    public bpw d() {
        return this.z.c();
    }

    public int e() {
        return this.z.d();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dwy.class, "fixedTime;hasSkyLight;hasCeiling;ultraWarm;natural;coordinateScale;bedWorks;respawnAnchorWorks;minY;height;logicalHeight;infiniburn;effectsLocation;ambientLight;monsterSettings", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dwy.class, "fixedTime;hasSkyLight;hasCeiling;ultraWarm;natural;coordinateScale;bedWorks;respawnAnchorWorks;minY;height;logicalHeight;infiniburn;effectsLocation;ambientLight;monsterSettings", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dwy.class, "fixedTime;hasSkyLight;hasCeiling;ultraWarm;natural;coordinateScale;bedWorks;respawnAnchorWorks;minY;height;logicalHeight;infiniburn;effectsLocation;ambientLight;monsterSettings", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"}, this, $$0);
    }

    public OptionalLong f() {
        return this.l;
    }

    public boolean g() {
        return this.m;
    }

    public boolean h() {
        return this.n;
    }

    public boolean i() {
        return this.o;
    }

    public boolean j() {
        return this.p;
    }

    public double k() {
        return this.q;
    }

    public boolean l() {
        return this.r;
    }

    public boolean m() {
        return this.s;
    }

    public int n() {
        return this.t;
    }

    public int o() {
        return this.u;
    }

    public int p() {
        return this.v;
    }

    public awu<dfy> q() {
        return this.w;
    }

    public akr r() {
        return this.x;
    }

    public float s() {
        return this.y;
    }

    public a t() {
        return this.z;
    }

    public static final class a
    extends Record {
        private final boolean b;
        private final boolean c;
        private final bpw d;
        private final int e;
        public static final MapCodec<a> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.BOOL.fieldOf("piglin_safe").forGetter(a::a), (App)Codec.BOOL.fieldOf("has_raids").forGetter(a::b), (App)bpw.b(0, 15).fieldOf("monster_spawn_light_level").forGetter(a::c), (App)Codec.intRange((int)0, (int)15).fieldOf("monster_spawn_block_light_limit").forGetter(a::d)).apply((Applicative)$$0, a::new));

        public a(boolean $$0, boolean $$1, bpw $$2, int $$3) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "piglinSafe;hasRaids;monsterSpawnLightTest;monsterSpawnBlockLightLimit", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "piglinSafe;hasRaids;monsterSpawnLightTest;monsterSpawnBlockLightLimit", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "piglinSafe;hasRaids;monsterSpawnLightTest;monsterSpawnBlockLightLimit", "b", "c", "d", "e"}, this, $$0);
        }

        public boolean a() {
            return this.b;
        }

        public boolean b() {
            return this.c;
        }

        public bpw c() {
            return this.d;
        }

        public int d() {
            return this.e;
        }
    }
}

