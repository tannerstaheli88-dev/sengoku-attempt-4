/*
 * Decompiled with CFR 0.152.
 */
public class glo<T extends cot>
extends gki<T> {
    private static final akr g = akr.b("textures/entity/minecart.png");
    protected final fvk<T> a;
    private final gft h;

    public glo(gkj.a $$0, fyi $$1) {
        super($$0);
        this.e = 0.7f;
        this.a = new fwf($$0.a($$1));
        this.h = $$0.c();
    }

    @Override
    public void a(T $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        $$3.a();
        long $$6 = (long)((bsr)$$0).an() * 493286711L;
        $$6 = $$6 * $$6 * 4392167121L + $$6 * 98761L;
        float $$7 = (((float)($$6 >> 16 & 7L) + 0.5f) / 8.0f - 0.5f) * 0.004f;
        float $$8 = (((float)($$6 >> 20 & 7L) + 0.5f) / 8.0f - 0.5f) * 0.004f;
        float $$9 = (((float)($$6 >> 24 & 7L) + 0.5f) / 8.0f - 0.5f) * 0.004f;
        $$3.a($$7, $$8, $$9);
        double $$10 = ayo.d((double)$$2, ((cot)$$0).ad, ((bsr)$$0).dt());
        double $$11 = ayo.d((double)$$2, ((cot)$$0).ae, ((bsr)$$0).dv());
        double $$12 = ayo.d((double)$$2, ((cot)$$0).af, ((bsr)$$0).dz());
        double $$13 = 0.3f;
        exc $$14 = ((cot)$$0).p($$10, $$11, $$12);
        float $$15 = ayo.i($$2, ((cot)$$0).P, ((bsr)$$0).dG());
        if ($$14 != null) {
            exc $$16 = ((cot)$$0).a($$10, $$11, $$12, (double)0.3f);
            exc $$17 = ((cot)$$0).a($$10, $$11, $$12, (double)-0.3f);
            if ($$16 == null) {
                $$16 = $$14;
            }
            if ($$17 == null) {
                $$17 = $$14;
            }
            $$3.a($$14.c - $$10, ($$16.d + $$17.d) / 2.0 - $$11, $$14.e - $$12);
            exc $$18 = $$17.b(-$$16.c, -$$16.d, -$$16.e);
            if ($$18.f() != 0.0) {
                $$18 = $$18.d();
                $$1 = (float)(Math.atan2($$18.e, $$18.c) * 180.0 / Math.PI);
                $$15 = (float)(Math.atan($$18.d) * 73.0);
            }
        }
        $$3.a(0.0f, 0.375f, 0.0f);
        $$3.a(a.d.rotationDegrees(180.0f - $$1));
        $$3.a(a.f.rotationDegrees(-$$15));
        float $$19 = (float)((cpg)$$0).O() - $$2;
        float $$20 = ((cpg)$$0).N() - $$2;
        if ($$20 < 0.0f) {
            $$20 = 0.0f;
        }
        if ($$19 > 0.0f) {
            $$3.a(a.b.rotationDegrees(ayo.a($$19) * $$19 * $$20 / 10.0f * (float)((cpg)$$0).P()));
        }
        int $$21 = ((cot)$$0).y();
        dtc $$22 = ((cot)$$0).w();
        if ($$22.l() != dmf.a) {
            $$3.a();
            float $$23 = 0.75f;
            $$3.b(0.75f, 0.75f, 0.75f);
            $$3.a(-0.5f, (float)($$21 - 8) / 16.0f, 0.5f);
            $$3.a(a.d.rotationDegrees(90.0f));
            this.a($$0, $$2, $$22, $$3, $$4, $$5);
            $$3.b();
        }
        $$3.b(-1.0f, -1.0f, 1.0f);
        this.a.a($$0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        fbm $$24 = $$4.getBuffer(this.a.a(this.a($$0)));
        this.a.a($$3, $$24, $$5, gqc.d);
        $$3.b();
    }

    @Override
    public akr a(T $$0) {
        return g;
    }

    protected void a(T $$0, float $$1, dtc $$2, fbi $$3, gez $$4, int $$5) {
        this.h.a($$2, $$3, $$4, $$5, gqc.d);
    }
}

