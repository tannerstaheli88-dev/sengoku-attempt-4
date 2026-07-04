/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import java.util.EnumSet;
import javax.annotation.Nullable;

public class ckm
extends btp
implements cjv {
    private static final ajw<Integer> cd = aka.a(ckm.class, ajy.b);
    public static final int b = 1;
    public static final int c = 127;
    public static final int d = 4;
    public float e;
    public float cb;
    public float cc;
    private boolean ce;

    public ckm(bsx<? extends ckm> $$0, dcw $$1) {
        super((bsx<? extends btp>)$$0, $$1);
        this.cG();
        this.bT = new d(this);
    }

    @Override
    protected void B() {
        this.bW.a(1, new b(this));
        this.bW.a(2, new a(this));
        this.bW.a(3, new e(this));
        this.bW.a(5, new c(this));
        this.bX.a(1, new ccf<cmx>(this, cmx.class, 10, true, false, $$0 -> Math.abs($$0.dv() - this.dv()) <= 4.0));
        this.bX.a(3, new ccf<cfq>((btp)this, cfq.class, true));
    }

    @Override
    public avq de() {
        return avq.f;
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cd, 1);
    }

    @VisibleForTesting
    public void a(int $$0, boolean $$1) {
        int $$2 = ayo.a($$0, 1, 127);
        this.ao.a(cd, $$2);
        this.av();
        this.i_();
        this.f(buw.s).a($$2 * $$2);
        this.f(buw.v).a(0.2f + 0.1f * (float)$$2);
        this.f(buw.c).a($$2);
        if ($$1) {
            this.v(this.eN());
        }
        this.bR = $$2;
    }

    public int gl() {
        return this.ao.a(cd);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("Size", this.gl() - 1);
        $$0.a("wasOnGround", this.ce);
    }

    @Override
    public void a(ub $$0) {
        this.a($$0.h("Size") + 1, false);
        super.a($$0);
        this.ce = $$0.q("wasOnGround");
    }

    public boolean gm() {
        return this.gl() <= 1;
    }

    protected lk t() {
        return lm.U;
    }

    @Override
    protected boolean Z() {
        return this.gl() > 0;
    }

    @Override
    public void l() {
        this.cb += (this.e - this.cb) * 0.5f;
        this.cc = this.cb;
        super.l();
        if (this.aF() && !this.ce) {
            float $$0 = this.a(this.at()).a() * 2.0f;
            float $$1 = $$0 / 2.0f;
            int $$2 = 0;
            while ((float)$$2 < $$0 * 16.0f) {
                float $$3 = this.ah.i() * ((float)Math.PI * 2);
                float $$4 = this.ah.i() * 0.5f + 0.5f;
                float $$5 = ayo.a($$3) * $$1 * $$4;
                float $$6 = ayo.b($$3) * $$1 * $$4;
                this.dO().a(this.t(), this.dt() + (double)$$5, this.dv(), this.dz() + (double)$$6, 0.0, 0.0, 0.0);
                ++$$2;
            }
            this.a(this.gj(), this.fa(), ((this.ah.i() - this.ah.i()) * 0.2f + 1.0f) / 0.8f);
            this.e = -0.5f;
        } else if (!this.aF() && this.ce) {
            this.e = 1.0f;
        }
        this.ce = this.aF();
        this.gg();
    }

    protected void gg() {
        this.e *= 0.6f;
    }

    protected int x() {
        return this.ah.a(20) + 10;
    }

    @Override
    public void i_() {
        double $$0 = this.dt();
        double $$1 = this.dv();
        double $$2 = this.dz();
        super.i_();
        this.a_($$0, $$1, $$2);
    }

    @Override
    public void a(ajw<?> $$0) {
        if (cd.equals($$0)) {
            this.i_();
            this.t(this.ba);
            this.aY = this.ba;
            if (this.bf() && this.ah.a(20) == 0) {
                this.bo();
            }
        }
        super.a($$0);
    }

    public bsx<? extends ckm> am() {
        return super.am();
    }

    @Override
    public void a(bsr.c $$0) {
        int $$1 = this.gl();
        if (!this.dO().B && $$1 > 1 && this.ex()) {
            wz $$2 = this.aj();
            boolean $$3 = this.fZ();
            float $$4 = this.a(this.at()).a();
            float $$5 = $$4 / 2.0f;
            int $$6 = $$1 / 2;
            int $$7 = 2 + this.ah.a(3);
            for (int $$8 = 0; $$8 < $$7; ++$$8) {
                float $$9 = ((float)($$8 % 2) - 0.5f) * $$5;
                float $$10 = ((float)($$8 / 2) - 0.5f) * $$5;
                ckm $$11 = this.am().a(this.dO());
                if ($$11 == null) continue;
                if (this.fT()) {
                    $$11.fR();
                }
                $$11.b($$2);
                $$11.u($$3);
                $$11.n(this.cv());
                $$11.a($$6, true);
                $$11.b(this.dt() + (double)$$9, this.dv() + 0.5, this.dz() + (double)$$10, this.ah.i() * 360.0f, 0.0f);
                this.dO().b($$11);
            }
        }
        super.a($$0);
    }

    @Override
    public void h(bsr $$0) {
        super.h($$0);
        if ($$0 instanceof cfq && this.gh()) {
            this.j((btn)$$0);
        }
    }

    @Override
    public void b_(cmx $$0) {
        if (this.gh()) {
            this.j($$0);
        }
    }

    protected void j(btn $$0) {
        brk $$1;
        if (this.bE() && this.i($$0) && this.F($$0) && $$0.a($$1 = this.dP().b(this), this.gi())) {
            this.a(avp.xp, 1.0f, (this.ah.i() - this.ah.i()) * 0.2f + 1.0f);
            dcw dcw2 = this.dO();
            if (dcw2 instanceof aqu) {
                aqu $$2 = (aqu)dcw2;
                dae.a($$2, (bsr)$$0, $$1);
            }
        }
    }

    @Override
    protected exc a(bsr $$0, bsu $$1, float $$2) {
        return new exc(0.0, (double)$$1.b() - 0.015625 * (double)this.gl() * (double)$$2, 0.0);
    }

    protected boolean gh() {
        return !this.gm() && this.db();
    }

    protected float gi() {
        return (float)this.g(buw.c);
    }

    @Override
    protected avo d(brk $$0) {
        if (this.gm()) {
            return avp.yg;
        }
        return avp.xr;
    }

    @Override
    protected avo n_() {
        if (this.gm()) {
            return avp.yf;
        }
        return avp.xq;
    }

    protected avo gj() {
        if (this.gm()) {
            return avp.yi;
        }
        return avp.xt;
    }

    public static boolean c(bsx<ckm> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        if (btr.a($$2)) {
            return ckm.a($$0, $$1, $$2, $$3, $$4);
        }
        if ($$1.al() != bqo.a) {
            boolean $$6;
            if ($$2 == btr.c) {
                return ckm.a($$0, $$1, $$2, $$3, $$4);
            }
            if ($$1.t($$3).a(awd.aq) && $$3.v() > 50 && $$3.v() < 70 && $$4.i() < 0.5f && $$4.i() < $$1.aq() && $$1.A($$3) <= $$4.a(8)) {
                return ckm.a($$0, $$1, $$2, $$3, $$4);
            }
            if (!($$1 instanceof dds)) {
                return false;
            }
            dcd $$5 = new dcd($$3);
            boolean bl2 = $$6 = dzx.a($$5.e, $$5.f, ((dds)$$1).C(), 987234911L).a(10) == 0;
            if ($$4.a(10) == 0 && $$6 && $$3.v() < 40) {
                return ckm.a($$0, $$1, $$2, $$3, $$4);
            }
        }
        return false;
    }

    @Override
    protected float fa() {
        return 0.4f * (float)this.gl();
    }

    @Override
    public int ac() {
        return 0;
    }

    protected boolean gn() {
        return this.gl() > 0;
    }

    @Override
    public void ff() {
        exc $$0 = this.dr();
        this.n($$0.c, this.fd(), $$0.e);
        this.av = true;
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        ayw $$4 = $$0.E_();
        int $$5 = $$4.a(3);
        if ($$5 < 2 && $$4.i() < 0.5f * $$1.d()) {
            ++$$5;
        }
        int $$6 = 1 << $$5;
        this.a($$6, true);
        return super.a($$0, $$1, $$2, $$3);
    }

    float s() {
        float $$0 = this.gm() ? 1.4f : 0.8f;
        return ((this.ah.i() - this.ah.i()) * 0.2f + 1.0f) * $$0;
    }

    protected avo gk() {
        return this.gm() ? avp.yh : avp.xs;
    }

    @Override
    public bsu e(bua $$0) {
        return super.e($$0).a(this.gl());
    }

    static class d
    extends bzp {
        private float l;
        private int m;
        private final ckm n;
        private boolean o;

        public d(ckm $$0) {
            super($$0);
            this.n = $$0;
            this.l = 180.0f * $$0.dE() / (float)Math.PI;
        }

        public void a(float $$0, boolean $$1) {
            this.l = $$0;
            this.o = $$1;
        }

        public void a(double $$0) {
            this.h = $$0;
            this.k = bzp.a.b;
        }

        @Override
        public void a() {
            this.d.t(this.a(this.d.dE(), this.l, 90.0f));
            this.d.ba = this.d.dE();
            this.d.aY = this.d.dE();
            if (this.k != bzp.a.b) {
                this.d.E(0.0f);
                return;
            }
            this.k = bzp.a.a;
            if (this.d.aF()) {
                this.d.A((float)(this.h * this.d.g(buw.v)));
                if (this.m-- <= 0) {
                    this.m = this.n.x();
                    if (this.o) {
                        this.m /= 3;
                    }
                    this.n.L().a();
                    if (this.n.gn()) {
                        this.n.a(this.n.gk(), this.n.fa(), this.n.s());
                    }
                } else {
                    this.n.bo = 0.0f;
                    this.n.bq = 0.0f;
                    this.d.A(0.0f);
                }
            } else {
                this.d.A((float)(this.h * this.d.g(buw.v)));
            }
        }
    }

    static class b
    extends cam {
        private final ckm a;

        public b(ckm $$0) {
            this.a = $$0;
            this.a(EnumSet.of(cam.a.c, cam.a.a));
            $$0.N().a(true);
        }

        @Override
        public boolean b() {
            return (this.a.bf() || this.a.bt()) && this.a.J() instanceof d;
        }

        @Override
        public boolean V_() {
            return true;
        }

        @Override
        public void a() {
            bzp bzp2;
            if (this.a.dR().i() < 0.8f) {
                this.a.L().a();
            }
            if ((bzp2 = this.a.J()) instanceof d) {
                d $$0 = (d)bzp2;
                $$0.a(1.2);
            }
        }
    }

    static class a
    extends cam {
        private final ckm a;
        private int b;

        public a(ckm $$0) {
            this.a = $$0;
            this.a(EnumSet.of(cam.a.b));
        }

        @Override
        public boolean b() {
            btn $$0 = this.a.p();
            if ($$0 == null) {
                return false;
            }
            if (!this.a.c($$0)) {
                return false;
            }
            return this.a.J() instanceof d;
        }

        @Override
        public void d() {
            this.b = ckm$a.b(300);
            super.d();
        }

        @Override
        public boolean c() {
            btn $$0 = this.a.p();
            if ($$0 == null) {
                return false;
            }
            if (!this.a.c($$0)) {
                return false;
            }
            return --this.b > 0;
        }

        @Override
        public boolean V_() {
            return true;
        }

        @Override
        public void a() {
            bzp bzp2;
            btn $$0 = this.a.p();
            if ($$0 != null) {
                this.a.a((bsr)$$0, 10.0f, 10.0f);
            }
            if ((bzp2 = this.a.J()) instanceof d) {
                d $$1 = (d)bzp2;
                $$1.a(this.a.dE(), this.a.gh());
            }
        }
    }

    static class e
    extends cam {
        private final ckm a;
        private float b;
        private int c;

        public e(ckm $$0) {
            this.a = $$0;
            this.a(EnumSet.of(cam.a.b));
        }

        @Override
        public boolean b() {
            return this.a.p() == null && (this.a.aF() || this.a.bf() || this.a.bt() || this.a.b(bsb.y)) && this.a.J() instanceof d;
        }

        @Override
        public void a() {
            bzp bzp2;
            if (--this.c <= 0) {
                this.c = this.a(40 + this.a.dR().a(60));
                this.b = this.a.dR().a(360);
            }
            if ((bzp2 = this.a.J()) instanceof d) {
                d $$0 = (d)bzp2;
                $$0.a(this.b, false);
            }
        }
    }

    static class c
    extends cam {
        private final ckm a;

        public c(ckm $$0) {
            this.a = $$0;
            this.a(EnumSet.of(cam.a.c, cam.a.a));
        }

        @Override
        public boolean b() {
            return !this.a.bS();
        }

        @Override
        public void a() {
            bzp bzp2 = this.a.J();
            if (bzp2 instanceof d) {
                d $$0 = (d)bzp2;
                $$0.a(1.0);
            }
        }
    }
}

