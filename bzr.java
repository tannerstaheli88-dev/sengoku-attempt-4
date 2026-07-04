/*
 * Decompiled with CFR 0.152.
 */
public class bzr
extends bzp {
    private static final float l = 10.0f;
    private static final float m = 60.0f;
    private final int n;
    private final int o;
    private final float p;
    private final float q;
    private final boolean r;

    public bzr(btp $$0, int $$1, int $$2, float $$3, float $$4, boolean $$5) {
        super($$0);
        this.n = $$1;
        this.o = $$2;
        this.p = $$3;
        this.q = $$4;
        this.r = $$5;
    }

    @Override
    public void a() {
        double $$2;
        double $$1;
        if (this.r && this.d.bf()) {
            this.d.i(this.d.dr().b(0.0, 0.005, 0.0));
        }
        if (this.k != bzp.a.b || this.d.N().l()) {
            this.d.A(0.0f);
            this.d.G(0.0f);
            this.d.F(0.0f);
            this.d.E(0.0f);
            return;
        }
        double $$0 = this.e - this.d.dt();
        double $$3 = $$0 * $$0 + ($$1 = this.f - this.d.dv()) * $$1 + ($$2 = this.g - this.d.dz()) * $$2;
        if ($$3 < 2.500000277905201E-7) {
            this.d.E(0.0f);
            return;
        }
        float $$4 = (float)(ayo.d($$2, $$0) * 57.2957763671875) - 90.0f;
        this.d.t(this.a(this.d.dE(), $$4, this.o));
        this.d.aY = this.d.dE();
        this.d.ba = this.d.dE();
        float $$5 = (float)(this.h * this.d.g(buw.v));
        if (this.d.bf()) {
            this.d.A($$5 * this.p);
            double $$6 = Math.sqrt($$0 * $$0 + $$2 * $$2);
            if (Math.abs($$1) > (double)1.0E-5f || Math.abs($$6) > (double)1.0E-5f) {
                float $$7 = -((float)(ayo.d($$1, $$6) * 57.2957763671875));
                $$7 = ayo.a(ayo.g($$7), (float)(-this.n), (float)this.n);
                this.d.u(this.a(this.d.dG(), $$7, 5.0f));
            }
            float $$8 = ayo.b(this.d.dG() * ((float)Math.PI / 180));
            float $$9 = ayo.a(this.d.dG() * ((float)Math.PI / 180));
            this.d.bq = $$8 * $$5;
            this.d.bp = -$$9 * $$5;
        } else {
            float $$10 = Math.abs(ayo.g(this.d.dE() - $$4));
            float $$11 = bzr.a($$10);
            this.d.A($$5 * this.q * $$11);
        }
    }

    private static float a(float $$0) {
        return 1.0f - ayo.a(($$0 - 10.0f) / 50.0f, 0.0f, 1.0f);
    }
}

