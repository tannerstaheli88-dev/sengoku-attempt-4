/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface cze<T extends cyz<?>> {
    public static final cze<czh> a = cze.a("crafting_shaped", new czh.a());
    public static final cze<czj> b = cze.a("crafting_shapeless", new czj.a());
    public static final cze<cyi> c = cze.a("crafting_special_armordye", new czn<cyi>(cyi::new));
    public static final cze<cyl> d = cze.a("crafting_special_bookcloning", new czn<cyl>(cyl::new));
    public static final cze<cyx> e = cze.a("crafting_special_mapcloning", new czn<cyx>(cyx::new));
    public static final cze<cyy> f = cze.a("crafting_special_mapextending", new czn<cyy>(cyy::new));
    public static final cze<cyt> g = cze.a("crafting_special_firework_rocket", new czn<cyt>(cyt::new));
    public static final cze<cyv> h = cze.a("crafting_special_firework_star", new czn<cyv>(cyv::new));
    public static final cze<cyu> i = cze.a("crafting_special_firework_star_fade", new czn<cyu>(cyu::new));
    public static final cze<czy> j = cze.a("crafting_special_tippedarrow", new czn<czy>(czy::new));
    public static final cze<cyj> k = cze.a("crafting_special_bannerduplicate", new czn<cyj>(cyj::new));
    public static final cze<czk> l = cze.a("crafting_special_shielddecoration", new czn<czk>(czk::new));
    public static final cze<czl> m = cze.a("crafting_special_shulkerboxcoloring", new czn<czl>(czl::new));
    public static final cze<czx> n = cze.a("crafting_special_suspiciousstew", new czn<czx>(czx::new));
    public static final cze<czg> o = cze.a("crafting_special_repairitem", new czn<czg>(czg::new));
    public static final cze<czq> p = cze.a("smelting", new czm<czq>(czq::new, 200));
    public static final cze<cyk> q = cze.a("blasting", new czm<cyk>(cyk::new, 100));
    public static final cze<czv> r = cze.a("smoking", new czm<czv>(czv::new, 100));
    public static final cze<cym> s = cze.a("campfire_cooking", new czm<cym>(cym::new, 100));
    public static final cze<czw> t = cze.a("stonecutting", new czo.b<czw>(czw::new));
    public static final cze<czt> u = cze.a("smithing_transform", new czt.a());
    public static final cze<czu> v = cze.a("smithing_trim", new czu.a());
    public static final cze<cys> w = cze.a("crafting_decorated_pot", new czn<cys>(cys::new));

    public MapCodec<T> a();

    public yx<wk, T> b();

    public static <S extends cze<T>, T extends cyz<?>> S a(String $$0, S $$1) {
        return (S)jz.a(lt.r, $$0, $$1);
    }
}

