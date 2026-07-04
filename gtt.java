/*
 * Decompiled with CFR 0.152.
 */
public class gtt
extends gtj {
    private static final float n = 0.0f;
    private static final float o = 0.7f;
    private static final float p = 0.0f;
    private static final float q = 1.0f;
    private static final float r = 0.0025f;
    private final cot s;
    private float t = 0.0f;

    public gtt(cot $$0) {
        super(avp.oN, avq.g, gua.t());
        this.s = $$0;
        this.i = true;
        this.j = 0;
        this.d = 0.0f;
        this.f = (float)$$0.dt();
        this.g = (float)$$0.dv();
        this.h = (float)$$0.dz();
    }

    @Override
    public boolean s() {
        return !this.s.aX();
    }

    @Override
    public boolean r() {
        return true;
    }

    @Override
    public void q() {
        if (this.s.dJ()) {
            this.n();
            return;
        }
        this.f = (float)this.s.dt();
        this.g = (float)this.s.dv();
        this.h = (float)this.s.dz();
        float $$0 = (float)this.s.dr().h();
        if ($$0 >= 0.01f && this.s.dO().s().i()) {
            this.t = ayo.a(this.t + 0.0025f, 0.0f, 1.0f);
            this.d = ayo.i(ayo.a($$0, 0.0f, 0.5f), 0.0f, 0.7f);
        } else {
            this.t = 0.0f;
            this.d = 0.0f;
        }
    }
}

