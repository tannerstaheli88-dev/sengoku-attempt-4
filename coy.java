/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Function;
import javax.annotation.Nullable;

public class coy {
    public static int[][] a(ji $$0) {
        ji $$1 = $$0.h();
        ji $$2 = $$1.g();
        ji $$3 = $$0.g();
        return new int[][]{{$$1.j(), $$1.l()}, {$$2.j(), $$2.l()}, {$$3.j() + $$1.j(), $$3.l() + $$1.l()}, {$$3.j() + $$2.j(), $$3.l() + $$2.l()}, {$$0.j() + $$1.j(), $$0.l() + $$1.l()}, {$$0.j() + $$2.j(), $$0.l() + $$2.l()}, {$$3.j(), $$3.l()}, {$$0.j(), $$0.l()}};
    }

    public static boolean a(double $$0) {
        return !Double.isInfinite($$0) && $$0 < 1.0;
    }

    public static boolean a(dcg $$0, btn $$1, ewx $$2) {
        Iterable<exv> $$3 = $$0.e($$1, $$2);
        for (exv $$4 : $$3) {
            if ($$4.c()) continue;
            return false;
        }
        return $$0.C_().a($$2);
    }

    public static boolean a(dcg $$0, exc $$1, btn $$2, bua $$3) {
        return coy.a($$0, $$2, $$2.f($$3).c($$1));
    }

    public static exv a(dcc $$0, jd $$1) {
        dtc $$2 = $$0.a_($$1);
        if ($$2.a(awe.aQ) || $$2.b() instanceof dom && $$2.c(dom.b).booleanValue()) {
            return exs.a();
        }
        return $$2.k($$0, $$1);
    }

    public static double a(jd $$0, int $$1, Function<jd, exv> $$2) {
        jd.a $$3 = $$0.k();
        for (int $$4 = 0; $$4 < $$1; ++$$4) {
            exv $$5 = $$2.apply($$3);
            if (!$$5.c()) {
                return (double)($$0.v() + $$4) + $$5.b(ji.a.b);
            }
            $$3.c(ji.b);
        }
        return Double.POSITIVE_INFINITY;
    }

    @Nullable
    public static exc a(bsx<?> $$0, dcg $$1, jd $$2, boolean $$3) {
        if ($$3 && $$0.a($$1.a_($$2))) {
            return null;
        }
        double $$4 = $$1.a(coy.a((dcc)$$1, $$2), () -> coy.a((dcc)$$1, $$2.e()));
        if (!coy.a($$4)) {
            return null;
        }
        if ($$3 && $$4 <= 0.0 && $$0.a($$1.a_($$2.e()))) {
            return null;
        }
        exc $$5 = exc.a($$2, $$4);
        ewx $$6 = $$0.n().a($$5);
        Iterable<exv> $$7 = $$1.e(null, $$6);
        for (exv $$8 : $$7) {
            if ($$8.c()) continue;
            return null;
        }
        if ($$0 == bsx.by && ($$1.a_($$2).a(awe.cr) || $$1.a_($$2.d()).a(awe.cr))) {
            return null;
        }
        if (!$$1.C_().a($$6)) {
            return null;
        }
        return $$5;
    }
}

