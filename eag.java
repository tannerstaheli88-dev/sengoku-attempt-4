/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface eag<P extends eaf> {
    public static final eag<eal> a = eag.a("matching_blocks", eal.a);
    public static final eag<eak> b = eag.a("matching_block_tag", eak.e);
    public static final eag<eam> c = eag.a("matching_fluids", eam.a);
    public static final eag<eai> d = eag.a("has_sturdy_face", eai.a);
    public static final eag<eap> e = eag.a("solid", eap.a);
    public static final eag<eao> f = eag.a("replaceable", eao.a);
    public static final eag<eat> g = eag.a("would_survive", eat.a);
    public static final eag<eaj> h = eag.a("inside_world_bounds", eaj.a);
    public static final eag<eae> i = eag.a("any_of", eae.a);
    public static final eag<ead> j = eag.a("all_of", ead.a);
    public static final eag<ean> k = eag.a("not", ean.a);
    public static final eag<ear> l = eag.a("true", ear.e);
    public static final eag<eas> m = eag.a("unobstructed", eas.a);

    public MapCodec<P> codec();

    private static <P extends eaf> eag<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.M, $$0, () -> $$1);
    }
}

