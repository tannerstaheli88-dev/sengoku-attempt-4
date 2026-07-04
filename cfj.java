/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class cfj
extends cfe {
    private static final bsu ck = bsx.t.n().a(0.5f).b(0.2975f);
    public float cc;
    public float cd;
    public float ce;
    public float cg;
    public float ch = 1.0f;
    private float cl = 1.0f;
    public int ci = this.ah.a(6000) + 6000;
    public boolean cj;

    public cfj(bsx<? extends cfj> $$0, dcw $$1) {
        super((bsx<? extends cfe>)$$0, $$1);
        this.a(epv.j, 0.0f);
    }

    @Override
    protected void B() {
        this.bW.a(0, new cag(this));
        this.bW.a(1, new cbf(this, 1.4));
        this.bW.a(2, new bzy(this, 1.0));
        this.bW.a(3, new cbu(this, 1.0, $$0 -> $$0.a(awn.ak), false));
        this.bW.a(4, new cal(this, 1.1));
        this.bW.a(5, new cbz(this, 1.0));
        this.bW.a(6, new cau(this, cmx.class, 6.0f));
        this.bW.a(7, new cbh(this));
    }

    @Override
    public bsu e(bua $$0) {
        return this.o_() ? ck : super.e($$0);
    }

    public static buv.a s() {
        return btp.C().a(buw.s, 4.0).a(buw.v, 0.25);
    }

    @Override
    public void m_() {
        super.m_();
        this.cg = this.cc;
        this.ce = this.cd;
        this.cd += (this.aF() ? -1.0f : 4.0f) * 0.3f;
        this.cd = ayo.a(this.cd, 0.0f, 1.0f);
        if (!this.aF() && this.ch < 1.0f) {
            this.ch = 1.0f;
        }
        this.ch *= 0.9f;
        exc $$0 = this.dr();
        if (!this.aF() && $$0.d < 0.0) {
            this.i($$0.d(1.0, 0.6, 1.0));
        }
        this.cc += this.ch * 2.0f;
        if (!this.dO().B && this.bE() && !this.o_() && !this.t() && --this.ci <= 0) {
            this.a(avp.eT, 1.0f, (this.ah.i() - this.ah.i()) * 0.2f + 1.0f);
            this.a((dcv)cut.qR);
            ((bsr)this).a(dxz.t);
            this.ci = this.ah.a(6000) + 6000;
        }
    }

    @Override
    protected boolean aW() {
        return this.ab > this.cl;
    }

    @Override
    protected void aV() {
        this.cl = this.ab + this.cd / 2.0f;
    }

    @Override
    protected avo v() {
        return avp.eR;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.eU;
    }

    @Override
    protected avo n_() {
        return avp.eS;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(avp.eV, 0.15f, 1.0f);
    }

    @Nullable
    public cfj b(aqu $$0, bsl $$1) {
        return bsx.t.a($$0);
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.ak);
    }

    @Override
    protected int eg() {
        if (this.t()) {
            return 10;
        }
        return super.eg();
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.cj = $$0.q("IsChickenJockey");
        if ($$0.e("EggLayTime")) {
            this.ci = $$0.h("EggLayTime");
        }
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("IsChickenJockey", this.cj);
        $$0.a("EggLayTime", this.ci);
    }

    @Override
    public boolean h(double $$0) {
        return this.t();
    }

    @Override
    protected void a(bsr $$0, bsr.a $$1) {
        super.a($$0, $$1);
        if ($$0 instanceof btn) {
            ((btn)$$0).aY = this.aY;
        }
    }

    public boolean t() {
        return this.cj;
    }

    public void x(boolean $$0) {
        this.cj = $$0;
    }

    @Override
    @Nullable
    public /* synthetic */ bsl a(aqu aqu2, bsl bsl2) {
        return this.b(aqu2, bsl2);
    }
}

