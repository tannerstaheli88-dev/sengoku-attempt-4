/*
 * Decompiled with CFR 0.152.
 */
public class clb {
    private static final double a = 50.0;

    public static exc a(btn $$0, ayw $$1) {
        int $$2 = 90;
        float $$3 = $$0.ba + 180.0f + (float)$$1.k() * 90.0f / 2.0f;
        float $$4 = ayo.i($$1.i(), 4.0f, 8.0f);
        exc $$5 = exc.a(0.0f, $$3).a((double)$$4);
        return $$0.dm().e($$5);
    }

    public static boolean a(ckz $$0, exc $$1) {
        exc $$2 = new exc($$0.dt(), $$0.dv(), $$0.dz());
        if ($$1.f($$2) > 50.0) {
            return false;
        }
        return $$0.dO().a(new dcf($$2, $$1, dcf.a.a, dcf.b.a, $$0)).c() == exa.a.a;
    }
}

