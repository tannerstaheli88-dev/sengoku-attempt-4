/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Dynamic
 *  javax.annotation.Nullable
 *  org.jetbrains.annotations.Contract
 *  org.slf4j.Logger
 */
import com.google.common.annotations.VisibleForTesting;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import java.util.Collections;
import java.util.Optional;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import org.jetbrains.annotations.Contract;
import org.slf4j.Logger;

public class cmb
extends ckd
implements dyi {
    private static final Logger ce = LogUtils.getLogger();
    private static final int cf = 40;
    private static final int cg = 200;
    private static final int ch = 500;
    private static final float ci = 0.3f;
    private static final float cj = 1.0f;
    private static final float ck = 1.5f;
    private static final int cl = 30;
    private static final ajw<Integer> cm = aka.a(cmb.class, ajy.b);
    private static final int cn = 200;
    private static final int co = 260;
    private static final int cp = 20;
    private static final int cq = 120;
    private static final int cr = 20;
    private static final int cs = 35;
    private static final int ct = 10;
    private static final int cu = 20;
    private static final int cv = 100;
    private static final int cw = 20;
    private static final int cx = 30;
    private static final float cy = 4.5f;
    private static final float cz = 0.7f;
    private static final int cA = 30;
    private int cB;
    private int cD;
    private int cE;
    private int cF;
    public bsm b = new bsm();
    public bsm c = new bsm();
    public bsm d = new bsm();
    public bsm e = new bsm();
    public bsm cc = new bsm();
    public bsm cd = new bsm();
    private final dxw<dyi.b> cG;
    private final dyi.d cH;
    private dyi.a cI;
    cma cJ = new cma(this::c, Collections.emptyList());

    public cmb(bsx<? extends ckd> $$0, dcw $$1) {
        super($$0, $$1);
        this.cH = new a();
        this.cI = new dyi.a();
        this.cG = new dxw<dyi.b>(new dyi.b(this));
        this.bR = 5;
        this.N().a(true);
        this.a(epv.m, 0.0f);
        this.a(epv.q, 8.0f);
        this.a(epv.f, 8.0f);
        this.a(epv.i, 8.0f);
        this.a(epv.o, 0.0f);
        this.a(epv.n, 0.0f);
    }

    @Override
    public zg<abu> a(aqt $$0) {
        return new abv((bsr)this, $$0, this.c(bua.n) ? 1 : 0);
    }

    @Override
    public void a(abv $$0) {
        super.a($$0);
        if ($$0.p() == 1) {
            this.b(bua.n);
        }
    }

    @Override
    public boolean a(dcz $$0) {
        return super.a($$0) && $$0.a((bsr)this, this.am().n().a(this.dm()));
    }

    @Override
    public float a(jd $$0, dcz $$1) {
        return 0.0f;
    }

    @Override
    public boolean b(brk $$0) {
        if (this.go() && !$$0.a(awg.d)) {
            return true;
        }
        return super.b($$0);
    }

    boolean go() {
        return this.c(bua.o) || this.c(bua.n);
    }

    @Override
    protected boolean o(bsr $$0) {
        return false;
    }

    @Override
    public boolean fK() {
        return true;
    }

    @Override
    protected float aP() {
        return this.aa + 0.55f;
    }

    public static buv.a s() {
        return ckd.gq().a(buw.s, 500.0).a(buw.v, 0.3f).a(buw.p, 1.0).a(buw.d, 1.5).a(buw.c, 30.0);
    }

    @Override
    public boolean bd() {
        return true;
    }

    @Override
    protected float fa() {
        return 4.0f;
    }

    @Override
    @Nullable
    protected avo v() {
        if (this.c(bua.l) || this.go()) {
            return null;
        }
        return this.x().b();
    }

    @Override
    protected avo d(brk $$0) {
        return avp.BO;
    }

    @Override
    protected avo n_() {
        return avp.BK;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(avp.BY, 10.0f, 1.0f);
    }

    @Override
    public boolean D(bsr $$0) {
        this.dO().a((bsr)this, (byte)4);
        this.a(avp.BJ, 10.0f, this.fb());
        bzh.a((btn)this, 40);
        return super.D($$0);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cm, 0);
    }

    public int t() {
        return this.ao.a(cm);
    }

    private void gr() {
        this.ao.a(cm, this.gu());
    }

    @Override
    public void l() {
        dcw dcw2 = this.dO();
        if (dcw2 instanceof aqu) {
            aqu $$0 = (aqu)dcw2;
            dyi.c.a((dcw)$$0, this.cI, this.cH);
            if (this.fT() || this.Y()) {
                cmc.a((btn)this);
            }
        }
        super.l();
        if (this.dO().x_()) {
            if (this.ai % this.gs() == 0) {
                this.cE = 10;
                if (!this.aX()) {
                    this.dO().a(this.dt(), this.dv(), this.dz(), avp.BN, this.de(), 5.0f, this.fb(), false);
                }
            }
            this.cD = this.cB;
            if (this.cB > 0) {
                --this.cB;
            }
            this.cF = this.cE;
            if (this.cE > 0) {
                --this.cE;
            }
            switch (this.at()) {
                case n: {
                    this.a(this.d);
                    break;
                }
                case o: {
                    this.a(this.e);
                }
            }
        }
    }

    @Override
    protected void ab() {
        aqu $$0 = (aqu)this.dO();
        $$0.ag().a("wardenBrain");
        this.dT().a($$0, this);
        this.dO().ag().c();
        super.ab();
        if ((this.ai + this.an()) % 120 == 0) {
            cmb.a($$0, this.dm(), this, 20);
        }
        if (this.ai % 20 == 0) {
            this.cJ.a($$0, this::c);
            this.gr();
        }
        cmc.a(this);
    }

    @Override
    public void b(byte $$0) {
        if ($$0 == 4) {
            this.b.a();
            this.cc.a(this.ai);
        } else if ($$0 == 61) {
            this.cB = 10;
        } else if ($$0 == 62) {
            this.cd.a(this.ai);
        } else {
            super.b($$0);
        }
    }

    private int gs() {
        float $$0 = (float)this.t() / (float)clz.c.a();
        return 40 - ayo.d(ayo.a($$0, 0.0f, 1.0f) * 30.0f);
    }

    public float H(float $$0) {
        return ayo.i($$0, this.cD, this.cB) / 10.0f;
    }

    public float I(float $$0) {
        return ayo.i($$0, this.cF, this.cE) / 10.0f;
    }

    private void a(bsm $$0) {
        if ((float)$$0.b() < 4500.0f) {
            ayw $$1 = this.dR();
            dtc $$2 = this.bq();
            if ($$2.l() != dmf.a) {
                for (int $$3 = 0; $$3 < 30; ++$$3) {
                    double $$4 = this.dt() + (double)ayo.b($$1, -0.7f, 0.7f);
                    double $$5 = this.dv();
                    double $$6 = this.dz() + (double)ayo.b($$1, -0.7f, 0.7f);
                    this.dO().a(new le(lm.b, $$2), $$4, $$5, $$6, 0.0, 0.0, 0.0);
                }
            }
        }
    }

    @Override
    public void a(ajw<?> $$0) {
        if (at.equals($$0)) {
            switch (this.at()) {
                case l: {
                    this.b.a(this.ai);
                    break;
                }
                case m: {
                    this.c.a(this.ai);
                    break;
                }
                case n: {
                    this.d.a(this.ai);
                    break;
                }
                case o: {
                    this.e.a(this.ai);
                }
            }
        }
        super.a($$0);
    }

    @Override
    public boolean a(dco $$0) {
        return this.go();
    }

    @Override
    protected buq<?> a(Dynamic<?> $$0) {
        return cmc.a(this, $$0);
    }

    public buq<cmb> dT() {
        return super.dT();
    }

    @Override
    protected void aa() {
        super.aa();
        agf.a(this);
    }

    @Override
    public void a(BiConsumer<dxw<?>, aqu> $$0) {
        dcw dcw2 = this.dO();
        if (dcw2 instanceof aqu) {
            aqu $$1 = (aqu)dcw2;
            $$0.accept(this.cG, $$1);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Contract(value="null->false")
    public boolean c(@Nullable bsr $$0) {
        if (!($$0 instanceof btn)) return false;
        btn $$1 = (btn)$$0;
        if (this.dO() != $$0.dO()) return false;
        if (!bsw.e.test($$0)) return false;
        if (this.s($$0)) return false;
        if ($$1.am() == bsx.d) return false;
        if ($$1.am() == bsx.bm) return false;
        if ($$1.cv()) return false;
        if ($$1.ex()) return false;
        if (!this.dO().C_().a($$1.cK())) return false;
        return true;
    }

    public static void a(aqu $$0, exc $$1, @Nullable bsr $$2, int $$3) {
        brz $$4 = new brz(bsb.G, 260, 0, false, false);
        bsa.a($$0, $$2, $$1, $$3, $$4, 200);
    }

    @Override
    public void b(ub $$02) {
        super.b($$02);
        akp<uy> $$12 = this.dQ().a(up.a);
        cma.a(this::c).encodeStart($$12, (Object)this.cJ).resultOrPartial($$0 -> ce.error("Failed to encode anger state for Warden: '{}'", $$0)).ifPresent($$1 -> $$02.a("anger", (uy)$$1));
        dyi.a.a.encodeStart($$12, (Object)this.cI).resultOrPartial($$0 -> ce.error("Failed to encode vibration listener for Warden: '{}'", $$0)).ifPresent($$1 -> $$02.a("listener", (uy)$$1));
    }

    @Override
    public void a(ub $$02) {
        super.a($$02);
        akp<uy> $$1 = this.dQ().a(up.a);
        if ($$02.e("anger")) {
            cma.a(this::c).parse($$1, (Object)$$02.c("anger")).resultOrPartial($$0 -> ce.error("Failed to parse anger state for Warden: '{}'", $$0)).ifPresent($$0 -> {
                this.cJ = $$0;
            });
            this.gr();
        }
        if ($$02.b("listener", 10)) {
            dyi.a.a.parse($$1, (Object)$$02.p("listener")).resultOrPartial($$0 -> ce.error("Failed to parse vibration listener for Warden: '{}'", $$0)).ifPresent($$0 -> {
                this.cI = $$0;
            });
        }
    }

    private void gt() {
        if (!this.c(bua.l)) {
            this.a(this.x().c(), 10.0f, this.fb());
        }
    }

    public clz x() {
        return clz.a(this.gu());
    }

    private int gu() {
        return this.cJ.b(this.p());
    }

    public void d(bsr $$0) {
        this.cJ.a($$0);
    }

    public void e(@Nullable bsr $$0) {
        this.a($$0, 35, true);
    }

    @VisibleForTesting
    public void a(@Nullable bsr $$0, int $$1, boolean $$2) {
        if (!this.fZ() && this.c($$0)) {
            cmc.a((btn)this);
            boolean $$3 = !(this.p() instanceof cmx);
            int $$4 = this.cJ.a($$0, $$1);
            if ($$0 instanceof cmx && $$3 && clz.a($$4).d()) {
                this.dT().b(ccs.o);
            }
            if ($$2) {
                this.gt();
            }
        }
    }

    public Optional<btn> gk() {
        if (this.x().d()) {
            return this.cJ.a();
        }
        return Optional.empty();
    }

    @Override
    @Nullable
    public btn p() {
        return this.P();
    }

    @Override
    public boolean h(double $$0) {
        return false;
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        this.dT().a(ccs.aE, azs.a, 1200L);
        if ($$2 == btr.k) {
            this.b(bua.n);
            this.dT().a(ccs.aC, azs.a, cmc.a);
            this.a(avp.BG, 5.0f, 1.0f);
        }
        return super.a($$0, $$1, $$2, $$3);
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        boolean $$2 = super.a($$0, $$1);
        if (!(this.dO().B || this.fZ() || this.go())) {
            bsr $$3 = $$0.d();
            this.a($$3, clz.c.a() + 20, false);
            if (this.bF.c(ccs.o).isEmpty() && $$3 instanceof btn) {
                btn $$4 = (btn)$$3;
                if ($$0.b() || this.a((bsr)$$4, 5.0)) {
                    this.j($$4);
                }
            }
        }
        return $$2;
    }

    public void j(btn $$0) {
        this.dT().b(ccs.ay);
        this.dT().a(ccs.o, $$0);
        this.dT().b(ccs.E);
        bzh.a((btn)this, 200);
    }

    @Override
    public bsu e(bua $$0) {
        bsu $$1 = super.e($$0);
        if (this.go()) {
            return bsu.c($$1.a(), 1.0f);
        }
        return $$1;
    }

    @Override
    public boolean bB() {
        return !this.go() && super.bB();
    }

    @Override
    protected void E(bsr $$0) {
        if (!this.fZ() && !this.dT().a(ccs.aH)) {
            this.dT().a(ccs.aH, azs.a, 20L);
            this.e($$0);
            cmc.a(this, $$0.do());
        }
        super.E($$0);
    }

    @VisibleForTesting
    public cma gl() {
        return this.cJ;
    }

    @Override
    protected cda b(dcw $$0) {
        return new ccz(this, this, $$0){

            @Override
            protected epu a(int $$0) {
                this.o = new eqa();
                this.o.a(true);
                return new epu(this, this.o, $$0){

                    @Override
                    protected float a(epq $$0, epq $$1) {
                        return $$0.b($$1);
                    }
                };
            }
        };
    }

    @Override
    public dyi.a gm() {
        return this.cI;
    }

    @Override
    public dyi.d gn() {
        return this.cH;
    }

    class a
    implements dyi.d {
        private static final int b = 16;
        private final dyd c;

        a() {
            this.c = new dxx(cmb.this, cmb.this.cL());
        }

        @Override
        public int a() {
            return 16;
        }

        @Override
        public dyd b() {
            return this.c;
        }

        @Override
        public awu<dxz> c() {
            return awl.b;
        }

        @Override
        public boolean d() {
            return true;
        }

        @Override
        public boolean a(aqu $$0, jd $$1, jm<dxz> $$2, dxz.a $$3) {
            btn $$4;
            if (cmb.this.fZ() || cmb.this.ex() || cmb.this.dT().a(ccs.aI) || cmb.this.go() || !$$0.C_().a($$1)) {
                return false;
            }
            bsr bsr2 = $$3.a();
            return !(bsr2 instanceof btn) || cmb.this.c((bsr)($$4 = (btn)bsr2));
        }

        @Override
        public void a(aqu $$0, jd $$1, jm<dxz> $$2, @Nullable bsr $$3, @Nullable bsr $$4, float $$5) {
            if (cmb.this.ex()) {
                return;
            }
            cmb.this.bF.a(ccs.aI, azs.a, 40L);
            $$0.a((bsr)cmb.this, (byte)61);
            cmb.this.a(avp.BZ, 5.0f, cmb.this.fb());
            jd $$6 = $$1;
            if ($$4 != null) {
                if (cmb.this.a($$4, 30.0)) {
                    if (cmb.this.dT().a(ccs.aA)) {
                        if (cmb.this.c($$4)) {
                            $$6 = $$4.do();
                        }
                        cmb.this.e($$4);
                    } else {
                        cmb.this.a($$4, 10, true);
                    }
                }
                cmb.this.dT().a(ccs.aA, azs.a, 100L);
            } else {
                cmb.this.e($$3);
            }
            if (!cmb.this.x().d()) {
                Optional<btn> $$7 = cmb.this.cJ.a();
                if ($$4 != null || $$7.isEmpty() || $$7.get() == $$3) {
                    cmc.a(cmb.this, $$6);
                }
            }
        }
    }
}

