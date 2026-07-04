/*
 * Decompiled with CFR 0.152.
 */
public class fxc<T extends bsr>
extends fvt<T> {
    private static final String a = "main";
    private final fyk b;
    private final fyk f;

    public fxc(fyk $$0) {
        this.b = $$0;
        this.f = $$0.b(a);
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a(a, fyp.c().a(0, 0).a(-4.0f, -4.0f, -1.0f, 8.0f, 8.0f, 2.0f).a(0, 10).a(-1.0f, -4.0f, -4.0f, 2.0f, 8.0f, 8.0f).a(20, 0).a(-4.0f, -1.0f, -4.0f, 8.0f, 2.0f, 8.0f), fym.a);
        return fyq.a($$0, 64, 32);
    }

    @Override
    public fyk a() {
        return this.b;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.f.f = $$4 * ((float)Math.PI / 180);
        this.f.e = $$5 * ((float)Math.PI / 180);
    }
}

