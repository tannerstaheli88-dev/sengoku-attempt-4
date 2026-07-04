/*
 * Decompiled with CFR 0.152.
 */
public class bzp
implements bzl {
    public static final float a = 5.0E-4f;
    public static final float b = 2.5000003E-7f;
    protected static final int c = 90;
    protected final btp d;
    protected double e;
    protected double f;
    protected double g;
    protected double h;
    protected float i;
    protected float j;
    protected a k = bzp$a.a;

    public bzp(btp $$0) {
        this.d = $$0;
    }

    public boolean b() {
        return this.k == bzp$a.b;
    }

    public double c() {
        return this.h;
    }

    public void a(double $$0, double $$1, double $$2, double $$3) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
        this.h = $$3;
        if (this.k != bzp$a.d) {
            this.k = bzp$a.b;
        }
    }

    public void a(float $$0, float $$1) {
        this.k = bzp$a.c;
        this.i = $$0;
        this.j = $$1;
        this.h = 0.25;
    }

    public void a() {
        if (this.k == bzp$a.c) {
            float $$8;
            float $$0 = (float)this.d.g(buw.v);
            float $$1 = (float)this.h * $$0;
            float $$2 = this.i;
            float $$3 = this.j;
            float $$4 = ayo.c($$2 * $$2 + $$3 * $$3);
            if ($$4 < 1.0f) {
                $$4 = 1.0f;
            }
            $$4 = $$1 / $$4;
            float $$5 = ayo.a(this.d.dE() * ((float)Math.PI / 180));
            float $$6 = ayo.b(this.d.dE() * ((float)Math.PI / 180));
            float $$7 = ($$2 *= $$4) * $$6 - ($$3 *= $$4) * $$5;
            if (!this.b($$7, $$8 = $$3 * $$6 + $$2 * $$5)) {
                this.i = 1.0f;
                this.j = 0.0f;
            }
            this.d.A($$1);
            this.d.E(this.i);
            this.d.G(this.j);
            this.k = bzp$a.a;
        } else if (this.k == bzp$a.b) {
            this.k = bzp$a.a;
            double $$9 = this.e - this.d.dt();
            double $$10 = this.g - this.d.dz();
            double $$11 = this.f - this.d.dv();
            double $$12 = $$9 * $$9 + $$11 * $$11 + $$10 * $$10;
            if ($$12 < 2.500000277905201E-7) {
                this.d.E(0.0f);
                return;
            }
            float $$13 = (float)(ayo.d($$10, $$9) * 57.2957763671875) - 90.0f;
            this.d.t(this.a(this.d.dE(), $$13, 90.0f));
            this.d.A((float)(this.h * this.d.g(buw.v)));
            jd $$14 = this.d.do();
            dtc $$15 = this.d.dO().a_($$14);
            exv $$16 = $$15.k(this.d.dO(), $$14);
            if ($$11 > (double)this.d.dI() && $$9 * $$9 + $$10 * $$10 < (double)Math.max(1.0f, this.d.dj()) || !$$16.c() && this.d.dv() < $$16.c(ji.a.b) + (double)$$14.v() && !$$15.a(awe.q) && !$$15.a(awe.T)) {
                this.d.L().a();
                this.k = bzp$a.d;
            }
        } else if (this.k == bzp$a.d) {
            this.d.A((float)(this.h * this.d.g(buw.v)));
            if (this.d.aF()) {
                this.k = bzp$a.a;
            }
        } else {
            this.d.E(0.0f);
        }
    }

    private boolean b(float $$0, float $$1) {
        epr $$3;
        cda $$2 = this.d.N();
        return $$2 == null || ($$3 = $$2.o()) == null || $$3.a(this.d, jd.a(this.d.dt() + (double)$$0, (double)this.d.du(), this.d.dz() + (double)$$1)) == epv.c;
    }

    protected float a(float $$0, float $$1, float $$2) {
        float $$4;
        float $$3 = ayo.g($$1 - $$0);
        if ($$3 > $$2) {
            $$3 = $$2;
        }
        if ($$3 < -$$2) {
            $$3 = -$$2;
        }
        if (($$4 = $$0 + $$3) < 0.0f) {
            $$4 += 360.0f;
        } else if ($$4 > 360.0f) {
            $$4 -= 360.0f;
        }
        return $$4;
    }

    public double d() {
        return this.e;
    }

    public double e() {
        return this.f;
    }

    public double f() {
        return this.g;
    }

    protected static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            e = bzp$a.a();
        }
    }
}

