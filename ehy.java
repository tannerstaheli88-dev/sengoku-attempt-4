/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface ehy<P extends ehx> {
    public static final ehy<ehw> a = ehy.a("constant", ehw.b);
    public static final ehy<eia> b = ehy.a("uniform", eia.a);
    public static final ehy<ehv> c = ehy.a("biased_to_bottom", ehv.a);
    public static final ehy<eib> d = ehy.a("very_biased_to_bottom", eib.a);
    public static final ehy<ehz> e = ehy.a("trapezoid", ehz.a);
    public static final ehy<eic> f = ehy.a("weighted_list", eic.a);

    public MapCodec<P> codec();

    private static <P extends ehx> ehy<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.L, $$0, () -> $$1);
    }
}

