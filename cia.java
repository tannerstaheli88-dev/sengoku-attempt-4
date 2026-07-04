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
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class cia
extends btp
implements cjv {
    private static final Logger ch = LogUtils.getLogger();
    public static final ajw<Integer> b = aka.a(cia.class, ajy.b);
    private static final cef ci = cef.a().a(64.0);
    private static final int cj = 200;
    private static final int ck = 400;
    private static final float cl = 0.25f;
    private static final String cm = "DragonDeathTime";
    private static final String cn = "DragonPhase";
    public final double[][] c = new double[64][3];
    public int d = -1;
    private final chy[] co;
    public final chy e;
    private final chy cp;
    private final chy cq;
    private final chy cr;
    private final chy cs;
    private final chy ct;
    private final chy cu;
    private final chy cv;
    public float cb;
    public float cc;
    public boolean cd;
    public int ce;
    public float cf;
    @Nullable
    public chz cg;
    @Nullable
    private dxb cw;
    private jd cx = jd.c;
    private final cir cy;
    private int cz = 100;
    private float cA;
    private final epq[] cB = new epq[24];
    private final int[] cD = new int[24];
    private final epo cE = new epo();

    public cia(bsx<? extends cia> $$0, dcw $$1) {
        super((bsx<? extends btp>)bsx.F, $$1);
        this.e = new chy(this, "head", 1.0f, 1.0f);
        this.cp = new chy(this, "neck", 3.0f, 3.0f);
        this.cq = new chy(this, "body", 5.0f, 3.0f);
        this.cr = new chy(this, "tail", 2.0f, 2.0f);
        this.cs = new chy(this, "tail", 2.0f, 2.0f);
        this.ct = new chy(this, "tail", 2.0f, 2.0f);
        this.cu = new chy(this, "wing", 4.0f, 2.0f);
        this.cv = new chy(this, "wing", 4.0f, 2.0f);
        this.co = new chy[]{this.e, this.cp, this.cq, this.cr, this.cs, this.ct, this.cu, this.cv};
        this.v(this.eN());
        this.ag = true;
        this.au = true;
        this.cy = new cir(this);
    }

    public void a(dxb $$0) {
        this.cw = $$0;
    }

    public void c(jd $$0) {
        this.cx = $$0;
    }

    public jd s() {
        return this.cx;
    }

    public static buv.a t() {
        return btp.C().a(buw.s, 200.0);
    }

    @Override
    public boolean aW() {
        float $$0 = ayo.b(this.cc * ((float)Math.PI * 2));
        float $$1 = ayo.b(this.cb * ((float)Math.PI * 2));
        return $$1 <= -0.3f && $$0 >= -0.3f;
    }

    @Override
    public void aV() {
        if (this.dO().B && !this.aX()) {
            this.dO().a(this.dt(), this.dv(), this.dz(), avp.id, this.de(), 5.0f, 0.8f + this.ah.i() * 0.3f, false);
        }
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(b, ciq.k.b());
    }

    public double[] a(int $$0, float $$1) {
        if (this.ex()) {
            $$1 = 0.0f;
        }
        $$1 = 1.0f - $$1;
        int $$2 = this.d - $$0 & 0x3F;
        int $$3 = this.d - $$0 - 1 & 0x3F;
        double[] $$4 = new double[3];
        double $$5 = this.c[$$2][0];
        double $$6 = ayo.d(this.c[$$3][0] - $$5);
        $$4[0] = $$5 + $$6 * (double)$$1;
        $$5 = this.c[$$2][1];
        $$6 = this.c[$$3][1] - $$5;
        $$4[1] = $$5 + $$6 * (double)$$1;
        $$4[2] = ayo.d((double)$$1, this.c[$$2][2], this.c[$$3][2]);
        return $$4;
    }

    @Override
    public void m_() {
        aqu $$0;
        dxb $$1;
        dcw dcw2;
        this.aJ();
        if (this.dO().B) {
            this.v(this.ew());
            if (!this.aX() && !this.cy.a().a() && --this.cz < 0) {
                this.dO().a(this.dt(), this.dv(), this.dz(), avp.ie, this.de(), 2.5f, 0.8f + this.ah.i() * 0.3f, false);
                this.cz = 200 + this.ah.a(200);
            }
        }
        if (this.cw == null && (dcw2 = this.dO()) instanceof aqu && ($$1 = ($$0 = (aqu)dcw2).D()) != null && this.cz().equals($$1.i())) {
            this.cw = $$1;
        }
        this.cb = this.cc;
        if (this.ex()) {
            float $$2 = (this.ah.i() - 0.5f) * 8.0f;
            float $$3 = (this.ah.i() - 0.5f) * 4.0f;
            float $$4 = (this.ah.i() - 0.5f) * 8.0f;
            this.dO().a(lm.w, this.dt() + (double)$$2, this.dv() + 2.0 + (double)$$3, this.dz() + (double)$$4, 0.0, 0.0, 0.0);
            return;
        }
        this.gk();
        exc $$5 = this.dr();
        float $$6 = 0.2f / ((float)$$5.h() * 10.0f + 1.0f);
        this.cc = this.cy.a().a() ? (this.cc += 0.1f) : (this.cd ? (this.cc += $$6 * 0.5f) : (this.cc += ($$6 *= (float)Math.pow(2.0, $$5.d))));
        this.t(ayo.g(this.dE()));
        if (this.fZ()) {
            this.cc = 0.5f;
            return;
        }
        if (this.d < 0) {
            for (int $$7 = 0; $$7 < this.c.length; ++$$7) {
                this.c[$$7][0] = this.dE();
                this.c[$$7][1] = this.dv();
            }
        }
        if (++this.d == this.c.length) {
            this.d = 0;
        }
        this.c[this.d][0] = this.dE();
        this.c[this.d][1] = this.dv();
        if (this.dO().B) {
            if (this.br > 0) {
                this.a(this.br, this.bs, this.bt, this.bu, this.bv, this.bw);
                --this.br;
            }
            this.cy.a().b();
        } else {
            exc $$9;
            cik $$8 = this.cy.a();
            $$8.c();
            if (this.cy.a() != $$8) {
                $$8 = this.cy.a();
                $$8.c();
            }
            if (($$9 = $$8.g()) != null) {
                double $$10 = $$9.c - this.dt();
                double $$11 = $$9.d - this.dv();
                double $$12 = $$9.e - this.dz();
                double $$13 = $$10 * $$10 + $$11 * $$11 + $$12 * $$12;
                float $$14 = $$8.f();
                double $$15 = Math.sqrt($$10 * $$10 + $$12 * $$12);
                if ($$15 > 0.0) {
                    $$11 = ayo.a($$11 / $$15, (double)(-$$14), (double)$$14);
                }
                this.i(this.dr().b(0.0, $$11 * 0.01, 0.0));
                this.t(ayo.g(this.dE()));
                exc $$16 = $$9.a(this.dt(), this.dv(), this.dz()).d();
                exc $$17 = new exc(ayo.a(this.dE() * ((float)Math.PI / 180)), this.dr().d, -ayo.b(this.dE() * ((float)Math.PI / 180))).d();
                float $$18 = Math.max(((float)$$17.b($$16) + 0.5f) / 1.5f, 0.0f);
                if (Math.abs($$10) > (double)1.0E-5f || Math.abs($$12) > (double)1.0E-5f) {
                    float $$19 = ayo.a(ayo.g(180.0f - (float)ayo.d($$10, $$12) * 57.295776f - this.dE()), -50.0f, 50.0f);
                    this.cf *= 0.8f;
                    this.cf += $$19 * $$8.h();
                    this.t(this.dE() + this.cf * 0.1f);
                }
                float $$20 = (float)(2.0 / ($$13 + 1.0));
                float $$21 = 0.06f;
                this.a(0.06f * ($$18 * $$20 + (1.0f - $$20)), new exc(0.0, 0.0, -1.0));
                if (this.cd) {
                    this.a(bts.a, this.dr().a((double)0.8f));
                } else {
                    this.a(bts.a, this.dr());
                }
                exc $$22 = this.dr().d();
                double $$23 = 0.8 + 0.15 * ($$22.b($$17) + 1.0) / 2.0;
                this.i(this.dr().d($$23, 0.91f, $$23));
            }
        }
        this.aY = this.dE();
        exc[] $$24 = new exc[this.co.length];
        for (int $$25 = 0; $$25 < this.co.length; ++$$25) {
            $$24[$$25] = new exc(this.co[$$25].dt(), this.co[$$25].dv(), this.co[$$25].dz());
        }
        float $$26 = (float)(this.a(5, 1.0f)[1] - this.a(10, 1.0f)[1]) * 10.0f * ((float)Math.PI / 180);
        float $$27 = ayo.b($$26);
        float $$28 = ayo.a($$26);
        float $$29 = this.dE() * ((float)Math.PI / 180);
        float $$30 = ayo.a($$29);
        float $$31 = ayo.b($$29);
        this.a(this.cq, (double)($$30 * 0.5f), 0.0, (double)(-$$31 * 0.5f));
        this.a(this.cu, (double)($$31 * 4.5f), 2.0, (double)($$30 * 4.5f));
        this.a(this.cv, (double)($$31 * -4.5f), 2.0, (double)($$30 * -4.5f));
        dcw $$13 = this.dO();
        if ($$13 instanceof aqu) {
            aqu $$32 = (aqu)$$13;
            if (this.aO == 0) {
                this.a($$32, $$32.a((bsr)this, this.cu.cK().c(4.0, 2.0, 4.0).d(0.0, -2.0, 0.0), bsw.e));
                this.a($$32, $$32.a((bsr)this, this.cv.cK().c(4.0, 2.0, 4.0).d(0.0, -2.0, 0.0), bsw.e));
                this.b($$32.a((bsr)this, this.e.cK().g(1.0), bsw.e));
                this.b($$32.a((bsr)this, this.cp.cK().g(1.0), bsw.e));
            }
        }
        float $$33 = ayo.a(this.dE() * ((float)Math.PI / 180) - this.cf * 0.01f);
        float $$34 = ayo.b(this.dE() * ((float)Math.PI / 180) - this.cf * 0.01f);
        float $$35 = this.gj();
        this.a(this.e, (double)($$33 * 6.5f * $$27), (double)($$35 + $$28 * 6.5f), (double)(-$$34 * 6.5f * $$27));
        this.a(this.cp, (double)($$33 * 5.5f * $$27), (double)($$35 + $$28 * 5.5f), (double)(-$$34 * 5.5f * $$27));
        double[] $$36 = this.a(5, 1.0f);
        for (int $$37 = 0; $$37 < 3; ++$$37) {
            chy $$38 = null;
            if ($$37 == 0) {
                $$38 = this.cr;
            }
            if ($$37 == 1) {
                $$38 = this.cs;
            }
            if ($$37 == 2) {
                $$38 = this.ct;
            }
            double[] $$39 = this.a(12 + $$37 * 2, 1.0f);
            float $$40 = this.dE() * ((float)Math.PI / 180) + this.i($$39[0] - $$36[0]) * ((float)Math.PI / 180);
            float $$41 = ayo.a($$40);
            float $$42 = ayo.b($$40);
            float $$43 = 1.5f;
            float $$44 = (float)($$37 + 1) * 2.0f;
            this.a($$38, (double)(-($$30 * 1.5f + $$41 * $$44) * $$27), $$39[1] - $$36[1] - (double)(($$44 + 1.5f) * $$28) + 1.5, (double)(($$31 * 1.5f + $$42 * $$44) * $$27));
        }
        if (!this.dO().B) {
            this.cd = this.b(this.e.cK()) | this.b(this.cp.cK()) | this.b(this.cq.cK());
            if (this.cw != null) {
                this.cw.b(this);
            }
        }
        for (int $$45 = 0; $$45 < this.co.length; ++$$45) {
            this.co[$$45].L = $$24[$$45].c;
            this.co[$$45].M = $$24[$$45].d;
            this.co[$$45].N = $$24[$$45].e;
            this.co[$$45].ad = $$24[$$45].c;
            this.co[$$45].ae = $$24[$$45].d;
            this.co[$$45].af = $$24[$$45].e;
        }
    }

    private void a(chy $$0, double $$1, double $$2, double $$3) {
        $$0.a_(this.dt() + $$1, this.dv() + $$2, this.dz() + $$3);
    }

    private float gj() {
        if (this.cy.a().a()) {
            return -1.0f;
        }
        double[] $$0 = this.a(5, 1.0f);
        double[] $$1 = this.a(0, 1.0f);
        return (float)($$0[1] - $$1[1]);
    }

    private void gk() {
        if (this.cg != null) {
            if (this.cg.dJ()) {
                this.cg = null;
            } else if (this.ai % 10 == 0 && this.ew() < this.eN()) {
                this.v(this.ew() + 1.0f);
            }
        }
        if (this.ah.a(10) == 0) {
            List<chz> $$0 = this.dO().a(chz.class, this.cK().g(32.0));
            chz $$1 = null;
            double $$2 = Double.MAX_VALUE;
            for (chz $$3 : $$0) {
                double $$4 = $$3.g(this);
                if (!($$4 < $$2)) continue;
                $$2 = $$4;
                $$1 = $$3;
            }
            this.cg = $$1;
        }
    }

    private void a(aqu $$0, List<bsr> $$1) {
        double $$2 = (this.cq.cK().a + this.cq.cK().d) / 2.0;
        double $$3 = (this.cq.cK().c + this.cq.cK().f) / 2.0;
        for (bsr $$4 : $$1) {
            if (!($$4 instanceof btn)) continue;
            btn $$5 = (btn)$$4;
            double $$6 = $$4.dt() - $$2;
            double $$7 = $$4.dz() - $$3;
            double $$8 = Math.max($$6 * $$6 + $$7 * $$7, 0.1);
            $$4.j($$6 / $$8 * 4.0, 0.2f, $$7 / $$8 * 4.0);
            if (this.cy.a().a() || $$5.ej() >= $$4.ai - 2) continue;
            brk $$9 = this.dP().b(this);
            $$4.a($$9, 5.0f);
            dae.a($$0, $$4, $$9);
        }
    }

    private void b(List<bsr> $$0) {
        for (bsr $$1 : $$0) {
            if (!($$1 instanceof btn)) continue;
            brk $$2 = this.dP().b(this);
            $$1.a($$2, 10.0f);
            dcw dcw2 = this.dO();
            if (!(dcw2 instanceof aqu)) continue;
            aqu $$3 = (aqu)dcw2;
            dae.a($$3, $$1, $$2);
        }
    }

    private float i(double $$0) {
        return (float)ayo.d($$0);
    }

    private boolean b(ewx $$0) {
        int $$1 = ayo.a($$0.a);
        int $$2 = ayo.a($$0.b);
        int $$3 = ayo.a($$0.c);
        int $$4 = ayo.a($$0.d);
        int $$5 = ayo.a($$0.e);
        int $$6 = ayo.a($$0.f);
        boolean $$7 = false;
        boolean $$8 = false;
        for (int $$9 = $$1; $$9 <= $$4; ++$$9) {
            for (int $$10 = $$2; $$10 <= $$5; ++$$10) {
                for (int $$11 = $$3; $$11 <= $$6; ++$$11) {
                    jd $$12 = new jd($$9, $$10, $$11);
                    dtc $$13 = this.dO().a_($$12);
                    if ($$13.i() || $$13.a(awe.aE)) continue;
                    if (!this.dO().ab().b(dcs.c) || $$13.a(awe.aD)) {
                        $$7 = true;
                        continue;
                    }
                    $$8 = this.dO().a($$12, false) || $$8;
                }
            }
        }
        if ($$8) {
            jd $$14 = new jd($$1 + this.ah.a($$4 - $$1 + 1), $$2 + this.ah.a($$5 - $$2 + 1), $$3 + this.ah.a($$6 - $$3 + 1));
            this.dO().c(2008, $$14, 0);
        }
        return $$7;
    }

    public boolean a(chy $$0, brk $$1, float $$2) {
        if (this.cy.a().i() == ciq.j) {
            return false;
        }
        $$2 = this.cy.a().a($$1, $$2);
        if ($$0 != this.e) {
            $$2 = $$2 / 4.0f + Math.min($$2, 1.0f);
        }
        if ($$2 < 0.01f) {
            return false;
        }
        if ($$1.d() instanceof cmx || $$1.a(awg.y)) {
            float $$3 = this.ew();
            this.g($$1, $$2);
            if (this.ex() && !this.cy.a().a()) {
                this.v(1.0f);
                this.cy.a(ciq.j);
            }
            if (this.cy.a().a()) {
                this.cA = this.cA + $$3 - this.ew();
                if (this.cA > 0.25f * this.eN()) {
                    this.cA = 0.0f;
                    this.cy.a(ciq.e);
                }
            }
        }
        return true;
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        if (!this.dO().B) {
            return this.a(this.cq, $$0, $$1);
        }
        return false;
    }

    protected boolean g(brk $$0, float $$1) {
        return super.a($$0, $$1);
    }

    @Override
    public void ap() {
        this.a(bsr.c.a);
        ((bsr)this).a(dxz.p);
        if (this.cw != null) {
            this.cw.b(this);
            this.cw.a(this);
        }
    }

    @Override
    protected void ed() {
        if (this.cw != null) {
            this.cw.b(this);
        }
        ++this.ce;
        if (this.ce >= 180 && this.ce <= 200) {
            float $$0 = (this.ah.i() - 0.5f) * 8.0f;
            float $$1 = (this.ah.i() - 0.5f) * 4.0f;
            float $$2 = (this.ah.i() - 0.5f) * 8.0f;
            this.dO().a(lm.v, this.dt() + (double)$$0, this.dv() + 2.0 + (double)$$1, this.dz() + (double)$$2, 0.0, 0.0, 0.0);
        }
        boolean $$3 = this.dO().ab().b(dcs.f);
        int $$4 = 500;
        if (this.cw != null && !this.cw.f()) {
            $$4 = 12000;
        }
        if (this.dO() instanceof aqu) {
            if (this.ce > 150 && this.ce % 5 == 0 && $$3) {
                btc.a((aqu)this.dO(), this.dm(), ayo.d((float)$$4 * 0.08f));
            }
            if (this.ce == 1 && !this.aX()) {
                this.dO().b(1028, this.do(), 0);
            }
        }
        this.a(bts.a, new exc(0.0, 0.1f, 0.0));
        if (this.ce == 200 && this.dO() instanceof aqu) {
            if ($$3) {
                btc.a((aqu)this.dO(), this.dm(), ayo.d((float)$$4 * 0.2f));
            }
            if (this.cw != null) {
                this.cw.a(this);
            }
            this.a(bsr.c.a);
            ((bsr)this).a(dxz.p);
        }
    }

    public int x() {
        if (this.cB[0] == null) {
            for (int $$0 = 0; $$0 < 24; ++$$0) {
                int $$8;
                int $$7;
                int $$1 = 5;
                int $$2 = $$0;
                if ($$0 < 12) {
                    int $$3 = ayo.d(60.0f * ayo.b(2.0f * ((float)(-Math.PI) + 0.2617994f * (float)$$2)));
                    int $$4 = ayo.d(60.0f * ayo.a(2.0f * ((float)(-Math.PI) + 0.2617994f * (float)$$2)));
                } else if ($$0 < 20) {
                    int $$5 = ayo.d(40.0f * ayo.b(2.0f * ((float)(-Math.PI) + 0.3926991f * (float)($$2 -= 12))));
                    int $$6 = ayo.d(40.0f * ayo.a(2.0f * ((float)(-Math.PI) + 0.3926991f * (float)$$2)));
                    $$1 += 10;
                } else {
                    $$7 = ayo.d(20.0f * ayo.b(2.0f * ((float)(-Math.PI) + 0.7853982f * (float)($$2 -= 20))));
                    $$8 = ayo.d(20.0f * ayo.a(2.0f * ((float)(-Math.PI) + 0.7853982f * (float)$$2)));
                }
                int $$9 = Math.max(this.dO().z_() + 10, this.dO().a(dyy.a.f, new jd($$7, 0, $$8)).v() + $$1);
                this.cB[$$0] = new epq($$7, $$9, $$8);
            }
            this.cD[0] = 6146;
            this.cD[1] = 8197;
            this.cD[2] = 8202;
            this.cD[3] = 16404;
            this.cD[4] = 32808;
            this.cD[5] = 32848;
            this.cD[6] = 65696;
            this.cD[7] = 131392;
            this.cD[8] = 131712;
            this.cD[9] = 263424;
            this.cD[10] = 526848;
            this.cD[11] = 525313;
            this.cD[12] = 1581057;
            this.cD[13] = 3166214;
            this.cD[14] = 2138120;
            this.cD[15] = 6373424;
            this.cD[16] = 4358208;
            this.cD[17] = 12910976;
            this.cD[18] = 9044480;
            this.cD[19] = 9706496;
            this.cD[20] = 15216640;
            this.cD[21] = 0xD0E000;
            this.cD[22] = 11763712;
            this.cD[23] = 0x7E0000;
        }
        return this.q(this.dt(), this.dv(), this.dz());
    }

    public int q(double $$0, double $$1, double $$2) {
        float $$3 = 10000.0f;
        int $$4 = 0;
        epq $$5 = new epq(ayo.a($$0), ayo.a($$1), ayo.a($$2));
        int $$6 = 0;
        if (this.cw == null || this.cw.e() == 0) {
            $$6 = 12;
        }
        for (int $$7 = $$6; $$7 < 24; ++$$7) {
            float $$8;
            if (this.cB[$$7] == null || !(($$8 = this.cB[$$7].c($$5)) < $$3)) continue;
            $$3 = $$8;
            $$4 = $$7;
        }
        return $$4;
    }

    @Nullable
    public eps a(int $$0, int $$1, @Nullable epq $$2) {
        for (int $$3 = 0; $$3 < 24; ++$$3) {
            epq $$4 = this.cB[$$3];
            $$4.i = false;
            $$4.g = 0.0f;
            $$4.e = 0.0f;
            $$4.f = 0.0f;
            $$4.h = null;
            $$4.d = -1;
        }
        epq $$5 = this.cB[$$0];
        epq $$6 = this.cB[$$1];
        $$5.e = 0.0f;
        $$5.g = $$5.f = $$5.a($$6);
        this.cE.a();
        this.cE.a($$5);
        epq $$7 = $$5;
        int $$8 = 0;
        if (this.cw == null || this.cw.e() == 0) {
            $$8 = 12;
        }
        while (!this.cE.e()) {
            epq $$9 = this.cE.c();
            if ($$9.equals($$6)) {
                if ($$2 != null) {
                    $$2.h = $$6;
                    $$6 = $$2;
                }
                return this.a($$5, $$6);
            }
            if ($$9.a($$6) < $$7.a($$6)) {
                $$7 = $$9;
            }
            $$9.i = true;
            int $$10 = 0;
            for (int $$11 = 0; $$11 < 24; ++$$11) {
                if (this.cB[$$11] != $$9) continue;
                $$10 = $$11;
                break;
            }
            for (int $$12 = $$8; $$12 < 24; ++$$12) {
                if ((this.cD[$$10] & 1 << $$12) <= 0) continue;
                epq $$13 = this.cB[$$12];
                if ($$13.i) continue;
                float $$14 = $$9.e + $$9.a($$13);
                if ($$13.c() && !($$14 < $$13.e)) continue;
                $$13.h = $$9;
                $$13.e = $$14;
                $$13.f = $$13.a($$6);
                if ($$13.c()) {
                    this.cE.a($$13, $$13.e + $$13.f);
                    continue;
                }
                $$13.g = $$13.e + $$13.f;
                this.cE.a($$13);
            }
        }
        if ($$7 == $$5) {
            return null;
        }
        ch.debug("Failed to find path from {} to {}", (Object)$$0, (Object)$$1);
        if ($$2 != null) {
            $$2.h = $$7;
            $$7 = $$2;
        }
        return this.a($$5, $$7);
    }

    private eps a(epq $$0, epq $$1) {
        ArrayList $$2 = Lists.newArrayList();
        epq $$3 = $$1;
        $$2.add(0, $$3);
        while ($$3.h != null) {
            $$3 = $$3.h;
            $$2.add(0, $$3);
        }
        return new eps($$2, new jd($$1.a, $$1.b, $$1.c), true);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a(cn, this.cy.a().i().b());
        $$0.a(cm, this.ce);
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        if ($$0.e(cn)) {
            this.cy.a(ciq.a($$0.h(cn)));
        }
        if ($$0.e(cm)) {
            this.ce = $$0.h(cm);
        }
    }

    @Override
    public void dA() {
    }

    public chy[] gg() {
        return this.co;
    }

    @Override
    public boolean bA() {
        return false;
    }

    @Override
    public avq de() {
        return avq.f;
    }

    @Override
    protected avo v() {
        return avp.ia;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.if;
    }

    @Override
    protected float fa() {
        return 5.0f;
    }

    public float a(int $$0, double[] $$1, double[] $$2) {
        double $$10;
        cik $$3 = this.cy.a();
        ciq<? extends cik> $$4 = $$3.i();
        if ($$4 == ciq.d || $$4 == ciq.e) {
            jd $$5 = this.dO().a(dyy.a.f, ecd.a(this.cx));
            double $$6 = Math.max(Math.sqrt($$5.b(this.dm())) / 4.0, 1.0);
            double $$7 = (double)$$0 / $$6;
        } else if ($$3.a()) {
            double $$8 = $$0;
        } else if ($$0 == 6) {
            double $$9 = 0.0;
        } else {
            $$10 = $$2[1] - $$1[1];
        }
        return (float)$$10;
    }

    public exc H(float $$0) {
        exc $$12;
        cik $$1 = this.cy.a();
        ciq<? extends cik> $$2 = $$1.i();
        if ($$2 == ciq.d || $$2 == ciq.e) {
            jd $$3 = this.dO().a(dyy.a.f, ecd.a(this.cx));
            float $$4 = Math.max((float)Math.sqrt($$3.b(this.dm())) / 4.0f, 1.0f);
            float $$5 = 6.0f / $$4;
            float $$6 = this.dG();
            float $$7 = 1.5f;
            this.u(-$$5 * 1.5f * 5.0f);
            exc $$8 = this.g($$0);
            this.u($$6);
        } else if ($$1.a()) {
            float $$9 = this.dG();
            float $$10 = 1.5f;
            this.u(-45.0f);
            exc $$11 = this.g($$0);
            this.u($$9);
        } else {
            $$12 = this.g($$0);
        }
        return $$12;
    }

    public void a(chz $$0, jd $$1, brk $$2) {
        cmx $$4;
        if ($$2.d() instanceof cmx) {
            cmx $$3 = (cmx)$$2.d();
        } else {
            $$4 = this.dO().a(ci, (double)$$1.u(), (double)$$1.v(), (double)$$1.w());
        }
        if ($$0 == this.cg) {
            this.a(this.e, this.dP().d($$0, $$4), 10.0f);
        }
        this.cy.a().a($$0, $$1, $$2, $$4);
    }

    @Override
    public void a(ajw<?> $$0) {
        if (b.equals($$0) && this.dO().B) {
            this.cy.a(ciq.a(this.ar().a(b)));
        }
        super.a($$0);
    }

    public cir gh() {
        return this.cy;
    }

    @Nullable
    public dxb gi() {
        return this.cw;
    }

    @Override
    public boolean b(brz $$0, @Nullable bsr $$1) {
        return false;
    }

    @Override
    protected boolean o(bsr $$0) {
        return false;
    }

    @Override
    public boolean o(boolean $$0) {
        return false;
    }

    @Override
    public void a(abv $$0) {
        super.a($$0);
        chy[] $$1 = this.gg();
        for (int $$2 = 0; $$2 < $$1.length; ++$$2) {
            $$1[$$2].e($$2 + $$0.b());
        }
    }

    @Override
    public boolean c(btn $$0) {
        return $$0.ep();
    }

    @Override
    protected float b(float $$0) {
        return 1.0f;
    }
}

