/*
 * Decompiled with CFR 0.152.
 */
public class fxr<T extends bsr>
extends fvc<T> {
    private final fyk a;
    private final fyk b;

    public fxr(fyk $$0) {
        this.a = $$0;
        this.b = $$0.b("tail");
    }

    public static fyq a(fyo $$0) {
        fys $$1 = new fys();
        fyt $$2 = $$1.a();
        int $$3 = 19;
        $$2.a("body", fyp.c().a(0, 20).a(-1.0f, -3.0f, -3.0f, 2.0f, 6.0f, 6.0f, $$0), fym.a(0.0f, 19.0f, 0.0f));
        $$2.a("tail", fyp.c().a(21, 16).a(0.0f, -3.0f, 0.0f, 0.0f, 6.0f, 5.0f, $$0), fym.a(0.0f, 19.0f, 3.0f));
        $$2.a("right_fin", fyp.c().a(2, 16).a(-2.0f, 0.0f, 0.0f, 2.0f, 2.0f, 0.0f, $$0), fym.a(-1.0f, 20.0f, 0.0f, 0.0f, 0.7853982f, 0.0f));
        $$2.a("left_fin", fyp.c().a(2, 12).a(0.0f, 0.0f, 0.0f, 2.0f, 2.0f, 0.0f, $$0), fym.a(1.0f, 20.0f, 0.0f, 0.0f, -0.7853982f, 0.0f));
        $$2.a("top_fin", fyp.c().a(20, 11).a(0.0f, -4.0f, 0.0f, 0.0f, 4.0f, 6.0f, $$0), fym.a(0.0f, 16.0f, -3.0f));
        $$2.a("bottom_fin", fyp.c().a(20, 21).a(0.0f, 0.0f, 0.0f, 0.0f, 4.0f, 6.0f, $$0), fym.a(0.0f, 22.0f, -3.0f));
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

