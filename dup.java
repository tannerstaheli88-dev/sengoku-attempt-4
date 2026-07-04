/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 */
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.stream.Stream;

public final class dup
extends Record {
    private final String m;
    private final dtr n;
    private final dnm o;
    private final dnm p;
    private final avo q;
    private final avo r;
    private static final Map<String, dup> s = new Object2ObjectArrayMap();
    public static final Codec<dup> a = Codec.stringResolver(dup::b, s::get);
    public static final dup b = dup.a(new dup("oak", dtr.g));
    public static final dup c = dup.a(new dup("spruce", dtr.h));
    public static final dup d = dup.a(new dup("birch", dtr.i));
    public static final dup e = dup.a(new dup("acacia", dtr.j));
    public static final dup f = dup.a(new dup("cherry", dtr.k, dnm.aU, dnm.aX, avp.eM, avp.eN));
    public static final dup g = dup.a(new dup("jungle", dtr.l));
    public static final dup h = dup.a(new dup("dark_oak", dtr.m));
    public static final dup i = dup.a(new dup("crimson", dtr.n, dnm.aT, dnm.aQ, avp.qW, avp.qX));
    public static final dup j = dup.a(new dup("warped", dtr.o, dnm.aT, dnm.aQ, avp.qW, avp.qX));
    public static final dup k = dup.a(new dup("mangrove", dtr.p));
    public static final dup l = dup.a(new dup("bamboo", dtr.q, dnm.aS, dnm.aR, avp.bw, avp.bx));

    public dup(String $$0, dtr $$1) {
        this($$0, $$1, dnm.b, dnm.aP, avp.iI, avp.iJ);
    }

    public dup(String $$0, dtr $$1, dnm $$2, dnm $$3, avo $$4, avo $$5) {
        this.m = $$0;
        this.n = $$1;
        this.o = $$2;
        this.p = $$3;
        this.q = $$4;
        this.r = $$5;
    }

    private static dup a(dup $$0) {
        s.put($$0.b(), $$0);
        return $$0;
    }

    public static Stream<dup> a() {
        return s.values().stream();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dup.class, "name;setType;soundType;hangingSignSoundType;fenceGateClose;fenceGateOpen", "m", "n", "o", "p", "q", "r"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dup.class, "name;setType;soundType;hangingSignSoundType;fenceGateClose;fenceGateOpen", "m", "n", "o", "p", "q", "r"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dup.class, "name;setType;soundType;hangingSignSoundType;fenceGateClose;fenceGateOpen", "m", "n", "o", "p", "q", "r"}, this, $$0);
    }

    public String b() {
        return this.m;
    }

    public dtr c() {
        return this.n;
    }

    public dnm d() {
        return this.o;
    }

    public dnm e() {
        return this.p;
    }

    public avo f() {
        return this.q;
    }

    public avo g() {
        return this.r;
    }
}

