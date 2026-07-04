/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.function.Predicate;

public class cuz
extends cul {
    public cuz(cul.a $$0) {
        super($$0);
    }

    @Override
    public bqr a(cyf $$0) {
        jd $$2;
        dcw $$1 = $$0.q();
        dtc $$3 = $$1.a_($$2 = $$0.a());
        if ($$3.a(awe.T)) {
            cmx $$4 = $$0.o();
            if (!$$1.B && $$4 != null) {
                cuz.a($$4, $$1, $$2);
            }
            return bqr.a($$1.B);
        }
        return bqr.e;
    }

    public static bqr a(cmx $$0, dcw $$12, jd $$2) {
        cjb $$3 = null;
        List<btk> $$4 = cuz.a($$12, $$2, (btk $$1) -> $$1.A() == $$0);
        for (btk $$5 : $$4) {
            if ($$3 == null) {
                $$3 = cjb.b($$12, $$2);
                $$3.v();
            }
            $$5.b((bsr)$$3, true);
        }
        if (!$$4.isEmpty()) {
            $$12.a(dxz.b, $$2, dxz.a.a($$0));
            return bqr.a;
        }
        return bqr.e;
    }

    public static List<btk> a(dcw $$0, jd $$12, Predicate<btk> $$2) {
        double $$3 = 7.0;
        int $$4 = $$12.u();
        int $$5 = $$12.v();
        int $$6 = $$12.w();
        ewx $$7 = new ewx((double)$$4 - 7.0, (double)$$5 - 7.0, (double)$$6 - 7.0, (double)$$4 + 7.0, (double)$$5 + 7.0, (double)$$6 + 7.0);
        return $$0.a(bsr.class, $$7, (? super T $$1) -> {
            btk $$2;
            return $$1 instanceof btk && $$2.test($$2 = (btk)((Object)$$1));
        }).stream().map(btk.class::cast).toList();
    }
}

