/*
 * Decompiled with CFR 0.152.
 */
public class fvd<T extends bsr>
extends fwu<T> {
    public fvd(fyk $$0) {
        super($$0, false, 10.0f, 4.0f, 2.0f, 2.0f, 24);
    }

    public static fyq c() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        int $$2 = 12;
        $$1.a("head", fyp.c().a(0, 0).a(-4.0f, -4.0f, -6.0f, 8.0f, 8.0f, 6.0f).a(22, 0).a("right_horn", -5.0f, -5.0f, -4.0f, 1.0f, 3.0f, 1.0f).a(22, 0).a("left_horn", 4.0f, -5.0f, -4.0f, 1.0f, 3.0f, 1.0f), fym.a(0.0f, 4.0f, -8.0f));
        $$1.a("body", fyp.c().a(18, 4).a(-6.0f, -10.0f, -7.0f, 12.0f, 18.0f, 10.0f).a(52, 0).a(-2.0f, 2.0f, -8.0f, 4.0f, 6.0f, 1.0f), fym.a(0.0f, 5.0f, 2.0f, 1.5707964f, 0.0f, 0.0f));
        fyp $$3 = fyp.c().a(0, 16).a(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f);
        $$1.a("right_hind_leg", $$3, fym.a(-4.0f, 12.0f, 7.0f));
        $$1.a("left_hind_leg", $$3, fym.a(4.0f, 12.0f, 7.0f));
        $$1.a("right_front_leg", $$3, fym.a(-4.0f, 12.0f, -6.0f));
        $$1.a("left_front_leg", $$3, fym.a(4.0f, 12.0f, -6.0f));
        return fyq.a($$0, 64, 32);
    }

    public fyk d() {
        return this.a;
    }
}

