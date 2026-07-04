/*
 * Decompiled with CFR 0.152.
 */
public class fxj<T extends chv>
extends fue<T> {
    private static final float a = 9.0f;
    private static final float b = 100.0f;
    private final fyk f;
    private final fyk g;

    public fxj(fyk $$0) {
        super(0.5f, 24.0f);
        this.f = $$0.b("root");
        this.g = this.f.b("bone").b("body").b("head");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a().a("root", fyp.c(), fym.a(0.0f, 5.0f, 0.0f));
        fyt $$2 = $$1.a("bone", fyp.c(), fym.a(0.0f, 0.0f, 0.0f));
        fyt $$3 = $$2.a("body", fyp.c().a(62, 68).a(-12.5f, -14.0f, -20.0f, 25.0f, 29.0f, 40.0f, new fyo(0.0f)).a(62, 0).a(-12.5f, -14.0f, -20.0f, 25.0f, 24.0f, 40.0f, new fyo(0.5f)).a(87, 68).a(-12.5f, 12.0f, -20.0f, 25.0f, 0.0f, 40.0f, new fyo(0.0f)), fym.a(0.0f, 0.0f, 0.0f));
        $$2.a("right_front_leg", fyp.c().a(32, 87).a(-3.5f, -1.0f, -4.0f, 7.0f, 10.0f, 8.0f, new fyo(0.0f)), fym.a(-7.5f, 10.0f, -15.0f));
        $$2.a("right_mid_leg", fyp.c().a(32, 105).a(-3.5f, -1.0f, -4.0f, 7.0f, 10.0f, 8.0f, new fyo(0.0f)), fym.a(-7.5f, 10.0f, 0.0f));
        $$2.a("right_hind_leg", fyp.c().a(32, 123).a(-3.5f, -1.0f, -4.0f, 7.0f, 10.0f, 8.0f, new fyo(0.0f)), fym.a(-7.5f, 10.0f, 15.0f));
        $$2.a("left_front_leg", fyp.c().a(0, 87).a(-3.5f, -1.0f, -4.0f, 7.0f, 10.0f, 8.0f, new fyo(0.0f)), fym.a(7.5f, 10.0f, -15.0f));
        $$2.a("left_mid_leg", fyp.c().a(0, 105).a(-3.5f, -1.0f, -4.0f, 7.0f, 10.0f, 8.0f, new fyo(0.0f)), fym.a(7.5f, 10.0f, 0.0f));
        $$2.a("left_hind_leg", fyp.c().a(0, 123).a(-3.5f, -1.0f, -4.0f, 7.0f, 10.0f, 8.0f, new fyo(0.0f)), fym.a(7.5f, 10.0f, 15.0f));
        fyt $$4 = $$3.a("head", fyp.c().a(8, 15).a(-6.5f, -7.5f, -11.5f, 13.0f, 18.0f, 11.0f, new fyo(0.0f)).a(8, 4).a(-6.5f, 7.5f, -11.5f, 13.0f, 0.0f, 11.0f, new fyo(0.0f)), fym.a(0.0f, 6.5f, -19.48f));
        $$4.a("left_ear", fyp.c().a(2, 0).a(0.0f, 0.0f, -3.0f, 1.0f, 19.0f, 7.0f, new fyo(0.0f)), fym.a(6.51f, -7.5f, -4.51f));
        $$4.a("right_ear", fyp.c().a(48, 0).a(-1.0f, 0.0f, -3.0f, 1.0f, 19.0f, 7.0f, new fyo(0.0f)), fym.a(-6.51f, -7.5f, -4.51f));
        $$4.a("nose", fyp.c().a(10, 45).a(-6.5f, -2.0f, -9.0f, 13.0f, 2.0f, 9.0f, new fyo(0.0f)), fym.a(0.0f, -4.5f, -11.5f));
        $$4.a("lower_beak", fyp.c().a(10, 57).a(-6.5f, -7.0f, -8.0f, 13.0f, 12.0f, 9.0f, new fyo(0.0f)), fym.a(0.0f, 2.5f, -12.5f));
        return fyq.a($$0, 192, 192);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.a().e().forEach(fyk::c);
        this.g.e = $$5 * ((float)Math.PI / 180);
        this.g.f = $$4 * ((float)Math.PI / 180);
        if (((chv)$$0).t()) {
            this.a(fhl.e, $$1, $$2, 9.0f, 100.0f);
        } else {
            this.a(fhl.d, $$1, $$2, 9.0f, 100.0f);
        }
        this.a(((chv)$$0).cg, fhl.f, $$3);
        this.a(((chv)$$0).ce, fhl.c, $$3);
        this.a(((chv)$$0).ch, fhl.g, $$3);
        this.a(((chv)$$0).cc, fhl.i, $$3);
        this.a(((chv)$$0).cd, fhl.b, $$3);
        if (this.e) {
            this.a(fhl.a);
        }
    }

    @Override
    public fyk a() {
        return this.f;
    }
}

