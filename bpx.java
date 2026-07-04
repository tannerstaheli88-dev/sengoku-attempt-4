/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface bpx<P extends bpw> {
    public static final bpx<bpt> a = bpx.a("constant", bpt.b);
    public static final bpx<bqc> b = bpx.a("uniform", bqc.a);
    public static final bpx<bpo> c = bpx.a("biased_to_bottom", bpo.a);
    public static final bpx<bpp> d = bpx.a("clamped", bpp.a);
    public static final bpx<bqd> e = bpx.a("weighted_list", bqd.a);
    public static final bpx<bpr> f = bpx.a("clamped_normal", bpr.a);

    public MapCodec<P> codec();

    public static <P extends bpw> bpx<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.K, $$0, () -> $$1);
    }
}

