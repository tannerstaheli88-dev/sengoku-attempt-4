/*
 * Decompiled with CFR 0.152.
 */
public class gpd<T extends btn>
extends gov<T, fwp<T>> {
    public static final akr a = akr.b("textures/entity/trident_riptide.png");
    public static final String b = "box";
    private final fyk c;

    public gpd(gmf<T, fwp<T>> $$0, fyg $$1) {
        super($$0);
        fyk $$2 = $$1.a(fyj.ba);
        this.c = $$2.b(b);
    }

    public static fyq a() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a(b, fyp.c().a(0, 0).a(-8.0f, -16.0f, -8.0f, 16.0f, 32.0f, 16.0f), fym.a);
        return fyq.a($$0, 64, 64);
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, T $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        if (!((btn)$$3).fn()) {
            return;
        }
        fbm $$10 = $$1.getBuffer(gfh.e(a));
        for (int $$11 = 0; $$11 < 3; ++$$11) {
            $$0.a();
            float $$12 = $$7 * (float)(-(45 + $$11 * 5));
            $$0.a(a.d.rotationDegrees($$12));
            float $$13 = 0.75f * (float)$$11;
            $$0.b($$13, $$13, $$13);
            $$0.a(0.0f, -0.2f + 0.6f * (float)$$11, 0.0f);
            this.c.a($$0, $$10, $$2, gqc.d);
            $$0.b();
        }
    }
}

