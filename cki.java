/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class cki
extends coj {
    private static final Predicate<bsr> e = $$0 -> $$0.bE() && !($$0 instanceof cki);
    private static final double cc = 0.3;
    private static final double cd = 0.35;
    private static final int ce = 8356754;
    private static final float cf = 0.57254905f;
    private static final float cg = 0.5137255f;
    private static final float ch = 0.49803922f;
    private static final int ci = 10;
    public static final int b = 40;
    private int cj;
    private int ck;
    private int cl;

    public cki(bsx<? extends cki> $$0, dcw $$1) {
        super((bsx<? extends coj>)$$0, $$1);
        this.bR = 20;
        this.a(epv.v, 0.0f);
    }

    @Override
    protected void B() {
        super.B();
        this.bW.a(0, new cag(this));
        this.bW.a(4, new caw(this, 1.0, true));
        this.bW.a(5, new cbz(this, 0.4));
        this.bW.a(6, new cau(this, cmx.class, 6.0f));
        this.bW.a(10, new cau(this, btp.class, 8.0f));
        this.bX.a(2, new cce(this, coj.class).a(new Class[0]));
        this.bX.a(3, new ccf<cmx>((btp)this, cmx.class, true));
        this.bX.a(4, new ccf<cmf>((btp)this, cmf.class, true, $$0 -> !$$0.o_()));
        this.bX.a(4, new ccf<cfq>((btp)this, cfq.class, true));
    }

    @Override
    protected void U() {
        boolean $$0 = !(this.cQ() instanceof btp) || this.cQ().am().a(awi.c);
        boolean $$1 = !(this.dc() instanceof cov);
        this.bW.a(cam.a.a, $$0);
        this.bW.a(cam.a.c, $$0 && $$1);
        this.bW.a(cam.a.b, $$0);
        this.bW.a(cam.a.d, $$0);
    }

    public static buv.a s() {
        return ckd.gq().a(buw.s, 100.0).a(buw.v, 0.3).a(buw.p, 0.75).a(buw.c, 12.0).a(buw.d, 1.5).a(buw.m, 32.0).a(buw.B, 1.0);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("AttackTick", this.cj);
        $$0.a("StunTick", this.ck);
        $$0.a("RoarTick", this.cl);
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.cj = $$0.h("AttackTick");
        this.ck = $$0.h("StunTick");
        this.cl = $$0.h("RoarTick");
    }

    @Override
    public avo ai_() {
        return avp.vf;
    }

    @Override
    public int ae() {
        return 45;
    }

    @Override
    public void m_() {
        super.m_();
        if (!this.bE()) {
            return;
        }
        if (this.fc()) {
            this.f(buw.v).a(0.0);
        } else {
            double $$0 = this.p() != null ? 0.35 : 0.3;
            double $$1 = this.f(buw.v).b();
            this.f(buw.v).a(ayo.d(0.1, $$1, $$0));
        }
        if (this.Q && this.dO().ab().b(dcs.c)) {
            boolean $$2 = false;
            ewx $$3 = this.cK().g(0.2);
            for (jd $$4 : jd.b(ayo.a($$3.a), ayo.a($$3.b), ayo.a($$3.c), ayo.a($$3.d), ayo.a($$3.e), ayo.a($$3.f))) {
                dtc $$5 = this.dO().a_($$4);
                dfy $$6 = $$5.b();
                if (!($$6 instanceof dki)) continue;
                $$2 = this.dO().a($$4, true, this) || $$2;
            }
            if (!$$2 && this.aF()) {
                this.ff();
            }
        }
        if (this.cl > 0) {
            --this.cl;
            if (this.cl == 10) {
                this.gw();
            }
        }
        if (this.cj > 0) {
            --this.cj;
        }
        if (this.ck > 0) {
            --this.ck;
            this.gv();
            if (this.ck == 0) {
                this.a(avp.vk, 1.0f, 1.0f);
                this.cl = 20;
            }
        }
    }

    private void gv() {
        if (this.ah.a(6) == 0) {
            double $$0 = this.dt() - (double)this.dj() * Math.sin(this.aY * ((float)Math.PI / 180)) + (this.ah.j() * 0.6 - 0.3);
            double $$1 = this.dv() + (double)this.dk() - 0.3;
            double $$2 = this.dz() + (double)this.dj() * Math.cos(this.aY * ((float)Math.PI / 180)) + (this.ah.j() * 0.6 - 0.3);
            this.dO().a(lf.a(lm.u, 0.49803922f, 0.5137255f, 0.57254905f), $$0, $$1, $$2, 0.0, 0.0, 0.0);
        }
    }

    @Override
    protected boolean fc() {
        return super.fc() || this.cj > 0 || this.ck > 0 || this.cl > 0;
    }

    @Override
    public boolean F(bsr $$0) {
        if (this.ck > 0 || this.cl > 0) {
            return false;
        }
        return super.F($$0);
    }

    @Override
    protected void e(btn $$0) {
        if (this.cl == 0) {
            if (this.ah.j() < 0.5) {
                this.ck = 40;
                this.a(avp.vj, 1.0f, 1.0f);
                this.dO().a((bsr)this, (byte)39);
                $$0.h(this);
            } else {
                this.c((bsr)$$0);
            }
            $$0.U = true;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void gw() {
        if (this.bE()) {
            void var3_5;
            List<bsr> $$0 = this.dO().a(btn.class, this.cK().g(4.0), e);
            for (btn btn2 : $$0) {
                if (!(btn2 instanceof cjk)) {
                    btn2.a(this.dP().b(this), 6.0f);
                }
                this.c((bsr)btn2);
            }
            exc $$2 = this.cK().f();
            boolean bl2 = false;
            while (var3_5 < 40) {
                double $$4 = this.ah.k() * 0.2;
                double $$5 = this.ah.k() * 0.2;
                double $$6 = this.ah.k() * 0.2;
                this.dO().a(lm.ab, $$2.c, $$2.d, $$2.e, $$4, $$5, $$6);
                ++var3_5;
            }
            ((bsr)this).a(dxz.u);
        }
    }

    private void c(bsr $$0) {
        double $$1 = $$0.dt() - this.dt();
        double $$2 = $$0.dz() - this.dz();
        double $$3 = Math.max($$1 * $$1 + $$2 * $$2, 0.001);
        $$0.j($$1 / $$3 * 4.0, 0.2, $$2 / $$3 * 4.0);
    }

    @Override
    public void b(byte $$0) {
        if ($$0 == 4) {
            this.cj = 10;
            this.a(avp.ve, 1.0f, 1.0f);
        } else if ($$0 == 39) {
            this.ck = 40;
        }
        super.b($$0);
    }

    public int t() {
        return this.cj;
    }

    public int gk() {
        return this.ck;
    }

    public int gu() {
        return this.cl;
    }

    @Override
    public boolean D(bsr $$0) {
        this.cj = 10;
        this.dO().a((bsr)this, (byte)4);
        this.a(avp.ve, 1.0f, 1.0f);
        return super.D($$0);
    }

    @Override
    @Nullable
    protected avo v() {
        return avp.vd;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.vh;
    }

    @Override
    protected avo n_() {
        return avp.vg;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(avp.vi, 0.15f, 1.0f);
    }

    @Override
    public boolean a(dcz $$0) {
        return !$$0.d(this.cK());
    }

    @Override
    public void a(aqu $$0, int $$1, boolean $$2) {
    }

    @Override
    public boolean gl() {
        return false;
    }

    @Override
    protected ewx gc() {
        ewx $$0 = super.gc();
        return $$0.f(0.05, 0.0, 0.05);
    }
}

