/*
 * Decompiled with CFR 0.152.
 */
public class gka
extends gki<cng> {
    private static final akr a = akr.b("textures/entity/enderdragon/dragon_fireball.png");
    private static final gfh g = gfh.e(a);

    public gka(gkj.a $$0) {
        super($$0);
    }

    @Override
    protected int a(cng $$0, jd $$1) {
        return 15;
    }

    @Override
    public void a(cng $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        $$3.a();
        $$3.b(2.0f, 2.0f, 2.0f);
        $$3.a(this.d.b());
        fbi.a $$6 = $$3.c();
        fbm $$7 = $$4.getBuffer(g);
        gka.a($$7, $$6, $$5, 0.0f, 0, 0, 1);
        gka.a($$7, $$6, $$5, 1.0f, 0, 1, 1);
        gka.a($$7, $$6, $$5, 1.0f, 1, 1, 0);
        gka.a($$7, $$6, $$5, 0.0f, 1, 0, 0);
        $$3.b();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    private static void a(fbm $$0, fbi.a $$1, int $$2, float $$3, int $$4, int $$5, int $$6) {
        $$0.a($$1, $$3 - 0.5f, (float)$$4 - 0.25f, 0.0f).a(-1).a((float)$$5, (float)$$6).b(gqc.d).c($$2).b($$1, 0.0f, 1.0f, 0.0f);
    }

    @Override
    public akr a(cng $$0) {
        return a;
    }
}

