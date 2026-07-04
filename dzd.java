/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class dzd
extends Record {
    private final dzg j;
    private final dtc k;
    private final dtc l;
    private final dze m;
    private final dzp.o n;
    private final List<def.d> o;
    private final int p;
    private final boolean q;
    private final boolean r;
    private final boolean s;
    private final boolean t;
    public static final Codec<dzd> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dzg.a.fieldOf("noise").forGetter(dzd::f), (App)dtc.b.fieldOf("default_block").forGetter(dzd::g), (App)dtc.b.fieldOf("default_fluid").forGetter(dzd::h), (App)dze.a.fieldOf("noise_router").forGetter(dzd::i), (App)dzp.o.b.fieldOf("surface_rule").forGetter(dzd::j), (App)def.d.a.listOf().fieldOf("spawn_target").forGetter(dzd::k), (App)Codec.INT.fieldOf("sea_level").forGetter(dzd::l), (App)Codec.BOOL.fieldOf("disable_mob_generation").forGetter(dzd::a), (App)Codec.BOOL.fieldOf("aquifers_enabled").forGetter(dzd::b), (App)Codec.BOOL.fieldOf("ore_veins_enabled").forGetter(dzd::c), (App)Codec.BOOL.fieldOf("legacy_random_source").forGetter(dzd::n)).apply((Applicative)$$0, dzd::new));
    public static final Codec<jm<dzd>> b = akn.a(lu.aO, a);
    public static final akq<dzd> c = akq.a(lu.aO, akr.b("overworld"));
    public static final akq<dzd> d = akq.a(lu.aO, akr.b("large_biomes"));
    public static final akq<dzd> e = akq.a(lu.aO, akr.b("amplified"));
    public static final akq<dzd> f = akq.a(lu.aO, akr.b("nether"));
    public static final akq<dzd> g = akq.a(lu.aO, akr.b("end"));
    public static final akq<dzd> h = akq.a(lu.aO, akr.b("caves"));
    public static final akq<dzd> i = akq.a(lu.aO, akr.b("floating_islands"));

    public dzd(dzg $$0, dtc $$1, dtc $$2, dze $$3, dzp.o $$4, List<def.d> $$5, int $$6, boolean $$7, boolean $$8, boolean $$9, boolean $$10) {
        this.j = $$0;
        this.k = $$1;
        this.l = $$2;
        this.m = $$3;
        this.n = $$4;
        this.o = $$5;
        this.p = $$6;
        this.q = $$7;
        this.r = $$8;
        this.s = $$9;
        this.t = $$10;
    }

    @Deprecated
    public boolean a() {
        return this.q;
    }

    public boolean b() {
        return this.r;
    }

    public boolean c() {
        return this.s;
    }

    public dzx.a d() {
        return this.t ? dzx.a.a : dzx.a.b;
    }

    public static void a(qq<dzd> $$0) {
        $$0.a(c, dzd.a($$0, false, false));
        $$0.a(d, dzd.a($$0, false, true));
        $$0.a(e, dzd.a($$0, true, false));
        $$0.a(f, dzd.c($$0));
        $$0.a(g, dzd.b($$0));
        $$0.a(h, dzd.d($$0));
        $$0.a(i, dzd.e($$0));
    }

    private static dzd b(qq<?> $$0) {
        return new dzd(dzg.d, dga.fz.o(), dga.a.o(), dzf.a($$0.a(lu.aJ)), rd.c(), List.of(), 0, true, false, false, true);
    }

    private static dzd c(qq<?> $$0) {
        return new dzd(dzg.c, dga.dV.o(), dga.H.o(), dzf.a($$0.a(lu.aJ), $$0.a(lu.aP)), rd.b(), List.of(), 32, false, false, false, true);
    }

    private static dzd a(qq<?> $$0, boolean $$1, boolean $$2) {
        return new dzd(dzg.b, dga.b.o(), dga.G.o(), dzf.a($$0.a(lu.aJ), $$0.a(lu.aP), $$2, $$1), rd.a(), new dem().a(), 63, false, true, true, false);
    }

    private static dzd d(qq<?> $$0) {
        return new dzd(dzg.e, dga.b.o(), dga.G.o(), dzf.b($$0.a(lu.aJ), $$0.a(lu.aP)), rd.a(false, true, true), List.of(), 32, false, false, false, true);
    }

    private static dzd e(qq<?> $$0) {
        return new dzd(dzg.f, dga.b.o(), dga.G.o(), dzf.c($$0.a(lu.aJ), $$0.a(lu.aP)), rd.a(false, false, false), List.of(), -64, false, false, false, true);
    }

    public static dzd e() {
        return new dzd(dzg.b, dga.b.o(), dga.a.o(), dzf.a(), rd.d(), List.of(), 63, true, false, false, false);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dzd.class, "noiseSettings;defaultBlock;defaultFluid;noiseRouter;surfaceRule;spawnTarget;seaLevel;disableMobGeneration;aquifersEnabled;oreVeinsEnabled;useLegacyRandomSource", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dzd.class, "noiseSettings;defaultBlock;defaultFluid;noiseRouter;surfaceRule;spawnTarget;seaLevel;disableMobGeneration;aquifersEnabled;oreVeinsEnabled;useLegacyRandomSource", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dzd.class, "noiseSettings;defaultBlock;defaultFluid;noiseRouter;surfaceRule;spawnTarget;seaLevel;disableMobGeneration;aquifersEnabled;oreVeinsEnabled;useLegacyRandomSource", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t"}, this, $$0);
    }

    public dzg f() {
        return this.j;
    }

    public dtc g() {
        return this.k;
    }

    public dtc h() {
        return this.l;
    }

    public dze i() {
        return this.m;
    }

    public dzp.o j() {
        return this.n;
    }

    public List<def.d> k() {
        return this.o;
    }

    public int l() {
        return this.p;
    }

    public boolean m() {
        return this.r;
    }

    public boolean n() {
        return this.t;
    }
}

