/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.StreamSupport;
import javax.annotation.Nullable;
import org.slf4j.Logger;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class geb
extends gdy {
    public static final Logger g = LogUtils.getLogger();
    private static final int cJ = 20;
    private static final int cK = 600;
    private static final int cL = 100;
    private static final float cM = 0.6f;
    private static final double cN = 0.35;
    private static final double cO = 0.13962633907794952;
    public final fzg h;
    private final awa cP;
    private final fga cQ;
    private final List<gtk> cR = Lists.newArrayList();
    private int cS = 0;
    private double cT;
    private double cU;
    private double cV;
    private float cW;
    private float cX;
    private boolean cY;
    private boolean cZ;
    private boolean da;
    private boolean db;
    private int dc;
    private boolean dd;
    public gdz cz;
    protected final fgo cA;
    protected int cB;
    public float cD;
    public float cE;
    public float cF;
    public float cG;
    private int de;
    private float df;
    public float cH;
    public float cI;
    private boolean dg;
    @Nullable
    private bqq dh;
    private boolean di;
    private boolean dj = true;
    private int dk;
    private boolean dl;
    private int dm;
    private boolean dn = true;
    private boolean do = false;

    public geb(fgo $$0, fzf $$1, fzg $$2, awa $$3, fga $$4, boolean $$5, boolean $$6) {
        super($$1, $$2.o());
        this.cA = $$0;
        this.h = $$2;
        this.cP = $$3;
        this.cQ = $$4;
        this.da = $$5;
        this.db = $$6;
        this.cR.add(new guc(this, $$0.aj()));
        this.cR.add(new gtp(this));
        this.cR.add(new gto(this, $$0.aj(), $$1.F_()));
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        return false;
    }

    @Override
    public void c(float $$0) {
    }

    @Override
    public boolean a(bsr $$0, boolean $$1) {
        if (!super.a($$0, $$1)) {
            return false;
        }
        if ($$0 instanceof cot) {
            this.cA.aj().a((gua)new gtu(this, (cot)$$0, true));
            this.cA.aj().a((gua)new gtu(this, (cot)$$0, false));
        }
        return true;
    }

    @Override
    public void bJ() {
        super.bJ();
        this.di = false;
    }

    @Override
    public float h(float $$0) {
        return this.dG();
    }

    @Override
    public float i(float $$0) {
        if (this.bS()) {
            return super.i($$0);
        }
        return this.dE();
    }

    @Override
    public void l() {
        if (!this.dO().f(this.ds(), this.dy())) {
            return;
        }
        super.l();
        if (this.bS()) {
            this.h.b(new ahg.c(this.dE(), this.dG(), this.aF()));
            this.h.b(new aho(this.bo, this.bq, this.cz.g, this.cz.h));
            bsr $$0 = this.cZ();
            if ($$0 != this && $$0.da()) {
                this.h.b(new ahh($$0));
                this.F();
            }
        } else {
            this.E();
        }
        for (gtk $$1 : this.cR) {
            $$1.a();
        }
    }

    public float d() {
        for (gtk $$0 : this.cR) {
            if (!($$0 instanceof gto)) continue;
            return ((gto)$$0).b();
        }
        return 0.0f;
    }

    private void E() {
        this.F();
        boolean $$0 = this.bW();
        if ($$0 != this.da) {
            ahn.a $$1 = $$0 ? ahn.a.a : ahn.a.b;
            this.h.b(new ahn(this, $$1));
            this.da = $$0;
        }
        if (this.x()) {
            boolean $$8;
            double $$2 = this.dt() - this.cT;
            double $$3 = this.dv() - this.cU;
            double $$4 = this.dz() - this.cV;
            double $$5 = this.dE() - this.cW;
            double $$6 = this.dG() - this.cX;
            ++this.dc;
            boolean $$7 = ayo.f($$2, $$3, $$4) > ayo.k(2.0E-4) || this.dc >= 20;
            boolean bl2 = $$8 = $$5 != 0.0 || $$6 != 0.0;
            if (this.bS()) {
                exc $$9 = this.dr();
                this.h.b(new ahg.b($$9.c, -999.0, $$9.e, this.dE(), this.dG(), this.aF()));
                $$7 = false;
            } else if ($$7 && $$8) {
                this.h.b(new ahg.b(this.dt(), this.dv(), this.dz(), this.dE(), this.dG(), this.aF()));
            } else if ($$7) {
                this.h.b(new ahg.a(this.dt(), this.dv(), this.dz(), this.aF()));
            } else if ($$8) {
                this.h.b(new ahg.c(this.dE(), this.dG(), this.aF()));
            } else if (this.cY != this.aF()) {
                this.h.b(new ahg.d(this.aF()));
            }
            if ($$7) {
                this.cT = this.dt();
                this.cU = this.dv();
                this.cV = this.dz();
                this.dc = 0;
            }
            if ($$8) {
                this.cW = this.dE();
                this.cX = this.dG();
            }
            this.cY = this.aF();
            this.dj = this.cA.m.H().c();
        }
    }

    private void F() {
        boolean $$0 = this.cc();
        if ($$0 != this.db) {
            ahn.a $$1 = $$0 ? ahn.a.d : ahn.a.e;
            this.h.b(new ahn(this, $$1));
            this.db = $$0;
        }
    }

    public boolean a(boolean $$0) {
        ahm.a $$1 = $$0 ? ahm.a.d : ahm.a.e;
        cuq $$2 = this.fY().a($$0);
        this.h.b(new ahm($$1, jd.c, ji.a));
        return !$$2.e();
    }

    @Override
    public void a(bqq $$0) {
        super.a($$0);
        this.h.b(new aic($$0));
    }

    @Override
    public void fW() {
        this.h.b(new agt(agt.a.a));
        fgm.c();
    }

    @Override
    protected void f(brk $$0, float $$1) {
        if (this.b($$0)) {
            return;
        }
        this.v(this.ew() - $$1);
    }

    @Override
    public void s() {
        this.h.b(new agy(this.cd.j));
        this.e();
    }

    public void e() {
        super.s();
        this.cA.a((fod)null);
    }

    public void H(float $$0) {
        if (this.dd) {
            float $$1 = this.ew() - $$0;
            if ($$1 <= 0.0f) {
                this.v($$0);
                if ($$1 < 0.0f) {
                    this.am = 10;
                }
            } else {
                this.bm = $$1;
                this.am = 20;
                this.v($$0);
                this.aO = this.aP = 10;
            }
        } else {
            this.v($$0);
            this.dd = true;
        }
    }

    @Override
    public void z() {
        this.h.b(new ahl(this.fZ()));
    }

    @Override
    public boolean g() {
        return true;
    }

    @Override
    public boolean fz() {
        return !this.fZ().b && super.fz();
    }

    @Override
    public boolean br() {
        return !this.fZ().b && super.br();
    }

    protected void h() {
        this.h.b(new ahn(this, ahn.a.f, ayo.d(this.v() * 100.0f)));
    }

    public void i() {
        this.h.b(new ahn(this, ahn.a.h));
    }

    public awa j() {
        return this.cP;
    }

    public fga m() {
        return this.cQ;
    }

    public void a(czb<?> $$0) {
        if (this.cQ.d($$0)) {
            this.cQ.e($$0);
            this.h.b(new ahq($$0));
        }
    }

    @Override
    protected int G() {
        return this.cS;
    }

    public void a(int $$0) {
        this.cS = $$0;
    }

    @Override
    public void a(wz $$0, boolean $$1) {
        this.cA.aW().a($$0, $$1);
    }

    private void c(double $$0, double $$1) {
        ji[] $$7;
        jd $$2 = jd.a($$0, this.dv(), $$1);
        if (!this.c($$2)) {
            return;
        }
        double $$3 = $$0 - (double)$$2.u();
        double $$4 = $$1 - (double)$$2.w();
        ji $$5 = null;
        double $$6 = Double.MAX_VALUE;
        for (ji $$8 : $$7 = new ji[]{ji.e, ji.f, ji.c, ji.d}) {
            double $$10;
            double $$9 = $$8.o().a($$3, 0.0, $$4);
            double d2 = $$10 = $$8.f() == ji.b.a ? 1.0 - $$9 : $$9;
            if (!($$10 < $$6) || this.c($$2.a($$8))) continue;
            $$6 = $$10;
            $$5 = $$8;
        }
        if ($$5 != null) {
            exc $$11 = this.dr();
            if ($$5.o() == ji.a.a) {
                this.n(0.1 * (double)$$5.j(), $$11.d, $$11.e);
            } else {
                this.n($$11.c, $$11.d, 0.1 * (double)$$5.l());
            }
        }
    }

    private boolean c(jd $$0) {
        ewx $$1 = this.cK();
        ewx $$2 = new ewx($$0.u(), $$1.b, $$0.w(), (double)$$0.u() + 1.0, $$1.e, (double)$$0.w() + 1.0).h(1.0E-7);
        return this.dO().f(this, $$2);
    }

    public void a(float $$0, int $$1, int $$2) {
        this.cs = $$0;
        this.cr = $$1;
        this.cq = $$2;
    }

    @Override
    public void a(wz $$0) {
        this.cA.l.d().a($$0);
    }

    @Override
    public void b(byte $$0) {
        if ($$0 >= 24 && $$0 <= 28) {
            this.a($$0 - 24);
        } else {
            super.b($$0);
        }
    }

    public void b(boolean $$0) {
        this.dn = $$0;
    }

    public boolean o() {
        return this.dn;
    }

    public void x(boolean $$0) {
        this.do = $$0;
    }

    public boolean p() {
        return this.do;
    }

    @Override
    public void a(avo $$0, float $$1, float $$2) {
        this.dO().a(this.dt(), this.dv(), this.dz(), $$0, this.de(), $$1, $$2, false);
    }

    @Override
    public void a(avo $$0, avq $$1, float $$2, float $$3) {
        this.dO().a(this.dt(), this.dv(), this.dz(), $$0, $$1, $$2, $$3, false);
    }

    @Override
    public boolean db() {
        return true;
    }

    @Override
    public void c(bqq $$0) {
        cuq $$1 = this.b($$0);
        if ($$1.e() || this.fr()) {
            return;
        }
        super.c($$0);
        this.dg = true;
        this.dh = $$0;
    }

    @Override
    public boolean fr() {
        return this.dg;
    }

    @Override
    public void fx() {
        super.fx();
        this.dg = false;
    }

    @Override
    public bqq fs() {
        return Objects.requireNonNullElse(this.dh, bqq.a);
    }

    @Override
    public void a(ajw<?> $$0) {
        super.a($$0);
        if (aE.equals($$0)) {
            bqq $$2;
            boolean $$1 = ((Byte)this.ao.a(aE) & 1) > 0;
            bqq bqq2 = $$2 = ((Byte)this.ao.a(aE) & 2) > 0 ? bqq.b : bqq.a;
            if ($$1 && !this.dg) {
                this.c($$2);
            } else if (!$$1 && this.dg) {
                this.fx();
            }
        }
        if (ap.equals($$0) && this.fA() && !this.dl) {
            this.cA.aj().a((gua)new gtq(this));
        }
    }

    @Nullable
    public bty q() {
        bty $$0;
        bsr bsr2 = this.dd();
        return bsr2 instanceof bty && ($$0 = (bty)((Object)bsr2)).a() ? $$0 : null;
    }

    public float v() {
        return this.df;
    }

    @Override
    public boolean Z() {
        return this.cA.aQ();
    }

    @Override
    public void a(drs $$0, boolean $$1) {
        if ($$0 instanceof drf) {
            drf $$2 = (drf)$$0;
            this.cA.a(new fpq($$2, $$1, this.cA.aQ()));
        } else {
            this.cA.a(new fqd($$0, $$1, this.cA.aQ()));
        }
    }

    @Override
    public void a(dbx $$0) {
        this.cA.a(new fqa($$0));
    }

    @Override
    public void a(dqr $$0) {
        this.cA.a(new fpd($$0));
    }

    @Override
    public void a(drx $$0) {
        this.cA.a(new fqh($$0));
    }

    @Override
    public void a(dri $$0) {
        this.cA.a(new fpv($$0));
    }

    @Override
    public void a(cuq $$0, bqq $$1) {
        if ($$0.a(cut.tZ)) {
            this.cA.a(new foz(this, $$0, $$1));
        }
    }

    @Override
    public void b(bsr $$0) {
        this.cA.g.a($$0, lm.f);
    }

    @Override
    public void c(bsr $$0) {
        this.cA.g.a($$0, lm.r);
    }

    @Override
    public boolean bW() {
        return this.cz != null && this.cz.h;
    }

    @Override
    public boolean cb() {
        return this.cZ;
    }

    public boolean w() {
        return this.cb() || this.cf();
    }

    @Override
    public void fm() {
        super.fm();
        if (this.x()) {
            this.bo = this.cz.a;
            this.bq = this.cz.b;
            this.bn = this.cz.g;
            this.cF = this.cD;
            this.cG = this.cE;
            this.cE += (this.dG() - this.cE) * 0.5f;
            this.cD += (this.dE() - this.cD) * 0.5f;
        }
    }

    protected boolean x() {
        return this.cA.an() == this;
    }

    public void y() {
        this.b(bua.a);
        if (this.dO() != null) {
            for (double $$0 = this.dv(); $$0 > (double)this.dO().I_() && $$0 < (double)this.dO().am(); $$0 += 1.0) {
                this.a_(this.dt(), $$0, this.dz());
                if (this.dO().g(this)) break;
            }
            this.i(exc.b);
            this.u(0.0f);
        }
        this.v(this.eN());
        this.aQ = 0;
    }

    @Override
    public void m_() {
        bty $$15;
        cuq $$12;
        boolean $$8;
        if (this.cB > 0) {
            --this.cB;
        }
        if (!(this.cA.y instanceof fob)) {
            this.y(this.A() == dlr.a.a);
            this.M();
        }
        boolean $$0 = this.cz.g;
        boolean $$1 = this.cz.h;
        boolean $$2 = this.L();
        cmu $$3 = this.fZ();
        this.cZ = !$$3.b && !this.cd() && !this.bS() && this.h(bua.f) && (this.bW() || !this.fH() && !this.h(bua.a));
        float $$4 = (float)this.g(buw.z);
        this.cz.a(this.w(), $$4);
        this.cA.ax().a(this.cz);
        if (this.fr() && !this.bS()) {
            this.cz.a *= 0.2f;
            this.cz.b *= 0.2f;
            this.cB = 0;
        }
        boolean $$5 = false;
        if (this.dk > 0) {
            --this.dk;
            $$5 = true;
            this.cz.g = true;
        }
        if (!this.ag) {
            this.c(this.dt() - (double)this.dj() * 0.35, this.dz() + (double)this.dj() * 0.35);
            this.c(this.dt() - (double)this.dj() * 0.35, this.dz() - (double)this.dj() * 0.35);
            this.c(this.dt() + (double)this.dj() * 0.35, this.dz() - (double)this.dj() * 0.35);
            this.c(this.dt() + (double)this.dj() * 0.35, this.dz() + (double)this.dj() * 0.35);
        }
        if ($$1) {
            this.cB = 0;
        }
        boolean $$6 = this.J();
        boolean $$7 = this.bS() ? this.dc().aF() : this.aF();
        boolean bl2 = $$8 = !$$1 && !$$2;
        if (($$7 || this.bk()) && $$8 && $$6) {
            if (this.cB > 0 || this.cA.m.C.e()) {
                this.h(true);
            } else {
                this.cB = 7;
            }
        }
        if ((!this.bf() || this.bk()) && $$6 && this.cA.m.C.e()) {
            this.h(true);
        }
        if (this.cc()) {
            boolean $$10;
            boolean $$9 = !this.cz.b() || !this.N();
            boolean bl3 = $$10 = $$9 || this.Q && !this.T || this.bf() && !this.bk();
            if (this.cd()) {
                if (!this.aF() && !this.cz.h && $$9 || !this.bf()) {
                    this.h(false);
                }
            } else if ($$10) {
                this.h(false);
            }
        }
        boolean $$11 = false;
        if ($$3.c) {
            if (this.cA.q.h()) {
                if (!$$3.b) {
                    $$3.b = true;
                    $$11 = true;
                    this.z();
                }
            } else if (!$$0 && this.cz.g && !$$5) {
                if (this.cf == 0) {
                    this.cf = 7;
                } else if (!this.cd()) {
                    boolean bl4 = $$3.b = !$$3.b;
                    if ($$3.b && this.aF()) {
                        this.ff();
                    }
                    $$11 = true;
                    this.z();
                    this.cf = 0;
                }
            }
        }
        if (this.cz.g && !$$11 && !$$0 && !$$3.b && !this.bS() && !this.p_() && ($$12 = this.a(bsy.e)).a(cut.nT) && ctm.i($$12) && this.gd()) {
            this.h.b(new ahn(this, ahn.a.i));
        }
        this.dl = this.fA();
        if (this.bf() && this.cz.h && this.ec()) {
            this.fg();
        }
        if (((bsr)this).a(awk.a)) {
            int $$13 = this.R_() ? 10 : 1;
            this.dm = ayo.a(this.dm + $$13, 0, 600);
        } else if (this.dm > 0) {
            ((bsr)this).a(awk.a);
            this.dm = ayo.a(this.dm - 10, 0, 600);
        }
        if ($$3.b && this.x()) {
            int $$14 = 0;
            if (this.cz.h) {
                --$$14;
            }
            if (this.cz.g) {
                ++$$14;
            }
            if ($$14 != 0) {
                this.i(this.dr().b(0.0, (float)$$14 * $$3.a() * 3.0f, 0.0));
            }
        }
        if (($$15 = this.q()) != null && $$15.c() == 0) {
            if (this.de < 0) {
                ++this.de;
                if (this.de == 0) {
                    this.df = 0.0f;
                }
            }
            if ($$0 && !this.cz.g) {
                this.de = -10;
                $$15.b(ayo.d(this.v() * 100.0f));
                this.h();
            } else if (!$$0 && this.cz.g) {
                this.de = 0;
                this.df = 0.0f;
            } else if ($$0) {
                ++this.de;
                this.df = this.de < 10 ? (float)this.de * 0.1f : 0.8f + 2.0f / (float)(this.de - 9) * 0.1f;
            }
        } else {
            this.df = 0.0f;
        }
        super.m_();
        if (this.aF() && $$3.b && !this.cA.q.h()) {
            $$3.b = false;
            this.z();
        }
    }

    public dlr.a A() {
        return this.aw == null ? dlr.a.b : this.aw.a();
    }

    @Override
    protected void ed() {
        ++this.aQ;
        if (this.aQ == 20) {
            this.a(bsr.c.a);
        }
    }

    private void y(boolean $$0) {
        this.cI = this.cH;
        float $$1 = 0.0f;
        if ($$0 && this.aw != null && this.aw.e()) {
            if (!(this.cA.y == null || this.cA.y.k() || this.cA.y instanceof fnh || this.cA.y instanceof fog)) {
                if (this.cA.y instanceof fot) {
                    this.s();
                }
                this.cA.a((fod)null);
            }
            if (this.cH == 0.0f) {
                this.cA.aj().a(gtv.b(avp.uJ, this.ah.i() * 0.4f + 0.8f, 0.25f));
            }
            $$1 = 0.0125f;
            this.aw.a(false);
        } else if (this.b(bsb.i) && !this.c(bsb.i).a(60)) {
            $$1 = 0.006666667f;
        } else if (this.cH > 0.0f) {
            $$1 = -0.05f;
        }
        this.cH = ayo.a(this.cH + $$1, 0.0f, 1.0f);
    }

    @Override
    public void u() {
        super.u();
        this.di = false;
        bsr bsr2 = this.dd();
        if (bsr2 instanceof cov) {
            cov $$0 = (cov)bsr2;
            $$0.a(this.cz.e, this.cz.f, this.cz.c, this.cz.d);
            this.di |= this.cz.e || this.cz.f || this.cz.c || this.cz.d;
        }
    }

    public boolean B() {
        return this.di;
    }

    @Override
    @Nullable
    public brz d(jm<brx> $$0) {
        if ($$0.a(bsb.i)) {
            this.cI = 0.0f;
            this.cH = 0.0f;
        }
        return super.d($$0);
    }

    @Override
    public void a(bts $$0, exc $$1) {
        double $$2 = this.dt();
        double $$3 = this.dz();
        super.a($$0, $$1);
        this.g((float)(this.dt() - $$2), (float)(this.dz() - $$3));
    }

    public boolean C() {
        return this.dj;
    }

    protected void g(float $$02, float $$1) {
        if (!this.H()) {
            return;
        }
        exc $$2 = this.dm();
        exc $$3 = $$2.b($$02, 0.0, $$1);
        exc $$4 = new exc($$02, 0.0, $$1);
        float $$5 = this.fj();
        float $$6 = (float)$$4.g();
        if ($$6 <= 0.001f) {
            exb $$7 = this.cz.a();
            float $$8 = $$5 * $$7.i;
            float $$9 = $$5 * $$7.j;
            float $$10 = ayo.a(this.dE() * ((float)Math.PI / 180));
            float $$11 = ayo.b(this.dE() * ((float)Math.PI / 180));
            $$4 = new exc($$8 * $$11 - $$9 * $$10, $$4.d, $$9 * $$11 + $$8 * $$10);
            $$6 = (float)$$4.g();
            if ($$6 <= 0.001f) {
                return;
            }
        }
        float $$12 = ayo.i($$6);
        exc $$13 = $$4.a((double)$$12);
        exc $$14 = this.bO();
        float $$15 = (float)($$14.c * $$13.c + $$14.e * $$13.e);
        if ($$15 < -0.15f) {
            return;
        }
        exh $$16 = exh.a(this);
        jd $$17 = jd.a(this.dt(), this.cK().e, this.dz());
        dtc $$18 = this.dO().a_($$17);
        if (!$$18.b((dcc)this.dO(), $$17, $$16).c()) {
            return;
        }
        $$17 = $$17.d();
        dtc $$19 = this.dO().a_($$17);
        if (!$$19.b((dcc)this.dO(), $$17, $$16).c()) {
            return;
        }
        float $$20 = 7.0f;
        float $$21 = 1.2f;
        if (this.b(bsb.h)) {
            $$21 += (float)(this.c(bsb.h).e() + 1) * 0.75f;
        }
        float $$22 = Math.max($$5 * 7.0f, 1.0f / $$12);
        exc $$23 = $$2;
        exc $$24 = $$3.e($$13.a((double)$$22));
        float $$25 = this.dj();
        float $$26 = this.dk();
        ewx $$27 = new ewx($$23, $$24.b(0.0, $$26, 0.0)).c($$25, 0.0, $$25);
        $$23 = $$23.b(0.0, 0.51f, 0.0);
        $$24 = $$24.b(0.0, 0.51f, 0.0);
        exc $$28 = $$13.c(new exc(0.0, 1.0, 0.0));
        exc $$29 = $$28.a((double)($$25 * 0.5f));
        exc $$30 = $$23.d($$29);
        exc $$31 = $$24.d($$29);
        exc $$32 = $$23.e($$29);
        exc $$33 = $$24.e($$29);
        Iterable<exv> $$34 = this.dO().d(this, $$27);
        Iterator $$35 = StreamSupport.stream($$34.spliterator(), false).flatMap($$0 -> $$0.e().stream()).iterator();
        float $$36 = Float.MIN_VALUE;
        while ($$35.hasNext()) {
            ewx $$37 = (ewx)$$35.next();
            if (!$$37.a($$30, $$31) && !$$37.a($$32, $$33)) continue;
            $$36 = (float)$$37.e;
            exc $$38 = $$37.f();
            jd $$39 = jd.a($$38);
            int $$40 = 1;
            while ((float)$$40 < $$21) {
                jd $$41 = $$39.b($$40);
                dtc $$42 = this.dO().a_($$41);
                exv $$43 = $$42.b((dcc)this.dO(), $$41, $$16);
                if (!$$43.c() && (double)($$36 = (float)$$43.c(ji.a.b) + (float)$$41.v()) - this.dv() > (double)$$21) {
                    return;
                }
                if ($$40 > 1) {
                    $$17 = $$17.d();
                    dtc $$44 = this.dO().a_($$17);
                    if (!$$44.b((dcc)this.dO(), $$17, $$16).c()) {
                        return;
                    }
                }
                ++$$40;
            }
            break block0;
        }
        if ($$36 == Float.MIN_VALUE) {
            return;
        }
        float $$45 = (float)((double)$$36 - this.dv());
        if ($$45 <= 0.5f || $$45 > $$21) {
            return;
        }
        this.dk = 1;
    }

    @Override
    protected boolean d(exc $$0) {
        float $$1 = this.dE() * ((float)Math.PI / 180);
        double $$2 = ayo.a($$1);
        double $$3 = ayo.b($$1);
        double $$4 = (double)this.bo * $$3 - (double)this.bq * $$2;
        double $$5 = (double)this.bq * $$3 + (double)this.bo * $$2;
        double $$6 = ayo.k($$4) + ayo.k($$5);
        double $$7 = ayo.k($$0.c) + ayo.k($$0.e);
        if ($$6 < (double)1.0E-5f || $$7 < (double)1.0E-5f) {
            return false;
        }
        double $$8 = $$4 * $$0.c + $$5 * $$0.e;
        double $$9 = Math.acos($$8 / Math.sqrt($$6 * $$7));
        return $$9 < 0.13962633907794952;
    }

    private boolean H() {
        return this.C() && this.dk <= 0 && this.aF() && !this.fP() && !this.bS() && this.I() && (double)this.aN() >= 1.0;
    }

    private boolean I() {
        exb $$0 = this.cz.a();
        return $$0.i != 0.0f || $$0.j != 0.0f;
    }

    private boolean J() {
        return !this.cc() && this.L() && this.N() && !this.fr() && !this.b(bsb.o) && (!this.bS() || this.d(this.dc())) && !this.fA();
    }

    private boolean d(bsr $$0) {
        return $$0.dH() && $$0.da();
    }

    private boolean L() {
        double $$0 = 0.8;
        return this.bk() ? this.cz.b() : (double)this.cz.b >= 0.8;
    }

    private boolean N() {
        return this.bS() || (float)this.gi().a() > 6.0f || this.fZ().c;
    }

    public float D() {
        if (!((bsr)this).a(awk.a)) {
            return 0.0f;
        }
        float $$0 = 600.0f;
        float $$1 = 100.0f;
        if ((float)this.dm >= 600.0f) {
            return 1.0f;
        }
        float $$2 = ayo.a((float)this.dm / 100.0f, 0.0f, 1.0f);
        float $$3 = (float)this.dm < 100.0f ? 0.0f : ayo.a(((float)this.dm - 100.0f) / 500.0f, 0.0f, 1.0f);
        return $$2 * 0.6f + $$3 * 0.39999998f;
    }

    public void a(dct $$0) {
        if ($$0 == dct.d) {
            this.i(this.dr().a(ji.a.b, 0.0));
        }
    }

    @Override
    public boolean bk() {
        return this.cp;
    }

    @Override
    protected boolean fQ() {
        boolean $$0 = this.cp;
        boolean $$1 = super.fQ();
        if (this.R_()) {
            return this.cp;
        }
        if (!$$0 && $$1) {
            this.dO().a(this.dt(), this.dv(), this.dz(), avp.x, avq.i, 1.0f, 1.0f, false);
            this.cA.aj().a((gua)new gud.b(this));
        }
        if ($$0 && !$$1) {
            this.dO().a(this.dt(), this.dv(), this.dz(), avp.y, avq.i, 1.0f, 1.0f, false);
        }
        return this.cp;
    }

    @Override
    public exc s(float $$0) {
        if (this.cA.m.aB().a()) {
            float $$1 = ayo.i($$0 * 0.5f, this.dE(), this.O) * ((float)Math.PI / 180);
            float $$2 = ayo.i($$0 * 0.5f, this.dG(), this.P) * ((float)Math.PI / 180);
            double $$3 = this.fq() == btg.b ? -1.0 : 1.0;
            exc $$4 = new exc(0.39 * $$3, -0.6, 0.3);
            return $$4.a(-$$2).b(-$$1).e(this.k($$0));
        }
        return super.s($$0);
    }

    @Override
    public void a(cuq $$0, cuq $$1, cqd $$2) {
        this.cA.ax().a($$0, $$1, $$2);
    }

    @Override
    public float dF() {
        return this.dE();
    }
}

