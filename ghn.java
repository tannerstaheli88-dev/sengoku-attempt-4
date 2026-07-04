/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;

public class ghn
implements ggz<drs> {
    private static final String a = "stick";
    private static final int b = -988212;
    private static final int c = ayo.h(16);
    private static final float d = 0.6666667f;
    private static final exc e = new exc(0.0, 0.3333333432674408, 0.046666666865348816);
    private final Map<dup, a> f = (Map)dup.a().collect(ImmutableMap.toImmutableMap($$0 -> $$0, $$1 -> new a($$02.a(fyj.a($$1)))));
    private final fhx g;

    public ghn(gha.a $$02) {
        this.g = $$02.f();
    }

    @Override
    public void a(drs $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        dtc $$6 = $$0.n();
        dmz $$7 = (dmz)$$6.b();
        dup $$8 = dmz.a($$7);
        a $$9 = this.f.get($$8);
        $$9.b.k = $$6.b() instanceof dnu;
        this.a($$0, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9);
    }

    public float b() {
        return 0.6666667f;
    }

    public float c() {
        return 0.6666667f;
    }

    void a(drs $$0, fbi $$1, gez $$2, int $$3, int $$4, dtc $$5, dmz $$6, dup $$7, fwg $$8) {
        $$1.a();
        this.a($$1, -$$6.g($$5), $$5);
        this.a($$1, $$2, $$3, $$4, $$7, $$8);
        this.a($$0.aD_(), $$0.j(), $$1, $$2, $$3, $$0.b(), $$0.c(), true);
        this.a($$0.aD_(), $$0.k(), $$1, $$2, $$3, $$0.b(), $$0.c(), false);
        $$1.b();
    }

    void a(fbi $$0, float $$1, dtc $$2) {
        $$0.a(0.5f, 0.75f * this.b(), 0.5f);
        $$0.a(a.d.rotationDegrees($$1));
        if (!($$2.b() instanceof dnu)) {
            $$0.a(0.0f, -0.3125f, -0.4375f);
        }
    }

    void a(fbi $$0, gez $$1, int $$2, int $$3, dup $$4, fwg $$5) {
        $$0.a();
        float $$6 = this.b();
        $$0.b($$6, -$$6, -$$6);
        gsq $$7 = this.a($$4);
        fbm $$8 = $$7.a($$1, $$5::a);
        this.a($$0, $$2, $$3, $$5, $$8);
        $$0.b();
    }

    void a(fbi $$0, int $$1, int $$2, fwg $$3, fbm $$4) {
        a $$5 = (a)$$3;
        $$5.a.a($$0, $$4, $$1, $$2);
    }

    gsq a(dup $$0) {
        return gfo.a($$0);
    }

    void a(jd $$0, drt $$12, fbi $$2, gez $$3, int $$4, int $$5, int $$6, boolean $$7) {
        int $$16;
        boolean $$15;
        int $$14;
        $$2.a();
        this.a($$2, $$7, this.d());
        int $$8 = ghn.a($$12);
        int $$9 = 4 * $$5 / 2;
        aya[] $$10 = $$12.a(fgo.Q().aQ(), (wz $$1) -> {
            List<aya> $$2 = this.g.c((xe)$$1, $$6);
            return $$2.isEmpty() ? aya.a : $$2.get(0);
        });
        if ($$12.a()) {
            int $$11 = $$12.b().g();
            boolean $$122 = ghn.a($$0, $$11);
            int $$13 = 0xF000F0;
        } else {
            $$14 = $$8;
            $$15 = false;
            $$16 = $$4;
        }
        for (int $$17 = 0; $$17 < 4; ++$$17) {
            aya $$18 = $$10[$$17];
            float $$19 = -this.g.a($$18) / 2;
            if ($$15) {
                this.g.a($$18, $$19, $$17 * $$5 - $$9, $$14, $$8, $$2.c().a(), $$3, $$16);
                continue;
            }
            this.g.a($$18, $$19, (float)($$17 * $$5 - $$9), $$14, false, $$2.c().a(), $$3, fhx.a.c, 0, $$16);
        }
        $$2.b();
    }

    private void a(fbi $$0, boolean $$1, exc $$2) {
        if (!$$1) {
            $$0.a(a.d.rotationDegrees(180.0f));
        }
        float $$3 = 0.015625f * this.c();
        $$0.a($$2.c, $$2.d, $$2.e);
        $$0.b($$3, -$$3, $$3);
    }

    exc d() {
        return e;
    }

    static boolean a(jd $$0, int $$1) {
        if ($$1 == cti.p.g()) {
            return true;
        }
        fgo $$2 = fgo.Q();
        geb $$3 = $$2.s;
        if ($$3 != null && $$2.m.aB().a() && $$3.gw()) {
            return true;
        }
        bsr $$4 = $$2.an();
        return $$4 != null && $$4.g(exc.b($$0)) < (double)c;
    }

    public static int a(drt $$0) {
        int $$1 = $$0.b().g();
        if ($$1 == cti.p.g() && $$0.a()) {
            return -988212;
        }
        double $$2 = 0.4;
        int $$3 = (int)((double)axy.b.b($$1) * 0.4);
        int $$4 = (int)((double)axy.b.c($$1) * 0.4);
        int $$5 = (int)((double)axy.b.d($$1) * 0.4);
        return axy.b.a(0, $$3, $$4, $$5);
    }

    public static a a(fyg $$0, dup $$1) {
        return new a($$0.a(fyj.a($$1)));
    }

    public static fyq f() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("sign", fyp.c().a(0, 0).a(-12.0f, -14.0f, -1.0f, 24.0f, 12.0f, 2.0f), fym.a);
        $$1.a(a, fyp.c().a(0, 14).a(-1.0f, -2.0f, -1.0f, 2.0f, 14.0f, 2.0f), fym.a);
        return fyq.a($$0, 64, 32);
    }

    public static final class a
    extends fwg {
        public final fyk a;
        public final fyk b;

        public a(fyk $$0) {
            super(gfh::e);
            this.a = $$0;
            this.b = $$0.b(ghn.a);
        }

        @Override
        public void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4) {
            this.a.a($$0, $$1, $$2, $$3, $$4);
        }
    }
}

