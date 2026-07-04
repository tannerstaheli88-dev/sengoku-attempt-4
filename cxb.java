/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;

public class cxb {
    public static final akq<cxa> a = cxb.a("sentry");
    public static final akq<cxa> b = cxb.a("dune");
    public static final akq<cxa> c = cxb.a("coast");
    public static final akq<cxa> d = cxb.a("wild");
    public static final akq<cxa> e = cxb.a("ward");
    public static final akq<cxa> f = cxb.a("eye");
    public static final akq<cxa> g = cxb.a("vex");
    public static final akq<cxa> h = cxb.a("tide");
    public static final akq<cxa> i = cxb.a("snout");
    public static final akq<cxa> j = cxb.a("rib");
    public static final akq<cxa> k = cxb.a("spire");
    public static final akq<cxa> l = cxb.a("wayfinder");
    public static final akq<cxa> m = cxb.a("shaper");
    public static final akq<cxa> n = cxb.a("silence");
    public static final akq<cxa> o = cxb.a("raiser");
    public static final akq<cxa> p = cxb.a("host");
    public static final akq<cxa> q = cxb.a("flow");
    public static final akq<cxa> r = cxb.a("bolt");

    public static void a(qq<cxa> $$0) {
        cxb.a($$0, cut.xw, a);
        cxb.a($$0, cut.xx, b);
        cxb.a($$0, cut.xy, c);
        cxb.a($$0, cut.xz, d);
        cxb.a($$0, cut.xA, e);
        cxb.a($$0, cut.xB, f);
        cxb.a($$0, cut.xC, g);
        cxb.a($$0, cut.xD, h);
        cxb.a($$0, cut.xE, i);
        cxb.a($$0, cut.xF, j);
        cxb.a($$0, cut.xG, k);
        cxb.a($$0, cut.xH, l);
        cxb.a($$0, cut.xI, m);
        cxb.a($$0, cut.xJ, n);
        cxb.a($$0, cut.xK, o);
        cxb.a($$0, cut.xL, p);
        cxb.a($$0, cut.xM, q);
        cxb.a($$0, cut.xN, r);
    }

    public static Optional<jm.c<cxa>> a(jo.a $$0, cuq $$12) {
        return $$0.b(lu.aX).b().filter($$1 -> $$12.a(((cxa)$$1.a()).b())).findFirst();
    }

    public static void a(qq<cxa> $$0, cul $$1, akq<cxa> $$2) {
        cxa $$3 = new cxa($$2.a(), lt.g.e($$1), wz.c(ad.a("trim_pattern", $$2.a())), false);
        $$0.a($$2, $$3);
    }

    private static akq<cxa> a(String $$0) {
        return akq.a(lu.aX, akr.b($$0));
    }
}

