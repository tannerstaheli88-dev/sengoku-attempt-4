/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public class cff
extends cfe
implements btt,
cfn {
    public static final float cc = 120.32113f;
    public static final int cd = ayo.f(1.4959966f);
    private static final ajw<Byte> cm = aka.a(cff.class, ajy.a);
    private static final ajw<Integer> cn = aka.a(cff.class, ajy.b);
    private static final int co = 2;
    private static final int cp = 4;
    private static final int cq = 8;
    private static final int cr = 1200;
    private static final int cs = 2400;
    private static final int ct = 3600;
    private static final int cu = 4;
    private static final int cv = 10;
    private static final int cw = 10;
    private static final int cx = 18;
    private static final int cy = 32;
    private static final int cz = 2;
    private static final int cA = 16;
    private static final int cB = 20;
    public static final String ce = "CropsGrownSincePollination";
    public static final String cg = "CannotEnterHiveTicks";
    public static final String ch = "TicksSincePollination";
    public static final String ci = "HasStung";
    public static final String cj = "HasNectar";
    public static final String ck = "flower_pos";
    public static final String cl = "hive_pos";
    private static final bqc cD = azp.a(20, 39);
    @Nullable
    private UUID cE;
    private float cF;
    private float cG;
    private int cH;
    int cI;
    private int cJ;
    private int cK;
    private static final int cL = 200;
    int cM;
    private static final int cN = 200;
    int cO;
    @Nullable
    jd cP;
    @Nullable
    jd cQ;
    k cR;
    e cS;
    private f cT;
    private int cU;

    public cff(bsx<? extends cff> $$0, dcw $$1) {
        super((bsx<? extends cfe>)$$0, $$1);
        this.cO = ayo.a(this.ah, 20, 60);
        this.bT = new bzm(this, 20, true);
        this.bS = new j(this);
        this.a(epv.n, -1.0f);
        this.a(epv.j, -1.0f);
        this.a(epv.k, 16.0f);
        this.a(epv.x, -1.0f);
        this.a(epv.h, -1.0f);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cm, (byte)0);
        $$0.a(cn, 0);
    }

    @Override
    public float a(jd $$0, dcz $$1) {
        if ($$1.a_($$0).i()) {
            return 10.0f;
        }
        return 0.0f;
    }

    @Override
    protected void B() {
        this.bW.a(0, new b(this, 1.4f, true));
        this.bW.a(1, new d());
        this.bW.a(2, new bzy(this, 1.0));
        this.bW.a(3, new cbu(this, 1.25, $$0 -> $$0.a(awn.aj), false));
        this.cR = new k();
        this.bW.a(4, this.cR);
        this.bW.a(5, new cal(this, 1.25));
        this.bW.a(5, new i());
        this.cS = new e();
        this.bW.a(5, this.cS);
        this.cT = new f();
        this.bW.a(6, this.cT);
        this.bW.a(7, new g());
        this.bW.a(8, new l());
        this.bW.a(9, new cag(this));
        this.bX.a(1, new h(this).a(new Class[0]));
        this.bX.a(2, new c(this));
        this.bX.a(3, new ccl<cff>(this, true));
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        if (this.gm()) {
            $$0.a(cl, uq.a(this.gn()));
        }
        if (this.t()) {
            $$0.a(ck, uq.a(this.s()));
        }
        $$0.a(cj, this.gu());
        $$0.a(ci, this.gv());
        $$0.a(ch, this.cI);
        $$0.a(cg, this.cJ);
        $$0.a(ce, this.cK);
        this.a_($$0);
    }

    @Override
    public void a(ub $$0) {
        this.cQ = uq.a($$0, cl).orElse(null);
        this.cP = uq.a($$0, ck).orElse(null);
        super.a($$0);
        this.x($$0.q(cj));
        this.y($$0.q(ci));
        this.cI = $$0.h(ch);
        this.cJ = $$0.h(cg);
        this.cK = $$0.h(ce);
        this.a(this.dO(), $$0);
    }

    @Override
    public boolean D(bsr $$0) {
        brk $$1 = this.dP().a(this);
        boolean $$2 = $$0.a($$1, (float)((int)this.g(buw.c)));
        if ($$2) {
            dcw dcw2 = this.dO();
            if (dcw2 instanceof aqu) {
                aqu $$3 = (aqu)dcw2;
                dae.a($$3, $$0, $$1);
            }
            if ($$0 instanceof btn) {
                btn $$4 = (btn)$$0;
                $$4.q($$4.eQ() + 1);
                int $$5 = 0;
                if (this.dO().al() == bqo.c) {
                    $$5 = 10;
                } else if (this.dO().al() == bqo.d) {
                    $$5 = 18;
                }
                if ($$5 > 0) {
                    $$4.b(new brz(bsb.s, $$5 * 20, 0), this);
                }
            }
            this.y(true);
            this.Z_();
            this.a(avp.bS, 1.0f, 1.0f);
        }
        return $$2;
    }

    @Override
    public void l() {
        super.l();
        if (this.gu() && this.gD() < 10 && this.ah.i() < 0.05f) {
            for (int $$0 = 0; $$0 < this.ah.a(2) + 1; ++$$0) {
                this.a(this.dO(), this.dt() - (double)0.3f, this.dt() + (double)0.3f, this.dz() - (double)0.3f, this.dz() + (double)0.3f, this.e(0.5), lm.ay);
            }
        }
        this.gB();
    }

    private void a(dcw $$0, double $$1, double $$2, double $$3, double $$4, double $$5, lk $$6) {
        $$0.a($$6, ayo.d($$0.z.j(), $$1, $$2), $$5, ayo.d($$0.z.j(), $$3, $$4), 0.0, 0.0, 0.0);
    }

    void j(jd $$0) {
        exc $$8;
        exc $$1 = exc.c($$0);
        int $$2 = 0;
        jd $$3 = this.do();
        int $$4 = (int)$$1.d - $$3.v();
        if ($$4 > 2) {
            $$2 = 4;
        } else if ($$4 < -2) {
            $$2 = -4;
        }
        int $$5 = 6;
        int $$6 = 8;
        int $$7 = $$3.k($$0);
        if ($$7 < 15) {
            $$5 = $$7 / 2;
            $$6 = $$7 / 2;
        }
        if (($$8 = cei.a(this, $$5, $$6, $$2, $$1, 0.3141592741012573)) == null) {
            return;
        }
        this.bV.a(0.5f);
        this.bV.a($$8.c, $$8.d, $$8.e, 1.0);
    }

    @Nullable
    public jd s() {
        return this.cP;
    }

    public boolean t() {
        return this.cP != null;
    }

    public void h(jd $$0) {
        this.cP = $$0;
    }

    @azt
    public int x() {
        return Math.max(this.cS.d, this.cT.d);
    }

    @azt
    public List<jd> gk() {
        return this.cS.f;
    }

    private boolean gz() {
        return this.cI > 3600;
    }

    boolean gA() {
        if (this.cJ > 0 || this.cR.l() || this.gv() || this.p() != null) {
            return false;
        }
        boolean $$0 = this.gz() || this.dO().ad() || this.dO().S() || this.gu();
        return $$0 && !this.gC();
    }

    public void t(int $$0) {
        this.cJ = $$0;
    }

    public float H(float $$0) {
        return ayo.i($$0, this.cG, this.cF);
    }

    private void gB() {
        this.cG = this.cF;
        this.cF = this.gH() ? Math.min(1.0f, this.cF + 0.2f) : Math.max(0.0f, this.cF - 0.24f);
    }

    @Override
    protected void ab() {
        boolean $$0 = this.gv();
        this.cU = this.bi() ? ++this.cU : 0;
        if (this.cU > 20) {
            this.a(this.dP().i(), 1.0f);
        }
        if ($$0) {
            ++this.cH;
            if (this.cH % 5 == 0 && this.ah.a(ayo.a(1200 - this.cH, 1, 1200)) == 0) {
                this.a(this.dP().o(), this.ew());
            }
        }
        if (!this.gu()) {
            ++this.cI;
        }
        if (!this.dO().B) {
            this.a((aqu)this.dO(), false);
        }
    }

    public void gl() {
        this.cI = 0;
    }

    private boolean gC() {
        if (this.cQ == null) {
            return false;
        }
        dqh $$0 = this.dO().c_(this.cQ);
        return $$0 instanceof dqe && ((dqe)$$0).b();
    }

    @Override
    public int a() {
        return this.ao.a(cn);
    }

    @Override
    public void a(int $$0) {
        this.ao.a(cn, $$0);
    }

    @Override
    @Nullable
    public UUID b() {
        return this.cE;
    }

    @Override
    public void a(@Nullable UUID $$0) {
        this.cE = $$0;
    }

    @Override
    public void c() {
        this.a(cD.a(this.ah));
    }

    private boolean k(jd $$0) {
        dqh $$1 = this.dO().c_($$0);
        if ($$1 instanceof dqe) {
            return !((dqe)$$1).d();
        }
        return false;
    }

    @azt
    public boolean gm() {
        return this.cQ != null;
    }

    @Nullable
    @azt
    public jd gn() {
        return this.cQ;
    }

    @azt
    public can go() {
        return this.bW;
    }

    @Override
    protected void aa() {
        super.aa();
        agf.a(this);
    }

    int gD() {
        return this.cK;
    }

    private void gE() {
        this.cK = 0;
    }

    void gF() {
        ++this.cK;
    }

    @Override
    public void m_() {
        super.m_();
        if (!this.dO().B) {
            if (this.cJ > 0) {
                --this.cJ;
            }
            if (this.cM > 0) {
                --this.cM;
            }
            if (this.cO > 0) {
                --this.cO;
            }
            boolean $$0 = this.ad_() && !this.gv() && this.p() != null && this.p().g((bsr)this) < 4.0;
            this.z($$0);
            if (this.ai % 20 == 0 && !this.gG()) {
                this.cQ = null;
            }
        }
    }

    boolean gG() {
        if (!this.gm()) {
            return false;
        }
        if (this.l(this.cQ)) {
            return false;
        }
        dqh $$0 = this.dO().c_(this.cQ);
        return $$0 != null && $$0.r() == dqj.H;
    }

    public boolean gu() {
        return this.u(8);
    }

    void x(boolean $$0) {
        if ($$0) {
            this.gl();
        }
        this.d(8, $$0);
    }

    public boolean gv() {
        return this.u(4);
    }

    private void y(boolean $$0) {
        this.d(4, $$0);
    }

    private boolean gH() {
        return this.u(2);
    }

    private void z(boolean $$0) {
        this.d(2, $$0);
    }

    boolean l(jd $$0) {
        return !this.b($$0, 32);
    }

    private void d(int $$0, boolean $$1) {
        if ($$1) {
            this.ao.a(cm, (byte)(this.ao.a(cm) | $$0));
        } else {
            this.ao.a(cm, (byte)(this.ao.a(cm) & ~$$0));
        }
    }

    private boolean u(int $$0) {
        return (this.ao.a(cm) & $$0) != 0;
    }

    public static buv.a gw() {
        return btp.C().a(buw.s, 10.0).a(buw.l, 0.6f).a(buw.v, 0.3f).a(buw.c, 2.0).a(buw.m, 48.0);
    }

    @Override
    protected cda b(dcw $$0) {
        ccy $$1 = new ccy(this, $$0){

            @Override
            public boolean a(jd $$0) {
                return !this.b.a_($$0.e()).i();
            }

            @Override
            public void c() {
                if (cff.this.cR.l()) {
                    return;
                }
                super.c();
            }
        };
        $$1.b(false);
        $$1.a(false);
        $$1.c(true);
        return $$1;
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.aj);
    }

    boolean m(jd $$0) {
        return this.dO().p($$0) && this.dO().a_($$0).a(awe.V);
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
    }

    @Override
    protected avo v() {
        return null;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.bP;
    }

    @Override
    protected avo n_() {
        return avp.bO;
    }

    @Override
    protected float fa() {
        return 0.4f;
    }

    @Nullable
    public cff b(aqu $$0, bsl $$1) {
        return bsx.h.a($$0);
    }

    @Override
    protected void a(double $$0, boolean $$1, dtc $$2, jd $$3) {
    }

    @Override
    public boolean aW() {
        return this.gx() && this.ai % cd == 0;
    }

    @Override
    public boolean gx() {
        return !this.aF();
    }

    public void gy() {
        this.x(false);
        this.gE();
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        if (this.b($$0)) {
            return false;
        }
        if (!this.dO().B) {
            this.cR.m();
        }
        return super.a($$0, $$1);
    }

    @Override
    protected void c(awu<epd> $$0) {
        this.i(this.dr().b(0.0, 0.01, 0.0));
    }

    @Override
    public exc cM() {
        return new exc(0.0, 0.5f * this.cL(), this.dj() * 0.2f);
    }

    boolean b(jd $$0, int $$1) {
        return $$0.a(this.do(), (double)$$1);
    }

    public void i(jd $$0) {
        this.cQ = $$0;
    }

    @Override
    @Nullable
    public /* synthetic */ bsl a(aqu aqu2, bsl bsl2) {
        return this.b(aqu2, bsl2);
    }

    class k
    extends a {
        private static final int c = 400;
        private static final int d = 20;
        private static final int e = 60;
        private final Predicate<dtc> f;
        private static final double g = 0.1;
        private static final int h = 25;
        private static final float i = 0.35f;
        private static final float j = 0.6f;
        private static final float k = 0.33333334f;
        private int l;
        private int m;
        private boolean n;
        @Nullable
        private exc o;
        private int p;
        private static final int q = 600;

        k() {
            this.f = $$0 -> {
                if ($$0.b(dts.C) && $$0.c(dts.C).booleanValue()) {
                    return false;
                }
                if ($$0.a(awe.V)) {
                    if ($$0.a(dga.iD)) {
                        return $$0.c(dig.b) == dty.a;
                    }
                    return true;
                }
                return false;
            };
            this.a(EnumSet.of(cam.a.a));
        }

        @Override
        public boolean h() {
            if (cff.this.cO > 0) {
                return false;
            }
            if (cff.this.gu()) {
                return false;
            }
            if (cff.this.dO().ad()) {
                return false;
            }
            Optional<jd> $$0 = this.p();
            if ($$0.isPresent()) {
                cff.this.cP = $$0.get();
                cff.this.bV.a((double)cff.this.cP.u() + 0.5, (double)cff.this.cP.v() + 0.5, (double)cff.this.cP.w() + 0.5, 1.2f);
                return true;
            }
            cff.this.cO = ayo.a(cff.this.ah, 20, 60);
            return false;
        }

        @Override
        public boolean i() {
            if (!this.n) {
                return false;
            }
            if (!cff.this.t()) {
                return false;
            }
            if (cff.this.dO().ad()) {
                return false;
            }
            if (this.k()) {
                return cff.this.ah.i() < 0.2f;
            }
            if (cff.this.ai % 20 == 0 && !cff.this.m(cff.this.cP)) {
                cff.this.cP = null;
                return false;
            }
            return true;
        }

        private boolean k() {
            return this.l > 400;
        }

        boolean l() {
            return this.n;
        }

        void m() {
            this.n = false;
        }

        @Override
        public void d() {
            this.l = 0;
            this.p = 0;
            this.m = 0;
            this.n = true;
            cff.this.gl();
        }

        @Override
        public void e() {
            if (this.k()) {
                cff.this.x(true);
            }
            this.n = false;
            cff.this.bV.n();
            cff.this.cO = 200;
        }

        @Override
        public boolean V_() {
            return true;
        }

        @Override
        public void a() {
            ++this.p;
            if (this.p > 600) {
                cff.this.cP = null;
                return;
            }
            exc $$0 = exc.c(cff.this.cP).b(0.0, 0.6f, 0.0);
            if ($$0.f(cff.this.dm()) > 1.0) {
                this.o = $$0;
                this.n();
                return;
            }
            if (this.o == null) {
                this.o = $$0;
            }
            boolean $$1 = cff.this.dm().f(this.o) <= 0.1;
            boolean $$2 = true;
            if (!$$1 && this.p > 600) {
                cff.this.cP = null;
                return;
            }
            if ($$1) {
                boolean $$3;
                boolean bl2 = $$3 = cff.this.ah.a(25) == 0;
                if ($$3) {
                    this.o = new exc($$0.a() + (double)this.o(), $$0.b(), $$0.c() + (double)this.o());
                    cff.this.bV.n();
                } else {
                    $$2 = false;
                }
                cff.this.I().a($$0.a(), $$0.b(), $$0.c());
            }
            if ($$2) {
                this.n();
            }
            ++this.l;
            if (cff.this.ah.i() < 0.05f && this.l > this.m + 60) {
                this.m = this.l;
                cff.this.a(avp.bT, 1.0f, 1.0f);
            }
        }

        private void n() {
            cff.this.J().a(this.o.a(), this.o.b(), this.o.c(), 0.35f);
        }

        private float o() {
            return (cff.this.ah.i() * 2.0f - 1.0f) * 0.33333334f;
        }

        private Optional<jd> p() {
            return this.a(this.f, 5.0);
        }

        private Optional<jd> a(Predicate<dtc> $$0, double $$1) {
            jd $$2 = cff.this.do();
            jd.a $$3 = new jd.a();
            int $$4 = 0;
            while ((double)$$4 <= $$1) {
                int $$5 = 0;
                while ((double)$$5 < $$1) {
                    int $$6 = 0;
                    while ($$6 <= $$5) {
                        int $$7;
                        int n2 = $$7 = $$6 < $$5 && $$6 > -$$5 ? $$5 : 0;
                        while ($$7 <= $$5) {
                            $$3.a($$2, $$6, $$4 - 1, $$7);
                            if ($$2.a($$3, $$1) && $$0.test(cff.this.dO().a_($$3))) {
                                return Optional.of($$3);
                            }
                            $$7 = $$7 > 0 ? -$$7 : 1 - $$7;
                        }
                        $$6 = $$6 > 0 ? -$$6 : 1 - $$6;
                    }
                    ++$$5;
                }
                $$4 = $$4 > 0 ? -$$4 : 1 - $$4;
            }
            return Optional.empty();
        }
    }

    class j
    extends bzo {
        j(btp $$0) {
            super($$0);
        }

        @Override
        public void a() {
            if (cff.this.ad_()) {
                return;
            }
            super.a();
        }

        @Override
        protected boolean c() {
            return !cff.this.cR.l();
        }
    }

    class b
    extends caw {
        b(btw $$0, double $$1, boolean $$2) {
            super($$0, $$1, $$2);
        }

        @Override
        public boolean b() {
            return super.b() && cff.this.ad_() && !cff.this.gv();
        }

        @Override
        public boolean c() {
            return super.c() && cff.this.ad_() && !cff.this.gv();
        }
    }

    class d
    extends a {
        d() {
        }

        @Override
        public boolean h() {
            dqh $$0;
            if (cff.this.gm() && cff.this.gA() && cff.this.cQ.a(cff.this.dm(), 2.0) && ($$0 = cff.this.dO().c_(cff.this.cQ)) instanceof dqe) {
                dqe $$1 = (dqe)$$0;
                if ($$1.d()) {
                    cff.this.cQ = null;
                } else {
                    return true;
                }
            }
            return false;
        }

        @Override
        public boolean i() {
            return false;
        }

        @Override
        public void d() {
            dqh $$0 = cff.this.dO().c_(cff.this.cQ);
            if ($$0 instanceof dqe) {
                dqe $$1 = (dqe)$$0;
                $$1.a(cff.this);
            }
        }
    }

    class i
    extends a {
        i() {
        }

        @Override
        public boolean h() {
            return cff.this.cM == 0 && !cff.this.gm() && cff.this.gA();
        }

        @Override
        public boolean i() {
            return false;
        }

        @Override
        public void d() {
            cff.this.cM = 200;
            List<jd> $$0 = this.k();
            if ($$0.isEmpty()) {
                return;
            }
            for (jd $$1 : $$0) {
                if (cff.this.cS.b($$1)) continue;
                cff.this.cQ = $$1;
                return;
            }
            cff.this.cS.k();
            cff.this.cQ = $$0.get(0);
        }

        private List<jd> k() {
            jd $$02 = cff.this.do();
            ces $$12 = ((aqu)cff.this.dO()).y();
            Stream<cet> $$2 = $$12.c($$0 -> $$0.a(awp.c), $$02, 20, ces.b.c);
            return $$2.map(cet::f).filter(cff.this::k).sorted(Comparator.comparingDouble($$1 -> $$1.j($$02))).collect(Collectors.toList());
        }
    }

    @azt
    public class e
    extends a {
        public static final int b = 600;
        int d;
        private static final int e = 3;
        final List<jd> f;
        @Nullable
        private eps g;
        private static final int h = 60;
        private int i;

        e() {
            this.d = cff.this.dO().z.a(10);
            this.f = Lists.newArrayList();
            this.a(EnumSet.of(cam.a.a));
        }

        @Override
        public boolean h() {
            return cff.this.cQ != null && !cff.this.fY() && cff.this.gA() && !this.d(cff.this.cQ) && cff.this.dO().a_(cff.this.cQ).a(awe.aH);
        }

        @Override
        public boolean i() {
            return this.h();
        }

        @Override
        public void d() {
            this.d = 0;
            this.i = 0;
            super.d();
        }

        @Override
        public void e() {
            this.d = 0;
            this.i = 0;
            cff.this.bV.n();
            cff.this.bV.g();
        }

        @Override
        public void a() {
            if (cff.this.cQ == null) {
                return;
            }
            ++this.d;
            if (this.d > this.a(600)) {
                this.l();
                return;
            }
            if (cff.this.bV.m()) {
                return;
            }
            if (cff.this.b(cff.this.cQ, 16)) {
                boolean $$0 = this.a(cff.this.cQ);
                if (!$$0) {
                    this.l();
                } else if (this.g != null && cff.this.bV.j().a(this.g)) {
                    ++this.i;
                    if (this.i > 60) {
                        this.m();
                        this.i = 0;
                    }
                } else {
                    this.g = cff.this.bV.j();
                }
                return;
            }
            if (cff.this.l(cff.this.cQ)) {
                this.m();
                return;
            }
            cff.this.j(cff.this.cQ);
        }

        private boolean a(jd $$0) {
            cff.this.bV.a(10.0f);
            cff.this.bV.a($$0.u(), (double)$$0.v(), $$0.w(), 2, 1.0);
            return cff.this.bV.j() != null && cff.this.bV.j().j();
        }

        boolean b(jd $$0) {
            return this.f.contains($$0);
        }

        private void c(jd $$0) {
            this.f.add($$0);
            while (this.f.size() > 3) {
                this.f.remove(0);
            }
        }

        void k() {
            this.f.clear();
        }

        private void l() {
            if (cff.this.cQ != null) {
                this.c(cff.this.cQ);
            }
            this.m();
        }

        private void m() {
            cff.this.cQ = null;
            cff.this.cM = 200;
        }

        private boolean d(jd $$0) {
            if (cff.this.b($$0, 2)) {
                return true;
            }
            eps $$1 = cff.this.bV.j();
            return $$1 != null && $$1.l().equals($$0) && $$1.j() && $$1.c();
        }
    }

    public class f
    extends a {
        private static final int c = 600;
        int d;

        f() {
            this.d = cff.this.dO().z.a(10);
            this.a(EnumSet.of(cam.a.a));
        }

        @Override
        public boolean h() {
            return cff.this.cP != null && !cff.this.fY() && this.k() && cff.this.m(cff.this.cP) && !cff.this.b(cff.this.cP, 2);
        }

        @Override
        public boolean i() {
            return this.h();
        }

        @Override
        public void d() {
            this.d = 0;
            super.d();
        }

        @Override
        public void e() {
            this.d = 0;
            cff.this.bV.n();
            cff.this.bV.g();
        }

        @Override
        public void a() {
            if (cff.this.cP == null) {
                return;
            }
            ++this.d;
            if (this.d > this.a(600)) {
                cff.this.cP = null;
                return;
            }
            if (cff.this.bV.m()) {
                return;
            }
            if (cff.this.l(cff.this.cP)) {
                cff.this.cP = null;
                return;
            }
            cff.this.j(cff.this.cP);
        }

        private boolean k() {
            return cff.this.cI > 2400;
        }
    }

    class g
    extends a {
        static final int b = 30;

        g() {
        }

        @Override
        public boolean h() {
            if (cff.this.gD() >= 10) {
                return false;
            }
            if (cff.this.ah.i() < 0.3f) {
                return false;
            }
            return cff.this.gu() && cff.this.gG();
        }

        @Override
        public boolean i() {
            return this.h();
        }

        @Override
        public void a() {
            if (cff.this.ah.a(this.a(30)) != 0) {
                return;
            }
            for (int $$0 = 1; $$0 <= 2; ++$$0) {
                jd $$1 = cff.this.do().c($$0);
                dtc $$2 = cff.this.dO().a_($$1);
                dfy $$3 = $$2.b();
                dtc $$4 = null;
                if (!$$2.a(awe.aJ)) continue;
                if ($$3 instanceof dht) {
                    dht $$5 = (dht)$$3;
                    if (!$$5.h($$2)) {
                        $$4 = $$5.b($$5.g($$2) + 1);
                    }
                } else if ($$3 instanceof dnv) {
                    int $$6 = $$2.c(dnv.c);
                    if ($$6 < 7) {
                        $$4 = (dtc)$$2.a(dnv.c, $$6 + 1);
                    }
                } else if ($$2.a(dga.oi)) {
                    int $$7 = $$2.c(doc.c);
                    if ($$7 < 3) {
                        $$4 = (dtc)$$2.a(doc.c, $$7 + 1);
                    }
                } else if ($$2.a(dga.sv) || $$2.a(dga.sw)) {
                    ((dgb)((Object)$$2.b())).a((aqu)cff.this.dO(), cff.this.ah, $$1, $$2);
                }
                if ($$4 == null) continue;
                cff.this.dO().c(2011, $$1, 15);
                cff.this.dO().b($$1, $$4);
                cff.this.gF();
            }
        }
    }

    class l
    extends cam {
        private static final int b = 22;

        l() {
            this.a(EnumSet.of(cam.a.a));
        }

        @Override
        public boolean b() {
            return cff.this.bV.l() && cff.this.ah.a(10) == 0;
        }

        @Override
        public boolean c() {
            return cff.this.bV.m();
        }

        @Override
        public void d() {
            exc $$0 = this.h();
            if ($$0 != null) {
                cff.this.bV.a(cff.this.bV.a(jd.a($$0), 1), 1.0);
            }
        }

        @Nullable
        private exc h() {
            exc $$2;
            if (cff.this.gG() && !cff.this.b(cff.this.cQ, 22)) {
                exc $$0 = exc.b(cff.this.cQ);
                exc $$1 = $$0.d(cff.this.dm()).d();
            } else {
                $$2 = cff.this.g(0.0f);
            }
            int $$3 = 8;
            exc $$4 = cel.a(cff.this, 8, 7, $$2.c, $$2.e, 1.5707964f, 3, 1);
            if ($$4 != null) {
                return $$4;
            }
            return ceh.a(cff.this, 8, 4, -2, $$2.c, $$2.e, 1.5707963705062866);
        }
    }

    class h
    extends cce {
        h(cff $$0) {
            super($$0, new Class[0]);
        }

        @Override
        public boolean c() {
            return cff.this.ad_() && super.c();
        }

        @Override
        protected void a(btp $$0, btn $$1) {
            if ($$0 instanceof cff && this.e.F($$1)) {
                $$0.h($$1);
            }
        }
    }

    static class c
    extends ccf<cmx> {
        c(cff $$0) {
            super($$0, cmx.class, 10, true, false, $$0::a_);
        }

        @Override
        public boolean b() {
            return this.i() && super.b();
        }

        @Override
        public boolean c() {
            boolean $$0 = this.i();
            if (!$$0 || this.e.p() == null) {
                this.g = null;
                return false;
            }
            return super.c();
        }

        private boolean i() {
            cff $$0 = (cff)this.e;
            return $$0.ad_() && !$$0.gv();
        }
    }

    abstract class a
    extends cam {
        a() {
        }

        public abstract boolean h();

        public abstract boolean i();

        @Override
        public boolean b() {
            return this.h() && !cff.this.ad_();
        }

        @Override
        public boolean c() {
            return this.i() && !cff.this.ad_();
        }
    }
}

