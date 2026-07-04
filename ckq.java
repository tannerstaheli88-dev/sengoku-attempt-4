/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Sets;
import java.util.LinkedHashSet;
import javax.annotation.Nullable;

public class ckq
extends cfe
implements btj,
bue {
    private static final akr cc = akr.b("suffocating");
    private static final buu cd = new buu(cc, -0.34f, buu.a.b);
    private static final float ce = 0.35f;
    private static final float cg = 0.55f;
    private static final ajw<Integer> ch = aka.a(ckq.class, ajy.b);
    private static final ajw<Boolean> ci = aka.a(ckq.class, ajy.k);
    private static final ajw<Boolean> cj = aka.a(ckq.class, ajy.k);
    private final bti ck;
    @Nullable
    private cbu cl;

    public ckq(bsx<? extends ckq> $$0, dcw $$1) {
        super((bsx<? extends cfe>)$$0, $$1);
        this.ck = new bti(this.ao, ch, cj);
        this.J = true;
        this.a(epv.j, -1.0f);
        this.a(epv.i, 0.0f);
        this.a(epv.n, 0.0f);
        this.a(epv.o, 0.0f);
    }

    public static boolean c(bsx<ckq> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        jd.a $$5 = $$3.k();
        do {
            $$5.c(ji.b);
        } while ($$1.b_($$5).a(awk.b));
        return $$1.a_($$5).i();
    }

    @Override
    public void a(ajw<?> $$0) {
        if (ch.equals($$0) && this.dO().B) {
            this.ck.a();
        }
        super.a($$0);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(ch, 0);
        $$0.a(ci, false);
        $$0.a(cj, false);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        this.ck.a($$0);
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.ck.b($$0);
    }

    @Override
    public boolean i() {
        return this.ck.d();
    }

    @Override
    public boolean f() {
        return this.bE() && !this.o_();
    }

    @Override
    public void a(cuq $$0, @Nullable avq $$1) {
        this.ck.a(true);
        if ($$1 != null) {
            this.dO().a(null, this, avp.ye, $$1, 0.5f, 1.0f);
        }
    }

    @Override
    protected void B() {
        this.bW.a(1, new cbf(this, 1.65));
        this.bW.a(2, new bzy(this, 1.0));
        this.cl = new cbu(this, 1.4, $$0 -> $$0.a(awn.au), false);
        this.bW.a(3, this.cl);
        this.bW.a(4, new a(this, 1.0));
        this.bW.a(5, new cal(this, 1.0));
        this.bW.a(7, new cbj(this, 1.0, 60));
        this.bW.a(8, new cau(this, cmx.class, 8.0f));
        this.bW.a(8, new cbh(this));
        this.bW.a(9, new cau(this, ckq.class, 8.0f));
    }

    public void x(boolean $$0) {
        this.ao.a(ci, $$0);
        bus $$1 = this.f(buw.v);
        if ($$1 != null) {
            if ($$0) {
                $$1.a(cd);
            } else {
                $$1.c(cc);
            }
        }
    }

    public boolean s() {
        return this.ao.a(ci);
    }

    @Override
    public boolean a(epe $$0) {
        return $$0.a(awk.b);
    }

    @Override
    protected exc a(bsr $$0, bsu $$1, float $$2) {
        float $$3 = Math.min(0.25f, this.aU.a());
        float $$4 = this.aU.b();
        float $$5 = 0.12f * ayo.b($$4 * 1.5f) * 2.0f * $$3;
        return super.a($$0, $$1, $$2).b(0.0, $$5 * $$2, 0.0);
    }

    @Override
    public boolean a(dcz $$0) {
        return $$0.f(this);
    }

    @Override
    @Nullable
    public btn cQ() {
        cmx $$0;
        bsr bsr2;
        if (this.i() && (bsr2 = this.cT()) instanceof cmx && ($$0 = (cmx)bsr2).b(cut.nS)) {
            return $$0;
        }
        return super.cQ();
    }

    @Override
    public exc b(btn $$0) {
        exc[] $$1 = new exc[]{ckq.a(this.dj(), $$0.dj(), $$0.dE()), ckq.a(this.dj(), $$0.dj(), $$0.dE() - 22.5f), ckq.a(this.dj(), $$0.dj(), $$0.dE() + 22.5f), ckq.a(this.dj(), $$0.dj(), $$0.dE() - 45.0f), ckq.a(this.dj(), $$0.dj(), $$0.dE() + 45.0f)};
        LinkedHashSet $$2 = Sets.newLinkedHashSet();
        double $$3 = this.cK().e;
        double $$4 = this.cK().b - 0.5;
        jd.a $$5 = new jd.a();
        for (exc $$6 : $$1) {
            $$5.b(this.dt() + $$6.c, $$3, this.dz() + $$6.e);
            for (double $$7 = $$3; $$7 > $$4; $$7 -= 1.0) {
                $$2.add($$5.j());
                $$5.c(ji.a);
            }
        }
        for (jd $$8 : $$2) {
            double $$9;
            if (this.dO().b_($$8).a(awk.b) || !coy.a($$9 = this.dO().j($$8))) continue;
            exc $$10 = exc.a($$8, $$9);
            for (bua $$11 : $$0.fE()) {
                ewx $$12 = $$0.f($$11);
                if (!coy.a(this.dO(), $$0, $$12.c($$10))) continue;
                $$0.b($$11);
                return $$10;
            }
        }
        return new exc(this.dt(), this.cK().e, this.dz());
    }

    @Override
    protected void a(cmx $$0, exc $$1) {
        this.a($$0.dE(), $$0.dG() * 0.5f);
        this.aY = this.ba = this.dE();
        this.O = this.ba;
        this.ck.b();
        super.a($$0, $$1);
    }

    @Override
    protected exc b(cmx $$0, exc $$1) {
        return new exc(0.0, 0.0, 1.0);
    }

    @Override
    protected float e(cmx $$0) {
        return (float)(this.g(buw.v) * (double)(this.s() ? 0.35f : 0.55f) * (double)this.ck.c());
    }

    @Override
    protected float aP() {
        return this.aa + 0.6f;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(this.bt() ? avp.yc : avp.yb, 1.0f, 1.0f);
    }

    @Override
    public boolean a() {
        return this.ck.a(this.dR());
    }

    @Override
    protected void a(double $$0, boolean $$1, dtc $$2, jd $$3) {
        this.aT();
        if (this.bt()) {
            this.n();
            return;
        }
        super.a($$0, $$1, $$2, $$3);
    }

    @Override
    public void l() {
        if (this.x() && this.ah.a(140) == 0) {
            this.b(avp.xX);
        } else if (this.gh() && this.ah.a(60) == 0) {
            this.b(avp.xY);
        }
        if (!this.fZ()) {
            ckq $$3;
            dtc $$0 = this.dO().a_(this.do());
            dtc $$1 = this.bp();
            boolean $$2 = $$0.a(awe.aV) || $$1.a(awe.aV) || this.b(awk.b) > 0.0;
            bsr bsr2 = this.dc();
            boolean $$4 = bsr2 instanceof ckq && ($$3 = (ckq)bsr2).s();
            this.x(!$$2 || $$4);
        }
        super.l();
        this.gk();
        this.aT();
    }

    private boolean x() {
        return this.cl != null && this.cl.i();
    }

    @Override
    protected boolean D() {
        return true;
    }

    private void gk() {
        if (this.bt()) {
            exh $$0 = exh.a(this);
            if (!$$0.a(dko.d, this.do(), true) || this.dO().b_(this.do().d()).a(awk.b)) {
                this.i(this.dr().a(0.5).b(0.0, 0.05, 0.0));
            } else {
                this.d(true);
            }
        }
    }

    public static buv.a t() {
        return btp.C().a(buw.v, 0.175f).a(buw.m, 16.0);
    }

    @Override
    protected avo v() {
        if (this.gh() || this.x()) {
            return null;
        }
        return avp.xW;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.ya;
    }

    @Override
    protected avo n_() {
        return avp.xZ;
    }

    @Override
    protected boolean r(bsr $$0) {
        return !this.bT() && !((bsr)this).a(awk.b);
    }

    @Override
    public boolean fl() {
        return true;
    }

    @Override
    public boolean bR() {
        return false;
    }

    @Override
    protected cda b(dcw $$0) {
        return new b(this, $$0);
    }

    @Override
    public float a(jd $$0, dcz $$1) {
        if ($$1.a_($$0).u().a(awk.b)) {
            return 10.0f;
        }
        return this.bt() ? Float.NEGATIVE_INFINITY : 0.0f;
    }

    @Nullable
    public ckq b(aqu $$0, bsl $$1) {
        return bsx.aZ.a($$0);
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.at);
    }

    @Override
    protected void ez() {
        super.ez();
        if (this.i()) {
            this.a((dcv)cut.nL);
        }
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        boolean $$2 = this.o($$0.b($$1));
        if (!$$2 && this.i() && !this.bT() && !$$0.fN()) {
            if (!this.dO().B) {
                $$0.n(this);
            }
            return bqr.a(this.dO().B);
        }
        bqr $$3 = super.b($$0, $$1);
        if (!$$3.a()) {
            cuq $$4 = $$0.b($$1);
            if ($$4.a(cut.nL)) {
                return $$4.a($$0, (btn)this, $$1);
            }
            return bqr.e;
        }
        if ($$2 && !this.aX()) {
            this.dO().a(null, this.dt(), this.dv(), this.dz(), avp.yd, this.de(), 1.0f, 1.0f + (this.ah.i() - this.ah.i()) * 0.2f);
        }
        return $$3;
    }

    @Override
    public exc cM() {
        return new exc(0.0, 0.6f * this.cL(), this.dj() * 0.4f);
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        if (this.o_()) {
            return super.a($$0, $$1, $$2, $$3);
        }
        ayw $$4 = $$0.E_();
        if ($$4.a(30) == 0) {
            btp $$5 = bsx.bx.a($$0.E());
            if ($$5 != null) {
                $$3 = this.a($$0, $$1, $$5, (buh)new ckw.b(ckw.a($$4), false));
                $$5.a(bsy.a, new cuq(cut.nS));
                this.a(new cuq(cut.nL), (avq)null);
            }
        } else if ($$4.a(10) == 0) {
            bsl $$6 = bsx.aZ.a($$0.E());
            if ($$6 != null) {
                $$6.c_(-24000);
                $$3 = this.a($$0, $$1, $$6, null);
            }
        } else {
            $$3 = new bsl.a(0.5f);
        }
        return super.a($$0, $$1, $$2, $$3);
    }

    private buh a(ddl $$0, bqp $$1, btp $$2, @Nullable buh $$3) {
        $$2.b(this.dt(), this.dv(), this.dz(), this.dE(), 0.0f);
        $$2.a($$0, $$1, btr.g, $$3);
        $$2.a((bsr)this, true);
        return new bsl.a(0.0f);
    }

    @Override
    @Nullable
    public /* synthetic */ bsl a(aqu aqu2, bsl bsl2) {
        return this.b(aqu2, bsl2);
    }

    static class a
    extends caz {
        private final ckq g;

        a(ckq $$0, double $$1) {
            super($$0, $$1, 8, 2);
            this.g = $$0;
        }

        @Override
        public jd k() {
            return this.e;
        }

        @Override
        public boolean c() {
            return !this.g.bt() && this.a(this.g.dO(), this.e);
        }

        @Override
        public boolean b() {
            return !this.g.bt() && super.b();
        }

        @Override
        public boolean l() {
            return this.d % 20 == 0;
        }

        @Override
        protected boolean a(dcz $$0, jd $$1) {
            return $$0.a_($$1).a(dga.H) && $$0.a_($$1.d()).a(ept.a);
        }
    }

    static class b
    extends ccz {
        b(ckq $$0, dcw $$1) {
            super($$0, $$1);
        }

        @Override
        protected epu a(int $$0) {
            this.o = new eqa();
            this.o.a(true);
            return new epu(this.o, $$0);
        }

        @Override
        protected boolean a(epv $$0) {
            if ($$0 == epv.i || $$0 == epv.o || $$0 == epv.n) {
                return true;
            }
            return super.a($$0);
        }

        @Override
        public boolean a(jd $$0) {
            return this.b.a_($$0).a(dga.H) || super.a($$0);
        }
    }
}

