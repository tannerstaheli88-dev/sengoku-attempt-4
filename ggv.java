/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ggv
implements ggz<dqc> {
    public static final akr a = akr.b("textures/entity/beacon_beam.png");
    public static final int b = 1024;

    public ggv(gha.a $$0) {
    }

    @Override
    public void a(dqc $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        long $$6 = $$0.i().Z();
        List<dqc.a> $$7 = $$0.b();
        int $$8 = 0;
        for (int $$9 = 0; $$9 < $$7.size(); ++$$9) {
            dqc.a $$10 = $$7.get($$9);
            ggv.a($$2, $$3, $$1, $$6, $$8, $$9 == $$7.size() - 1 ? 1024 : $$10.c(), $$10.b());
            $$8 += $$10.c();
        }
    }

    private static void a(fbi $$0, gez $$1, float $$2, long $$3, int $$4, int $$5, int $$6) {
        ggv.a($$0, $$1, a, $$2, 1.0f, $$3, $$4, $$5, $$6, 0.2f, 0.25f);
    }

    public static void a(fbi $$0, gez $$1, akr $$2, float $$3, float $$4, long $$5, int $$6, int $$7, int $$8, float $$9, float $$10) {
        int $$11 = $$6 + $$7;
        $$0.a();
        $$0.a(0.5, 0.0, 0.5);
        float $$12 = (float)Math.floorMod($$5, 40) + $$3;
        float $$13 = $$7 < 0 ? $$12 : -$$12;
        float $$14 = ayo.h($$13 * 0.2f - (float)ayo.d($$13 * 0.1f));
        $$0.a();
        $$0.a(a.d.rotationDegrees($$12 * 2.25f - 45.0f));
        float $$15 = 0.0f;
        float $$16 = $$9;
        float $$17 = $$9;
        float $$18 = 0.0f;
        float $$19 = -$$9;
        float $$20 = 0.0f;
        float $$21 = 0.0f;
        float $$22 = -$$9;
        float $$23 = 0.0f;
        float $$24 = 1.0f;
        float $$25 = -1.0f + $$14;
        float $$26 = (float)$$7 * $$4 * (0.5f / $$9) + $$25;
        ggv.a($$0, $$1.getBuffer(gfh.e($$2, false)), $$8, $$6, $$11, 0.0f, $$16, $$17, 0.0f, $$19, 0.0f, 0.0f, $$22, 0.0f, 1.0f, $$26, $$25);
        $$0.b();
        float $$27 = -$$10;
        float $$28 = -$$10;
        float $$29 = $$10;
        float $$30 = -$$10;
        float $$31 = -$$10;
        float $$32 = $$10;
        float $$33 = $$10;
        float $$34 = $$10;
        float $$35 = 0.0f;
        float $$36 = 1.0f;
        float $$37 = -1.0f + $$14;
        float $$38 = (float)$$7 * $$4 + $$37;
        ggv.a($$0, $$1.getBuffer(gfh.e($$2, true)), axy.b.b(32, $$8), $$6, $$11, $$27, $$28, $$29, $$30, $$31, $$32, $$33, $$34, 0.0f, 1.0f, $$38, $$37);
        $$0.b();
    }

    private static void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4, float $$5, float $$6, float $$7, float $$8, float $$9, float $$10, float $$11, float $$12, float $$13, float $$14, float $$15, float $$16) {
        fbi.a $$17 = $$0.c();
        ggv.a($$17, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$13, $$14, $$15, $$16);
        ggv.a($$17, $$1, $$2, $$3, $$4, $$11, $$12, $$9, $$10, $$13, $$14, $$15, $$16);
        ggv.a($$17, $$1, $$2, $$3, $$4, $$7, $$8, $$11, $$12, $$13, $$14, $$15, $$16);
        ggv.a($$17, $$1, $$2, $$3, $$4, $$9, $$10, $$5, $$6, $$13, $$14, $$15, $$16);
    }

    private static void a(fbi.a $$0, fbm $$1, int $$2, int $$3, int $$4, float $$5, float $$6, float $$7, float $$8, float $$9, float $$10, float $$11, float $$12) {
        ggv.a($$0, $$1, $$2, $$4, $$5, $$6, $$10, $$11);
        ggv.a($$0, $$1, $$2, $$3, $$5, $$6, $$10, $$12);
        ggv.a($$0, $$1, $$2, $$3, $$7, $$8, $$9, $$12);
        ggv.a($$0, $$1, $$2, $$4, $$7, $$8, $$9, $$11);
    }

    private static void a(fbi.a $$0, fbm $$1, int $$2, int $$3, float $$4, float $$5, float $$6, float $$7) {
        $$1.a($$0, $$4, (float)$$3, $$5).a($$2).a($$6, $$7).b(gqc.d).c(0xF000F0).b($$0, 0.0f, 1.0f, 0.0f);
    }

    @Override
    public boolean a(dqc $$0) {
        return true;
    }

    @Override
    public int aW_() {
        return 256;
    }

    @Override
    public boolean a(dqc $$0, exc $$1) {
        return exc.b($$0.aD_()).d(1.0, 0.0, 1.0).a((jw)$$1.d(1.0, 0.0, 1.0), (double)this.aW_());
    }
}

