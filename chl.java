/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import java.util.function.IntFunction;
import javax.annotation.Nullable;

public class chl
extends chh
implements buo<d>,
ckh {
    private static final int cc = 5;
    private static final ajw<Integer> cd = aka.a(chl.class, ajy.b);
    private static final ajw<Integer> ce = aka.a(chl.class, ajy.b);
    private static final bsu cg = bsx.an.n().a(bst.a().a(bss.a, 0.0f, bsx.an.m() - 0.8125f, -0.3f)).a(0.5f);
    boolean ch;
    @Nullable
    private chl ci;
    @Nullable
    private chl cj;

    public chl(bsx<? extends chl> $$0, dcw $$1) {
        super((bsx<? extends chh>)$$0, $$1);
    }

    public boolean gn() {
        return false;
    }

    private void x(int $$0) {
        this.ao.a(cd, Math.max(1, Math.min(5, $$0)));
    }

    private void b(ayw $$0) {
        int $$1 = $$0.i() < 0.04f ? 5 : 3;
        this.x(1 + $$0.a($$1));
    }

    public int go() {
        return this.ao.a(cd);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("Variant", this.gv().g);
        $$0.a("Strength", this.go());
    }

    @Override
    public void a(ub $$0) {
        this.x($$0.h("Strength"));
        super.a($$0);
        this.a(chl$d.a($$0.h("Variant")));
    }

    @Override
    protected void B() {
        this.bW.a(0, new cag(this));
        this.bW.a(1, new cbq(this, 1.2));
        this.bW.a(2, new cat(this, 2.1f));
        this.bW.a(3, new cbl(this, 1.25, 40, 20.0f));
        this.bW.a(3, new cbf(this, 1.2));
        this.bW.a(4, new bzy(this, 1.0));
        this.bW.a(5, new cbu(this, 1.25, $$0 -> $$0.a(awn.ao), false));
        this.bW.a(6, new cal(this, 1.0));
        this.bW.a(7, new cbz(this, 0.7));
        this.bW.a(8, new cau(this, cmx.class, 6.0f));
        this.bW.a(9, new cbh(this));
        this.bX.a(1, new c(this));
        this.bX.a(2, new a(this));
    }

    public static buv.a gu() {
        return chl.s().a(buw.m, 40.0);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cd, 0);
        $$0.a(ce, 0);
    }

    public d gv() {
        return chl$d.a(this.ao.a(ce));
    }

    @Override
    public void a(d $$0) {
        this.ao.a(ce, $$0.g);
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.an);
    }

    @Override
    protected boolean a(cmx $$0, cuq $$1) {
        avo $$6;
        int $$2 = 0;
        int $$3 = 0;
        float $$4 = 0.0f;
        boolean $$5 = false;
        if ($$1.a(cut.pw)) {
            $$2 = 10;
            $$3 = 3;
            $$4 = 2.0f;
        } else if ($$1.a(dga.ij.r())) {
            $$2 = 90;
            $$3 = 6;
            $$4 = 10.0f;
            if (this.gz() && this.g() == 0 && this.gp()) {
                $$5 = true;
                this.f($$0);
            }
        }
        if (this.ew() < this.eN() && $$4 > 0.0f) {
            this.c($$4);
            $$5 = true;
        }
        if (this.o_() && $$2 > 0) {
            this.dO().a(lm.O, this.d(1.0), this.dw() + 0.5, this.g(1.0), 0.0, 0.0, 0.0);
            if (!this.dO().B) {
                this.b_($$2);
            }
            $$5 = true;
        }
        if ($$3 > 0 && ($$5 || !this.gz()) && this.gF() < this.gL()) {
            $$5 = true;
            if (!this.dO().B) {
                this.v($$3);
            }
        }
        if ($$5 && !this.aX() && ($$6 = this.gm()) != null) {
            this.dO().a(null, this.dt(), this.dv(), this.dz(), this.gm(), this.de(), 1.0f, 1.0f + (this.ah.i() - this.ah.i()) * 0.2f);
        }
        return $$5;
    }

    @Override
    public boolean fc() {
        return this.ex() || this.gC();
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        d $$6;
        ayw $$4 = $$0.E_();
        this.b($$4);
        if ($$3 instanceof b) {
            d $$5 = ((b)$$3).a;
        } else {
            $$6 = ad.a(chl$d.values(), $$4);
            $$3 = new b($$6);
        }
        this.a($$6);
        return super.a($$0, $$1, $$2, $$3);
    }

    @Override
    protected boolean gl() {
        return false;
    }

    @Override
    protected avo gJ() {
        return avp.nZ;
    }

    @Override
    protected avo v() {
        return avp.nY;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.od;
    }

    @Override
    protected avo n_() {
        return avp.ob;
    }

    @Override
    @Nullable
    protected avo gm() {
        return avp.oc;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(avp.of, 0.15f, 1.0f);
    }

    @Override
    protected void x() {
        this.a(avp.oa, 1.0f, (this.ah.i() - this.ah.i()) * 0.2f + 1.0f);
    }

    @Override
    public int af_() {
        return this.t() ? this.go() : 0;
    }

    @Override
    public boolean d(bsy $$0) {
        return true;
    }

    @Override
    public boolean l(cuq $$0) {
        return $$0.a(awn.g);
    }

    @Override
    public boolean f() {
        return false;
    }

    @Nullable
    private static cti n(cuq $$0) {
        dfy $$1 = dfy.a($$0.g());
        if ($$1 instanceof dpu) {
            return ((dpu)$$1).b();
        }
        return null;
    }

    @Nullable
    public cti gw() {
        return chl.n(this.a(bsy.g));
    }

    @Override
    public int gL() {
        return 30;
    }

    @Override
    public boolean a(cfe $$0) {
        return $$0 != this && $$0 instanceof chl && this.gS() && ((chl)$$0).gS();
    }

    @Nullable
    public chl b(aqu $$0, bsl $$1) {
        chl $$2 = this.gx();
        if ($$2 != null) {
            this.a($$1, $$2);
            chl $$3 = (chl)$$1;
            int $$4 = this.ah.a(Math.max(this.go(), $$3.go())) + 1;
            if (this.ah.i() < 0.03f) {
                ++$$4;
            }
            $$2.x($$4);
            $$2.a(this.ah.h() ? this.gv() : $$3.gv());
        }
        return $$2;
    }

    @Nullable
    protected chl gx() {
        return bsx.an.a(this.dO());
    }

    private void k(btn $$0) {
        cno $$1 = new cno(this.dO(), this);
        double $$2 = $$0.dt() - this.dt();
        double $$3 = $$0.e(0.3333333333333333) - $$1.dv();
        double $$4 = $$0.dz() - this.dz();
        double $$5 = Math.sqrt($$2 * $$2 + $$4 * $$4) * (double)0.2f;
        $$1.c($$2, $$3 + $$5, $$4, 1.5f, 10.0f);
        if (!this.aX()) {
            this.dO().a(null, this.dt(), this.dv(), this.dz(), avp.oe, this.de(), 1.0f, 1.0f + (this.ah.i() - this.ah.i()) * 0.2f);
        }
        this.dO().b($$1);
        this.ch = true;
    }

    void E(boolean $$0) {
        this.ch = $$0;
    }

    @Override
    public boolean a(float $$0, float $$1, brk $$2) {
        int $$3 = this.e($$0, $$1);
        if ($$3 <= 0) {
            return false;
        }
        if ($$0 >= 6.0f) {
            this.a($$2, (float)$$3);
            if (this.bT()) {
                for (bsr $$4 : this.cW()) {
                    $$4.a($$2, (float)$$3);
                }
            }
        }
        this.eJ();
        return true;
    }

    public void gy() {
        if (this.ci != null) {
            this.ci.cj = null;
        }
        this.ci = null;
    }

    @Override
    public void a(chl $$0) {
        this.ci = $$0;
        this.ci.cj = this;
    }

    public boolean gV() {
        return this.cj != null;
    }

    public boolean gW() {
        return this.ci != null;
    }

    @Nullable
    public chl gX() {
        return this.ci;
    }

    @Override
    protected double gj() {
        return 2.0;
    }

    @Override
    protected void gM() {
        if (!this.gW() && this.o_()) {
            super.gM();
        }
    }

    @Override
    public boolean gN() {
        return false;
    }

    @Override
    public void a(btn $$0, float $$1) {
        this.k($$0);
    }

    @Override
    public exc cM() {
        return new exc(0.0, 0.75 * (double)this.cL(), (double)this.dj() * 0.5);
    }

    @Override
    public bsu e(bua $$0) {
        return this.o_() ? cg : super.e($$0);
    }

    @Override
    protected exc a(bsr $$0, bsu $$1, float $$2) {
        return chl.a(this, $$0, $$1.d());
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

    public static final class d
    extends Enum<d>
    implements azk {
        public static final /* enum */ d a = new d(0, "creamy");
        public static final /* enum */ d b = new d(1, "white");
        public static final /* enum */ d c = new d(2, "brown");
        public static final /* enum */ d d = new d(3, "gray");
        public static final Codec<d> e;
        private static final IntFunction<d> f;
        final int g;
        private final String h;
        private static final /* synthetic */ d[] i;

        public static d[] values() {
            return (d[])i.clone();
        }

        public static d valueOf(String $$0) {
            return Enum.valueOf(d.class, $$0);
        }

        private d(int $$0, String $$1) {
            this.g = $$0;
            this.h = $$1;
        }

        public int a() {
            return this.g;
        }

        public static d a(int $$0) {
            return f.apply($$0);
        }

        @Override
        public String c() {
            return this.h;
        }

        private static /* synthetic */ d[] b() {
            return new d[]{a, b, c, d};
        }

        static {
            i = chl$d.b();
            e = azk.a(d::values);
            f = axe.a(d::a, chl$d.values(), axe.a.c);
        }
    }

    static class c
    extends cce {
        public c(chl $$0) {
            super($$0, new Class[0]);
        }

        @Override
        public boolean c() {
            btp btp2 = this.e;
            if (btp2 instanceof chl) {
                chl $$0 = (chl)btp2;
                if ($$0.ch) {
                    $$0.E(false);
                    return false;
                }
            }
            return super.c();
        }
    }

    static class a
    extends ccf<cgh> {
        public a(chl $$02) {
            super($$02, cgh.class, 16, false, true, $$0 -> !((cgh)$$0).s());
        }

        @Override
        protected double l() {
            return super.l() * 0.25;
        }
    }

    static class b
    extends bsl.a {
        public final d a;

        b(d $$0) {
            super(true);
            this.a = $$0;
        }
    }
}

