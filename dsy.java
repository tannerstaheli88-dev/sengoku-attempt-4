/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;

public class dsy
extends dqh {
    private static final int b = 2;
    private static final double c = 0.01;
    public static final double a = 0.51;
    private dtc d = dga.a.o();
    private ji e;
    private boolean f;
    private boolean g;
    private static final ThreadLocal<ji> h = ThreadLocal.withInitial(() -> null);
    private float i;
    private float j;
    private long k;
    private int l;

    public dsy(jd $$0, dtc $$1) {
        super(dqj.k, $$0, $$1);
    }

    public dsy(jd $$0, dtc $$1, dtc $$2, ji $$3, boolean $$4, boolean $$5) {
        this($$0, $$1);
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
    }

    @Override
    public ub a(jo.a $$0) {
        return this.e($$0);
    }

    public boolean b() {
        return this.f;
    }

    public ji c() {
        return this.e;
    }

    public boolean d() {
        return this.g;
    }

    public float a(float $$0) {
        if ($$0 > 1.0f) {
            $$0 = 1.0f;
        }
        return ayo.i($$0, this.j, this.i);
    }

    public float b(float $$0) {
        return (float)this.e.j() * this.e(this.a($$0));
    }

    public float c(float $$0) {
        return (float)this.e.k() * this.e(this.a($$0));
    }

    public float d(float $$0) {
        return (float)this.e.l() * this.e(this.a($$0));
    }

    private float e(float $$0) {
        return this.f ? $$0 - 1.0f : 1.0f - $$0;
    }

    private dtc u() {
        if (!this.b() && this.d() && this.d.b() instanceof dsv) {
            return (dtc)((dtc)((dtc)dga.bz.o().a(dsw.d, this.i > 0.25f)).a(dsw.c, this.d.a(dga.br) ? due.b : due.a)).a(dsw.a, this.d.c(dsv.a));
        }
        return this.d;
    }

    private static void a(dcw $$0, jd $$1, float $$2, dsy $$3) {
        ji $$4 = $$3.f();
        double $$5 = $$2 - $$3.i;
        exv $$6 = $$3.u().k($$0, $$1);
        if ($$6.c()) {
            return;
        }
        ewx $$7 = dsy.a($$1, $$6.a(), $$3);
        List<bsr> $$8 = $$0.a_(null, dsx.a($$7, $$4, $$5).b($$7));
        if ($$8.isEmpty()) {
            return;
        }
        List<ewx> $$9 = $$6.e();
        boolean $$10 = $$3.d.a(dga.hV);
        for (bsr $$11 : $$8) {
            ewx $$19;
            ewx $$17;
            ewx $$18;
            if ($$11.j_() == epj.d) continue;
            if ($$10) {
                if ($$11 instanceof aqv) continue;
                exc $$12 = $$11.dr();
                double $$13 = $$12.c;
                double $$14 = $$12.d;
                double $$15 = $$12.e;
                switch ($$4.o()) {
                    case a: {
                        $$13 = $$4.j();
                        break;
                    }
                    case b: {
                        $$14 = $$4.k();
                        break;
                    }
                    case c: {
                        $$15 = $$4.l();
                    }
                }
                $$11.n($$13, $$14, $$15);
            }
            double $$16 = 0.0;
            Iterator<ewx> iterator = $$9.iterator();
            while (!(!iterator.hasNext() || ($$18 = dsx.a(dsy.a($$1, $$17 = iterator.next(), $$3), $$4, $$5)).c($$19 = $$11.cK()) && ($$16 = Math.max($$16, dsy.a($$18, $$4, $$19))) >= $$5)) {
            }
            if ($$16 <= 0.0) continue;
            $$16 = Math.min($$16, $$5) + 0.01;
            dsy.a($$4, $$11, $$16, $$4);
            if ($$3.f || !$$3.g) continue;
            dsy.a($$1, $$11, $$4, $$5);
        }
    }

    private static void a(ji $$0, bsr $$1, double $$2, ji $$3) {
        h.set($$0);
        $$1.a(bts.c, new exc($$2 * (double)$$3.j(), $$2 * (double)$$3.k(), $$2 * (double)$$3.l()));
        h.set(null);
    }

    private static void b(dcw $$0, jd $$1, float $$22, dsy $$3) {
        if (!$$3.v()) {
            return;
        }
        ji $$4 = $$3.f();
        if (!$$4.o().d()) {
            return;
        }
        double $$5 = $$3.d.k($$0, $$1).c(ji.a.b);
        ewx $$6 = dsy.a($$1, new ewx(0.0, $$5, 0.0, 1.0, 1.5000010000000001, 1.0), $$3);
        double $$7 = $$22 - $$3.i;
        List<bsr> $$8 = $$0.a((bsr)null, $$6, $$2 -> dsy.a($$6, $$2, $$1));
        for (bsr $$9 : $$8) {
            dsy.a($$4, $$9, $$7, $$4);
        }
    }

    private static boolean a(ewx $$0, bsr $$1, jd $$2) {
        return $$1.j_() == epj.a && $$1.aF() && ($$1.d($$2) || $$1.dt() >= $$0.a && $$1.dt() <= $$0.d && $$1.dz() >= $$0.c && $$1.dz() <= $$0.f);
    }

    private boolean v() {
        return this.d.a(dga.pg);
    }

    public ji f() {
        return this.f ? this.e : this.e.g();
    }

    private static double a(ewx $$0, ji $$1, ewx $$2) {
        switch ($$1) {
            case f: {
                return $$0.d - $$2.a;
            }
            case e: {
                return $$2.d - $$0.a;
            }
            default: {
                return $$0.e - $$2.b;
            }
            case a: {
                return $$2.e - $$0.b;
            }
            case d: {
                return $$0.f - $$2.c;
            }
            case c: 
        }
        return $$2.f - $$0.c;
    }

    private static ewx a(jd $$0, ewx $$1, dsy $$2) {
        double $$3 = $$2.e($$2.i);
        return $$1.d((double)$$0.u() + $$3 * (double)$$2.e.j(), (double)$$0.v() + $$3 * (double)$$2.e.k(), (double)$$0.w() + $$3 * (double)$$2.e.l());
    }

    private static void a(jd $$0, bsr $$1, ji $$2, double $$3) {
        double $$8;
        ji $$6;
        double $$7;
        ewx $$5;
        ewx $$4 = $$1.cK();
        if ($$4.c($$5 = exs.b().a().a($$0)) && Math.abs(($$7 = dsy.a($$5, $$6 = $$2.g(), $$4) + 0.01) - ($$8 = dsy.a($$5, $$6, $$4.a($$5)) + 0.01)) < 0.01) {
            $$7 = Math.min($$7, $$3) + 0.01;
            dsy.a($$2, $$1, $$7, $$6);
        }
    }

    public dtc j() {
        return this.d;
    }

    public void k() {
        if (this.n != null && (this.j < 1.0f || this.n.B)) {
            this.j = this.i = 1.0f;
            this.n.o(this.o);
            this.aA_();
            if (this.n.a_(this.o).a(dga.bQ)) {
                dtc $$1;
                if (this.g) {
                    dtc $$0 = dga.a.o();
                } else {
                    $$1 = dfy.b(this.d, this.n, this.o);
                }
                this.n.a(this.o, $$1, 3);
                this.n.a(this.o, $$1.b(), this.o);
            }
        }
    }

    public static void a(dcw $$0, jd $$1, dtc $$2, dsy $$3) {
        $$3.k = $$0.Z();
        $$3.j = $$3.i;
        if ($$3.j >= 1.0f) {
            if ($$0.B && $$3.l < 5) {
                ++$$3.l;
                return;
            }
            $$0.o($$1);
            $$3.aA_();
            if ($$0.a_($$1).a(dga.bQ)) {
                dtc $$4 = dfy.b($$3.d, $$0, $$1);
                if ($$4.i()) {
                    $$0.a($$1, $$3.d, 84);
                    dfy.a($$3.d, $$4, $$0, $$1, 3);
                } else {
                    if ($$4.b(dts.C) && $$4.c(dts.C).booleanValue()) {
                        $$4 = (dtc)$$4.a(dts.C, false);
                    }
                    $$0.a($$1, $$4, 67);
                    $$0.a($$1, $$4.b(), $$1);
                }
            }
            return;
        }
        float $$5 = $$3.i + 0.5f;
        dsy.a($$0, $$1, $$5, $$3);
        dsy.b($$0, $$1, $$5, $$3);
        $$3.i = $$5;
        if ($$3.i >= 1.0f) {
            $$3.i = 1.0f;
        }
    }

    @Override
    protected void a(ub $$0, jo.a $$1) {
        super.a($$0, $$1);
        jo.b<dfy> $$2 = this.n != null ? this.n.a(lu.f) : lt.e.q();
        this.d = uq.a($$2, $$0.p("blockState"));
        this.e = ji.a($$0.h("facing"));
        this.j = this.i = $$0.j("progress");
        this.f = $$0.q("extending");
        this.g = $$0.q("source");
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        $$0.a("blockState", uq.a(this.d));
        $$0.a("facing", this.e.d());
        $$0.a("progress", this.j);
        $$0.a("extending", this.f);
        $$0.a("source", this.g);
    }

    public exv a(dcc $$0, jd $$1) {
        dtc $$6;
        exv $$3;
        if (!this.f && this.g && this.d.b() instanceof dsv) {
            exv $$2 = ((dtc)this.d.a(dsv.c, true)).k($$0, $$1);
        } else {
            $$3 = exs.a();
        }
        ji $$4 = h.get();
        if ((double)this.i < 1.0 && $$4 == this.f()) {
            return $$3;
        }
        if (this.d()) {
            dtc $$5 = (dtc)((dtc)dga.bz.o().a(dsw.a, this.e)).a(dsw.d, this.f != 1.0f - this.i < 0.25f);
        } else {
            $$6 = this.d;
        }
        float $$7 = this.e(this.i);
        double $$8 = (float)this.e.j() * $$7;
        double $$9 = (float)this.e.k() * $$7;
        double $$10 = (float)this.e.l() * $$7;
        return exs.a($$3, $$6.k($$0, $$1).a($$8, $$9, $$10));
    }

    public long l() {
        return this.k;
    }

    @Override
    public void a(dcw $$0) {
        super.a($$0);
        if ($$0.a(lu.f).a(this.d.b().s().h()).isEmpty()) {
            this.d = dga.a.o();
        }
    }
}

