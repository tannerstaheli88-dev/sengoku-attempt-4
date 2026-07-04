/*
 * Decompiled with CFR 0.152.
 */
public class gts
extends gtj {
    private static final float n = 0.0f;
    private static final float o = 1.0f;
    private static final float p = 0.7f;
    private static final float q = 0.5f;
    private final cjz r;

    public gts(cjz $$0) {
        super(avp.ls, avq.f, gua.t());
        this.r = $$0;
        this.k = gua.a.a;
        this.i = true;
        this.j = 0;
    }

    @Override
    public boolean s() {
        return !this.r.aX();
    }

    @Override
    public void q() {
        if (this.r.dJ() || this.r.p() != null) {
            this.n();
            return;
        }
        this.f = (float)this.r.dt();
        this.g = (float)this.r.dv();
        this.h = (float)this.r.dz();
        float $$0 = this.r.J(0.0f);
        this.d = 0.0f + 1.0f * $$0 * $$0;
        this.e = 0.7f + 0.5f * $$0;
    }
}

