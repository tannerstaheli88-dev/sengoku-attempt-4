/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Function;

public final class dze
extends Record {
    private final dyr b;
    private final dyr c;
    private final dyr d;
    private final dyr e;
    private final dyr f;
    private final dyr g;
    private final dyr h;
    private final dyr i;
    private final dyr j;
    private final dyr k;
    private final dyr l;
    private final dyr m;
    private final dyr n;
    private final dyr o;
    private final dyr p;
    public static final Codec<dze> a = RecordCodecBuilder.create($$0 -> $$0.group(dze.a("barrier", dze::a), dze.a("fluid_level_floodedness", dze::b), dze.a("fluid_level_spread", dze::c), dze.a("lava", dze::d), dze.a("temperature", dze::e), dze.a("vegetation", dze::f), dze.a("continents", dze::g), dze.a("erosion", dze::h), dze.a("depth", dze::i), dze.a("ridges", dze::j), dze.a("initial_density_without_jaggedness", dze::k), dze.a("final_density", dze::l), dze.a("vein_toggle", dze::m), dze.a("vein_ridged", dze::n), dze.a("vein_gap", dze::o)).apply((Applicative)$$0, dze::new));

    public dze(dyr $$0, dyr $$1, dyr $$2, dyr $$3, dyr $$4, dyr $$5, dyr $$6, dyr $$7, dyr $$8, dyr $$9, dyr $$10, dyr $$11, dyr $$12, dyr $$13, dyr $$14) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
        this.i = $$7;
        this.j = $$8;
        this.k = $$9;
        this.l = $$10;
        this.m = $$11;
        this.n = $$12;
        this.o = $$13;
        this.p = $$14;
    }

    private static RecordCodecBuilder<dze, dyr> a(String $$0, Function<dze, dyr> $$1) {
        return dyr.d.fieldOf($$0).forGetter($$1);
    }

    public dze a(dyr.f $$0) {
        return new dze(this.b.a($$0), this.c.a($$0), this.d.a($$0), this.e.a($$0), this.f.a($$0), this.g.a($$0), this.h.a($$0), this.i.a($$0), this.j.a($$0), this.k.a($$0), this.l.a($$0), this.m.a($$0), this.n.a($$0), this.o.a($$0), this.p.a($$0));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dze.class, "barrierNoise;fluidLevelFloodednessNoise;fluidLevelSpreadNoise;lavaNoise;temperature;vegetation;continents;erosion;depth;ridges;initialDensityWithoutJaggedness;finalDensity;veinToggle;veinRidged;veinGap", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dze.class, "barrierNoise;fluidLevelFloodednessNoise;fluidLevelSpreadNoise;lavaNoise;temperature;vegetation;continents;erosion;depth;ridges;initialDensityWithoutJaggedness;finalDensity;veinToggle;veinRidged;veinGap", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dze.class, "barrierNoise;fluidLevelFloodednessNoise;fluidLevelSpreadNoise;lavaNoise;temperature;vegetation;continents;erosion;depth;ridges;initialDensityWithoutJaggedness;finalDensity;veinToggle;veinRidged;veinGap", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p"}, this, $$0);
    }

    public dyr a() {
        return this.b;
    }

    public dyr b() {
        return this.c;
    }

    public dyr c() {
        return this.d;
    }

    public dyr d() {
        return this.e;
    }

    public dyr e() {
        return this.f;
    }

    public dyr f() {
        return this.g;
    }

    public dyr g() {
        return this.h;
    }

    public dyr h() {
        return this.i;
    }

    public dyr i() {
        return this.j;
    }

    public dyr j() {
        return this.k;
    }

    public dyr k() {
        return this.l;
    }

    public dyr l() {
        return this.m;
    }

    public dyr m() {
        return this.n;
    }

    public dyr n() {
        return this.o;
    }

    public dyr o() {
        return this.p;
    }
}

