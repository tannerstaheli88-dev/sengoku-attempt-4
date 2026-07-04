/*
 * Decompiled with CFR 0.152.
 */
public class fxy
extends fvt<cof> {
    private static final int a = 16;
    private final fyk b;
    private final fyk f;
    private final fyk g;

    public fxy(fyk $$0) {
        super(gfh::i);
        this.b = $$0.b("bone");
        this.g = this.b.b("wind");
        this.f = this.b.b("wind_charge");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyt $$2 = $$1.a("bone", fyp.c(), fym.a(0.0f, 0.0f, 0.0f));
        $$2.a("wind", fyp.c().a(15, 20).a(-4.0f, -1.0f, -4.0f, 8.0f, 2.0f, 8.0f, new fyo(0.0f)).a(0, 9).a(-3.0f, -2.0f, -3.0f, 6.0f, 4.0f, 6.0f, new fyo(0.0f)), fym.a(0.0f, 0.0f, 0.0f, 0.0f, -0.7854f, 0.0f));
        $$2.a("wind_charge", fyp.c().a(0, 0).a(-2.0f, -2.0f, -2.0f, 4.0f, 4.0f, 4.0f, new fyo(0.0f)), fym.a(0.0f, 0.0f, 0.0f));
        return fyq.a($$0, 64, 32);
    }

    @Override
    public void a(cof $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.f.f = -$$3 * 16.0f * ((float)Math.PI / 180);
        this.g.f = $$3 * 16.0f * ((float)Math.PI / 180);
    }

    @Override
    public fyk a() {
        return this.b;
    }
}

