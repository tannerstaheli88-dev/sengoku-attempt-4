/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.mojang.serialization.Dynamic
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Dynamic;
import javax.annotation.Nullable;

public class cgv
extends chi
implements bty,
bue {
    public static final float cc = 0.45f;
    public static final int cd = 55;
    public static final int ce = 30;
    private static final float cD = 0.1f;
    private static final float cE = 1.4285f;
    private static final float cF = 22.2222f;
    private static final int cG = 5;
    private static final int cH = 40;
    private static final int cI = 52;
    private static final int cJ = 80;
    private static final float cK = 1.43f;
    public static final ajw<Boolean> cg = aka.a(cgv.class, ajy.k);
    public static final ajw<Long> ch = aka.a(cgv.class, ajy.c);
    public final bsm ci = new bsm();
    public final bsm cj = new bsm();
    public final bsm ck = new bsm();
    public final bsm cl = new bsm();
    public final bsm cm = new bsm();
    private static final bsu cL = bsu.b(bsx.o.l(), bsx.o.m() - 1.43f).b(0.845f);
    private int cM = 0;
    private int cN = 0;

    public cgv(bsx<? extends cgv> $$0, dcw $$1) {
        super((bsx<? extends chi>)$$0, $$1);
        this.bT = new c();
        this.bS = new b();
        ccz $$2 = (ccz)this.N();
        $$2.a(true);
        $$2.e(true);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("LastPoseTick", this.ao.a(ch));
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        long $$1 = $$0.i("LastPoseTick");
        if ($$1 < 0L) {
            this.b(bua.k);
        }
        this.a($$1);
    }

    public static buv.a s() {
        return cgv.gK().a(buw.s, 32.0).a(buw.v, 0.09f).a(buw.o, 0.42f).a(buw.B, 1.5);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cg, false);
        $$0.a(ch, 0L);
    }

    @Override
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        cgw.a(this, $$0.E_());
        this.b($$0.E().Z());
        return super.a($$0, $$1, $$2, $$3);
    }

    protected buq.b<cgv> dU() {
        return cgw.a();
    }

    @Override
    protected void B() {
    }

    @Override
    protected buq<?> a(Dynamic<?> $$0) {
        return cgw.a(this.dU().a($$0));
    }

    @Override
    public bsu e(bua $$0) {
        return $$0 == bua.k ? cL.a(this.ea()) : super.e($$0);
    }

    @Override
    protected void ab() {
        this.dO().ag().a("camelBrain");
        buq<?> $$0 = this.dT();
        $$0.a((aqu)this.dO(), this);
        this.dO().ag().c();
        this.dO().ag().a("camelActivityUpdate");
        cgw.a(this);
        this.dO().ag().c();
        super.ab();
    }

    @Override
    public void l() {
        super.l();
        if (this.x() && this.cM < 50 && (this.aF() || this.bj() || this.bS())) {
            this.x(false);
        }
        if (this.cM > 0) {
            --this.cM;
            if (this.cM == 0) {
                this.dO().a(null, this.do(), avp.dz, avq.g, 1.0f, 1.0f);
            }
        }
        if (this.dO().x_()) {
            this.gV();
        }
        if (this.t()) {
            this.af();
        }
        if (this.gn() && this.bf()) {
            this.gx();
        }
    }

    private void gV() {
        if (this.cN <= 0) {
            this.cN = this.ah.a(40) + 80;
            this.cl.a(this.ai);
        } else {
            --this.cN;
        }
        if (this.go()) {
            this.ck.a();
            this.cm.a();
            if (this.gW()) {
                this.ci.b(this.ai);
                this.cj.a();
            } else {
                this.ci.a();
                this.cj.b(this.ai);
            }
        } else {
            this.ci.a();
            this.cj.a();
            this.cm.a(this.x(), this.ai);
            this.ck.a(this.gu() && this.gy() >= 0L, this.ai);
        }
    }

    @Override
    protected void z(float $$0) {
        float $$2;
        if (this.at() == bua.a && !this.cm.c()) {
            float $$1 = Math.min($$0 * 6.0f, 1.0f);
        } else {
            $$2 = 0.0f;
        }
        this.aU.a($$2, 0.2f);
    }

    @Override
    public void a(exc $$0) {
        if (this.t() && this.aF()) {
            this.i(this.dr().d(0.0, 1.0, 0.0));
            $$0 = $$0.d(0.0, 1.0, 0.0);
        }
        super.a($$0);
    }

    @Override
    protected void a(cmx $$0, exc $$1) {
        super.a($$0, $$1);
        if ($$0.bq > 0.0f && this.gn() && !this.gu()) {
            this.gw();
        }
    }

    public boolean t() {
        return this.gn() || this.gu();
    }

    @Override
    protected float e(cmx $$0) {
        float $$1 = $$0.cc() && this.c() == 0 ? 0.1f : 0.0f;
        return (float)this.g(buw.v) + $$1;
    }

    @Override
    protected exb j(btn $$0) {
        if (this.t()) {
            return new exb(this.dG(), this.dE());
        }
        return super.j($$0);
    }

    @Override
    protected exc b(cmx $$0, exc $$1) {
        if (this.t()) {
            return exc.b;
        }
        return super.b($$0, $$1);
    }

    @Override
    public boolean a() {
        return !this.t() && super.a();
    }

    @Override
    public void b(int $$0) {
        if (!this.i() || this.cM > 0 || !this.aF()) {
            return;
        }
        super.b($$0);
    }

    @Override
    public boolean dH() {
        return true;
    }

    @Override
    protected void b(float $$0, exc $$1) {
        double $$2 = this.fd();
        this.j(this.bM().d(1.0, 0.0, 1.0).d().a((double)(22.2222f * $$0) * this.g(buw.v) * (double)this.aO()).b(0.0, (double)(1.4285f * $$0) * $$2, 0.0));
        this.cM = 55;
        this.x(true);
        this.av = true;
    }

    public boolean x() {
        return this.ao.a(cg);
    }

    public void x(boolean $$0) {
        this.ao.a(cg, $$0);
    }

    @Override
    public void c(int $$0) {
        this.b(avp.dy);
        ((bsr)this).a(dxz.u);
        this.x(true);
    }

    @Override
    public void b() {
    }

    @Override
    public int c() {
        return this.cM;
    }

    @Override
    protected avo v() {
        return avp.dx;
    }

    @Override
    protected avo n_() {
        return avp.dA;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.dC;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        if ($$1.a(awe.bq)) {
            this.a(avp.dH, 1.0f, 1.0f);
        } else {
            this.a(avp.dG, 1.0f, 1.0f);
        }
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.ah);
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        cuq $$2 = $$0.b($$1);
        if ($$0.fN() && !this.o_()) {
            this.b($$0);
            return bqr.a(this.dO().B);
        }
        bqr $$3 = $$2.a($$0, (btn)this, $$1);
        if ($$3.a()) {
            return $$3;
        }
        if (this.o($$2)) {
            return this.c($$0, $$2);
        }
        if (this.cS().size() < 2 && !this.o_()) {
            this.a($$0);
        }
        return bqr.a(this.dO().B);
    }

    @Override
    public boolean a(bsr $$0, float $$1) {
        if ($$1 > 6.0f && this.gn() && !this.gu() && this.gk()) {
            this.gw();
        }
        return true;
    }

    public boolean gk() {
        return this.g(this.gn() ? bua.a : bua.k);
    }

    @Override
    protected boolean a(cmx $$0, cuq $$1) {
        boolean $$4;
        boolean $$3;
        boolean $$2;
        if (!this.o($$1)) {
            return false;
        }
        boolean bl2 = $$2 = this.ew() < this.eN();
        if ($$2) {
            this.c(2.0f);
        }
        boolean bl3 = $$3 = this.gz() && this.g() == 0 && this.gp();
        if ($$3) {
            this.f($$0);
        }
        if ($$4 = this.o_()) {
            this.dO().a(lm.O, this.d(1.0), this.dw() + 0.5, this.g(1.0), 0.0, 0.0, 0.0);
            if (!this.dO().B) {
                this.b_(10);
            }
        }
        if ($$2 || $$3 || $$4) {
            avo $$5;
            if (!this.aX() && ($$5 = this.gm()) != null) {
                this.dO().a(null, this.dt(), this.dv(), this.dz(), $$5, this.de(), 1.0f, 1.0f + (this.ah.i() - this.ah.i()) * 0.2f);
            }
            ((bsr)this).a(dxz.m);
            return true;
        }
        return false;
    }

    @Override
    protected boolean gl() {
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean a(cfe $$0) {
        if ($$0 == this) return false;
        if (!($$0 instanceof cgv)) return false;
        cgv $$1 = (cgv)$$0;
        if (!this.gS()) return false;
        if (!$$1.gS()) return false;
        return true;
    }

    @Nullable
    public cgv b(aqu $$0, bsl $$1) {
        return bsx.o.a($$0);
    }

    @Override
    @Nullable
    protected avo gm() {
        return avp.dB;
    }

    @Override
    protected void f(brk $$0, float $$1) {
        this.gx();
        super.f($$0, $$1);
    }

    @Override
    protected exc a(bsr $$0, bsu $$1, float $$2) {
        int $$3 = Math.max(this.cS().indexOf($$0), 0);
        boolean $$4 = $$3 == 0;
        float $$5 = 0.5f;
        float $$6 = (float)(this.dJ() ? (double)0.01f : this.a($$4, 0.0f, $$1, $$2));
        if (this.cS().size() > 1) {
            if (!$$4) {
                $$5 = -0.7f;
            }
            if ($$0 instanceof cfe) {
                $$5 += 0.2f;
            }
        }
        return new exc(0.0, $$6, $$5 * $$2).b(-this.dE() * ((float)Math.PI / 180));
    }

    @Override
    public float ea() {
        return this.o_() ? 0.45f : 1.0f;
    }

    private double a(boolean $$0, float $$1, bsu $$2, float $$3) {
        double $$4 = $$2.b() - 0.375f * $$3;
        float $$5 = $$3 * 1.43f;
        float $$6 = $$5 - $$3 * 0.2f;
        float $$7 = $$5 - $$6;
        boolean $$8 = this.gu();
        boolean $$9 = this.gn();
        if ($$8) {
            float $$14;
            int $$13;
            int $$10;
            int n2 = $$10 = $$9 ? 40 : 52;
            if ($$9) {
                int $$11 = 28;
                float $$12 = $$0 ? 0.5f : 0.1f;
            } else {
                $$13 = $$0 ? 24 : 32;
                $$14 = $$0 ? 0.6f : 0.35f;
            }
            float $$15 = ayo.a((float)this.gy() + $$1, 0.0f, (float)$$10);
            boolean $$16 = $$15 < (float)$$13;
            float $$17 = $$16 ? $$15 / (float)$$13 : ($$15 - (float)$$13) / (float)($$10 - $$13);
            float $$18 = $$5 - $$14 * $$6;
            $$4 += $$9 ? (double)ayo.i($$17, $$16 ? $$5 : $$18, $$16 ? $$18 : $$7) : (double)ayo.i($$17, $$16 ? $$7 - $$5 : $$7 - $$18, $$16 ? $$7 - $$18 : 0.0f);
        }
        if ($$9 && !$$8) {
            $$4 += (double)$$7;
        }
        return $$4;
    }

    @Override
    public exc q(float $$0) {
        bsu $$1 = this.a(this.at());
        float $$2 = this.ea();
        return new exc(0.0, this.a(true, $$0, $$1, $$2) - (double)(0.2f * $$2), $$1.a() * 0.56f);
    }

    @Override
    public int ae() {
        return 30;
    }

    @Override
    protected boolean r(bsr $$0) {
        return this.cS().size() <= 2;
    }

    @Override
    protected void aa() {
        super.aa();
        agf.a(this);
    }

    public boolean gn() {
        return this.ao.a(ch) < 0L;
    }

    public boolean go() {
        return this.gy() < 0L != this.gn();
    }

    public boolean gu() {
        long $$0 = this.gy();
        return $$0 < (long)(this.gn() ? 40 : 52);
    }

    private boolean gW() {
        return this.gn() && this.gy() < 40L && this.gy() >= 0L;
    }

    public void gv() {
        if (this.gn()) {
            return;
        }
        this.b(avp.dE);
        this.b(bua.k);
        ((bsr)this).a(dxz.u);
        this.a(-this.dO().Z());
    }

    public void gw() {
        if (!this.gn()) {
            return;
        }
        this.b(avp.dF);
        this.b(bua.a);
        ((bsr)this).a(dxz.u);
        this.a(this.dO().Z());
    }

    public void gx() {
        this.b(bua.a);
        ((bsr)this).a(dxz.u);
        this.b(this.dO().Z());
    }

    @VisibleForTesting
    public void a(long $$0) {
        this.ao.a(ch, $$0);
    }

    private void b(long $$0) {
        this.a(Math.max(0L, $$0 - 52L - 1L));
    }

    public long gy() {
        return this.dO().Z() - Math.abs(this.ao.a(ch));
    }

    @Override
    public avo ac_() {
        return avp.dD;
    }

    @Override
    public void a(ajw<?> $$0) {
        if (!this.an && cg.equals($$0)) {
            this.cM = this.cM == 0 ? 55 : this.cM;
        }
        super.a($$0);
    }

    @Override
    public boolean gz() {
        return true;
    }

    @Override
    public void b(cmx $$0) {
        if (!this.dO().B) {
            $$0.a(this, this.cw);
        }
    }

    @Override
    protected bzk H() {
        return new a(this);
    }

    @Override
    @Nullable
    public /* synthetic */ bsl a(aqu aqu2, bsl bsl2) {
        return this.b(aqu2, bsl2);
    }

    class c
    extends bzp {
        public c() {
            super(cgv.this);
        }

        @Override
        public void a() {
            if (this.k == bzp.a.b && !cgv.this.N_() && cgv.this.gn() && !cgv.this.gu() && cgv.this.gk()) {
                cgv.this.gw();
            }
            super.a();
        }
    }

    class b
    extends bzo {
        b() {
            super(cgv.this);
        }

        @Override
        public void a() {
            if (!cgv.this.cR()) {
                super.a();
            }
        }
    }

    class a
    extends bzk {
        public a(cgv $$0) {
            super($$0);
        }

        @Override
        public void a() {
            if (!cgv.this.t()) {
                super.a();
            }
        }
    }
}

