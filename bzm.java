/*
 * Decompiled with CFR 0.152.
 */
public class bzm
extends bzp {
    private final int l;
    private final boolean m;

    public bzm(btp $$0, int $$1, boolean $$2) {
        super($$0);
        this.l = $$1;
        this.m = $$2;
    }

    @Override
    public void a() {
        if (this.k == bzp.a.b) {
            float $$6;
            this.k = bzp.a.a;
            this.d.f(true);
            double $$0 = this.e - this.d.dt();
            double $$1 = this.f - this.d.dv();
            double $$2 = this.g - this.d.dz();
            double $$3 = $$0 * $$0 + $$1 * $$1 + $$2 * $$2;
            if ($$3 < 2.500000277905201E-7) {
                this.d.F(0.0f);
                this.d.E(0.0f);
                return;
            }
            float $$4 = (float)(ayo.d($$2, $$0) * 57.2957763671875) - 90.0f;
            this.d.t(this.a(this.d.dE(), $$4, 90.0f));
            if (this.d.aF()) {
                float $$5 = (float)(this.h * this.d.g(buw.v));
            } else {
                $$6 = (float)(this.h * this.d.g(buw.l));
            }
            this.d.A($$6);
            double $$7 = Math.sqrt($$0 * $$0 + $$2 * $$2);
            if (Math.abs($$1) > (double)1.0E-5f || Math.abs($$7) > (double)1.0E-5f) {
                float $$8 = (float)(-(ayo.d($$1, $$7) * 57.2957763671875));
                this.d.u(this.a(this.d.dG(), $$8, this.l));
                this.d.F($$1 > 0.0 ? $$6 : -$$6);
            }
        } else {
            if (!this.m) {
                this.d.f(false);
            }
            this.d.F(0.0f);
            this.d.E(0.0f);
        }
    }
}

