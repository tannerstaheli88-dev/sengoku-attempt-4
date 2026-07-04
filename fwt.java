/*
 * Decompiled with CFR 0.152.
 */
public class fwt<T extends bsr>
extends fvt<T> {
    private final fyk a;
    private final fyk b;
    private final fyk f;

    public fwt(fyk $$0) {
        this.a = $$0;
        this.b = $$0.b("left_fin");
        this.f = $$0.b("right_fin");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        int $$2 = 23;
        $$1.a("body", fyp.c().a(0, 27).a(-1.5f, -2.0f, -1.5f, 3.0f, 2.0f, 3.0f), fym.a(0.0f, 23.0f, 0.0f));
        $$1.a("right_eye", fyp.c().a(24, 6).a(-1.5f, 0.0f, -1.5f, 1.0f, 1.0f, 1.0f), fym.a(0.0f, 20.0f, 0.0f));
        $$1.a("left_eye", fyp.c().a(28, 6).a(0.5f, 0.0f, -1.5f, 1.0f, 1.0f, 1.0f), fym.a(0.0f, 20.0f, 0.0f));
        $$1.a("back_fin", fyp.c().a(-3, 0).a(-1.5f, 0.0f, 0.0f, 3.0f, 0.0f, 3.0f), fym.a(0.0f, 22.0f, 1.5f));
        $$1.a("right_fin", fyp.c().a(25, 0).a(-1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 2.0f), fym.a(-1.5f, 22.0f, -1.5f));
        $$1.a("left_fin", fyp.c().a(25, 0).a(0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 2.0f), fym.a(1.5f, 22.0f, -1.5f));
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

