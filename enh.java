/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface enh<P extends eng> {
    public static final enh<enf> a = enh.a("always_true", enf.a);
    public static final enh<enc> b = enh.a("linear_pos", enc.a);
    public static final enh<emr> c = enh.a("axis_aligned_linear_pos", emr.a);

    public MapCodec<P> codec();

    public static <P extends eng> enh<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.o, $$0, () -> $$1);
    }
}

