/*
 * Decompiled with CFR 0.152.
 */
public class fyd<T extends ckw>
extends fvx<T>
implements fxu {
    private final fyk a;

    public fyd(fyk $$0) {
        super($$0);
        this.a = this.l.b("hat_rim");
    }

    public static fyq c() {
        fys $$0 = fvx.a(fyo.a, 0.0f);
        fyt $$1 = $$0.a();
        $$1.a("head", new fyp().a(0, 0).a(-4.0f, -10.0f, -4.0f, 8.0f, 10.0f, 8.0f).a(24, 0).a(-1.0f, -3.0f, -6.0f, 2.0f, 4.0f, 2.0f), fym.a);
        fyt $$2 = $$1.a("hat", fyp.c().a(32, 0).a(-4.0f, -10.0f, -4.0f, 8.0f, 10.0f, 8.0f, new fyo(0.5f)), fym.a);
        $$2.a("hat_rim", fyp.c().a(30, 47).a(-8.0f, -8.0f, -6.0f, 16.0f, 16.0f, 1.0f), fym.b(-1.5707964f, 0.0f, 0.0f));
        $$1.a("body", fyp.c().a(16, 20).a(-4.0f, 0.0f, -3.0f, 8.0f, 12.0f, 6.0f).a(0, 38).a(-4.0f, 0.0f, -3.0f, 8.0f, 20.0f, 6.0f, new fyo(0.05f)), fym.a);
        $$1.a("right_arm", fyp.c().a(44, 22).a(-3.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(-5.0f, 2.0f, 0.0f));
        $$1.a("left_arm", fyp.c().a(44, 22).a().a(-1.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(5.0f, 2.0f, 0.0f));
        $$1.a("right_leg", fyp.c().a(0, 22).a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(-2.0f, 12.0f, 0.0f));
        $$1.a("left_leg", fyp.c().a(0, 22).a().a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f), fym.a(2.0f, 12.0f, 0.0f));
        return fyq.a($$0, 64, 64);
    }

    public static fyq a(fyo $$0) {
        fys $$1 = fvx.a($$0, 0.0f);
        fyt $$2 = $$1.a();
        $$2.a("head", fyp.c().a(0, 0).a(-4.0f, -10.0f, -4.0f, 8.0f, 8.0f, 8.0f, $$0), fym.a);
        $$2.a("body", fyp.c().a(16, 16).a(-4.0f, 0.0f, -2.0f, 8.0f, 12.0f, 4.0f, $$0.a(0.1f)), fym.a);
        $$2.a("right_leg", fyp.c().a(0, 16).a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, $$0.a(0.1f)), fym.a(-2.0f, 12.0f, 0.0f));
        $$2.a("left_leg", fyp.c().a(0, 16).a().a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, $$0.a(0.1f)), fym.a(2.0f, 12.0f, 0.0f));
        $$2.a("hat").a("hat_rim", fyp.c(), fym.a);
        return fyq.a($$1, 64, 32);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        fuh.a(this.o, this.n, ((btp)$$0).gb(), this.c, $$3);
    }

    @Override
    public void a(boolean $$0) {
        this.k.k = $$0;
        this.l.k = $$0;
        this.a.k = $$0;
    }
}

