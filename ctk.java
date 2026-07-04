/*
 * Decompiled with CFR 0.152.
 */
public class ctk
extends cul
implements cvm {
    public ctk(cul.a $$0) {
        super($$0);
    }

    @Override
    public bqs<cuq> a(dcw $$0, cmx $$1, bqq $$2) {
        cuq $$3 = $$1.b($$2);
        $$0.a(null, $$1.dt(), $$1.dv(), $$1.dz(), avp.hN, avq.h, 0.5f, 0.4f / ($$0.E_().i() * 0.4f + 0.8f));
        if (!$$0.B) {
            cny $$4 = new cny($$0, $$1);
            $$4.a($$3);
            $$4.a($$1, $$1.dG(), $$1.dE(), 0.0f, 1.5f, 1.0f);
            $$0.b($$4);
        }
        $$1.b(avz.c.b(this));
        $$3.a(1, (btn)$$1);
        return bqs.a($$3, $$0.x_());
    }

    @Override
    public cnp a(dcw $$0, jw $$1, cuq $$2, ji $$3) {
        cny $$4 = new cny($$0, $$1.a(), $$1.b(), $$1.c());
        $$4.a($$2);
        return $$4;
    }
}

