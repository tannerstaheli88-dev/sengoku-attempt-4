/*
 * Decompiled with CFR 0.152.
 */
public class fxi<T extends bsr>
extends fvt<T> {
    private final fyk a;

    public fxi(fyk $$0) {
        this.a = $$0;
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("cube", fyp.c().a(0, 0).a(-4.0f, 16.0f, -4.0f, 8.0f, 8.0f, 8.0f), fym.a);
        return fyq.a($$0, 64, 32);
    }

    public static fyq c() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("cube", fyp.c().a(0, 16).a(-3.0f, 17.0f, -3.0f, 6.0f, 6.0f, 6.0f), fym.a);
        $$1.a("right_eye", fyp.c().a(32, 0).a(-3.25f, 18.0f, -3.5f, 2.0f, 2.0f, 2.0f), fym.a);
        $$1.a("left_eye", fyp.c().a(32, 4).a(1.25f, 18.0f, -3.5f, 2.0f, 2.0f, 2.0f), fym.a);
        $$1.a("mouth", fyp.c().a(32, 8).a(0.0f, 21.0f, -3.5f, 1.0f, 1.0f, 1.0f), fym.a);
        return fyq.a($$0, 64, 32);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
    }

    @Override
    public fyk a() {
        return this.a;
    }
}

