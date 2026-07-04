/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class cij
extends cic {
    @Nullable
    private exc b;

    public cij(cia $$0) {
        super($$0);
    }

    @Override
    public void b() {
        exc $$0 = this.a.H(1.0f).d();
        $$0.b(-0.7853982f);
        double $$1 = this.a.e.dt();
        double $$2 = this.a.e.e(0.5);
        double $$3 = this.a.e.dz();
        for (int $$4 = 0; $$4 < 8; ++$$4) {
            ayw $$5 = this.a.dR();
            double $$6 = $$1 + $$5.k() / 2.0;
            double $$7 = $$2 + $$5.k() / 2.0;
            double $$8 = $$3 + $$5.k() / 2.0;
            exc $$9 = this.a.dr();
            this.a.dO().a(lm.h, $$6, $$7, $$8, -$$0.c * (double)0.08f + $$9.c, -$$0.d * (double)0.3f + $$9.d, -$$0.e * (double)0.08f + $$9.e);
            $$0.b(0.19634955f);
        }
    }

    @Override
    public void c() {
        if (this.b == null) {
            this.b = exc.c(this.a.dO().a(dyy.a.f, ecd.a(this.a.s())));
        }
        if (this.b.c(this.a.dt(), this.a.dv(), this.a.dz()) < 1.0) {
            this.a.gh().b(ciq.f).j();
            this.a.gh().a(ciq.g);
        }
    }

    @Override
    public float f() {
        return 1.5f;
    }

    @Override
    public float h() {
        float $$0 = (float)this.a.dr().h() + 1.0f;
        float $$1 = Math.min($$0, 40.0f);
        return $$1 / $$0;
    }

    @Override
    public void d() {
        this.b = null;
    }

    @Override
    @Nullable
    public exc g() {
        return this.b;
    }

    public ciq<cij> i() {
        return ciq.d;
    }
}

