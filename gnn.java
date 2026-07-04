/*
 * Decompiled with CFR 0.152.
 */
public class gnn
extends glp<cgh, fyb<cgh>> {
    public gnn(gkj.a $$0) {
        super($$0, new fyb($$0.a(fyj.cd)), 0.5f);
        this.a(new gpk(this, $$0.f()));
        this.a(new gpl(this));
    }

    @Override
    protected float a(cgh $$0, float $$1) {
        return $$0.gy();
    }

    @Override
    public void a(cgh $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        if ($$0.gx()) {
            float $$6 = $$0.H($$2);
            ((fyb)this.g).a(axy.b.a(1.0f, $$6, $$6, $$6));
        }
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        if ($$0.gx()) {
            ((fyb)this.g).a(-1);
        }
    }

    @Override
    public akr a(cgh $$0) {
        return $$0.gu();
    }
}

