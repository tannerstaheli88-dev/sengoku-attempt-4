/*
 * Decompiled with CFR 0.152.
 */
public class fwy<T extends bsr>
extends fvt<T> {
    private static final String a = "body_front";
    private static final String b = "body_back";
    private final fyk f;
    private final fyk g;

    public fwy(fyk $$0) {
        this.f = $$0;
        this.g = $$0.b(b);
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        int $$2 = 20;
        fyt $$3 = $$1.a(a, fyp.c().a(0, 0).a(-1.5f, -2.5f, 0.0f, 3.0f, 5.0f, 8.0f), fym.a(0.0f, 20.0f, 0.0f));
        fyt $$4 = $$1.a(b, fyp.c().a(0, 13).a(-1.5f, -2.5f, 0.0f, 3.0f, 5.0f, 8.0f), fym.a(0.0f, 20.0f, 8.0f));
        $$1.a("head", fyp.c().a(22, 0).a(-1.0f, -2.0f, -3.0f, 2.0f, 4.0f, 3.0f), fym.a(0.0f, 20.0f, 0.0f));
        $$4.a("back_fin", fyp.c().a(20, 10).a(0.0f, -2.5f, 0.0f, 0.0f, 5.0f, 6.0f), fym.a(0.0f, 0.0f, 8.0f));
        $$3.a("top_front_fin", fyp.c().a(2, 1).a(0.0f, 0.0f, 0.0f, 0.0f, 2.0f, 3.0f), fym.a(0.0f, -4.5f, 5.0f));
        $$4.a("top_back_fin", fyp.c().a(0, 2).a(0.0f, 0.0f, 0.0f, 0.0f, 2.0f, 4.0f), fym.a(0.0f, -4.5f, -1.0f));
        $$1.a("right_fin", fyp.c().a(-4, 0).a(-2.0f, 0.0f, 0.0f, 2.0f, 0.0f, 2.0f), fym.a(-1.5f, 21.5f, 0.0f, 0.0f, 0.0f, -0.7853982f));
        $$1.a("left_fin", fyp.c().a(0, 0).a(0.0f, 0.0f, 0.0f, 2.0f, 0.0f, 2.0f), fym.a(1.5f, 21.5f, 0.0f, 0.0f, 0.0f, 0.7853982f));
        return fyq.a($$0, 32, 32);
    }

    @Override
    public fyk a() {
        return this.f;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$6 = 1.0f;
        float $$7 = 1.0f;
        if (!((bsr)$$0).bf()) {
            $$6 = 1.3f;
            $$7 = 1.7f;
        }
        this.g.f = -$$6 * 0.25f * ayo.a($$7 * 0.6f * $$3);
    }
}

