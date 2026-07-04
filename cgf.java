/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class cgf
extends cfe {
    private static final ajw<jd> cd = aka.a(cgf.class, ajy.o);
    private static final ajw<Boolean> ce = aka.a(cgf.class, ajy.k);
    private static final ajw<Boolean> cg = aka.a(cgf.class, ajy.k);
    private static final ajw<jd> ch = aka.a(cgf.class, ajy.o);
    private static final ajw<Boolean> ci = aka.a(cgf.class, ajy.k);
    private static final ajw<Boolean> cj = aka.a(cgf.class, ajy.k);
    private static final float ck = 0.3f;
    private static final bsu cl = bsx.bh.n().a(bst.a().a(bss.a, 0.0f, bsx.bh.m(), -0.25f)).a(0.3f);
    int cm;
    public static final Predicate<btn> cc = $$0 -> $$0.o_() && !$$0.bf();

    public cgf(bsx<? extends cgf> $$0, dcw $$1) {
        super((bsx<? extends cfe>)$$0, $$1);
        this.a(epv.j, 0.0f);
        this.a(epv.t, -1.0f);
        this.a(epv.s, -1.0f);
        this.a(epv.r, -1.0f);
        this.bT = new e(this);
    }

    public void h(jd $$0) {
        this.ao.a(cd, $$0);
    }

    jd gk() {
        return this.ao.a(cd);
    }

    void i(jd $$0) {
        this.ao.a(ch, $$0);
    }

    jd gl() {
        return this.ao.a(ch);
    }

    public boolean s() {
        return this.ao.a(ce);
    }

    void x(boolean $$0) {
        this.ao.a(ce, $$0);
    }

    public boolean t() {
        return this.ao.a(cg);
    }

    void y(boolean $$0) {
        this.cm = $$0 ? 1 : 0;
        this.ao.a(cg, $$0);
    }

    boolean gm() {
        return this.ao.a(ci);
    }

    void z(boolean $$0) {
        this.ao.a(ci, $$0);
    }

    boolean gn() {
        return this.ao.a(cj);
    }

    void A(boolean $$0) {
        this.ao.a(cj, $$0);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cd, jd.c);
        $$0.a(ce, false);
        $$0.a(ch, jd.c);
        $$0.a(ci, false);
        $$0.a(cj, false);
        $$0.a(cg, false);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("HomePosX", this.gk().u());
        $$0.a("HomePosY", this.gk().v());
        $$0.a("HomePosZ", this.gk().w());
        $$0.a("HasEgg", this.s());
        $$0.a("TravelPosX", this.gl().u());
        $$0.a("TravelPosY", this.gl().v());
        $$0.a("TravelPosZ", this.gl().w());
    }

    @Override
    public void a(ub $$0) {
        int $$1 = $$0.h("HomePosX");
        int $$2 = $$0.h("HomePosY");
        int $$3 = $$0.h("HomePosZ");
        this.h(new jd($$1, $$2, $$3));
        super.a($$0);
        this.x($$0.q("HasEgg"));
        int $$4 = $$0.h("TravelPosX");
        int $$5 = $$0.h("TravelPosY");
        int $$6 = $$0.h("TravelPosZ");
        this.i(new jd($$4, $$5, $$6));
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        this.h(this.do());
        this.i(jd.c);
        return super.a($$0, $$1, $$2, $$3);
    }

    public static boolean c(bsx<cgf> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        return $$3.v() < $$1.z_() + 4 && dor.a($$1, $$3) && cgf.a($$1, $$3);
    }

    @Override
    protected void B() {
        this.bW.a(0, new f(this, 1.2));
        this.bW.a(1, new a(this, 1.0));
        this.bW.a(1, new d(this, 1.0));
        this.bW.a(2, new cbu(this, 1.1, $$0 -> $$0.a(awn.av), false));
        this.bW.a(3, new c(this, 1.0));
        this.bW.a(4, new b(this, 1.0));
        this.bW.a(7, new i(this, 1.0));
        this.bW.a(8, new cau(this, cmx.class, 8.0f));
        this.bW.a(9, new h(this, 1.0, 100));
    }

    public static buv.a x() {
        return btp.C().a(buw.s, 30.0).a(buw.v, 0.25).a(buw.B, 1.0);
    }

    @Override
    public boolean cC() {
        return false;
    }

    @Override
    public int R() {
        return 200;
    }

    @Override
    @Nullable
    protected avo v() {
        if (!this.bf() && this.aF() && !this.o_()) {
            return avp.Af;
        }
        return super.v();
    }

    @Override
    protected void f(float $$0) {
        super.f($$0 * 1.5f);
    }

    @Override
    protected avo aQ() {
        return avp.Aq;
    }

    @Override
    @Nullable
    protected avo d(brk $$0) {
        if (this.o_()) {
            return avp.Am;
        }
        return avp.Al;
    }

    @Override
    @Nullable
    protected avo n_() {
        if (this.o_()) {
            return avp.Ah;
        }
        return avp.Ag;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        avo $$2 = this.o_() ? avp.Ap : avp.Ao;
        this.a($$2, 0.15f, 1.0f);
    }

    @Override
    public boolean gp() {
        return super.gp() && !this.s();
    }

    @Override
    protected float aP() {
        return this.aa + 0.15f;
    }

    @Override
    public float ea() {
        return this.o_() ? 0.3f : 1.0f;
    }

    @Override
    protected cda b(dcw $$0) {
        return new g(this, $$0);
    }

    @Override
    @Nullable
    public bsl a(aqu $$0, bsl $$1) {
        return bsx.bh.a($$0);
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.av);
    }

    @Override
    public float a(jd $$0, dcz $$1) {
        if (!this.gm() && $$1.b_($$0).a(awk.a)) {
            return 10.0f;
        }
        if (dor.a($$1, $$0)) {
            return 10.0f;
        }
        return $$1.w($$0);
    }

    @Override
    public void m_() {
        super.m_();
        if (this.bE() && this.t() && this.cm >= 1 && this.cm % 5 == 0) {
            jd $$0 = this.do();
            if (dor.a(this.dO(), $$0)) {
                this.dO().c(2001, $$0, dfy.i(this.dO().a_($$0.e())));
                ((bsr)this).a(dxz.u);
            }
        }
    }

    @Override
    protected void k() {
        super.k();
        if (!this.o_() && this.dO().ab().b(dcs.f)) {
            this.a((dcv)cut.op, 1);
        }
    }

    @Override
    public void a(exc $$0) {
        if (this.da() && this.bf()) {
            this.a(0.1f, $$0);
            this.a(bts.a, this.dr());
            this.i(this.dr().a(0.9));
            if (!(this.p() != null || this.gm() && this.gk().a(this.dm(), 20.0))) {
                this.i(this.dr().b(0.0, -0.005, 0.0));
            }
        } else {
            super.a($$0);
        }
    }

    @Override
    public boolean y() {
        return false;
    }

    @Override
    public void a(aqu $$0, btm $$1) {
        this.a(this.dP().c(), Float.MAX_VALUE);
    }

    @Override
    public bsu e(bua $$0) {
        return this.o_() ? cl : super.e($$0);
    }

    static class e
    extends bzp {
        private final cgf l;

        e(cgf $$0) {
            super($$0);
            this.l = $$0;
        }

        private void g() {
            if (this.l.bf()) {
                this.l.i(this.l.dr().b(0.0, 0.005, 0.0));
                if (!this.l.gk().a(this.l.dm(), 16.0)) {
                    this.l.A(Math.max(this.l.fj() / 2.0f, 0.08f));
                }
                if (this.l.o_()) {
                    this.l.A(Math.max(this.l.fj() / 3.0f, 0.06f));
                }
            } else if (this.l.aF()) {
                this.l.A(Math.max(this.l.fj() / 2.0f, 0.06f));
            }
        }

        @Override
        public void a() {
            double $$2;
            double $$1;
            this.g();
            if (this.k != bzp.a.b || this.l.N().l()) {
                this.l.A(0.0f);
                return;
            }
            double $$0 = this.e - this.l.dt();
            double $$3 = Math.sqrt($$0 * $$0 + ($$1 = this.f - this.l.dv()) * $$1 + ($$2 = this.g - this.l.dz()) * $$2);
            if ($$3 < (double)1.0E-5f) {
                this.d.A(0.0f);
                return;
            }
            $$1 /= $$3;
            float $$4 = (float)(ayo.d($$2, $$0) * 57.2957763671875) - 90.0f;
            this.l.t(this.a(this.l.dE(), $$4, 90.0f));
            this.l.aY = this.l.dE();
            float $$5 = (float)(this.h * this.l.g(buw.v));
            this.l.A(ayo.i(0.125f, this.l.fj(), $$5));
            this.l.i(this.l.dr().b(0.0, (double)this.l.fj() * $$1 * 0.1, 0.0));
        }
    }

    static class f
    extends cbf {
        f(cgf $$0, double $$1) {
            super($$0, $$1);
        }

        @Override
        public boolean b() {
            if (!this.h()) {
                return false;
            }
            jd $$0 = this.a(this.c.dO(), this.c, 7);
            if ($$0 != null) {
                this.e = $$0.u();
                this.f = $$0.v();
                this.g = $$0.w();
                return true;
            }
            return this.i();
        }
    }

    static class a
    extends bzy {
        private final cgf d;

        a(cgf $$0, double $$1) {
            super($$0, $$1);
            this.d = $$0;
        }

        @Override
        public boolean b() {
            return super.b() && !this.d.s();
        }

        @Override
        protected void g() {
            aqv $$0 = this.a.gr();
            if ($$0 == null && this.c.gr() != null) {
                $$0 = this.c.gr();
            }
            if ($$0 != null) {
                $$0.a(avz.P);
                an.p.a($$0, this.a, this.c, null);
            }
            this.d.x(true);
            this.a.c_(6000);
            this.c.c_(6000);
            this.a.gt();
            this.c.gt();
            ayw $$1 = this.a.dR();
            if (this.b.ab().b(dcs.f)) {
                this.b.b(new btc(this.b, this.a.dt(), this.a.dv(), this.a.dz(), $$1.a(7) + 1));
            }
        }
    }

    static class d
    extends caz {
        private final cgf g;

        d(cgf $$0, double $$1) {
            super($$0, $$1, 16);
            this.g = $$0;
        }

        @Override
        public boolean b() {
            if (this.g.s() && this.g.gk().a(this.g.dm(), 9.0)) {
                return super.b();
            }
            return false;
        }

        @Override
        public boolean c() {
            return super.c() && this.g.s() && this.g.gk().a(this.g.dm(), 9.0);
        }

        @Override
        public void a() {
            super.a();
            jd $$0 = this.g.do();
            if (!this.g.bf() && this.m()) {
                if (this.g.cm < 1) {
                    this.g.y(true);
                } else if (this.g.cm > this.a(200)) {
                    dcw $$1 = this.g.dO();
                    $$1.a(null, $$0, avp.An, avq.e, 0.3f, 0.9f + $$1.z.i() * 0.2f);
                    jd $$2 = this.e.d();
                    dtc $$3 = (dtc)dga.mf.o().a(dor.f, this.g.ah.a(4) + 1);
                    $$1.a($$2, $$3, 3);
                    $$1.a(dxz.i, $$2, dxz.a.a(this.g, $$3));
                    this.g.x(false);
                    this.g.y(false);
                    this.g.s(600);
                }
                if (this.g.t()) {
                    ++this.g.cm;
                }
            }
        }

        @Override
        protected boolean a(dcz $$0, jd $$1) {
            if (!$$0.u($$1.d())) {
                return false;
            }
            return dor.b($$0, $$1);
        }
    }

    static class c
    extends caz {
        private static final int g = 1200;
        private final cgf h;

        c(cgf $$0, double $$1) {
            super($$0, $$0.o_() ? 2.0 : $$1, 24);
            this.h = $$0;
            this.f = -1;
        }

        @Override
        public boolean c() {
            return !this.h.bf() && this.d <= 1200 && this.a(this.h.dO(), this.e);
        }

        @Override
        public boolean b() {
            if (this.h.o_() && !this.h.bf()) {
                return super.b();
            }
            if (!(this.h.gm() || this.h.bf() || this.h.s())) {
                return super.b();
            }
            return false;
        }

        @Override
        public boolean l() {
            return this.d % 160 == 0;
        }

        @Override
        protected boolean a(dcz $$0, jd $$1) {
            return $$0.a_($$1).a(dga.G);
        }
    }

    static class b
    extends cam {
        private final cgf a;
        private final double b;
        private boolean c;
        private int d;
        private static final int e = 600;

        b(cgf $$0, double $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public boolean b() {
            if (this.a.o_()) {
                return false;
            }
            if (this.a.s()) {
                return true;
            }
            if (this.a.dR().a(cgf$b.b(700)) != 0) {
                return false;
            }
            return !this.a.gk().a(this.a.dm(), 64.0);
        }

        @Override
        public void d() {
            this.a.z(true);
            this.c = false;
            this.d = 0;
        }

        @Override
        public void e() {
            this.a.z(false);
        }

        @Override
        public boolean c() {
            return !this.a.gk().a(this.a.dm(), 7.0) && !this.c && this.d <= this.a(600);
        }

        @Override
        public void a() {
            jd $$0 = this.a.gk();
            boolean $$1 = $$0.a(this.a.dm(), 16.0);
            if ($$1) {
                ++this.d;
            }
            if (this.a.N().l()) {
                exc $$2 = exc.c($$0);
                exc $$3 = cej.a((btw)this.a, 16, 3, $$2, 0.3141592741012573);
                if ($$3 == null) {
                    $$3 = cej.a((btw)this.a, 8, 7, $$2, 1.5707963705062866);
                }
                if ($$3 != null && !$$1 && !this.a.dO().a_(jd.a($$3)).a(dga.G)) {
                    $$3 = cej.a((btw)this.a, 16, 5, $$2, 1.5707963705062866);
                }
                if ($$3 == null) {
                    this.c = true;
                    return;
                }
                this.a.N().a($$3.c, $$3.d, $$3.e, this.b);
            }
        }
    }

    static class i
    extends cam {
        private final cgf a;
        private final double b;
        private boolean c;

        i(cgf $$0, double $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public boolean b() {
            return !this.a.gm() && !this.a.s() && this.a.bf();
        }

        @Override
        public void d() {
            int $$0 = 512;
            int $$1 = 4;
            ayw $$2 = this.a.ah;
            int $$3 = $$2.a(1025) - 512;
            int $$4 = $$2.a(9) - 4;
            int $$5 = $$2.a(1025) - 512;
            if ((double)$$4 + this.a.dv() > (double)(this.a.dO().z_() - 1)) {
                $$4 = 0;
            }
            jd $$6 = jd.a((double)$$3 + this.a.dt(), (double)$$4 + this.a.dv(), (double)$$5 + this.a.dz());
            this.a.i($$6);
            this.a.A(true);
            this.c = false;
        }

        @Override
        public void a() {
            if (this.a.N().l()) {
                exc $$0 = exc.c(this.a.gl());
                exc $$1 = cej.a((btw)this.a, 16, 3, $$0, 0.3141592741012573);
                if ($$1 == null) {
                    $$1 = cej.a((btw)this.a, 8, 7, $$0, 1.5707963705062866);
                }
                if ($$1 != null) {
                    int $$2 = ayo.a($$1.c);
                    int $$3 = ayo.a($$1.e);
                    int $$4 = 34;
                    if (!this.a.dO().b($$2 - 34, $$3 - 34, $$2 + 34, $$3 + 34)) {
                        $$1 = null;
                    }
                }
                if ($$1 == null) {
                    this.c = true;
                    return;
                }
                this.a.N().a($$1.c, $$1.d, $$1.e, this.b);
            }
        }

        @Override
        public boolean c() {
            return !this.a.N().l() && !this.c && !this.a.gm() && !this.a.gs() && !this.a.s();
        }

        @Override
        public void e() {
            this.a.A(false);
            super.e();
        }
    }

    static class h
    extends cbj {
        private final cgf i;

        h(cgf $$0, double $$1, int $$2) {
            super($$0, $$1, $$2);
            this.i = $$0;
        }

        @Override
        public boolean b() {
            if (!(this.b.bf() || this.i.gm() || this.i.s())) {
                return super.b();
            }
            return false;
        }
    }

    static class g
    extends ccx {
        g(cgf $$0, dcw $$1) {
            super($$0, $$1);
        }

        @Override
        public boolean a(jd $$0) {
            cgf $$1;
            btp btp2 = this.a;
            if (btp2 instanceof cgf && ($$1 = (cgf)btp2).gn()) {
                return this.b.a_($$0).a(dga.G);
            }
            return !this.b.a_($$0.e()).i();
        }
    }
}

