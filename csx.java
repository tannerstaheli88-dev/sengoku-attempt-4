/*
 * Decompiled with CFR 0.152.
 */
public class csx
extends cul {
    public csx(cul.a $$0) {
        super($$0);
    }

    @Override
    public cuq a(cuq $$0, dcw $$1, btn $$2) {
        cuq $$3 = super.a($$0, $$1, $$2);
        if (!$$1.B) {
            for (int $$4 = 0; $$4 < 16; ++$$4) {
                avq $$12;
                avo $$11;
                double $$5 = $$2.dt() + ($$2.dR().j() - 0.5) * 16.0;
                double $$6 = ayo.a($$2.dv() + (double)($$2.dR().a(16) - 8), (double)$$1.I_(), (double)($$1.I_() + ((aqu)$$1).k() - 1));
                double $$7 = $$2.dz() + ($$2.dR().j() - 0.5) * 16.0;
                if ($$2.bS()) {
                    $$2.ad();
                }
                exc $$8 = $$2.dm();
                if (!$$2.b($$5, $$6, $$7, true)) continue;
                $$1.a(dxz.R, $$8, dxz.a.a($$2));
                if ($$2 instanceof cfo) {
                    avo $$9 = avp.jp;
                    avq $$10 = avq.g;
                } else {
                    $$11 = avp.fh;
                    $$12 = avq.h;
                }
                $$1.a(null, $$2.dt(), $$2.dv(), $$2.dz(), $$11, $$12);
                $$2.n();
                break;
            }
            if ($$2 instanceof cmx) {
                cmx $$13 = (cmx)$$2;
                $$13.gC();
                $$13.gt().a((cul)this, 20);
            }
        }
        return $$3;
    }
}

