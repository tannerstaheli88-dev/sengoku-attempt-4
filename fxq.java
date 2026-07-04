/*
 * Decompiled with CFR 0.152.
 */
public class fxq<T extends bsr>
extends fvc<T> {
    private final fyk a;
    private final fyk b;

    public fxq(fyk $$0) {
        this.a = $$0;
        this.b = $$0.b("tail");
    }

    public static fyq a(fyo $$0) {
        fys $$1 = new fys();
        fyt $$2 = $$1.a();
        int $$3 = 22;
        $$2.a("body", fyp.c().a(0, 0).a(-1.0f, -1.5f, -3.0f, 2.0f, 3.0f, 6.0f, $$0), fym.a(0.0f, 22.0f, 0.0f));
        $$2.a("tail", fyp.c().a(22, -6).a(0.0f, -1.5f, 0.0f, 0.0f, 3.0f, 6.0f, $$0), fym.a(0.0f, 22.0f, 3.0f));
        $$2.a("right_fin", fyp.c().a(2, 16).a(-2.0f, -1.0f, 0.0f, 2.0f, 2.0f, 0.0f, $$0), fym.a(-1.0f, 22.5f, 0.0f, 0.0f, 0.7853982f, 0.0f));
        $$2.a("left_fin", fyp.c().a(2, 12).a(0.0f, -1.0f, 0.0f, 2.0f, 2.0f, 0.0f, $$0), fym.a(1.0f, 22.5f, 0.0f, 0.0f, -0.7853982f, 0.0f));
        $$2.a("top_fin", fyp.c().a(10, -5).a(0.0f, -3.0f, 0.0f, 0.0f, 3.0f, 6.0f, $$0), fym.a(0.0f, 20.5f, -3.0f));
        return fyq.a($$1, 32, 32);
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

