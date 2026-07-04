/*
 * Decompiled with CFR 0.152.
 */
public class cnz
extends cnw {
    public cnz(bsx<? extends cnz> $$0, dcw $$1) {
        super((bsx<? extends cnw>)$$0, $$1);
    }

    public cnz(dcw $$0, btn $$1) {
        super((bsx<? extends cnw>)bsx.G, $$1, $$0);
    }

    @Override
    protected cul t() {
        return cut.sf;
    }

    @Override
    protected void a(ewz $$0) {
        super.a($$0);
        $$0.a().a(this.dP().b((bsr)this, this.s()), 0.0f);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void a(exa $$0) {
        void $$3;
        block12: {
            block11: {
                super.a($$0);
                for (int $$1 = 0; $$1 < 32; ++$$1) {
                    this.dO().a(lm.ac, this.dt(), this.dv() + this.ah.j() * 2.0, this.dz(), this.ah.k(), 0.0, this.ah.k());
                }
                dcw dcw2 = this.dO();
                if (!(dcw2 instanceof aqu)) break block11;
                aqu $$2 = (aqu)dcw2;
                if (!this.dJ()) break block12;
            }
            return;
        }
        bsr $$4 = this.s();
        if ($$4 == null || !cnz.a($$4, (dcw)$$3)) {
            this.aq();
            return;
        }
        if ($$4.bS()) {
            $$4.ak();
        }
        if ($$4 instanceof aqv) {
            aqv $$5 = (aqv)$$4;
            if ($$5.c.c()) {
                cju $$6;
                if (this.ah.i() < 0.05f && $$3.ab().b(dcs.e) && ($$6 = bsx.I.a((dcw)$$3)) != null) {
                    $$6.b($$4.dt(), $$4.dv(), $$4.dz(), $$4.dE(), $$4.dG());
                    $$3.b($$6);
                }
                $$4.a(new eqc((aqu)$$3, this.dm(), $$4.dr(), $$4.dE(), $$4.dG(), eqc.a));
                $$4.n();
                $$5.gC();
                $$4.a(this.dP().l(), 5.0f);
                this.a((dcw)$$3, this.dm());
            }
        } else {
            $$4.a(new eqc((aqu)$$3, this.dm(), $$4.dr(), $$4.dE(), $$4.dG(), eqc.a));
            $$4.n();
            this.a((dcw)$$3, this.dm());
        }
        this.aq();
    }

    private static boolean a(bsr $$0, dcw $$1) {
        if ($$0.dO().af() == $$1.af()) {
            if ($$0 instanceof btn) {
                btn $$2 = (btn)$$0;
                return $$2.bE() && !$$2.fH();
            }
            return $$0.bE();
        }
        return $$0.o(true);
    }

    @Override
    public void l() {
        bsr $$0 = this.s();
        if ($$0 instanceof aqv && !$$0.bE() && this.dO().ab().b(dcs.Y)) {
            this.aq();
        } else {
            super.l();
        }
    }

    private void a(dcw $$0, exc $$1) {
        $$0.a(null, $$1.c, $$1.d, $$1.e, avp.uv, avq.h);
    }

    @Override
    public boolean a(dcw $$0, dcw $$1) {
        bsr bsr2;
        if ($$0.af() == dcw.j && (bsr2 = this.s()) instanceof aqv) {
            aqv $$2 = (aqv)bsr2;
            return super.a($$0, $$1) && $$2.f;
        }
        return super.a($$0, $$1);
    }

    @Override
    protected void a(dtc $$0) {
        bsr bsr2;
        super.a($$0);
        if ($$0.a(dga.kF) && (bsr2 = this.s()) instanceof aqv) {
            aqv $$1 = (aqv)bsr2;
            $$1.a($$0);
        }
    }
}

