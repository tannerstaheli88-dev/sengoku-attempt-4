/*
 * Decompiled with CFR 0.152.
 */
public abstract class gji<T extends cnd>
extends gki<T> {
    public gji(gkj.a $$0) {
        super($$0);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        $$3.a();
        $$3.a(a.d.rotationDegrees(ayo.i($$2, ((cnd)$$0).O, ((bsr)$$0).dE()) - 90.0f));
        $$3.a(a.f.rotationDegrees(ayo.i($$2, ((cnd)$$0).P, ((bsr)$$0).dG())));
        boolean $$6 = false;
        float $$7 = 0.0f;
        float $$8 = 0.5f;
        float $$9 = 0.0f;
        float $$10 = 0.15625f;
        float $$11 = 0.0f;
        float $$12 = 0.15625f;
        float $$13 = 0.15625f;
        float $$14 = 0.3125f;
        float $$15 = 0.05625f;
        float $$16 = (float)((cnd)$$0).e - $$2;
        if ($$16 > 0.0f) {
            float $$17 = -ayo.a($$16 * 3.0f) * $$16;
            $$3.a(a.f.rotationDegrees($$17));
        }
        $$3.a(a.b.rotationDegrees(45.0f));
        $$3.b(0.05625f, 0.05625f, 0.05625f);
        $$3.a(-4.0f, 0.0f, 0.0f);
        fbm $$18 = $$4.getBuffer(gfh.d(this.a($$0)));
        fbi.a $$19 = $$3.c();
        this.a($$19, $$18, -7, -2, -2, 0.0f, 0.15625f, -1, 0, 0, $$5);
        this.a($$19, $$18, -7, -2, 2, 0.15625f, 0.15625f, -1, 0, 0, $$5);
        this.a($$19, $$18, -7, 2, 2, 0.15625f, 0.3125f, -1, 0, 0, $$5);
        this.a($$19, $$18, -7, 2, -2, 0.0f, 0.3125f, -1, 0, 0, $$5);
        this.a($$19, $$18, -7, 2, -2, 0.0f, 0.15625f, 1, 0, 0, $$5);
        this.a($$19, $$18, -7, 2, 2, 0.15625f, 0.15625f, 1, 0, 0, $$5);
        this.a($$19, $$18, -7, -2, 2, 0.15625f, 0.3125f, 1, 0, 0, $$5);
        this.a($$19, $$18, -7, -2, -2, 0.0f, 0.3125f, 1, 0, 0, $$5);
        for (int $$20 = 0; $$20 < 4; ++$$20) {
            $$3.a(a.b.rotationDegrees(90.0f));
            this.a($$19, $$18, -8, -2, 0, 0.0f, 0.0f, 0, 1, 0, $$5);
            this.a($$19, $$18, 8, -2, 0, 0.5f, 0.0f, 0, 1, 0, $$5);
            this.a($$19, $$18, 8, 2, 0, 0.5f, 0.15625f, 0, 1, 0, $$5);
            this.a($$19, $$18, -8, 2, 0, 0.0f, 0.15625f, 0, 1, 0, $$5);
        }
        $$3.b();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    public void a(fbi.a $$0, fbm $$1, int $$2, int $$3, int $$4, float $$5, float $$6, int $$7, int $$8, int $$9, int $$10) {
        $$1.a($$0, (float)$$2, (float)$$3, (float)$$4).a(-1).a($$5, $$6).b(gqc.d).c($$10).b($$0, $$7, $$9, $$8);
    }
}

