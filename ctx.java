/*
 * Decompiled with CFR 0.152.
 */
public class ctx
extends cul {
    public ctx(cul.a $$0) {
        super($$0);
    }

    @Override
    public bqs<cuq> a(dcw $$0, cmx $$1, bqq $$2) {
        cuq $$3 = $$1.b($$2);
        if ($$1.cv != null) {
            if (!$$0.B) {
                int $$4 = $$1.cv.a($$3);
                $$3.a($$4, (btn)$$1, btn.d($$2));
            }
            $$0.a(null, $$1.dt(), $$1.dv(), $$1.dz(), avp.iW, avq.g, 1.0f, 0.4f / ($$0.E_().i() * 0.4f + 0.8f));
            ((bsr)$$1).a(dxz.C);
        } else {
            $$0.a(null, $$1.dt(), $$1.dv(), $$1.dz(), avp.iY, avq.g, 0.5f, 0.4f / ($$0.E_().i() * 0.4f + 0.8f));
            if ($$0 instanceof aqu) {
                aqu $$5 = (aqu)$$0;
                int $$6 = (int)(dae.b($$5, $$3, $$1) * 20.0f);
                int $$7 = dae.a($$5, $$3, $$1);
                $$0.b(new cnl($$1, $$0, $$7, $$6));
            }
            $$1.b(avz.c.b(this));
            ((bsr)$$1).a(dxz.D);
        }
        return bqs.a($$3, $$0.x_());
    }

    @Override
    public int g() {
        return 1;
    }
}

