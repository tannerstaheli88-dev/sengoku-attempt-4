/*
 * Decompiled with CFR 0.152.
 */
public class fws<T extends bsr>
extends fvt<T> {
    private final fyk a;
    private final fyk b;
    private final fyk f;

    public fws(fyk $$0) {
        this.a = $$0;
        this.b = $$0.b("left_blue_fin");
        this.f = $$0.b("right_blue_fin");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        int $$2 = 22;
        $$1.a("body", fyp.c().a(12, 22).a(-2.5f, -5.0f, -2.5f, 5.0f, 5.0f, 5.0f), fym.a(0.0f, 22.0f, 0.0f));
        $$1.a("right_blue_fin", fyp.c().a(24, 0).a(-2.0f, 0.0f, 0.0f, 2.0f, 0.0f, 2.0f), fym.a(-2.5f, 17.0f, -1.5f));
        $$1.a("left_blue_fin", fyp.c().a(24, 3).a(0.0f, 0.0f, 0.0f, 2.0f, 0.0f, 2.0f), fym.a(2.5f, 17.0f, -1.5f));
        $$1.a("top_front_fin", fyp.c().a(15, 16).a(-2.5f, -1.0f, 0.0f, 5.0f, 1.0f, 1.0f), fym.a(0.0f, 17.0f, -2.5f, 0.7853982f, 0.0f, 0.0f));
        $$1.a("top_back_fin", fyp.c().a(10, 16).a(-2.5f, -1.0f, -1.0f, 5.0f, 1.0f, 1.0f), fym.a(0.0f, 17.0f, 2.5f, -0.7853982f, 0.0f, 0.0f));
        $$1.a("right_front_fin", fyp.c().a(8, 16).a(-1.0f, -5.0f, 0.0f, 1.0f, 5.0f, 1.0f), fym.a(-2.5f, 22.0f, -2.5f, 0.0f, -0.7853982f, 0.0f));
        $$1.a("right_back_fin", fyp.c().a(8, 16).a(-1.0f, -5.0f, 0.0f, 1.0f, 5.0f, 1.0f), fym.a(-2.5f, 22.0f, 2.5f, 0.0f, 0.7853982f, 0.0f));
        $$1.a("left_back_fin", fyp.c().a(4, 16).a(0.0f, -5.0f, 0.0f, 1.0f, 5.0f, 1.0f), fym.a(2.5f, 22.0f, 2.5f, 0.0f, -0.7853982f, 0.0f));
        $$1.a("left_front_fin", fyp.c().a(0, 16).a(0.0f, -5.0f, 0.0f, 1.0f, 5.0f, 1.0f), fym.a(2.5f, 22.0f, -2.5f, 0.0f, 0.7853982f, 0.0f));
        $$1.a("bottom_back_fin", fyp.c().a(8, 22).a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f), fym.a(0.5f, 22.0f, 2.5f, 0.7853982f, 0.0f, 0.0f));
        $$1.a("bottom_front_fin", fyp.c().a(17, 21).a(-2.5f, 0.0f, 0.0f, 5.0f, 1.0f, 1.0f), fym.a(0.0f, 22.0f, -2.5f, -0.7853982f, 0.0f, 0.0f));
        return fyq.a($$0, 32, 32);
    }

    @Override
    public fyk a() {
        return this.a;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.f.g = -0.2f + 0.4f * ayo.a($$3 * 0.2f);
        this.b.g = 0.2f - 0.4f * ayo.a($$3 * 0.2f);
    }
}

