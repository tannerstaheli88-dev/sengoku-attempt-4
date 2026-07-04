/*
 * Decompiled with CFR 0.152.
 */
public class fwz<T extends cga>
extends fwu<T> {
    private float j;

    public fwz(fyk $$0) {
        super($$0, false, 8.0f, 4.0f, 2.0f, 2.0f, 24);
    }

    public static fyq c() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("head", fyp.c().a(0, 0).a(-3.0f, -4.0f, -4.0f, 6.0f, 6.0f, 6.0f, new fyo(0.6f)), fym.a(0.0f, 6.0f, -8.0f));
        $$1.a("body", fyp.c().a(28, 8).a(-4.0f, -10.0f, -7.0f, 8.0f, 16.0f, 6.0f, new fyo(1.75f)), fym.a(0.0f, 5.0f, 2.0f, 1.5707964f, 0.0f, 0.0f));
        fyp $$2 = fyp.c().a(0, 16).a(-2.0f, 0.0f, -2.0f, 4.0f, 6.0f, 4.0f, new fyo(0.5f));
        $$1.a("right_hind_leg", $$2, fym.a(-3.0f, 12.0f, 7.0f));
        $$1.a("left_hind_leg", $$2, fym.a(3.0f, 12.0f, 7.0f));
        $$1.a("right_front_leg", $$2, fym.a(-3.0f, 12.0f, -5.0f));
        $$1.a("left_front_leg", $$2, fym.a(3.0f, 12.0f, -5.0f));
        return fyq.a($$0, 64, 32);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        this.a.c = 6.0f + ((cga)$$0).H($$3) * 9.0f;
        this.j = ((cga)$$0).I($$3);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        this.a.e = this.j;
    }
}

