/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class efv<P extends efu> {
    public static final efv<efp> a = efv.a("blob_foliage_placer", efp.a);
    public static final efv<ega> b = efv.a("spruce_foliage_placer", ega.a);
    public static final efv<efy> c = efv.a("pine_foliage_placer", efy.a);
    public static final efv<efo> d = efv.a("acacia_foliage_placer", efo.a);
    public static final efv<efq> e = efv.a("bush_foliage_placer", efq.c);
    public static final efv<eft> f = efv.a("fancy_foliage_placer", eft.c);
    public static final efv<efw> g = efv.a("jungle_foliage_placer", efw.a);
    public static final efv<efx> h = efv.a("mega_pine_foliage_placer", efx.a);
    public static final efv<efs> i = efv.a("dark_oak_foliage_placer", efs.a);
    public static final efv<efz> j = efv.a("random_spread_foliage_placer", efz.a);
    public static final efv<efr> k = efv.a("cherry_foliage_placer", efr.a);
    private final MapCodec<P> l;

    private static <P extends efu> efv<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.U, $$0, new efv<P>($$1));
    }

    private efv(MapCodec<P> $$0) {
        this.l = $$0;
    }

    public MapCodec<P> a() {
        return this.l;
    }
}

