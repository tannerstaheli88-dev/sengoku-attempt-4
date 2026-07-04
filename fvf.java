/*
 * Decompiled with CFR 0.152.
 */
public class fvf<T extends bsr>
extends fvt<T> {
    private final fyk a;
    private final fyk b;
    private final fyk f;
    private final fyk g;

    public fvf(fyk $$0) {
        this.a = $$0;
        this.b = $$0.b("body");
        this.f = this.b.b("tail");
        this.g = this.f.b("tail_fin");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        float $$2 = 18.0f;
        float $$3 = -8.0f;
        fyt $$4 = $$1.a("body", fyp.c().a(22, 0).a(-4.0f, -7.0f, 0.0f, 8.0f, 7.0f, 13.0f), fym.a(0.0f, 22.0f, -5.0f));
        $$4.a("back_fin", fyp.c().a(51, 0).a(-0.5f, 0.0f, 8.0f, 1.0f, 4.0f, 5.0f), fym.b(1.0471976f, 0.0f, 0.0f));
        $$4.a("left_fin", fyp.c().a(48, 20).a().a(-0.5f, -4.0f, 0.0f, 1.0f, 4.0f, 7.0f), fym.a(2.0f, -2.0f, 4.0f, 1.0471976f, 0.0f, 2.0943952f));
        $$4.a("right_fin", fyp.c().a(48, 20).a(-0.5f, -4.0f, 0.0f, 1.0f, 4.0f, 7.0f), fym.a(-2.0f, -2.0f, 4.0f, 1.0471976f, 0.0f, -2.0943952f));
        fyt $$5 = $$4.a("tail", fyp.c().a(0, 19).a(-2.0f, -2.5f, 0.0f, 4.0f, 5.0f, 11.0f), fym.a(0.0f, -2.5f, 11.0f, -0.10471976f, 0.0f, 0.0f));
        $$5.a("tail_fin", fyp.c().a(19, 20).a(-5.0f, -0.5f, 0.0f, 10.0f, 1.0f, 6.0f), fym.a(0.0f, 0.0f, 9.0f));
        fyt $$6 = $$4.a("head", fyp.c().a(0, 0).a(-4.0f, -3.0f, -3.0f, 8.0f, 7.0f, 6.0f), fym.a(0.0f, -4.0f, -3.0f));
        $$6.a("nose", fyp.c().a(0, 13).a(-1.0f, 2.0f, -7.0f, 2.0f, 2.0f, 4.0f), fym.a);
        return fyq.a($$0, 64, 64);
    }

    @Override
    public fyk a() {
        return this.a;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.b.e = $$5 * ((float)Math.PI / 180);
        this.b.f = $$4 * ((float)Math.PI / 180);
        if (((bsr)$$0).dr().i() > 1.0E-7) {
            this.b.e += -0.05f - 0.05f * ayo.b($$3 * 0.3f);
            this.f.e = -0.1f * ayo.b($$3 * 0.3f);
            this.g.e = -0.2f * ayo.b($$3 * 0.3f);
        }
    }
}

