/*
 * Decompiled with CFR 0.152.
 */
public class fva<T extends bsr>
extends fvt<T> {
    private final fyk a;
    private final fyk b;

    public fva(fyk $$0) {
        this.a = $$0;
        this.b = $$0.b("tail_fin");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        int $$2 = 22;
        $$1.a("body", fyp.c().a(0, 0).a(-1.0f, -2.0f, 0.0f, 2.0f, 4.0f, 7.0f), fym.a(0.0f, 22.0f, 0.0f));
        $$1.a("head", fyp.c().a(11, 0).a(-1.0f, -2.0f, -3.0f, 2.0f, 4.0f, 3.0f), fym.a(0.0f, 22.0f, 0.0f));
        $$1.a("nose", fyp.c().a(0, 0).a(-1.0f, -2.0f, -1.0f, 2.0f, 3.0f, 1.0f), fym.a(0.0f, 22.0f, -3.0f));
        $$1.a("right_fin", fyp.c().a(22, 1).a(-2.0f, 0.0f, -1.0f, 2.0f, 0.0f, 2.0f), fym.a(-1.0f, 23.0f, 0.0f, 0.0f, 0.0f, -0.7853982f));
        $$1.a("left_fin", fyp.c().a(22, 4).a(0.0f, 0.0f, -1.0f, 2.0f, 0.0f, 2.0f), fym.a(1.0f, 23.0f, 0.0f, 0.0f, 0.0f, 0.7853982f));
        $$1.a("tail_fin", fyp.c().a(22, 3).a(0.0f, -2.0f, 0.0f, 0.0f, 4.0f, 4.0f), fym.a(0.0f, 22.0f, 7.0f));
        $$1.a("top_fin", fyp.c().a(20, -6).a(0.0f, -1.0f, -1.0f, 0.0f, 1.0f, 6.0f), fym.a(0.0f, 20.0f, 0.0f));
        return fyq.a($$0, 32, 32);
    }

    @Override
    public fyk a() {
        return this.a;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$6 = 1.0f;
        if (!((bsr)$$0).bf()) {
            $$6 = 1.5f;
        }
        this.b.f = -$$6 * 0.45f * ayo.a(0.6f * $$3);
    }
}

