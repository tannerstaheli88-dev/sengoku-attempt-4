/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface eiz<P extends eiy> {
    public static final eiz<eij> a = eiz.a("block_predicate_filter", eij.a);
    public static final eiz<ejb> b = eiz.a("rarity_filter", ejb.a);
    public static final eiz<ejd> c = eiz.a("surface_relative_threshold_filter", ejd.a);
    public static final eiz<eje> d = eiz.a("surface_water_depth_filter", eje.a);
    public static final eiz<eii> e = eiz.a("biome", eii.a);
    public static final eiz<ein> f = eiz.a("count", ein.a);
    public static final eiz<eit> g = eiz.a("noise_based_count", eit.a);
    public static final eiz<eiu> h = eiz.a("noise_threshold_count", eiu.a);
    public static final eiz<eim> i = eiz.a("count_on_every_layer", eim.a);
    public static final eiz<eio> j = eiz.a("environment_scan", eio.a);
    public static final eiz<eir> k = eiz.a("heightmap", eir.a);
    public static final eiz<eiq> l = eiz.a("height_range", eiq.a);
    public static final eiz<eis> m = eiz.a("in_square", eis.a);
    public static final eiz<eja> n = eiz.a("random_offset", eja.a);
    public static final eiz<eik> o = eiz.a("carving_mask", eik.a);
    public static final eiz<eip> p = eiz.a("fixed_placement", eip.a);

    public MapCodec<P> codec();

    private static <P extends eiy> eiz<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.S, $$0, () -> $$1);
    }
}

