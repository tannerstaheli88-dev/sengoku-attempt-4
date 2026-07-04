/*
 * Decompiled with CFR 0.152.
 */
public class gtq
extends gtj {
    public static final int n = 20;
    private final geb o;
    private int p;

    public gtq(geb $$0) {
        super(avp.hW, avq.h, gua.t());
        this.o = $$0;
        this.i = true;
        this.j = 0;
        this.d = 0.1f;
    }

    @Override
    public void q() {
        ++this.p;
        if (this.o.dJ() || this.p > 20 && !this.o.fA()) {
            this.n();
            return;
        }
        this.f = (float)this.o.dt();
        this.g = (float)this.o.dv();
        this.h = (float)this.o.dz();
        float $$0 = (float)this.o.dr().g();
        this.d = (double)$$0 >= 1.0E-7 ? ayo.a($$0 / 4.0f, 0.0f, 1.0f) : 0.0f;
        if (this.p < 20) {
            this.d = 0.0f;
        } else if (this.p < 40) {
            this.d *= (float)(this.p - 20) / 20.0f;
        }
        float $$1 = 0.8f;
        this.e = this.d > 0.8f ? 1.0f + (this.d - 0.8f) : 1.0f;
    }
}

