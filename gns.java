/*
 * Decompiled with CFR 0.152.
 */
public class gns<T extends btn, M extends fwp<T>>
extends gpe<T, M> {
    private static final akr a = akr.b("textures/entity/bee/bee_stinger.png");

    public gns(glk<T, M> $$0) {
        super($$0);
    }

    @Override
    protected int a(T $$0) {
        return ((btn)$$0).eQ();
    }

    @Override
    protected void a(fbi $$0, gez $$1, int $$2, bsr $$3, float $$4, float $$5, float $$6, float $$7) {
        float $$8 = ayo.c($$4 * $$4 + $$6 * $$6);
        float $$9 = (float)(Math.atan2($$4, $$6) * 57.2957763671875);
        float $$10 = (float)(Math.atan2($$5, $$8) * 57.2957763671875);
        $$0.a(0.0f, 0.0f, 0.0f);
        $$0.a(a.d.rotationDegrees($$9 - 90.0f));
        $$0.a(a.f.rotationDegrees($$10));
        float $$11 = 0.0f;
        float $$12 = 0.125f;
        float $$13 = 0.0f;
        float $$14 = 0.0625f;
        float $$15 = 0.03125f;
        $$0.a(a.b.rotationDegrees(45.0f));
        $$0.b(0.03125f, 0.03125f, 0.03125f);
        $$0.a(2.5f, 0.0f, 0.0f);
        fbm $$16 = $$1.getBuffer(gfh.e(a));
        for (int $$17 = 0; $$17 < 4; ++$$17) {
            $$0.a(a.b.rotationDegrees(90.0f));
            fbi.a $$18 = $$0.c();
            gns.a($$16, $$18, -4.5f, -1, 0.0f, 0.0f, $$2);
            gns.a($$16, $$18, 4.5f, -1, 0.125f, 0.0f, $$2);
            gns.a($$16, $$18, 4.5f, 1, 0.125f, 0.0625f, $$2);
            gns.a($$16, $$18, -4.5f, 1, 0.0f, 0.0625f, $$2);
        }
    }

    private static void a(fbm $$0, fbi.a $$1, float $$2, int $$3, float $$4, float $$5, int $$6) {
        $$0.a($$1, $$2, (float)$$3, 0.0f).a(-1).a($$4, $$5).b(gqc.d).c($$6).b($$1, 0.0f, 1.0f, 0.0f);
    }
}

