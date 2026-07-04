/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface bpv<P extends bpu> {
    public static final bpv<bps> a = bpv.a("constant", bps.b);
    public static final bpv<bqb> b = bpv.a("uniform", bqb.a);
    public static final bpv<bpq> c = bpv.a("clamped_normal", bpq.a);
    public static final bpv<bqa> d = bpv.a("trapezoid", bqa.a);

    public MapCodec<P> codec();

    public static <P extends bpu> bpv<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.J, $$0, () -> $$1);
    }
}

