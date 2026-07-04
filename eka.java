/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface eka<S extends ejr> {
    public static final eka<ell> a = eka.a("buried_treasure", ell.d);
    public static final eka<eln> b = eka.a("desert_pyramid", eln.d);
    public static final eka<elp> c = eka.a("end_city", elp.d);
    public static final eka<ely> d = eka.a("fortress", ely.e);
    public static final eka<elr> e = eka.a("igloo", elr.d);
    public static final eka<els> f = eka.a("jigsaw", els.i);
    public static final eka<elu> g = eka.a("jungle_temple", elu.d);
    public static final eka<elw> h = eka.a("mineshaft", elw.d);
    public static final eka<ema> i = eka.a("nether_fossil", ema.d);
    public static final eka<emc> j = eka.a("ocean_monument", emc.d);
    public static final eka<eme> k = eka.a("ocean_ruin", eme.d);
    public static final eka<emg> l = eka.a("ruined_portal", emg.d);
    public static final eka<emi> m = eka.a("shipwreck", emi.d);
    public static final eka<emk> n = eka.a("stronghold", emk.d);
    public static final eka<emm> o = eka.a("swamp_hut", emm.d);
    public static final eka<emo> p = eka.a("woodland_mansion", emo.d);

    public MapCodec<S> codec();

    private static <S extends ejr> eka<S> a(String $$0, MapCodec<S> $$1) {
        return jz.a(lt.R, $$0, () -> $$1);
    }
}

