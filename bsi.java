/*
 * Decompiled with CFR 0.152.
 */
class bsi
extends brx {
    protected bsi(bry $$0, int $$1) {
        super($$0, $$1, lm.y);
    }

    @Override
    public void a(btn $$0, int $$1, bsr.c $$2) {
        dcw dcw2;
        if ($$2 == bsr.c.a && (dcw2 = $$0.dO()) instanceof aqu) {
            aqu $$3 = (aqu)dcw2;
            double $$4 = $$0.dt();
            double $$5 = $$0.dv() + (double)($$0.dk() / 2.0f);
            double $$6 = $$0.dz();
            float $$7 = 3.0f + $$0.dR().i() * 2.0f;
            $$3.a($$0, null, cof.e, $$4, $$5, $$6, $$7, false, dcw.a.e, lm.A, lm.z, avp.cQ);
        }
    }
}

