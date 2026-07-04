/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class coc
extends cnd {
    private static final ajw<Byte> g = aka.a(coc.class, ajy.a);
    private static final ajw<Boolean> h = aka.a(coc.class, ajy.k);
    private boolean i;
    public int f;

    public coc(bsx<? extends coc> $$0, dcw $$1) {
        super((bsx<? extends cnd>)$$0, $$1);
    }

    public coc(dcw $$0, btn $$1, cuq $$2) {
        super(bsx.bf, $$1, $$0, $$2, null);
        this.ao.a(g, this.c($$2));
        this.ao.a(h, $$2.x());
    }

    public coc(dcw $$0, double $$1, double $$2, double $$3, cuq $$4) {
        super(bsx.bf, $$1, $$2, $$3, $$0, $$4, $$4);
        this.ao.a(g, this.c($$4));
        this.ao.a(h, $$4.x());
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(g, (byte)0);
        $$0.a(h, false);
    }

    @Override
    public void l() {
        if (this.c > 4) {
            this.i = true;
        }
        bsr $$0 = this.s();
        byte $$1 = this.ao.a(g);
        if ($$1 > 0 && (this.i || this.E()) && $$0 != null) {
            if (!this.J()) {
                if (!this.dO().B && this.d == cnd.a.b) {
                    this.a(this.w(), 0.1f);
                }
                this.aq();
            } else {
                this.b(true);
                exc $$2 = $$0.by().d(this.dm());
                this.o(this.dt(), this.dv() + $$2.d * 0.015 * (double)$$1, this.dz());
                if (this.dO().B) {
                    this.ae = this.dv();
                }
                double $$3 = 0.05 * (double)$$1;
                this.i(this.dr().a(0.95).e($$2.d().a($$3)));
                if (this.f == 0) {
                    this.a(avp.zC, 10.0f, 1.0f);
                }
                ++this.f;
            }
        }
        super.l();
    }

    private boolean J() {
        bsr $$0 = this.s();
        if ($$0 == null || !$$0.bE()) {
            return false;
        }
        return !($$0 instanceof aqv) || !$$0.R_();
    }

    public boolean F() {
        return this.ao.a(h);
    }

    @Override
    @Nullable
    protected ewz a(exc $$0, exc $$1) {
        if (this.i) {
            return null;
        }
        return super.a($$0, $$1);
    }

    @Override
    protected void a(ewz $$0) {
        bsr $$1 = $$0.a();
        float $$2 = 8.0f;
        bsr $$3 = this.s();
        brk $$4 = this.dP().a((bsr)this, $$3 == null ? this : $$3);
        dcw dcw2 = this.dO();
        if (dcw2 instanceof aqu) {
            aqu $$5 = (aqu)dcw2;
            $$2 = dae.a($$5, this.dS(), $$1, $$4, $$2);
        }
        this.i = true;
        if ($$1.a($$4, $$2)) {
            if ($$1.am() == bsx.H) {
                return;
            }
            dcw2 = this.dO();
            if (dcw2 instanceof aqu) {
                aqu $$6 = (aqu)dcw2;
                dae.a($$6, $$1, $$4, this.dS());
            }
            if ($$1 instanceof btn) {
                btn $$7 = (btn)$$1;
                this.a($$7, $$4);
                this.a($$7);
            }
        }
        this.i(this.dr().d(-0.01, -0.1, -0.01));
        this.a(avp.zA, 1.0f, 1.0f);
    }

    @Override
    protected void a(aqu $$02, ewy $$1, cuq $$2) {
        btn $$4;
        exc $$3 = $$1.a().a($$1.e());
        bsr bsr2 = this.s();
        dae.a($$02, $$2, bsr2 instanceof btn ? ($$4 = (btn)bsr2) : null, this, null, $$3, $$02.a_($$1.a()), $$0 -> this.ap());
    }

    @Override
    public cuq dS() {
        return this.y();
    }

    @Override
    protected boolean a(cmx $$0) {
        return super.a($$0) || this.E() && this.e($$0) && $$0.fY().f(this.w());
    }

    @Override
    protected cuq x() {
        return new cuq(cut.vS);
    }

    @Override
    protected avo t() {
        return avp.zB;
    }

    @Override
    public void b_(cmx $$0) {
        if (this.e($$0) || this.s() == null) {
            super.b_($$0);
        }
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.i = $$0.q("DealtDamage");
        this.ao.a(g, this.c(this.y()));
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("DealtDamage", this.i);
    }

    private byte c(cuq $$0) {
        dcw dcw2 = this.dO();
        if (dcw2 instanceof aqu) {
            aqu $$1 = (aqu)dcw2;
            return (byte)ayo.a(dae.c($$1, $$0, this), 0, 127);
        }
        return 0;
    }

    @Override
    public void p() {
        byte $$0 = this.ao.a(g);
        if (this.d != cnd.a.b || $$0 <= 0) {
            super.p();
        }
    }

    @Override
    protected float D() {
        return 0.99f;
    }

    @Override
    public boolean k(double $$0, double $$1, double $$2) {
        return true;
    }
}

