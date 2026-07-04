/*
 * Decompiled with CFR 0.152.
 */
public class fxz<T extends bsr>
extends fxv<T> {
    private boolean b;

    public fxz(fyk $$0) {
        super($$0);
    }

    public static fyq c() {
        fys $$0 = fxv.b();
        fyt $$1 = $$0.a();
        fyt $$2 = $$1.a("head", fyp.c().a(0, 0).a(-4.0f, -10.0f, -4.0f, 8.0f, 10.0f, 8.0f), fym.a);
        fyt $$3 = $$2.a("hat", fyp.c().a(0, 64).a(0.0f, 0.0f, 0.0f, 10.0f, 2.0f, 10.0f), fym.a(-5.0f, -10.03125f, -5.0f));
        fyt $$4 = $$3.a("hat2", fyp.c().a(0, 76).a(0.0f, 0.0f, 0.0f, 7.0f, 4.0f, 7.0f), fym.a(1.75f, -4.0f, 2.0f, -0.05235988f, 0.0f, 0.02617994f));
        fyt $$5 = $$4.a("hat3", fyp.c().a(0, 87).a(0.0f, 0.0f, 0.0f, 4.0f, 4.0f, 4.0f), fym.a(1.75f, -4.0f, 2.0f, -0.10471976f, 0.0f, 0.05235988f));
        $$5.a("hat4", fyp.c().a(0, 95).a(0.0f, 0.0f, 0.0f, 1.0f, 2.0f, 1.0f, new fyo(0.25f)), fym.a(1.75f, -2.0f, 2.0f, -0.20943952f, 0.0f, 0.10471976f));
        fyt $$6 = $$2.a("nose");
        $$6.a("mole", fyp.c().a(0, 0).a(0.0f, 3.0f, -6.75f, 1.0f, 1.0f, 1.0f, new fyo(-0.25f)), fym.a(0.0f, -2.0f, 0.0f));
        return fyq.a($$0, 64, 128);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        this.a.a(0.0f, -2.0f, 0.0f);
        float $$6 = 0.01f * (float)(((bsr)$$0).an() % 10);
        this.a.e = ayo.a((float)((bsr)$$0).ai * $$6) * 4.5f * ((float)Math.PI / 180);
        this.a.f = 0.0f;
        this.a.g = ayo.b((float)((bsr)$$0).ai * $$6) * 2.5f * ((float)Math.PI / 180);
        if (this.b) {
            this.a.a(0.0f, 1.0f, -1.5f);
            this.a.e = -0.9f;
        }
    }

    public fyk e() {
        return this.a;
    }

    public void b(boolean $$0) {
        this.b = $$0;
    }
}

