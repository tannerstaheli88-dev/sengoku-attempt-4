/*
 * Decompiled with CFR 0.152.
 */
public class fvz<T extends cfq>
extends fvt<T> {
    private final fyk a;
    private final fyk b;
    private final fyk f;
    private final fyk g;
    private final fyk h;
    private final fyk i;

    public fvz(fyk $$0) {
        this.a = $$0;
        this.b = $$0.b("head");
        this.f = $$0.b("right_arm");
        this.g = $$0.b("left_arm");
        this.h = $$0.b("right_leg");
        this.i = $$0.b("left_leg");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("head", fyp.c().a(0, 0).a(-4.0f, -12.0f, -5.5f, 8.0f, 10.0f, 8.0f).a(24, 0).a(-1.0f, -5.0f, -7.5f, 2.0f, 4.0f, 2.0f), fym.a(0.0f, -7.0f, -2.0f));
        $$1.a("body", fyp.c().a(0, 40).a(-9.0f, -2.0f, -6.0f, 18.0f, 12.0f, 11.0f).a(0, 70).a(-4.5f, 10.0f, -3.0f, 9.0f, 5.0f, 6.0f, new fyo(0.5f)), fym.a(0.0f, -7.0f, 0.0f));
        $$1.a("right_arm", fyp.c().a(60, 21).a(-13.0f, -2.5f, -3.0f, 4.0f, 30.0f, 6.0f), fym.a(0.0f, -7.0f, 0.0f));
        $$1.a("left_arm", fyp.c().a(60, 58).a(9.0f, -2.5f, -3.0f, 4.0f, 30.0f, 6.0f), fym.a(0.0f, -7.0f, 0.0f));
        $$1.a("right_leg", fyp.c().a(37, 0).a(-3.5f, -3.0f, -3.0f, 6.0f, 16.0f, 5.0f), fym.a(-4.0f, 11.0f, 0.0f));
        $$1.a("left_leg", fyp.c().a(60, 0).a().a(-3.5f, -3.0f, -3.0f, 6.0f, 16.0f, 5.0f), fym.a(5.0f, 11.0f, 0.0f));
        return fyq.a($$0, 128, 128);
    }

    @Override
    public fyk a() {
        return this.a;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.b.f = $$4 * ((float)Math.PI / 180);
        this.b.e = $$5 * ((float)Math.PI / 180);
        this.h.e = -1.5f * ayo.e($$1, 13.0f) * $$2;
        this.i.e = 1.5f * ayo.e($$1, 13.0f) * $$2;
        this.h.f = 0.0f;
        this.i.f = 0.0f;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3) {
        int $$4 = ((cfq)$$0).x();
        if ($$4 > 0) {
            this.f.e = -2.0f + 1.5f * ayo.e((float)$$4 - $$3, 10.0f);
            this.g.e = -2.0f + 1.5f * ayo.e((float)$$4 - $$3, 10.0f);
        } else {
            int $$5 = ((cfq)$$0).gk();
            if ($$5 > 0) {
                this.f.e = -0.8f + 0.025f * ayo.e((float)$$5, 70.0f);
                this.g.e = 0.0f;
            } else {
                this.f.e = (-0.2f + 1.5f * ayo.e($$1, 13.0f)) * $$2;
                this.g.e = (-0.2f - 1.5f * ayo.e($$1, 13.0f)) * $$2;
            }
        }
    }

    public fyk c() {
        return this.f;
    }
}

