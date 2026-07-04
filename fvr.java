/*
 * Decompiled with CFR 0.152.
 */
public class fvr
extends fvt<cjz> {
    private static final float[] a = new float[]{1.75f, 0.25f, 0.0f, 0.0f, 0.5f, 0.5f, 0.5f, 0.5f, 1.25f, 0.75f, 0.0f, 0.0f};
    private static final float[] b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.25f, 1.75f, 1.25f, 0.75f, 0.0f, 0.0f, 0.0f, 0.0f};
    private static final float[] f = new float[]{0.0f, 0.0f, 0.25f, 1.75f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.75f, 1.25f};
    private static final float[] g = new float[]{0.0f, 0.0f, 8.0f, -8.0f, -8.0f, 8.0f, 8.0f, -8.0f, 0.0f, 0.0f, 8.0f, -8.0f};
    private static final float[] h = new float[]{-8.0f, -8.0f, -8.0f, -8.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8.0f, 8.0f, 8.0f, 8.0f};
    private static final float[] i = new float[]{8.0f, -8.0f, 0.0f, 0.0f, -8.0f, -8.0f, 8.0f, 8.0f, 8.0f, -8.0f, 0.0f, 0.0f};
    private static final String j = "eye";
    private static final String k = "tail0";
    private static final String l = "tail1";
    private static final String m = "tail2";
    private final fyk n;
    private final fyk o;
    private final fyk p;
    private final fyk[] q;
    private final fyk[] r;

    public fvr(fyk $$0) {
        this.n = $$0;
        this.q = new fyk[12];
        this.o = $$0.b("head");
        for (int $$1 = 0; $$1 < this.q.length; ++$$1) {
            this.q[$$1] = this.o.b(fvr.a($$1));
        }
        this.p = this.o.b(j);
        this.r = new fyk[3];
        this.r[0] = this.o.b(k);
        this.r[1] = this.r[0].b(l);
        this.r[2] = this.r[1].b(m);
    }

    private static String a(int $$0) {
        return "spike" + $$0;
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyt $$2 = $$1.a("head", fyp.c().a(0, 0).a(-6.0f, 10.0f, -8.0f, 12.0f, 12.0f, 16.0f).a(0, 28).a(-8.0f, 10.0f, -6.0f, 2.0f, 12.0f, 12.0f).a(0, 28).a(6.0f, 10.0f, -6.0f, 2.0f, 12.0f, 12.0f, true).a(16, 40).a(-6.0f, 8.0f, -6.0f, 12.0f, 2.0f, 12.0f).a(16, 40).a(-6.0f, 22.0f, -6.0f, 12.0f, 2.0f, 12.0f), fym.a);
        fyp $$3 = fyp.c().a(0, 0).a(-1.0f, -4.5f, -1.0f, 2.0f, 9.0f, 2.0f);
        for (int $$4 = 0; $$4 < 12; ++$$4) {
            float $$5 = fvr.b($$4, 0.0f, 0.0f);
            float $$6 = fvr.c($$4, 0.0f, 0.0f);
            float $$7 = fvr.d($$4, 0.0f, 0.0f);
            float $$8 = (float)Math.PI * a[$$4];
            float $$9 = (float)Math.PI * b[$$4];
            float $$10 = (float)Math.PI * f[$$4];
            $$2.a(fvr.a($$4), $$3, fym.a($$5, $$6, $$7, $$8, $$9, $$10));
        }
        $$2.a(j, fyp.c().a(8, 0).a(-1.0f, 15.0f, 0.0f, 2.0f, 2.0f, 1.0f), fym.a(0.0f, 0.0f, -8.25f));
        fyt $$11 = $$2.a(k, fyp.c().a(40, 0).a(-2.0f, 14.0f, 7.0f, 4.0f, 4.0f, 8.0f), fym.a);
        fyt $$12 = $$11.a(l, fyp.c().a(0, 54).a(0.0f, 14.0f, 0.0f, 3.0f, 3.0f, 7.0f), fym.a(-1.5f, 0.5f, 14.0f));
        $$12.a(m, fyp.c().a(41, 32).a(0.0f, 14.0f, 0.0f, 2.0f, 2.0f, 6.0f).a(25, 19).a(1.0f, 10.5f, 3.0f, 1.0f, 9.0f, 9.0f), fym.a(0.5f, 0.5f, 6.0f));
        return fyq.a($$0, 64, 64);
    }

    @Override
    public fyk a() {
        return this.n;
    }

    @Override
    public void a(cjz $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$6 = $$3 - (float)$$0.ai;
        this.o.f = $$4 * ((float)Math.PI / 180);
        this.o.e = $$5 * ((float)Math.PI / 180);
        float $$7 = (1.0f - $$0.I($$6)) * 0.55f;
        this.a($$3, $$7);
        bsr $$8 = fgo.Q().an();
        if ($$0.gm()) {
            $$8 = $$0.gn();
        }
        if ($$8 != null) {
            exc $$9 = $$8.k(0.0f);
            exc $$10 = $$0.k(0.0f);
            double $$11 = $$9.d - $$10.d;
            this.p.c = $$11 > 0.0 ? 0.0f : 1.0f;
            exc $$12 = $$0.g(0.0f);
            $$12 = new exc($$12.c, 0.0, $$12.e);
            exc $$13 = new exc($$10.c - $$9.c, 0.0, $$10.e - $$9.e).d().b(1.5707964f);
            double $$14 = $$12.b($$13);
            this.p.b = ayo.c((float)Math.abs($$14)) * 2.0f * (float)Math.signum($$14);
        }
        this.p.k = true;
        float $$15 = $$0.H($$6);
        this.r[0].f = ayo.a($$15) * (float)Math.PI * 0.05f;
        this.r[1].f = ayo.a($$15) * (float)Math.PI * 0.1f;
        this.r[2].f = ayo.a($$15) * (float)Math.PI * 0.15f;
    }

    private void a(float $$0, float $$1) {
        for (int $$2 = 0; $$2 < 12; ++$$2) {
            this.q[$$2].b = fvr.b($$2, $$0, $$1);
            this.q[$$2].c = fvr.c($$2, $$0, $$1);
            this.q[$$2].d = fvr.d($$2, $$0, $$1);
        }
    }

    private static float a(int $$0, float $$1, float $$2) {
        return 1.0f + ayo.b($$1 * 1.5f + (float)$$0) * 0.01f - $$2;
    }

    private static float b(int $$0, float $$1, float $$2) {
        return g[$$0] * fvr.a($$0, $$1, $$2);
    }

    private static float c(int $$0, float $$1, float $$2) {
        return 16.0f + h[$$0] * fvr.a($$0, $$1, $$2);
    }

    private static float d(int $$0, float $$1, float $$2) {
        return i[$$0] * fvr.a($$0, $$1, $$2);
    }
}

