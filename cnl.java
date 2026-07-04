/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collection;
import java.util.Collections;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class cnl
extends cnp {
    private static final Logger b = LogUtils.getLogger();
    private final ayw c = ayw.a();
    private boolean d;
    private int e;
    private static final int f = 10;
    private static final ajw<Integer> g = aka.a(cnl.class, ajy.b);
    private static final ajw<Boolean> h = aka.a(cnl.class, ajy.k);
    private int i;
    private int j;
    private int k;
    private int l;
    private float m;
    private boolean n = true;
    @Nullable
    private bsr o;
    private a p = a.a;
    private final int q;
    private final int r;

    private cnl(bsx<? extends cnl> $$0, dcw $$1, int $$2, int $$3) {
        super((bsx<? extends cnp>)$$0, $$1);
        this.au = true;
        this.q = Math.max(0, $$2);
        this.r = Math.max(0, $$3);
    }

    public cnl(bsx<? extends cnl> $$0, dcw $$1) {
        this($$0, $$1, 0, 0);
    }

    public cnl(cmx $$0, dcw $$1, int $$2, int $$3) {
        this(bsx.bz, $$1, $$2, $$3);
        this.c($$0);
        float $$4 = $$0.dG();
        float $$5 = $$0.dE();
        float $$6 = ayo.b(-$$5 * ((float)Math.PI / 180) - (float)Math.PI);
        float $$7 = ayo.a(-$$5 * ((float)Math.PI / 180) - (float)Math.PI);
        float $$8 = -ayo.b(-$$4 * ((float)Math.PI / 180));
        float $$9 = ayo.a(-$$4 * ((float)Math.PI / 180));
        double $$10 = $$0.dt() - (double)$$7 * 0.3;
        double $$11 = $$0.dx();
        double $$12 = $$0.dz() - (double)$$6 * 0.3;
        this.b($$10, $$11, $$12, $$5, $$4);
        exc $$13 = new exc(-$$7, ayo.a(-($$9 / $$8), -5.0f, 5.0f), -$$6);
        double $$14 = $$13.f();
        $$13 = $$13.d(0.6 / $$14 + this.ah.a(0.5, 0.0103365), 0.6 / $$14 + this.ah.a(0.5, 0.0103365), 0.6 / $$14 + this.ah.a(0.5, 0.0103365));
        this.i($$13);
        this.t((float)(ayo.d($$13.c, $$13.e) * 57.2957763671875));
        this.u((float)(ayo.d($$13.d, $$13.h()) * 57.2957763671875));
        this.O = this.dE();
        this.P = this.dG();
    }

    @Override
    protected void a(aka.a $$0) {
        $$0.a(g, 0);
        $$0.a(h, false);
    }

    @Override
    public void a(ajw<?> $$0) {
        if (g.equals($$0)) {
            int $$1 = this.ar().a(g);
            bsr bsr2 = this.o = $$1 > 0 ? this.dO().a($$1 - 1) : null;
        }
        if (h.equals($$0)) {
            this.d = this.ar().a(h);
            if (this.d) {
                this.n(this.dr().c, -0.4f * ayo.a(this.c, 0.6f, 1.0f), this.dr().e);
            }
        }
        super.a($$0);
    }

    @Override
    public boolean a(double $$0) {
        double $$1 = 64.0;
        return $$0 < 4096.0;
    }

    @Override
    public void a(double $$0, double $$1, double $$2, float $$3, float $$4, int $$5) {
    }

    @Override
    public void l() {
        boolean $$4;
        this.c.b(this.cz().getLeastSignificantBits() ^ this.dO().Z());
        super.l();
        cmx $$0 = this.t();
        if ($$0 == null) {
            this.aq();
            return;
        }
        if (!this.dO().B && this.a($$0)) {
            return;
        }
        if (this.aF()) {
            ++this.i;
            if (this.i >= 1200) {
                this.aq();
                return;
            }
        } else {
            this.i = 0;
        }
        float $$1 = 0.0f;
        jd $$2 = this.do();
        epe $$3 = this.dO().b_($$2);
        if ($$3.a(awk.a)) {
            $$1 = $$3.a((dcc)this.dO(), $$2);
        }
        boolean bl2 = $$4 = $$1 > 0.0f;
        if (this.p == a.a) {
            if (this.o != null) {
                this.i(exc.b);
                this.p = a.b;
                return;
            }
            if ($$4) {
                this.i(this.dr().d(0.3, 0.2, 0.3));
                this.p = a.c;
                return;
            }
            this.w();
        } else {
            if (this.p == a.b) {
                if (this.o != null) {
                    if (this.o.dJ() || this.o.dO().af() != this.dO().af()) {
                        this.A(null);
                        this.p = a.a;
                    } else {
                        this.a_(this.o.dt(), this.o.e(0.8), this.o.dz());
                    }
                }
                return;
            }
            if (this.p == a.c) {
                exc $$5 = this.dr();
                double $$6 = this.dv() + $$5.d - (double)$$2.v() - (double)$$1;
                if (Math.abs($$6) < 0.01) {
                    $$6 += Math.signum($$6) * 0.1;
                }
                this.n($$5.c * 0.9, $$5.d - $$6 * (double)this.ah.i() * 0.2, $$5.e * 0.9);
                this.n = this.j > 0 || this.l > 0 ? this.n && this.e < 10 && this.b($$2) : true;
                if ($$4) {
                    this.e = Math.max(0, this.e - 1);
                    if (this.d) {
                        this.i(this.dr().b(0.0, -0.1 * (double)this.c.i() * (double)this.c.i(), 0.0));
                    }
                    if (!this.dO().B) {
                        this.a($$2);
                    }
                } else {
                    this.e = Math.min(10, this.e + 1);
                }
            }
        }
        if (!$$3.a(awk.a)) {
            this.i(this.dr().b(0.0, -0.03, 0.0));
        }
        this.a(bts.a, this.dr());
        this.I();
        if (this.p == a.a && (this.aF() || this.Q)) {
            this.i(exc.b);
        }
        double $$7 = 0.92;
        this.i(this.dr().a(0.92));
        this.av();
    }

    private boolean a(cmx $$0) {
        cuq $$1 = $$0.eT();
        cuq $$2 = $$0.eU();
        boolean $$3 = $$1.a(cut.qV);
        boolean $$4 = $$2.a(cut.qV);
        if ($$0.dJ() || !$$0.bE() || !$$3 && !$$4 || this.g($$0) > 1024.0) {
            this.aq();
            return true;
        }
        return false;
    }

    private void w() {
        exa $$0 = cnr.a((bsr)this, this::b);
        this.b($$0);
    }

    @Override
    protected boolean b(bsr $$0) {
        return super.b($$0) || $$0.bE() && $$0 instanceof cjh;
    }

    @Override
    protected void a(ewz $$0) {
        super.a($$0);
        if (!this.dO().B) {
            this.A($$0.a());
        }
    }

    @Override
    protected void a(ewy $$0) {
        super.a($$0);
        this.i(this.dr().d().a($$0.a(this)));
    }

    private void A(@Nullable bsr $$0) {
        this.o = $$0;
        this.ar().a(g, $$0 == null ? 0 : $$0.an() + 1);
    }

    private void a(jd $$0) {
        aqu $$1 = (aqu)this.dO();
        int $$2 = 1;
        jd $$3 = $$0.d();
        if (this.ah.i() < 0.25f && this.dO().r($$3)) {
            ++$$2;
        }
        if (this.ah.i() < 0.5f && !this.dO().h($$3)) {
            --$$2;
        }
        if (this.j > 0) {
            --this.j;
            if (this.j <= 0) {
                this.k = 0;
                this.l = 0;
                this.ar().a(h, false);
            }
        } else if (this.l > 0) {
            this.l -= $$2;
            if (this.l > 0) {
                double $$9;
                double $$8;
                this.m += (float)this.ah.a(0.0, 9.188);
                float $$4 = this.m * ((float)Math.PI / 180);
                float $$5 = ayo.a($$4);
                float $$6 = ayo.b($$4);
                double $$7 = this.dt() + (double)($$5 * (float)this.l * 0.1f);
                dtc $$10 = $$1.a_(jd.a($$7, ($$8 = (double)((float)ayo.a(this.dv()) + 1.0f)) - 1.0, $$9 = this.dz() + (double)($$6 * (float)this.l * 0.1f)));
                if ($$10.a(dga.G)) {
                    if (this.ah.i() < 0.15f) {
                        $$1.a(lm.d, $$7, $$8 - (double)0.1f, $$9, 1, (double)$$5, 0.1, (double)$$6, 0.0);
                    }
                    float $$11 = $$5 * 0.04f;
                    float $$12 = $$6 * 0.04f;
                    $$1.a(lm.E, $$7, $$8, $$9, 0, (double)$$12, 0.01, (double)(-$$11), 1.0);
                    $$1.a(lm.E, $$7, $$8, $$9, 0, (double)(-$$12), 0.01, (double)$$11, 1.0);
                }
            } else {
                this.a(avp.iX, 0.25f, 1.0f + (this.ah.i() - this.ah.i()) * 0.4f);
                double $$13 = this.dv() + 0.5;
                $$1.a(lm.d, this.dt(), $$13, this.dz(), (int)(1.0f + this.dj() * 20.0f), (double)this.dj(), 0.0, (double)this.dj(), 0.2f);
                $$1.a(lm.E, this.dt(), $$13, this.dz(), (int)(1.0f + this.dj() * 20.0f), (double)this.dj(), 0.0, (double)this.dj(), 0.2f);
                this.j = ayo.a(this.ah, 20, 40);
                this.ar().a(h, true);
            }
        } else if (this.k > 0) {
            this.k -= $$2;
            float $$14 = 0.15f;
            if (this.k < 20) {
                $$14 += (float)(20 - this.k) * 0.05f;
            } else if (this.k < 40) {
                $$14 += (float)(40 - this.k) * 0.02f;
            } else if (this.k < 60) {
                $$14 += (float)(60 - this.k) * 0.01f;
            }
            if (this.ah.i() < $$14) {
                double $$19;
                double $$18;
                float $$15 = ayo.a(this.ah, 0.0f, 360.0f) * ((float)Math.PI / 180);
                float $$16 = ayo.a(this.ah, 25.0f, 60.0f);
                double $$17 = this.dt() + (double)(ayo.a($$15) * $$16) * 0.1;
                dtc $$20 = $$1.a_(jd.a($$17, ($$18 = (double)((float)ayo.a(this.dv()) + 1.0f)) - 1.0, $$19 = this.dz() + (double)(ayo.b($$15) * $$16) * 0.1));
                if ($$20.a(dga.G)) {
                    $$1.a(lm.am, $$17, $$18, $$19, 2 + this.ah.a(2), (double)0.1f, 0.0, (double)0.1f, 0.0);
                }
            }
            if (this.k <= 0) {
                this.m = ayo.a(this.ah, 0.0f, 360.0f);
                this.l = ayo.a(this.ah, 20, 80);
            }
        } else {
            this.k = ayo.a(this.ah, 100, 600);
            this.k -= this.r;
        }
    }

    private boolean b(jd $$0) {
        b $$1 = cnl$b.c;
        for (int $$2 = -1; $$2 <= 2; ++$$2) {
            b $$3 = this.a($$0.b(-2, $$2, -2), $$0.b(2, $$2, 2));
            switch ($$3.ordinal()) {
                case 2: {
                    return false;
                }
                case 0: {
                    if ($$1 != cnl$b.c) break;
                    return false;
                }
                case 1: {
                    if ($$1 != cnl$b.a) break;
                    return false;
                }
            }
            $$1 = $$3;
        }
        return true;
    }

    private b a(jd $$02, jd $$12) {
        return jd.d($$02, $$12).map(this::c).reduce(($$0, $$1) -> $$0 == $$1 ? $$0 : cnl$b.c).orElse(cnl$b.c);
    }

    private b c(jd $$0) {
        dtc $$1 = this.dO().a_($$0);
        if ($$1.i() || $$1.a(dga.fm)) {
            return cnl$b.a;
        }
        epe $$2 = $$1.u();
        if ($$2.a(awk.a) && $$2.b() && $$1.k(this.dO(), $$0).c()) {
            return cnl$b.b;
        }
        return cnl$b.c;
    }

    public boolean p() {
        return this.n;
    }

    @Override
    public void b(ub $$0) {
    }

    @Override
    public void a(ub $$0) {
    }

    public int a(cuq $$0) {
        cmx $$1 = this.t();
        if (this.dO().B || $$1 == null || this.a($$1)) {
            return 0;
        }
        int $$2 = 0;
        if (this.o != null) {
            this.d(this.o);
            an.E.a((aqv)$$1, $$0, this, Collections.emptyList());
            this.dO().a((bsr)this, (byte)31);
            $$2 = this.o instanceof cjh ? 3 : 5;
        } else if (this.j > 0) {
            eru $$3 = new eru.a((aqu)this.dO()).a(eun.f, this.dm()).a(eun.i, $$0).a(eun.a, this).a((float)this.q + $$1.gu()).a(eum.f);
            erw $$4 = this.dO().o().be().b(ern.aC);
            ObjectArrayList<cuq> $$5 = $$4.a($$3);
            an.E.a((aqv)$$1, $$0, this, (Collection<cuq>)$$5);
            for (cuq $$6 : $$5) {
                cjh $$7 = new cjh(this.dO(), this.dt(), this.dv(), this.dz(), $$6);
                double $$8 = $$1.dt() - this.dt();
                double $$9 = $$1.dv() - this.dv();
                double $$10 = $$1.dz() - this.dz();
                double $$11 = 0.1;
                $$7.n($$8 * 0.1, $$9 * 0.1 + Math.sqrt(Math.sqrt($$8 * $$8 + $$9 * $$9 + $$10 * $$10)) * 0.08, $$10 * 0.1);
                this.dO().b($$7);
                $$1.dO().b(new btc($$1.dO(), $$1.dt(), $$1.dv() + 0.5, $$1.dz() + 0.5, this.ah.a(6) + 1));
                if (!$$6.a(awn.aP)) continue;
                $$1.a(avz.R, 1);
            }
            $$2 = 1;
        }
        if (this.aF()) {
            $$2 = 2;
        }
        this.aq();
        return $$2;
    }

    @Override
    public void b(byte $$0) {
        if ($$0 == 31 && this.dO().B && this.o instanceof cmx && ((cmx)this.o).g()) {
            this.d(this.o);
        }
        super.b($$0);
    }

    protected void d(bsr $$0) {
        bsr $$1 = this.s();
        if ($$1 == null) {
            return;
        }
        exc $$2 = new exc($$1.dt() - this.dt(), $$1.dv() - this.dv(), $$1.dz() - this.dz()).a(0.1);
        $$0.i($$0.dr().e($$2));
    }

    @Override
    protected bsr.b bc() {
        return bsr.b.a;
    }

    @Override
    public void a(bsr.c $$0) {
        this.a((cnl)null);
        super.a($$0);
    }

    @Override
    public void as() {
        this.a((cnl)null);
    }

    @Override
    public void c(@Nullable bsr $$0) {
        super.c($$0);
        this.a(this);
    }

    private void a(@Nullable cnl $$0) {
        cmx $$1 = this.t();
        if ($$1 != null) {
            $$1.cv = $$0;
        }
    }

    @Nullable
    public cmx t() {
        bsr $$0 = this.s();
        return $$0 instanceof cmx ? (cmx)$$0 : null;
    }

    @Nullable
    public bsr v() {
        return this.o;
    }

    @Override
    public boolean o(boolean $$0) {
        return false;
    }

    @Override
    public zg<abu> a(aqt $$0) {
        bsr $$1 = this.s();
        return new abv((bsr)this, $$0, $$1 == null ? this.an() : $$1.an());
    }

    @Override
    public void a(abv $$0) {
        super.a($$0);
        if (this.t() == null) {
            int $$1 = $$0.p();
            b.error("Failed to recreate fishing hook on client. {} (id: {}) is not a valid owner.", (Object)this.dO().a($$1), (Object)$$1);
            this.ap();
        }
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            d = cnl$a.a();
        }
    }

    static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b();
        public static final /* enum */ b b = new b();
        public static final /* enum */ b c = new b();
        private static final /* synthetic */ b[] d;

        public static b[] values() {
            return (b[])d.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c};
        }

        static {
            d = cnl$b.a();
        }
    }
}

