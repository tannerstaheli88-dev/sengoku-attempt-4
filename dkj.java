/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dkj
extends dfk {
    public static final MapCodec<dkj> a = dkj.b(dkj::new);
    public static final dtw b = dju.aE;
    public static final dtt c = dts.w;
    public static final dtt d = dts.o;
    public static final exv e = dfy.a(0.0, 0.0, 0.0, 16.0, 2.0, 16.0);
    public static final exv f = dfy.a(4.0, 2.0, 4.0, 12.0, 14.0, 12.0);
    public static final exv g = exs.a(e, f);
    public static final exv h = dfy.a(0.0, 15.0, 0.0, 16.0, 15.0, 16.0);
    public static final exv i = exs.a(g, h);
    public static final exv j = exs.a(dfy.a(1.0, 10.0, 0.0, 5.333333, 14.0, 16.0), dfy.a(5.333333, 12.0, 0.0, 9.666667, 16.0, 16.0), dfy.a(9.666667, 14.0, 0.0, 14.0, 18.0, 16.0), g);
    public static final exv k = exs.a(dfy.a(0.0, 10.0, 1.0, 16.0, 14.0, 5.333333), dfy.a(0.0, 12.0, 5.333333, 16.0, 16.0, 9.666667), dfy.a(0.0, 14.0, 9.666667, 16.0, 18.0, 14.0), g);
    public static final exv l = exs.a(dfy.a(10.666667, 10.0, 0.0, 15.0, 14.0, 16.0), dfy.a(6.333333, 12.0, 0.0, 10.666667, 16.0, 16.0), dfy.a(2.0, 14.0, 0.0, 6.333333, 18.0, 16.0), g);
    public static final exv m = exs.a(dfy.a(0.0, 10.0, 10.666667, 16.0, 14.0, 15.0), dfy.a(0.0, 12.0, 6.333333, 16.0, 16.0, 10.666667), dfy.a(0.0, 14.0, 2.0, 16.0, 18.0, 6.333333), g);
    private static final int n = 2;

    public MapCodec<dkj> a() {
        return a;
    }

    protected dkj(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(b, ji.c)).a(c, false)).a(d, false));
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.c;
    }

    @Override
    protected exv f(dtc $$0, dcc $$1, jd $$2) {
        return g;
    }

    @Override
    protected boolean f_(dtc $$0) {
        return true;
    }

    @Override
    public dtc a(cyd $$0) {
        cxh $$5;
        dcw $$1 = $$0.q();
        cuq $$2 = $$0.n();
        cmx $$3 = $$0.o();
        boolean $$4 = false;
        if (!$$1.B && $$3 != null && $$3.gv() && ($$5 = $$2.a(kq.O, cxh.a)).a("Book")) {
            $$4 = true;
        }
        return (dtc)((dtc)this.o().a(b, $$0.g().g())).a(d, $$4);
    }

    @Override
    protected exv b(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return i;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        switch ($$0.c(b)) {
            case c: {
                return k;
            }
            case d: {
                return m;
            }
            case f: {
                return l;
            }
            case e: {
                return j;
            }
        }
        return g;
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(b, $$1.a($$0.c(b)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(b)));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(b, c, d);
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new drk($$0, $$1);
    }

    public static boolean a(@Nullable btn $$0, dcw $$1, jd $$2, dtc $$3, cuq $$4) {
        if (!$$3.c(d).booleanValue()) {
            if (!$$1.B) {
                dkj.b($$0, $$1, $$2, $$3, $$4);
            }
            return true;
        }
        return false;
    }

    private static void b(@Nullable btn $$0, dcw $$1, jd $$2, dtc $$3, cuq $$4) {
        dqh $$5 = $$1.c_($$2);
        if ($$5 instanceof drk) {
            drk $$6 = (drk)$$5;
            $$6.b($$4.b(1, $$0));
            dkj.a((bsr)$$0, $$1, $$2, $$3, true);
            $$1.a(null, $$2, avp.cz, avq.e, 1.0f, 1.0f);
        }
    }

    public static void a(@Nullable bsr $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        dtc $$5 = (dtc)((dtc)$$3.a(c, false)).a(d, $$4);
        $$1.a($$2, $$5, 3);
        $$1.a(dxz.c, $$2, dxz.a.a($$0, $$5));
        dkj.b($$1, $$2, $$3);
    }

    public static void a(dcw $$0, jd $$1, dtc $$2) {
        dkj.a($$0, $$1, $$2, true);
        $$0.a($$1, $$2.b(), 2);
        $$0.c(1043, $$1, 0);
    }

    private static void a(dcw $$0, jd $$1, dtc $$2, boolean $$3) {
        $$0.a($$1, (dtc)$$2.a(c, $$3), 3);
        dkj.b($$0, $$1, $$2);
    }

    private static void b(dcw $$0, jd $$1, dtc $$2) {
        $$0.a($$1.e(), $$2.b());
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        dkj.a((dcw)$$1, $$2, $$0, false);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$0.a($$3.b())) {
            return;
        }
        if ($$0.c(d).booleanValue()) {
            this.d($$0, $$1, $$2);
        }
        super.a($$0, $$1, $$2, $$3, $$4);
        if ($$0.c(c).booleanValue()) {
            $$1.a($$2.e(), this);
        }
    }

    private void d(dtc $$0, dcw $$1, jd $$2) {
        dqh $$3 = $$1.c_($$2);
        if ($$3 instanceof drk) {
            drk $$4 = (drk)$$3;
            ji $$5 = $$0.c(b);
            cuq $$6 = $$4.b().s();
            float $$7 = 0.25f * (float)$$5.j();
            float $$8 = 0.25f * (float)$$5.l();
            cjh $$9 = new cjh($$1, (double)$$2.u() + 0.5 + (double)$$7, $$2.v() + 1, (double)$$2.w() + 0.5 + (double)$$8, $$6);
            $$9.v();
            $$1.b($$9);
            $$4.a();
        }
    }

    @Override
    protected boolean e_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        return $$0.c(c) != false ? 15 : 0;
    }

    @Override
    protected int b(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        return $$3 == ji.b && $$0.c(c) != false ? 15 : 0;
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        dqh $$3;
        if ($$0.c(d).booleanValue() && ($$3 = $$1.c_($$2)) instanceof drk) {
            return ((drk)$$3).j();
        }
        return 0;
    }

    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        if ($$1.c(d).booleanValue()) {
            return bqt.d;
        }
        if ($$0.a(awn.aU)) {
            return dkj.a($$4, $$2, $$3, $$1, $$0) ? bqt.a($$2.B) : bqt.e;
        }
        if ($$0.e() && $$5 == bqq.a) {
            return bqt.e;
        }
        return bqt.d;
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if ($$0.c(d).booleanValue()) {
            if (!$$1.B) {
                this.a($$1, $$2, $$3);
            }
            return bqr.a($$1.B);
        }
        return bqr.c;
    }

    @Override
    @Nullable
    protected bqv b(dtc $$0, dcw $$1, jd $$2) {
        if (!$$0.c(d).booleanValue()) {
            return null;
        }
        return super.b($$0, $$1, $$2);
    }

    private void a(dcw $$0, jd $$1, cmx $$2) {
        dqh $$3 = $$0.c_($$1);
        if ($$3 instanceof drk) {
            $$2.a((drk)$$3);
            $$2.a(avz.au);
        }
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }
}

