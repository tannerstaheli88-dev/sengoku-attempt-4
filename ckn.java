/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.EnumSet;
import java.util.function.IntFunction;
import javax.annotation.Nullable;

public abstract class ckn
extends cjk {
    private static final ajw<Byte> e = aka.a(ckn.class, ajy.a);
    protected int b;
    private a cc = a.a;

    protected ckn(bsx<? extends ckn> $$0, dcw $$1) {
        super((bsx<? extends cjk>)$$0, $$1);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(e, (byte)0);
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.b = $$0.h("SpellTicks");
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("SpellTicks", this.b);
    }

    @Override
    public cjk.a s() {
        if (this.gu()) {
            return cjk.a.c;
        }
        if (this.gD()) {
            return cjk.a.g;
        }
        return cjk.a.a;
    }

    public boolean gu() {
        if (this.dO().B) {
            return this.ao.a(e) > 0;
        }
        return this.b > 0;
    }

    public void a(a $$0) {
        this.cc = $$0;
        this.ao.a(e, (byte)$$0.h);
    }

    protected a gv() {
        if (!this.dO().B) {
            return this.cc;
        }
        return a.a(this.ao.a(e).byteValue());
    }

    @Override
    protected void ab() {
        super.ab();
        if (this.b > 0) {
            --this.b;
        }
    }

    @Override
    public void l() {
        super.l();
        if (this.dO().B && this.gu()) {
            a $$0 = this.gv();
            float $$1 = (float)$$0.i[0];
            float $$2 = (float)$$0.i[1];
            float $$3 = (float)$$0.i[2];
            float $$4 = this.aY * ((float)Math.PI / 180) + ayo.b((float)this.ai * 0.6662f) * 0.25f;
            float $$5 = ayo.b($$4);
            float $$6 = ayo.a($$4);
            double $$7 = 0.6 * (double)this.eb();
            double $$8 = 1.8 * (double)this.eb();
            this.dO().a(lf.a(lm.u, $$1, $$2, $$3), this.dt() + (double)$$5 * $$7, this.dv() + $$8, this.dz() + (double)$$6 * $$7, 0.0, 0.0, 0.0);
            this.dO().a(lf.a(lm.u, $$1, $$2, $$3), this.dt() - (double)$$5 * $$7, this.dv() + $$8, this.dz() - (double)$$6 * $$7, 0.0, 0.0, 0.0);
        }
    }

    protected int gw() {
        return this.b;
    }

    protected abstract avo gk();

    protected static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(0, 0.0, 0.0, 0.0);
        public static final /* enum */ a b = new a(1, 0.7, 0.7, 0.8);
        public static final /* enum */ a c = new a(2, 0.4, 0.3, 0.35);
        public static final /* enum */ a d = new a(3, 0.7, 0.5, 0.2);
        public static final /* enum */ a e = new a(4, 0.3, 0.3, 0.8);
        public static final /* enum */ a f = new a(5, 0.1, 0.1, 0.2);
        private static final IntFunction<a> g;
        final int h;
        final double[] i;
        private static final /* synthetic */ a[] j;

        public static a[] values() {
            return (a[])j.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(int $$0, double $$1, double $$2, double $$3) {
            this.h = $$0;
            this.i = new double[]{$$1, $$2, $$3};
        }

        public static a a(int $$0) {
            return g.apply($$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d, e, f};
        }

        static {
            j = ckn$a.a();
            g = axe.a($$0 -> $$0.h, ckn$a.values(), axe.a.a);
        }
    }

    protected abstract class c
    extends cam {
        protected int b;
        protected int c;

        protected c() {
        }

        @Override
        public boolean b() {
            btn $$0 = ckn.this.p();
            if ($$0 == null || !$$0.bE()) {
                return false;
            }
            if (ckn.this.gu()) {
                return false;
            }
            return ckn.this.ai >= this.c;
        }

        @Override
        public boolean c() {
            btn $$0 = ckn.this.p();
            return $$0 != null && $$0.bE() && this.b > 0;
        }

        @Override
        public void d() {
            this.b = this.a(this.n());
            ckn.this.b = this.h();
            this.c = ckn.this.ai + this.i();
            avo $$0 = this.l();
            if ($$0 != null) {
                ckn.this.a($$0, 1.0f, 1.0f);
            }
            ckn.this.a(this.m());
        }

        @Override
        public void a() {
            --this.b;
            if (this.b == 0) {
                this.k();
                ckn.this.a(ckn.this.gk(), 1.0f, 1.0f);
            }
        }

        protected abstract void k();

        protected int n() {
            return 20;
        }

        protected abstract int h();

        protected abstract int i();

        @Nullable
        protected abstract avo l();

        protected abstract a m();
    }

    protected class b
    extends cam {
        public b() {
            this.a(EnumSet.of(cam.a.a, cam.a.b));
        }

        @Override
        public boolean b() {
            return ckn.this.gw() > 0;
        }

        @Override
        public void d() {
            super.d();
            ckn.this.bV.n();
        }

        @Override
        public void e() {
            super.e();
            ckn.this.a(a.a);
        }

        @Override
        public void a() {
            if (ckn.this.p() != null) {
                ckn.this.I().a(ckn.this.p(), (float)ckn.this.ae(), (float)ckn.this.ac());
            }
        }
    }
}

