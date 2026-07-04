/*
 * Decompiled with CFR 0.152.
 */
public class fxv<T extends bsr>
extends fvt<T>
implements fvs,
fxu {
    private final fyk b;
    private final fyk f;
    private final fyk g;
    private final fyk h;
    private final fyk i;
    private final fyk j;
    protected final fyk a;

    public fxv(fyk $$0) {
        this.b = $$0;
        this.f = $$0.b("head");
        this.g = this.f.b("hat");
        this.h = this.g.b("hat_rim");
        this.a = this.f.b("nose");
        this.i = $$0.b("right_leg");
        this.j = $$0.b("left_leg");
    }

    public static fys b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        float $$2 = 0.5f;
        fyt $$3 = $$1.a("head", fyp.c().a(0, 0).a(-4.0f, -10.0f, -4.0f, 8.0f, 10.0f, 8.0f), fym.a);
        fyt $$4 = $$3.a("hat", fyp.c().a(32, 0).a(-4.0f, -10.0f, -4.0f, 8.0f, 10.0f, 8.0f, new fyo(0.51f)), fym.a);
        $$4.a("hat_rim", fyp.c().a(30, 47).a(-8.0f, -8.0f, -6.0f, 16.0f, 16.0f, 1.0f), fym.b(-1.5707964f, 0.0f, 0.0f));
        $$3.a("nose", fyp.c().a(24, 0).a(-1.0f, -1.0f, -6.0f, 2.0f, 4.0f, 2.0f), fym.a(0.0f, -2.0f, 0.0f));
        fyt $$5 = $$1.a("body", fyp.c().a(16, 20).a(-4.0f, 0.0f, -3.0f, 8.0f, 12.0f, 6.0f), fym.a);
        $$5.a("jacket", fyp.c().a(0, 38).a(-4.0f, 0.0f, -3.0f, 8.0f, 20.0f, 6.0f, new fyo(0.5f)), fym.a);
        $$1.a("arms", fyp.c().a(44, 22).a(-8.0f, -2.0f, -2.0f, 4.0f, 8.0f, 4.0f).a(44, 22).a(4.0f, -2.0f, -2.0f, 4.0f, 8.0f, 4.0f, true).a(40, 38).a(-4.0f, 2.0f, -2.0f, 8.0f, 4.0f, 4.0f), fym.a(0.0f, 3.0f, -1.0f, -0.75f, 0.0f, 0.0f));
        $$1.a("right_leg", fyp.c().a(0, 22).a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(-2.0f, 12.0f, 0.0f));
        $$1.a("left_leg", fyp.c().a(0, 22).a().a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(2.0f, 12.0f, 0.0f));
        return $$0;
    }

    @Override
    public fyk a() {
        return this.b;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        boolean $$6 = false;
        if ($$0 instanceof cmf) {
            $$6 = ((cmf)$$0).s() > 0;
        }
        this.f.f = $$4 * ((float)Math.PI / 180);
        this.f.e = $$5 * ((float)Math.PI / 180);
        if ($$6) {
            this.f.g = 0.3f * ayo.a(0.45f * $$3);
            this.f.e = 0.4f;
        } else {
            this.f.g = 0.0f;
        }
        this.i.e = ayo.b($$1 * 0.6662f) * 1.4f * $$2 * 0.5f;
        this.j.e = ayo.b($$1 * 0.6662f + (float)Math.PI) * 1.4f * $$2 * 0.5f;
        this.i.f = 0.0f;
        this.j.f = 0.0f;
    }

    @Override
    public fyk d() {
        return this.f;
    }

    @Override
    public void a(boolean $$0) {
        this.f.k = $$0;
        this.g.k = $$0;
        this.h.k = $$0;
    }
}

