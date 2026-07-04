/*
 * Decompiled with CFR 0.152.
 */
public class cod
extends cne {
    private static final ajw<Boolean> e = aka.a(cod.class, ajy.k);

    public cod(bsx<? extends cod> $$0, dcw $$1) {
        super((bsx<? extends cne>)$$0, $$1);
    }

    public cod(dcw $$0, btn $$1, exc $$2) {
        super(bsx.br, $$1, $$2, $$0);
    }

    @Override
    protected float w() {
        return this.y() ? 0.73f : super.w();
    }

    @Override
    public boolean bR() {
        return false;
    }

    @Override
    public float a(dco $$0, dcc $$1, jd $$2, dtc $$3, epe $$4, float $$5) {
        if (this.y() && ciu.c($$3)) {
            return Math.min(0.8f, $$5);
        }
        return $$5;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void a(ewz $$0) {
        boolean $$8;
        super.a($$0);
        dcw dcw2 = this.dO();
        if (!(dcw2 instanceof aqu)) {
            return;
        }
        aqu $$1 = (aqu)dcw2;
        bsr $$3 = $$0.a();
        bsr $$4 = this.s();
        if ($$4 instanceof btn) {
            btn $$5 = (btn)$$4;
            brk $$6 = this.dP().a(this, (bsr)$$5);
            boolean $$7 = $$3.a($$6, 8.0f);
            if ($$7) {
                if ($$3.bE()) {
                    void $$2;
                    dae.a((aqu)$$2, $$3, $$6);
                } else {
                    $$5.c(5.0f);
                }
            }
        } else {
            $$8 = $$3.a(this.dP().p(), 5.0f);
        }
        if ($$8 && $$3 instanceof btn) {
            btn $$9 = (btn)$$3;
            int $$10 = 0;
            if (this.dO().al() == bqo.c) {
                $$10 = 10;
            } else if (this.dO().al() == bqo.d) {
                $$10 = 40;
            }
            if ($$10 > 0) {
                $$9.b(new brz(bsb.t, 20 * $$10, 1), this.H());
            }
        }
    }

    @Override
    protected void a(exa $$0) {
        super.a($$0);
        if (!this.dO().B) {
            this.dO().a((bsr)this, this.dt(), this.dv(), this.dz(), 1.0f, false, dcw.a.c);
            this.aq();
        }
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        return false;
    }

    @Override
    protected void a(aka.a $$0) {
        $$0.a(e, false);
    }

    public boolean y() {
        return this.ao.a(e);
    }

    public void a(boolean $$0) {
        this.ao.a(e, $$0);
    }

    @Override
    protected boolean t() {
        return false;
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("dangerous", this.y());
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.a($$0.q("dangerous"));
    }
}

