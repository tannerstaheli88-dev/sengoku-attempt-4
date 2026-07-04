/*
 * Decompiled with CFR 0.152.
 */
public class cgj {
    public static final akq<cgi> a = cgj.a("pale");
    public static final akq<cgi> b = cgj.a("spotted");
    public static final akq<cgi> c = cgj.a("snowy");
    public static final akq<cgi> d = cgj.a("black");
    public static final akq<cgi> e = cgj.a("ashen");
    public static final akq<cgi> f = cgj.a("rusty");
    public static final akq<cgi> g = cgj.a("woods");
    public static final akq<cgi> h = cgj.a("chestnut");
    public static final akq<cgi> i = cgj.a("striped");
    public static final akq<cgi> j = a;

    private static akq<cgi> a(String $$0) {
        return akq.a(lu.m, akr.b($$0));
    }

    static void a(qq<cgi> $$0, akq<cgi> $$1, String $$2, akq<ddw> $$3) {
        cgj.a($$0, $$1, $$2, jq.a($$0.a(lu.aF).b($$3)));
    }

    static void a(qq<cgi> $$0, akq<cgi> $$1, String $$2, awu<ddw> $$3) {
        cgj.a($$0, $$1, $$2, $$0.a(lu.aF).b($$3));
    }

    static void a(qq<cgi> $$0, akq<cgi> $$1, String $$2, jq<ddw> $$3) {
        akr $$4 = akr.b("entity/wolf/" + $$2);
        akr $$5 = akr.b("entity/wolf/" + $$2 + "_tame");
        akr $$6 = akr.b("entity/wolf/" + $$2 + "_angry");
        $$0.a($$1, new cgi($$4, $$5, $$6, $$3));
    }

    public static jm<cgi> a(ka $$0, jm<ddw> $$12) {
        jz<cgi> $$2 = $$0.d(lu.m);
        return $$2.i().filter($$1 -> ((cgi)$$1.a()).d().a($$12)).findFirst().or(() -> $$2.b(j)).or($$2::a).orElseThrow();
    }

    public static void a(qq<cgi> $$0) {
        cgj.a($$0, a, "wolf", ded.p);
        cgj.a($$0, b, "wolf_spotted", awd.k);
        cgj.a($$0, c, "wolf_snowy", ded.F);
        cgj.a($$0, d, "wolf_black", ded.n);
        cgj.a($$0, e, "wolf_ashen", ded.q);
        cgj.a($$0, f, "wolf_rusty", awd.i);
        cgj.a($$0, g, "wolf_woods", ded.i);
        cgj.a($$0, h, "wolf_chestnut", ded.o);
        cgj.a($$0, i, "wolf_striped", awd.f);
    }
}

