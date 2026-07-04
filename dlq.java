/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.MapCodec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class dlq
extends dfy
implements dit,
dna {
    public static final MapCodec<dlq> a = dlq.b(dlq::new);
    public static final dtw b = dts.bm;
    public static final dua<dtz> c = dts.bn;
    public static final dtt d = dts.C;
    private static final int e = 11;
    private static final int f = 2;
    private static final float g = 0.02f;
    private static final float h = 0.12f;
    private static final int i = 11;
    private static final float j = 0.17578125f;
    private static final float k = 0.05859375f;
    private static final double l = 0.6;
    private static final float m = 1.0f;
    private static final int n = 40;
    private static final int o = 6;
    private static final float F = 2.0f;
    private static final int G = 2;
    private static final float H = 5.0f;
    private static final float I = 0.011377778f;
    private static final int J = 7;
    private static final int K = 10;
    private static final float L = 0.6875f;
    private static final exv M = dfy.a(5.0, 0.0, 5.0, 11.0, 16.0, 11.0);
    private static final exv N = dfy.a(5.0, 0.0, 5.0, 11.0, 11.0, 11.0);
    private static final exv O = dfy.a(5.0, 5.0, 5.0, 11.0, 16.0, 11.0);
    private static final exv P = dfy.a(4.0, 0.0, 4.0, 12.0, 16.0, 12.0);
    private static final exv Q = dfy.a(3.0, 0.0, 3.0, 13.0, 16.0, 13.0);
    private static final exv R = dfy.a(2.0, 0.0, 2.0, 14.0, 16.0, 14.0);
    private static final float S = 0.125f;
    private static final exv T = dfy.a(6.0, 0.0, 6.0, 10.0, 16.0, 10.0);

    public MapCodec<dlq> a() {
        return a;
    }

    public dlq(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(b, ji.b)).a(c, dtz.b)).a(d, false));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(b, c, d);
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return dlq.c($$1, $$2, $$0.c(b));
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(d).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if ($$1 != ji.b && $$1 != ji.a) {
            return $$0;
        }
        ji $$6 = $$0.c(b);
        if ($$6 == ji.a && $$3.P().a($$4, this)) {
            return $$0;
        }
        if ($$1 == $$6.g() && !this.a($$0, $$3, $$4)) {
            if ($$6 == ji.a) {
                $$3.a($$4, this, 2);
            } else {
                $$3.a($$4, this, 1);
            }
            return $$0;
        }
        boolean $$7 = $$0.c(c) == dtz.a;
        dtz $$8 = dlq.a((dcz)$$3, $$4, $$6, $$7);
        return (dtc)$$0.a(c, $$8);
    }

    @Override
    protected void a(dcw $$0, dtc $$1, ewy $$2, cnp $$3) {
        if ($$0.B) {
            return;
        }
        jd $$4 = $$2.a();
        if ($$3.a($$0, $$4) && $$3.b($$0) && $$3 instanceof coc && $$3.dr().f() > 0.6) {
            $$0.b($$4, true);
        }
    }

    @Override
    public void a(dcw $$0, dtc $$1, jd $$2, bsr $$3, float $$4) {
        if ($$1.c(b) == ji.b && $$1.c(c) == dtz.b) {
            $$3.a($$4 + 2.0f, 2.0f, $$0.aj().v());
        } else {
            super.a($$0, $$1, $$2, $$3, $$4);
        }
    }

    @Override
    public void a(dtc $$0, dcw $$12, jd $$2, ayw $$32) {
        if (!dlq.m($$0)) {
            return;
        }
        float $$4 = $$32.i();
        if ($$4 > 0.12f) {
            return;
        }
        dlq.b($$12, $$2, $$0).filter($$1 -> $$4 < 0.02f || dlq.a($$1.b)).ifPresent($$3 -> dlq.a($$12, $$2, $$0, $$3.b));
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if (dlq.o($$0) && !this.a($$0, (dcz)$$1, $$2)) {
            $$1.b($$2, true);
        } else {
            dlq.a($$0, $$1, $$2);
        }
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        dlq.a($$0, $$1, $$2, $$3.i());
        if ($$3.i() < 0.011377778f && dlq.b($$0, (dcz)$$1, $$2)) {
            dlq.c($$0, $$1, $$2, $$3);
        }
    }

    /*
     * WARNING - void declaration
     */
    @VisibleForTesting
    public static void a(dtc $$0, aqu $$1, jd $$2, float $$3) {
        void $$8;
        if ($$3 > 0.17578125f && $$3 > 0.05859375f) {
            return;
        }
        if (!dlq.b($$0, (dcz)$$1, $$2)) {
            return;
        }
        Optional<a> $$4 = dlq.b($$1, $$2, $$0);
        if ($$4.isEmpty()) {
            return;
        }
        epd $$5 = $$4.get().b;
        if ($$5 == epf.c) {
            float $$6 = 0.17578125f;
        } else if ($$5 == epf.e) {
            float $$7 = 0.05859375f;
        } else {
            return;
        }
        if ($$3 >= $$8) {
            return;
        }
        jd $$9 = dlq.a($$0, $$1, $$2, 11, false);
        if ($$9 == null) {
            return;
        }
        if ($$4.get().c.a(dga.sI) && $$5 == epf.c) {
            dtc $$10 = dga.dR.o();
            $$1.b($$4.get().a, $$10);
            dfy.a($$4.get().c, $$10, $$1, $$4.get().a);
            $$1.a(dxz.c, $$4.get().a, dxz.a.a($$10));
            $$1.c(1504, $$9, 0);
            return;
        }
        jd $$11 = dlq.a((dcw)$$1, $$9, $$5);
        if ($$11 == null) {
            return;
        }
        $$1.c(1504, $$9, 0);
        int $$12 = $$9.v() - $$11.v();
        int $$13 = 50 + $$12;
        dtc $$14 = $$1.a_($$11);
        $$1.a($$11, $$14.b(), $$13);
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        ji $$3;
        jd $$2;
        dcw $$1 = $$0.q();
        ji $$4 = dlq.b((dcz)$$1, $$2 = $$0.a(), $$3 = $$0.e().g());
        if ($$4 == null) {
            return null;
        }
        boolean $$5 = !$$0.h();
        dtz $$6 = dlq.a((dcz)$$1, $$2, $$4, $$5);
        if ($$6 == null) {
            return null;
        }
        return (dtc)((dtc)((dtc)this.o().a(b, $$4)).a(c, $$6)).a(d, $$1.b_($$2).a() == epf.c);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(d).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected exv f(dtc $$0, dcc $$1, jd $$2) {
        return exs.a();
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        exv $$10;
        dtz $$4 = $$0.c(c);
        if ($$4 == dtz.a) {
            exv $$5 = M;
        } else if ($$4 == dtz.b) {
            if ($$0.c(b) == ji.a) {
                exv $$6 = O;
            } else {
                exv $$7 = N;
            }
        } else if ($$4 == dtz.c) {
            exv $$8 = P;
        } else if ($$4 == dtz.d) {
            exv $$9 = Q;
        } else {
            $$10 = R;
        }
        exc $$11 = $$0.n($$1, $$2);
        return $$10.a($$11.c, 0.0, $$11.e);
    }

    @Override
    protected boolean c(dtc $$0, dcc $$1, jd $$2) {
        return false;
    }

    @Override
    protected float av_() {
        return 0.125f;
    }

    @Override
    public void a(dcw $$0, jd $$1, cjg $$2) {
        if (!$$2.aX()) {
            $$0.c(1045, $$1, 0);
        }
    }

    @Override
    public brk a(bsr $$0) {
        return $$0.dP().c($$0);
    }

    private static void a(dtc $$0, aqu $$1, jd $$2) {
        jd.a $$3 = $$2.k();
        dtc $$4 = $$0;
        while (dlq.n($$4)) {
            cjg $$5 = cjg.a($$1, $$3, $$4);
            if (dlq.a($$4, true)) {
                int $$6 = Math.max(1 + $$2.v() - $$3.v(), 6);
                float $$7 = 1.0f * (float)$$6;
                $$5.b($$7, 40);
                break;
            }
            $$3.c(ji.a);
            $$4 = $$1.a_($$3);
        }
    }

    @VisibleForTesting
    public static void c(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        dtc $$5;
        dtc $$4 = $$1.a_($$2.b(1));
        if (!dlq.a($$4, $$5 = $$1.a_($$2.b(2)))) {
            return;
        }
        jd $$6 = dlq.a($$0, $$1, $$2, 7, false);
        if ($$6 == null) {
            return;
        }
        dtc $$7 = $$1.a_($$6);
        if (!dlq.m($$7) || !dlq.b($$7, $$1, $$6)) {
            return;
        }
        if ($$3.h()) {
            dlq.a($$1, $$6, ji.a);
        } else {
            dlq.b($$1, $$6);
        }
    }

    private static void b(aqu $$0, jd $$1) {
        jd.a $$2 = $$1.k();
        for (int $$3 = 0; $$3 < 10; ++$$3) {
            $$2.c(ji.a);
            dtc $$4 = $$0.a_($$2);
            if (!$$4.u().c()) {
                return;
            }
            if (dlq.a($$4, ji.b) && dlq.b($$4, $$0, (jd)$$2)) {
                dlq.a($$0, (jd)$$2, ji.b);
                return;
            }
            if (dlq.c((dcz)$$0, (jd)$$2, ji.b) && !$$0.z($$2.e())) {
                dlq.a($$0, $$2.e(), ji.b);
                return;
            }
            if (dlq.a((dcc)$$0, (jd)$$2, $$4)) continue;
            return;
        }
    }

    private static void a(aqu $$0, jd $$1, ji $$2) {
        jd $$3 = $$1.a($$2);
        dtc $$4 = $$0.a_($$3);
        if (dlq.a($$4, $$2.g())) {
            dlq.a($$4, (dcx)$$0, $$3);
        } else if ($$4.i() || $$4.a(dga.G)) {
            dlq.a((dcx)$$0, $$3, $$2, dtz.b);
        }
    }

    private static void a(dcx $$0, jd $$1, ji $$2, dtz $$3) {
        dtc $$4 = (dtc)((dtc)((dtc)dga.st.o().a(b, $$2)).a(c, $$3)).a(d, $$0.b_($$1).a() == epf.c);
        $$0.a($$1, $$4, 3);
    }

    private static void a(dtc $$0, dcx $$1, jd $$2) {
        jd $$6;
        jd $$5;
        if ($$0.c(b) == ji.b) {
            jd $$3 = $$2;
            jd $$4 = $$2.d();
        } else {
            $$5 = $$2;
            $$6 = $$2.e();
        }
        dlq.a($$1, $$5, ji.a, dtz.a);
        dlq.a($$1, $$6, ji.b, dtz.a);
    }

    public static void a(dcw $$0, jd $$1, dtc $$2) {
        dlq.b($$0, $$1, $$2).ifPresent($$3 -> dlq.a($$0, $$1, $$2, $$3.b));
    }

    private static void a(dcw $$0, jd $$1, dtc $$2, epd $$3) {
        exc $$4 = $$2.n($$0, $$1);
        double $$5 = 0.0625;
        double $$6 = (double)$$1.u() + 0.5 + $$4.c;
        double $$7 = (double)((float)($$1.v() + 1) - 0.6875f) - 0.0625;
        double $$8 = (double)$$1.w() + 0.5 + $$4.e;
        epd $$9 = dlq.a($$0, $$3);
        lq $$10 = $$9.a(awk.b) ? lm.aL : lm.aN;
        $$0.a($$10, $$6, $$7, $$8, 0.0, 0.0, 0.0);
    }

    @Nullable
    private static jd a(dtc $$0, dcx $$12, jd $$22, int $$3, boolean $$4) {
        if (dlq.a($$0, $$4)) {
            return $$22;
        }
        ji $$5 = $$0.c(b);
        BiPredicate<jd, dtc> $$6 = ($$1, $$2) -> $$2.a(dga.st) && $$2.c(b) == $$5;
        return dlq.a($$12, $$22, $$5.f(), $$6, (dtc $$1) -> dlq.a($$1, $$4), $$3).orElse(null);
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    private static ji b(dcz $$0, jd $$1, ji $$2) {
        void $$5;
        if (dlq.c($$0, $$1, $$2)) {
            ji $$3 = $$2;
        } else if (dlq.c($$0, $$1, $$2.g())) {
            ji $$4 = $$2.g();
        } else {
            return null;
        }
        return $$5;
    }

    private static dtz a(dcz $$0, jd $$1, ji $$2, boolean $$3) {
        ji $$4 = $$2.g();
        dtc $$5 = $$0.a_($$1.a($$2));
        if (dlq.b($$5, $$4)) {
            if ($$3 || $$5.c(c) == dtz.a) {
                return dtz.a;
            }
            return dtz.b;
        }
        if (!dlq.b($$5, $$2)) {
            return dtz.b;
        }
        dtz $$6 = $$5.c(c);
        if ($$6 == dtz.b || $$6 == dtz.a) {
            return dtz.c;
        }
        dtc $$7 = $$0.a_($$1.a($$4));
        if (!dlq.b($$7, $$2)) {
            return dtz.e;
        }
        return dtz.d;
    }

    public static boolean m(dtc $$0) {
        return dlq.n($$0) && $$0.c(c) == dtz.b && $$0.c(d) == false;
    }

    private static boolean b(dtc $$0, aqu $$1, jd $$2) {
        ji $$3 = $$0.c(b);
        jd $$4 = $$2.a($$3);
        dtc $$5 = $$1.a_($$4);
        if (!$$5.u().c()) {
            return false;
        }
        if ($$5.i()) {
            return true;
        }
        return dlq.a($$5, $$3.g());
    }

    private static Optional<jd> a(dcw $$02, jd $$12, dtc $$22, int $$3) {
        ji $$4 = $$22.c(b);
        BiPredicate<jd, dtc> $$5 = ($$1, $$2) -> $$2.a(dga.st) && $$2.c(b) == $$4;
        return dlq.a($$02, $$12, $$4.g().f(), $$5, (dtc $$0) -> !$$0.a(dga.st), $$3);
    }

    private static boolean c(dcz $$0, jd $$1, ji $$2) {
        jd $$3 = $$1.a($$2.g());
        dtc $$4 = $$0.a_($$3);
        return $$4.d($$0, $$3, $$2) || dlq.b($$4, $$2);
    }

    private static boolean a(dtc $$0, boolean $$1) {
        if (!$$0.a(dga.st)) {
            return false;
        }
        dtz $$2 = $$0.c(c);
        return $$2 == dtz.b || $$1 && $$2 == dtz.a;
    }

    private static boolean a(dtc $$0, ji $$1) {
        return dlq.a($$0, false) && $$0.c(b) == $$1;
    }

    private static boolean n(dtc $$0) {
        return dlq.b($$0, ji.a);
    }

    private static boolean o(dtc $$0) {
        return dlq.b($$0, ji.b);
    }

    private static boolean b(dtc $$0, dcz $$1, jd $$2) {
        return dlq.n($$0) && !$$1.a_($$2.d()).a(dga.st);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }

    private static boolean b(dtc $$0, ji $$1) {
        return $$0.a(dga.st) && $$0.c(b) == $$1;
    }

    @Nullable
    private static jd a(dcw $$0, jd $$12, epd $$22) {
        Predicate<dtc> $$3 = $$1 -> $$1.b() instanceof der && ((der)$$1.b()).a($$22);
        BiPredicate<jd, dtc> $$4 = ($$1, $$2) -> dlq.a((dcc)$$0, $$1, $$2);
        return dlq.a($$0, $$12, ji.a.f(), $$4, $$3, 11).orElse(null);
    }

    @Nullable
    public static jd a(dcw $$0, jd $$12) {
        BiPredicate<jd, dtc> $$22 = ($$1, $$2) -> dlq.a((dcc)$$0, $$1, $$2);
        return dlq.a($$0, $$12, ji.b.f(), $$22, dlq::m, 11).orElse(null);
    }

    public static epd a(aqu $$02, jd $$1) {
        return dlq.b($$02, $$1, $$02.a_($$1)).map($$0 -> $$0.b).filter(dlq::a).orElse(epf.a);
    }

    private static Optional<a> b(dcw $$0, jd $$12, dtc $$2) {
        if (!dlq.n($$2)) {
            return Optional.empty();
        }
        return dlq.a($$0, $$12, $$2, 11).map($$1 -> {
            epd $$5;
            jd $$2 = $$1.d();
            dtc $$3 = $$0.a_($$2);
            if ($$3.a(dga.sI) && !$$0.D_().i()) {
                epc $$4 = epf.c;
            } else {
                $$5 = $$0.b_($$2).a();
            }
            return new a($$2, $$5, $$3);
        });
    }

    private static boolean a(epd $$0) {
        return $$0 == epf.e || $$0 == epf.c;
    }

    private static boolean a(dtc $$0, dtc $$1) {
        return $$0.a(dga.su) && $$1.a(dga.G) && $$1.u().b();
    }

    private static epd a(dcw $$0, epd $$1) {
        if ($$1.a(epf.a)) {
            return $$0.D_().i() ? epf.e : epf.c;
        }
        return $$1;
    }

    private static Optional<jd> a(dcx $$0, jd $$1, ji.b $$2, BiPredicate<jd, dtc> $$3, Predicate<dtc> $$4, int $$5) {
        ji $$6 = ji.a($$2, ji.a.b);
        jd.a $$7 = $$1.k();
        for (int $$8 = 1; $$8 < $$5; ++$$8) {
            $$7.c($$6);
            dtc $$9 = $$0.a_($$7);
            if ($$4.test($$9)) {
                return Optional.of($$7.j());
            }
            if (!$$0.d($$7.v()) && $$3.test($$7, $$9)) continue;
            return Optional.empty();
        }
        return Optional.empty();
    }

    private static boolean a(dcc $$0, jd $$1, dtc $$2) {
        if ($$2.i()) {
            return true;
        }
        if ($$2.i($$0, $$1)) {
            return false;
        }
        if (!$$2.u().c()) {
            return false;
        }
        exv $$3 = $$2.k($$0, $$1);
        return !exs.c(T, $$3, exg.i);
    }

    static final class a
    extends Record {
        final jd a;
        final epd b;
        final dtc c;

        a(jd $$0, epd $$1, dtc $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "pos;fluid;sourceState", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "pos;fluid;sourceState", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "pos;fluid;sourceState", "a", "b", "c"}, this, $$0);
        }

        public jd a() {
            return this.a;
        }

        public epd b() {
            return this.b;
        }

        public dtc c() {
            return this.c;
        }
    }
}

