/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Supplier;

public class cdz<U extends cdy<?>> {
    public static final cdz<cdi> a = cdz.a("dummy", cdi::new);
    public static final cdz<cdq> b = cdz.a("nearest_items", cdq::new);
    public static final cdz<cdr<btn>> c = cdz.a("nearest_living_entities", cdr::new);
    public static final cdz<cdv> d = cdz.a("nearest_players", cdv::new);
    public static final cdz<cdp> e = cdz.a("nearest_bed", cdp::new);
    public static final cdz<cdm> f = cdz.a("hurt_by", cdm::new);
    public static final cdz<cec> g = cdz.a("villager_hostiles", cec::new);
    public static final cdz<ceb> h = cdz.a("villager_babies", ceb::new);
    public static final cdz<cdw> i = cdz.a("secondary_pois", cdw::new);
    public static final cdz<cdk> j = cdz.a("golem_detected", cdk::new);
    public static final cdz<cdo<cgn>> k = cdz.a("armadillo_scare_detected", () -> new cdo<cgn>(5, cgn::j, cgn::gu, ccs.G, 80));
    public static final cdz<cdu> l = cdz.a("piglin_specific_sensor", cdu::new);
    public static final cdz<cdt> m = cdz.a("piglin_brute_specific_sensor", cdt::new);
    public static final cdz<cdl> n = cdz.a("hoglin_specific_sensor", cdl::new);
    public static final cdz<cdf> o = cdz.a("nearest_adult", cdf::new);
    public static final cdz<cdg> p = cdz.a("axolotl_attackables", cdg::new);
    public static final cdz<cea> q = cdz.a("axolotl_temptations", () -> new cea(cgr.a()));
    public static final cdz<cea> r = cdz.a("goat_temptations", () -> new cea(chf.a()));
    public static final cdz<cea> s = cdz.a("frog_temptations", () -> new cea(cgz.a()));
    public static final cdz<cea> t = cdz.a("camel_temptations", () -> new cea(cgw.b()));
    public static final cdz<cea> u = cdz.a("armadillo_temptations", () -> new cea(cgo.b()));
    public static final cdz<cdj> v = cdz.a("frog_attackables", cdj::new);
    public static final cdz<cdn> w = cdz.a("is_in_water", cdn::new);
    public static final cdz<ced> x = cdz.a("warden_entity_sensor", ced::new);
    public static final cdz<cea> y = cdz.a("sniffer_temptations", () -> new cea(chw.a()));
    public static final cdz<cdh> z = cdz.a("breeze_attack_entity_sensor", cdh::new);
    private final Supplier<U> A;

    private cdz(Supplier<U> $$0) {
        this.A = $$0;
    }

    public U a() {
        return (U)((cdy)this.A.get());
    }

    private static <U extends cdy<?>> cdz<U> a(String $$0, Supplier<U> $$1) {
        return jz.a(lt.A, akr.b($$0), new cdz<U>($$1));
    }
}

