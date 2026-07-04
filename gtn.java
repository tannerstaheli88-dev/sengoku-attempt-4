/*
 * Decompiled with CFR 0.152.
 */
public abstract class gtn
extends gtj {
    private static final float o = 0.0f;
    private static final float p = 1.2f;
    private static final float q = 0.0f;
    protected final cff n;
    private boolean r;

    public gtn(cff $$0, avo $$1, avq $$2) {
        super($$1, $$2, gua.t());
        this.n = $$0;
        this.f = (float)$$0.dt();
        this.g = (float)$$0.dv();
        this.h = (float)$$0.dz();
        this.i = true;
        this.j = 0;
        this.d = 0.0f;
    }

    @Override
    public void q() {
        boolean $$0 = this.p();
        if ($$0 && !this.m()) {
            fgo.Q().aj().a(this.o());
            this.r = true;
        }
        if (this.n.dJ() || this.r) {
            this.n();
            return;
        }
        this.f = (float)this.n.dt();
        this.g = (float)this.n.dv();
        this.h = (float)this.n.dz();
        float $$1 = (float)this.n.dr().h();
        if ($$1 >= 0.01f) {
            this.e = ayo.i(ayo.a($$1, this.u(), this.v()), this.u(), this.v());
            this.d = ayo.i(ayo.a($$1, 0.0f, 0.5f), 0.0f, 1.2f);
        } else {
            this.e = 0.0f;
            this.d = 0.0f;
        }
    }

    private float u() {
        if (this.n.o_()) {
            return 1.1f;
        }
        return 0.7f;
    }

    private float v() {
        if (this.n.o_()) {
            return 1.5f;
        }
        return 1.1f;
    }

    @Override
    public boolean r() {
        return true;
    }

    @Override
    public boolean s() {
        return !this.n.aX();
    }

    protected abstract gtj o();

    protected abstract boolean p();
}

