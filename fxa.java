/*
 * Decompiled with CFR 0.152.
 */
public class fxa<T extends cga>
extends fwu<T> {
    private float j;

    public fxa(fyk $$0) {
        super($$0, false, 8.0f, 4.0f, 2.0f, 2.0f, 24);
    }

    public static fyq c() {
        fys $$0 = fwu.a(12, fyo.a);
        fyt $$1 = $$0.a();
        $$1.a("head", fyp.c().a(0, 0).a(-3.0f, -4.0f, -6.0f, 6.0f, 6.0f, 8.0f), fym.a(0.0f, 6.0f, -8.0f));
        $$1.a("body", fyp.c().a(28, 8).a(-4.0f, -10.0f, -7.0f, 8.0f, 16.0f, 6.0f), fym.a(0.0f, 5.0f, 2.0f, 1.5707964f, 0.0f, 0.0f));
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

