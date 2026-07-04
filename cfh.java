/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class cfh
extends bul
implements buo<jm<cfi>> {
    public static final double cg = 0.6;
    public static final double ch = 0.8;
    public static final double ci = 1.33;
    private static final ajw<jm<cfi>> cj = aka.a(cfh.class, ajy.x);
    private static final ajw<Boolean> ck = aka.a(cfh.class, ajy.k);
    private static final ajw<Boolean> cl = aka.a(cfh.class, ajy.k);
    private static final ajw<Integer> cm = aka.a(cfh.class, ajy.b);
    private static final akq<cfi> cn = cfi.c;
    @Nullable
    private a<cmx> co;
    @Nullable
    private cbu cp;
    private float cq;
    private float cr;
    private float cs;
    private float ct;
    private float cu;
    private float cv;

    public cfh(bsx<? extends cfh> $$0, dcw $$1) {
        super((bsx<? extends bul>)$$0, $$1);
        this.gA();
    }

    public akr gu() {
        return this.gv().a().a();
    }

    @Override
    protected void B() {
        this.cp = new c(this, 0.6, $$0 -> $$0.a(awn.ae), true);
        this.bW.a(1, new cag(this));
        this.bW.a(1, new bul.a(1.5));
        this.bW.a(2, new cbr(this));
        this.bW.a(3, new b(this));
        this.bW.a(4, this.cp);
        this.bW.a(5, new bzz(this, 1.1, 8));
        this.bW.a(6, new cak(this, 1.0, 10.0f, 5.0f));
        this.bW.a(7, new caa(this, 0.8));
        this.bW.a(8, new cas(this, 0.3f));
        this.bW.a(9, new cbc(this));
        this.bW.a(10, new bzy(this, 0.8));
        this.bW.a(11, new cbz((btw)this, 0.8, 1.0000001E-5f));
        this.bW.a(12, new cau(this, cmx.class, 10.0f));
        this.bX.a(1, new cci<cfy>(this, cfy.class, false, null));
        this.bX.a(1, new cci<cgf>(this, cgf.class, false, cgf.cc));
    }

    public jm<cfi> gv() {
        return this.ao.a(cj);
    }

    public void i(jm<cfi> $$0) {
        this.ao.a(cj, $$0);
    }

    public void A(boolean $$0) {
        this.ao.a(ck, $$0);
    }

    public boolean gw() {
        return this.ao.a(ck);
    }

    void B(boolean $$0) {
        this.ao.a(cl, $$0);
    }

    boolean gB() {
        return this.ao.a(cl);
    }

    public cti gx() {
        return cti.a(this.ao.a(cm));
    }

    @Override
    private void a(cti $$0) {
        this.ao.a(cm, $$0.a());
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cj, lt.ai.g(cn));
        $$0.a(ck, false);
        $$0.a(cl, false);
        $$0.a(cm, cti.o.a());
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("variant", this.gv().e().orElse(cn).a().toString());
        $$0.a("CollarColor", (byte)this.gx().a());
    }

    @Override
    public void a(ub $$02) {
        super.a($$02);
        Optional.ofNullable(akr.c($$02.l("variant"))).map($$0 -> akq.a(lu.l, $$0)).flatMap(lt.ai::b).ifPresent(this::i);
        if ($$02.b("CollarColor", 99)) {
            this.a(cti.a($$02.h("CollarColor")));
        }
    }

    @Override
    public void ab() {
        if (this.J().b()) {
            double $$0 = this.J().c();
            if ($$0 == 0.6) {
                this.b(bua.f);
                this.h(false);
            } else if ($$0 == 1.33) {
                this.b(bua.a);
                this.h(true);
            } else {
                this.b(bua.a);
                this.h(false);
            }
        } else {
            this.b(bua.a);
            this.h(false);
        }
    }

    @Override
    @Nullable
    protected avo v() {
        if (this.s()) {
            if (this.gs()) {
                return avp.dX;
            }
            if (this.ah.a(4) == 0) {
                return avp.dY;
            }
            return avp.dQ;
        }
        return avp.dR;
    }

    @Override
    public int R() {
        return 120;
    }

    public void gy() {
        this.b(avp.dU);
    }

    @Override
    protected avo d(brk $$0) {
        return avp.dW;
    }

    @Override
    protected avo n_() {
        return avp.dS;
    }

    public static buv.a gz() {
        return btp.C().a(buw.s, 10.0).a(buw.v, 0.3f).a(buw.c, 3.0);
    }

    @Override
    protected void a(cmx $$0, bqq $$1, cuq $$2) {
        if (this.o($$2)) {
            this.a(avp.dT, 1.0f, 1.0f);
        }
        super.a($$0, $$1, $$2);
    }

    @Override
    public void l() {
        super.l();
        if (this.cp != null && this.cp.i() && !this.s() && this.ai % 100 == 0) {
            this.a(avp.dV, 1.0f, 1.0f);
        }
        this.gC();
    }

    private void gC() {
        if ((this.gw() || this.gB()) && this.ai % 5 == 0) {
            this.a(avp.dX, 0.6f + 0.4f * (this.ah.i() - this.ah.i()), 1.0f);
        }
        this.gD();
        this.gE();
    }

    private void gD() {
        this.cr = this.cq;
        this.ct = this.cs;
        if (this.gw()) {
            this.cq = Math.min(1.0f, this.cq + 0.15f);
            this.cs = Math.min(1.0f, this.cs + 0.08f);
        } else {
            this.cq = Math.max(0.0f, this.cq - 0.22f);
            this.cs = Math.max(0.0f, this.cs - 0.13f);
        }
    }

    private void gE() {
        this.cv = this.cu;
        this.cu = this.gB() ? Math.min(1.0f, this.cu + 0.1f) : Math.max(0.0f, this.cu - 0.13f);
    }

    public float H(float $$0) {
        return ayo.i($$0, this.cr, this.cq);
    }

    public float I(float $$0) {
        return ayo.i($$0, this.ct, this.cs);
    }

    public float J(float $$0) {
        return ayo.i($$0, this.cv, this.cu);
    }

    @Nullable
    public cfh b(aqu $$0, bsl $$1) {
        cfh $$2 = bsx.p.a($$0);
        if ($$2 != null && $$1 instanceof cfh) {
            cfh $$3 = (cfh)$$1;
            if (this.ah.h()) {
                $$2.i(this.gv());
            } else {
                $$2.i($$3.gv());
            }
            if (this.s()) {
                $$2.b(this.aa_());
                $$2.b(true, true);
                if (this.ah.h()) {
                    $$2.a(this.gx());
                } else {
                    $$2.a($$3.gx());
                }
            }
        }
        return $$2;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean a(cfe $$0) {
        void $$2;
        if (!this.s()) {
            return false;
        }
        if (!($$0 instanceof cfh)) {
            return false;
        }
        cfh $$1 = (cfh)$$0;
        return $$2.s() && super.a($$0);
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        $$3 = super.a($$0, $$1, $$2, $$3);
        boolean $$4 = $$0.aq() > 0.9f;
        awu<cfi> $$5 = $$4 ? awf.b : awf.a;
        lt.ai.a($$5, $$0.E_()).ifPresent(this::i);
        aqu $$6 = $$0.E();
        if ($$6.a().a(this.do(), awq.o).b()) {
            this.i(lt.ai.g(cfi.l));
            this.fR();
        }
        return $$3;
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        bqr $$8;
        cuq $$2 = $$0.b($$1);
        cul $$3 = $$2.g();
        if (this.s()) {
            if (this.j($$0)) {
                bqr $$7;
                if ($$3 instanceof ctj) {
                    ctj $$4 = (ctj)$$3;
                    cti $$5 = $$4.c();
                    if ($$5 != this.gx()) {
                        if (!this.dO().x_()) {
                            this.a($$5);
                            $$2.a(1, (btn)$$0);
                            this.fR();
                        }
                        return bqr.a(this.dO().x_());
                    }
                } else if (this.o($$2) && this.ew() < this.eN()) {
                    if (!this.dO().x_()) {
                        this.a($$0, $$1, $$2);
                        cpr $$6 = $$2.a(kq.v);
                        this.c($$6 != null ? (float)$$6.b() : 1.0f);
                    }
                    return bqr.a(this.dO().x_());
                }
                if (!($$7 = super.b($$0, $$1)).a()) {
                    this.z(!this.gk());
                    return bqr.a(this.dO().x_());
                }
                return $$7;
            }
        } else if (this.o($$2)) {
            if (!this.dO().x_()) {
                this.a($$0, $$1, $$2);
                this.g($$0);
                this.fR();
            }
            return bqr.a(this.dO().x_());
        }
        if (($$8 = super.b($$0, $$1)).a()) {
            this.fR();
        }
        return $$8;
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.ae);
    }

    @Override
    public boolean h(double $$0) {
        return !this.s() && this.ai > 2400;
    }

    @Override
    public void b(boolean $$0, boolean $$1) {
        super.b($$0, $$1);
        this.gA();
    }

    protected void gA() {
        if (this.co == null) {
            this.co = new a<cmx>(this, cmx.class, 16.0f, 0.8, 1.33);
        }
        this.bW.a(this.co);
        if (!this.s()) {
            this.bW.a(4, this.co);
        }
    }

    private void g(cmx $$0) {
        if (this.ah.a(3) == 0) {
            this.a($$0);
            this.z(true);
            this.dO().a((bsr)this, (byte)7);
        } else {
            this.dO().a((bsr)this, (byte)6);
        }
    }

    @Override
    public boolean bX() {
        return this.cb() || super.bX();
    }

    @Override
    @Nullable
    public /* synthetic */ bsl a(aqu aqu2, bsl bsl2) {
        return this.b(aqu2, bsl2);
    }

    @Override
    public /* synthetic */ Object d() {
        return this.gv();
    }

    @Override
    public /* synthetic */ void a(Object object) {
        this.i((jm)object);
    }

    static class c
    extends cbu {
        @Nullable
        private cmx c;
        private final cfh d;

        public c(cfh $$0, double $$1, Predicate<cuq> $$2, boolean $$3) {
            super($$0, $$1, $$2, $$3);
            this.d = $$0;
        }

        @Override
        public void a() {
            super.a();
            if (this.c == null && this.a.dR().a(this.a(600)) == 0) {
                this.c = this.b;
            } else if (this.a.dR().a(this.a(500)) == 0) {
                this.c = null;
            }
        }

        @Override
        protected boolean h() {
            if (this.c != null && this.c.equals(this.b)) {
                return false;
            }
            return super.h();
        }

        @Override
        public boolean b() {
            return super.b() && !this.d.s();
        }
    }

    static class b
    extends cam {
        private final cfh a;
        @Nullable
        private cmx b;
        @Nullable
        private jd c;
        private int d;

        public b(cfh $$0) {
            this.a = $$0;
        }

        @Override
        public boolean b() {
            if (!this.a.s()) {
                return false;
            }
            if (this.a.gk()) {
                return false;
            }
            btn $$0 = this.a.T_();
            if ($$0 instanceof cmx) {
                this.b = (cmx)$$0;
                if (!$$0.fH()) {
                    return false;
                }
                if (this.a.g((bsr)this.b) > 100.0) {
                    return false;
                }
                jd $$12 = this.b.do();
                dtc $$2 = this.a.dO().a_($$12);
                if ($$2.a(awe.S)) {
                    this.c = $$2.d(dfr.aE).map($$1 -> $$12.a($$1.g())).orElseGet(() -> new jd($$12));
                    return !this.h();
                }
            }
            return false;
        }

        private boolean h() {
            List<cfh> $$0 = this.a.dO().a(cfh.class, new ewx(this.c).g(2.0));
            for (cfh $$1 : $$0) {
                if ($$1 == this.a || !$$1.gw() && !$$1.gB()) continue;
                return true;
            }
            return false;
        }

        @Override
        public boolean c() {
            return this.a.s() && !this.a.gk() && this.b != null && this.b.fH() && this.c != null && !this.h();
        }

        @Override
        public void d() {
            if (this.c != null) {
                this.a.y(false);
                this.a.N().a((double)this.c.u(), (double)this.c.v(), (double)this.c.w(), 1.1f);
            }
        }

        @Override
        public void e() {
            this.a.A(false);
            float $$0 = this.a.dO().f(1.0f);
            if (this.b.gc() >= 100 && (double)$$0 > 0.77 && (double)$$0 < 0.8 && (double)this.a.dO().E_().i() < 0.7) {
                this.i();
            }
            this.d = 0;
            this.a.B(false);
            this.a.N().n();
        }

        private void i() {
            ayw $$0 = this.a.dR();
            jd.a $$1 = new jd.a();
            $$1.g(this.a.N_() ? this.a.A().do() : this.a.do());
            this.a.b($$1.u() + $$0.a(11) - 5, $$1.v() + $$0.a(5) - 2, $$1.w() + $$0.a(11) - 5, false);
            $$1.g(this.a.do());
            erw $$2 = this.a.dO().o().be().b(ern.aG);
            eru $$3 = new eru.a((aqu)this.a.dO()).a(eun.f, this.a.dm()).a(eun.a, this.a).a(eum.j);
            ObjectArrayList<cuq> $$4 = $$2.a($$3);
            for (cuq $$5 : $$4) {
                this.a.dO().b(new cjh(this.a.dO(), (double)$$1.u() - (double)ayo.a(this.a.aY * ((float)Math.PI / 180)), $$1.v(), (double)$$1.w() + (double)ayo.b(this.a.aY * ((float)Math.PI / 180)), $$5));
            }
        }

        @Override
        public void a() {
            if (this.b != null && this.c != null) {
                this.a.y(false);
                this.a.N().a((double)this.c.u(), (double)this.c.v(), (double)this.c.w(), 1.1f);
                if (this.a.g((bsr)this.b) < 2.5) {
                    ++this.d;
                    if (this.d > this.a(16)) {
                        this.a.A(true);
                        this.a.B(false);
                    } else {
                        this.a.a((bsr)this.b, 45.0f, 45.0f);
                        this.a.B(true);
                    }
                } else {
                    this.a.A(false);
                }
            }
        }
    }

    static class a<T extends btn>
    extends bzt<T> {
        private final cfh i;

        public a(cfh $$0, Class<T> $$1, float $$2, double $$3, double $$4) {
            super($$0, $$1, $$2, $$3, $$4, bsw.e::test);
            this.i = $$0;
        }

        @Override
        public boolean b() {
            return !this.i.s() && super.b();
        }

        @Override
        public boolean c() {
            return !this.i.s() && super.c();
        }
    }
}

