/*
 * Decompiled with CFR 0.152.
 */
public class fut<T extends ckz>
extends fvt<T> {
    private static final float a = 0.6f;
    private static final float b = 0.8f;
    private static final float f = 1.0f;
    private final fyk g;
    private final fyk h;
    private final fyk i;
    private final fyk j;
    private final fyk k;
    private final fyk l;
    private final fyk m;
    private final fyk n;

    public fut(fyk $$0) {
        super(gfh::i);
        this.g = $$0;
        this.j = $$0.b("wind_body");
        this.m = this.j.b("wind_bottom");
        this.l = this.m.b("wind_mid");
        this.k = this.l.b("wind_top");
        this.h = $$0.b("body").b("head");
        this.i = this.h.b("eyes");
        this.n = $$0.b("body").b("rods");
    }

    public static fyq a(int $$0, int $$1) {
        fys $$2 = new fys();
        fyt $$3 = $$2.a();
        fyt $$4 = $$3.a("body", fyp.c(), fym.a(0.0f, 0.0f, 0.0f));
        fyt $$5 = $$4.a("rods", fyp.c(), fym.a(0.0f, 8.0f, 0.0f));
        $$5.a("rod_1", fyp.c().a(0, 17).a(-1.0f, 0.0f, -3.0f, 2.0f, 8.0f, 2.0f, new fyo(0.0f)), fym.a(2.5981f, -3.0f, 1.5f, -2.7489f, -1.0472f, 3.1416f));
        $$5.a("rod_2", fyp.c().a(0, 17).a(-1.0f, 0.0f, -3.0f, 2.0f, 8.0f, 2.0f, new fyo(0.0f)), fym.a(-2.5981f, -3.0f, 1.5f, -2.7489f, 1.0472f, 3.1416f));
        $$5.a("rod_3", fyp.c().a(0, 17).a(-1.0f, 0.0f, -3.0f, 2.0f, 8.0f, 2.0f, new fyo(0.0f)), fym.a(0.0f, -3.0f, -3.0f, 0.3927f, 0.0f, 0.0f));
        fyt $$6 = $$4.a("head", fyp.c().a(4, 24).a(-5.0f, -5.0f, -4.2f, 10.0f, 3.0f, 4.0f, new fyo(0.0f)).a(0, 0).a(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f, new fyo(0.0f)), fym.a(0.0f, 4.0f, 0.0f));
        $$6.a("eyes", fyp.c().a(4, 24).a(-5.0f, -5.0f, -4.2f, 10.0f, 3.0f, 4.0f, new fyo(0.0f)).a(0, 0).a(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f, new fyo(0.0f)), fym.a(0.0f, 0.0f, 0.0f));
        fyt $$7 = $$3.a("wind_body", fyp.c(), fym.a(0.0f, 0.0f, 0.0f));
        fyt $$8 = $$7.a("wind_bottom", fyp.c().a(1, 83).a(-2.5f, -7.0f, -2.5f, 5.0f, 7.0f, 5.0f, new fyo(0.0f)), fym.a(0.0f, 24.0f, 0.0f));
        fyt $$9 = $$8.a("wind_mid", fyp.c().a(74, 28).a(-6.0f, -6.0f, -6.0f, 12.0f, 6.0f, 12.0f, new fyo(0.0f)).a(78, 32).a(-4.0f, -6.0f, -4.0f, 8.0f, 6.0f, 8.0f, new fyo(0.0f)).a(49, 71).a(-2.5f, -6.0f, -2.5f, 5.0f, 6.0f, 5.0f, new fyo(0.0f)), fym.a(0.0f, -7.0f, 0.0f));
        $$9.a("wind_top", fyp.c().a(0, 0).a(-9.0f, -8.0f, -9.0f, 18.0f, 8.0f, 18.0f, new fyo(0.0f)).a(6, 6).a(-6.0f, -8.0f, -6.0f, 12.0f, 8.0f, 12.0f, new fyo(0.0f)).a(105, 57).a(-2.5f, -8.0f, -2.5f, 5.0f, 8.0f, 5.0f, new fyo(0.0f)), fym.a(0.0f, -6.0f, 0.0f));
        return fyq.a($$2, $$0, $$1);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.a().e().forEach(fyk::c);
        float $$6 = $$3 * (float)Math.PI * -0.1f;
        this.k.b = ayo.b($$6) * 1.0f * 0.6f;
        this.k.d = ayo.a($$6) * 1.0f * 0.6f;
        this.l.b = ayo.a($$6) * 0.5f * 0.8f;
        this.l.d = ayo.b($$6) * 0.8f;
        this.m.b = ayo.b($$6) * -0.25f * 1.0f;
        this.m.d = ayo.a($$6) * -0.25f * 1.0f;
        this.h.c = 4.0f + ayo.b($$6) / 4.0f;
        this.n.f = $$3 * (float)Math.PI * 0.1f;
        this.a(((ckz)$$0).cc, fhi.a, $$3);
        this.a(((ckz)$$0).c, fhi.c, $$3);
        this.a(((ckz)$$0).d, fhi.d, $$3);
        this.a(((ckz)$$0).e, fhi.b, $$3);
    }

    @Override
    public fyk a() {
        return this.g;
    }

    public fyk b() {
        return this.h;
    }

    public fyk c() {
        return this.i;
    }

    public fyk d() {
        return this.n;
    }

    public fyk e() {
        return this.j;
    }
}

