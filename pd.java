/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class pd {
    private static final kc a = new kc().a(lu.aK, qt::a).a(lu.aH, qr::a).a(lu.aI, rr::a).a(lu.aQ, sg::a).a(lu.aR, rc::a).a(lu.aT, rb::a).a(lu.aS, qy::a).a(lu.aU, qx::a).a(lu.aF, rj::a).a(lu.aZ, del::a).a(lu.aP, qu::a).a(lu.aJ, dzf::a).a(lu.aO, dzd::a).a(lu.aY, ejh::a).a(lu.aN, ehs::a).a(lu.aG, wv::a).a(lu.aX, cxb::a).a(lu.aW, cwz::a).a(lu.m, cgj::a).a(lu.X, cje::a).a(lu.s, brn::a).a(lu.d, dpz::a).a(lu.aL, dah::a).a(lu.aM, dbp::a).a(lu.L, cux::a);

    private static void a(jo.a $$0) {
        pd.a($$0.b(lu.aQ), $$0.b(lu.aF));
    }

    public static void a(jn<eiv> $$0, jo<ddw> $$12) {
        $$12.b().forEach($$1 -> {
            akr $$2 = $$1.h().a();
            List<jq<eiv>> $$32 = ((ddw)$$1.a()).d().b();
            $$32.stream().flatMap(jq::a).forEach($$3 -> $$3.d().ifLeft($$2 -> {
                Object $$3 = $$0.b((akq<eiv>)$$2);
                if (!pd.a((eiv)$$3.a())) {
                    ad.b("Placed feature " + String.valueOf($$2.a()) + " in biome " + String.valueOf($$2) + " is missing BiomeFilter.biome()");
                }
            }).ifRight($$1 -> {
                if (!pd.a($$1)) {
                    ad.b("Placed inline feature in biome " + String.valueOf($$1) + " is missing BiomeFilter.biome()");
                }
            }));
        });
    }

    private static boolean a(eiv $$0) {
        return $$0.c().contains(eii.a());
    }

    public static jo.a a() {
        ka.b $$0 = ka.a(lt.aA);
        jo.a $$1 = a.a($$0);
        pd.a($$1);
        return $$1;
    }
}

