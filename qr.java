/*
 * Decompiled with CFR 0.152.
 */
public class qr {
    public static final akq<ebc<?>> a = qr.a("cave");
    public static final akq<ebc<?>> b = qr.a("cave_extra_underground");
    public static final akq<ebc<?>> c = qr.a("canyon");
    public static final akq<ebc<?>> d = qr.a("nether_cave");

    private static akq<ebc<?>> a(String $$0) {
        return akq.a(lu.aH, akr.b($$0));
    }

    public static void a(qq<ebc<?>> $$0) {
        jn<dfy> $$1 = $$0.a(lu.f);
        $$0.a(a, ebe.a.a(new eba(0.15f, eia.a(dzs.b(8), dzs.a(180)), bqb.b(0.1f, 0.9f), dzs.b(8), eay.a(false, dga.oS.o()), $$1.b(awe.bj), bqb.b(0.7f, 1.4f), bqb.b(0.8f, 1.3f), bqb.b(-1.0f, -0.4f))));
        $$0.a(b, ebe.a.a(new eba(0.07f, eia.a(dzs.b(8), dzs.a(47)), bqb.b(0.1f, 0.9f), dzs.b(8), eay.a(false, dga.gv.o()), $$1.b(awe.bj), bqb.b(0.7f, 1.4f), bqb.b(0.8f, 1.3f), bqb.b(-1.0f, -0.4f))));
        $$0.a(c, ebe.c.a(new eav(0.01f, eia.a(dzs.a(10), dzs.a(67)), bps.a(3.0f), dzs.b(8), eay.a(false, dga.oT.o()), $$1.b(awe.bj), bqb.b(-0.125f, 0.125f), new eav.a(bqb.b(0.75f, 1.0f), bqa.a(0.0f, 6.0f, 2.0f), 3, bqb.b(0.75f, 1.0f), 1.0f, 0.0f))));
        $$0.a(d, ebe.b.a(new eba(0.2f, eia.a(dzs.a(0), dzs.c(1)), bps.a(0.5f), dzs.b(10), $$1.b(awe.bk), bps.a(1.0f), bps.a(1.0f), bps.a(-0.7f))));
    }
}

