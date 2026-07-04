/*
 * Decompiled with CFR 0.152.
 */
public abstract class cnx
extends cnp {
    protected cnx(bsx<? extends cnx> $$0, dcw $$1) {
        super((bsx<? extends cnp>)$$0, $$1);
    }

    protected cnx(bsx<? extends cnx> $$0, double $$1, double $$2, double $$3, dcw $$4) {
        this($$0, $$4);
        this.a_($$1, $$2, $$3);
    }

    protected cnx(bsx<? extends cnx> $$0, btn $$1, dcw $$2) {
        this($$0, $$1.dt(), $$1.dx() - (double)0.1f, $$1.dz(), $$2);
        this.c($$1);
    }

    @Override
    public boolean a(double $$0) {
        double $$1 = this.cK().a() * 4.0;
        if (Double.isNaN($$1)) {
            $$1 = 4.0;
        }
        return $$0 < ($$1 *= 64.0) * $$1;
    }

    @Override
    public boolean o(boolean $$0) {
        return true;
    }

    @Override
    public void l() {
        float $$8;
        super.l();
        exa $$0 = cnr.a((bsr)this, this::b);
        if ($$0.c() != exa.a.a) {
            this.b($$0);
        }
        this.aT();
        exc $$1 = this.dr();
        double $$2 = this.dt() + $$1.c;
        double $$3 = this.dv() + $$1.d;
        double $$4 = this.dz() + $$1.e;
        this.I();
        if (this.bf()) {
            for (int $$5 = 0; $$5 < 4; ++$$5) {
                float $$6 = 0.25f;
                this.dO().a(lm.d, $$2 - $$1.c * 0.25, $$3 - $$1.d * 0.25, $$4 - $$1.e * 0.25, $$1.c, $$1.d, $$1.e);
            }
            float $$7 = 0.8f;
        } else {
            $$8 = 0.99f;
        }
        this.i($$1.a((double)$$8));
        this.bb();
        this.a_($$2, $$3, $$4);
    }

    @Override
    protected double aZ() {
        return 0.03;
    }
}

