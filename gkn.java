/*
 * Decompiled with CFR 0.152.
 */
public class gkn
extends gki<btc> {
    private static final akr a = akr.b("textures/entity/experience_orb.png");
    private static final gfh g = gfh.g(a);

    public gkn(gkj.a $$0) {
        super($$0);
        this.e = 0.15f;
        this.f = 0.75f;
    }

    @Override
    protected int a(btc $$0, jd $$1) {
        return ayo.a(super.a($$0, $$1) + 7, 0, 15);
    }

    @Override
    public void a(btc $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        $$3.a();
        int $$6 = $$0.s();
        float $$7 = (float)($$6 % 4 * 16 + 0) / 64.0f;
        float $$8 = (float)($$6 % 4 * 16 + 16) / 64.0f;
        float $$9 = (float)($$6 / 4 * 16 + 0) / 64.0f;
        float $$10 = (float)($$6 / 4 * 16 + 16) / 64.0f;
        float $$11 = 1.0f;
        float $$12 = 0.5f;
        float $$13 = 0.25f;
        float $$14 = 255.0f;
        float $$15 = ((float)$$0.ai + $$2) / 2.0f;
        int $$16 = (int)((ayo.a($$15 + 0.0f) + 1.0f) * 0.5f * 255.0f);
        int $$17 = 255;
        int $$18 = (int)((ayo.a($$15 + 4.1887903f) + 1.0f) * 0.1f * 255.0f);
        $$3.a(0.0f, 0.1f, 0.0f);
        $$3.a(this.d.b());
        float $$19 = 0.3f;
        $$3.b(0.3f, 0.3f, 0.3f);
        fbm $$20 = $$4.getBuffer(g);
        fbi.a $$21 = $$3.c();
        gkn.a($$20, $$21, -0.5f, -0.25f, $$16, 255, $$18, $$7, $$10, $$5);
        gkn.a($$20, $$21, 0.5f, -0.25f, $$16, 255, $$18, $$8, $$10, $$5);
        gkn.a($$20, $$21, 0.5f, 0.75f, $$16, 255, $$18, $$8, $$9, $$5);
        gkn.a($$20, $$21, -0.5f, 0.75f, $$16, 255, $$18, $$7, $$9, $$5);
        $$3.b();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    private static void a(fbm $$0, fbi.a $$1, float $$2, float $$3, int $$4, int $$5, int $$6, float $$7, float $$8, int $$9) {
        $$0.a($$1, $$2, $$3, 0.0f).a($$4, $$5, $$6, 128).a($$7, $$8).b(gqc.d).c($$9).b($$1, 0.0f, 1.0f, 0.0f);
    }

    @Override
    public akr a(btc $$0) {
        return a;
    }
}

