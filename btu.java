/*
 * Decompiled with CFR 0.152.
 */
public class btu
extends bsr {
    private static final int c = 60;
    private static final int d = 120;
    private static final String e = "spawn_item_after_ticks";
    private static final String f = "item";
    private static final ajw<cuq> g = aka.a(btu.class, ajy.h);
    public static final int b = 36;
    private long h;

    public btu(bsx<? extends btu> $$0, dcw $$1) {
        super($$0, $$1);
        this.ag = true;
    }

    public static btu a(dcw $$0, cuq $$1) {
        btu $$2 = new btu((bsx<? extends btu>)bsx.aj, $$0);
        $$2.h = $$0.z.a(60, 120);
        $$2.a($$1);
        return $$2;
    }

    @Override
    public void l() {
        super.l();
        if (this.dO().B) {
            this.v();
            return;
        }
        this.t();
    }

    private void t() {
        if ((long)this.ai == this.h - 36L) {
            this.dO().a(null, this.do(), avp.md, avq.g);
        }
        if ((long)this.ai >= this.h) {
            this.w();
            this.ap();
        }
    }

    private void v() {
        if (this.dO().Z() % 5L == 0L) {
            this.p();
        }
    }

    private void w() {
        cjh $$7;
        dcw $$0 = this.dO();
        cuq $$12 = this.s();
        if ($$12.e()) {
            return;
        }
        cul cul2 = $$12.g();
        if (cul2 instanceof cvm) {
            cvm $$2 = (cvm)((Object)cul2);
            ji $$3 = ji.a;
            cnp $$4 = $$2.a($$0, this.dm(), $$12, $$3);
            $$4.c(this);
            cvm.a $$5 = $$2.c();
            $$2.a($$4, $$3.j(), $$3.k(), $$3.l(), $$5.d(), $$5.c());
            $$5.e().ifPresent($$1 -> $$0.c($$1, this.do(), 0));
            cnp $$6 = $$4;
        } else {
            $$7 = new cjh($$0, this.dt(), this.dv(), this.dz(), $$12);
        }
        $$0.b($$7);
        $$0.c(3021, this.do(), 1);
        $$0.a((bsr)$$7, dxz.t, this.dm());
        this.a(cuq.l);
    }

    @Override
    protected void a(aka.a $$0) {
        $$0.a(g, cuq.l);
    }

    @Override
    protected void a(ub $$0) {
        cuq $$1 = $$0.b(f, 10) ? cuq.a((jo.a)this.dQ(), (uy)$$0.p(f)).orElse(cuq.l) : cuq.l;
        this.a($$1);
        this.h = $$0.i(e);
    }

    @Override
    protected void b(ub $$0) {
        if (!this.s().e()) {
            $$0.a(f, this.s().a(this.dQ()).d());
        }
        $$0.a(e, this.h);
    }

    @Override
    protected boolean r(bsr $$0) {
        return false;
    }

    @Override
    protected boolean bK() {
        return false;
    }

    @Override
    protected void p(bsr $$0) {
        throw new IllegalStateException("Should never addPassenger without checking couldAcceptPassenger()");
    }

    @Override
    public epj j_() {
        return epj.d;
    }

    @Override
    public boolean r_() {
        return true;
    }

    public void p() {
        exc $$0 = this.dm();
        int $$1 = this.ah.a(1, 3);
        for (int $$2 = 0; $$2 < $$1; ++$$2) {
            double $$3 = 0.4;
            exc $$4 = new exc(this.dt() + 0.4 * (this.ah.k() - this.ah.k()), this.dv() + 0.4 * (this.ah.k() - this.ah.k()), this.dz() + 0.4 * (this.ah.k() - this.ah.k()));
            exc $$5 = $$0.a($$4);
            this.dO().a(lm.bc, $$0.a(), $$0.b(), $$0.c(), $$5.a(), $$5.b(), $$5.c());
        }
    }

    public cuq s() {
        return this.ar().a(g);
    }

    private void a(cuq $$0) {
        this.ar().a(g, $$0);
    }
}

