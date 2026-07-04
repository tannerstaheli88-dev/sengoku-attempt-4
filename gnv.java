/*
 * Decompiled with CFR 0.152.
 */
public class gnv
extends gov<gdy, fwp<gdy>> {
    public gnv(gmf<gdy, fwp<gdy>> $$0) {
        super($$0);
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, gdy $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        if ($$3.ci() || !$$3.a(cmy.a)) {
            return;
        }
        grl $$10 = $$3.b();
        if ($$10.c() == null) {
            return;
        }
        cuq $$11 = $$3.a(bsy.e);
        if ($$11.a(cut.nT)) {
            return;
        }
        $$0.a();
        $$0.a(0.0f, 0.0f, 0.125f);
        double $$12 = ayo.d((double)$$6, $$3.cj, $$3.cm) - ayo.d((double)$$6, $$3.L, $$3.dt());
        double $$13 = ayo.d((double)$$6, $$3.ck, $$3.cn) - ayo.d((double)$$6, $$3.M, $$3.dv());
        double $$14 = ayo.d((double)$$6, $$3.cl, $$3.co) - ayo.d((double)$$6, $$3.N, $$3.dz());
        float $$15 = ayo.j($$6, $$3.aZ, $$3.aY);
        double $$16 = ayo.a($$15 * ((float)Math.PI / 180));
        double $$17 = -ayo.b($$15 * ((float)Math.PI / 180));
        float $$18 = (float)$$13 * 10.0f;
        $$18 = ayo.a($$18, -6.0f, 32.0f);
        float $$19 = (float)($$12 * $$16 + $$14 * $$17) * 100.0f;
        $$19 = ayo.a($$19, 0.0f, 150.0f);
        float $$20 = (float)($$12 * $$17 - $$14 * $$16) * 100.0f;
        $$20 = ayo.a($$20, -20.0f, 20.0f);
        if ($$19 < 0.0f) {
            $$19 = 0.0f;
        }
        float $$21 = ayo.i($$6, $$3.cg, $$3.ch);
        $$18 += ayo.a(ayo.i($$6, $$3.Y, $$3.Z) * 6.0f) * 32.0f * $$21;
        if ($$3.cb()) {
            $$18 += 25.0f;
        }
        $$0.a(a.b.rotationDegrees(6.0f + $$19 / 2.0f + $$18));
        $$0.a(a.f.rotationDegrees($$20 / 2.0f));
        $$0.a(a.d.rotationDegrees(180.0f - $$20 / 2.0f));
        fbm $$22 = $$1.getBuffer(gfh.c($$10.c()));
        ((fwp)this.c()).c($$0, $$22, $$2, gqc.d);
        $$0.b();
    }
}

