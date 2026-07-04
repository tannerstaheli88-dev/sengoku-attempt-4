/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class ehn<P extends ehm> {
    public static final ehn<ehl> a = ehn.a("straight_trunk_placer", ehl.a);
    public static final ehn<ehi> b = ehn.a("forking_trunk_placer", ehi.a);
    public static final ehn<ehj> c = ehn.a("giant_trunk_placer", ehj.a);
    public static final ehn<ehk> d = ehn.a("mega_jungle_trunk_placer", ehk.b);
    public static final ehn<ehg> e = ehn.a("dark_oak_trunk_placer", ehg.a);
    public static final ehn<ehh> f = ehn.a("fancy_trunk_placer", ehh.a);
    public static final ehn<ehe> g = ehn.a("bending_trunk_placer", ehe.a);
    public static final ehn<eho> h = ehn.a("upwards_branching_trunk_placer", eho.a);
    public static final ehn<ehf> i = ehn.a("cherry_trunk_placer", ehf.a);
    private final MapCodec<P> j;

    private static <P extends ehm> ehn<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.V, $$0, new ehn<P>($$1));
    }

    private ehn(MapCodec<P> $$0) {
        this.j = $$0;
    }

    public MapCodec<P> a() {
        return this.j;
    }
}

