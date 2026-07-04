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

public class cfy
extends cfe
implements buo<g> {
    public static final double cc = 0.6;
    public static final double cd = 0.8;
    public static final double ce = 1.0;
    public static final double cg = 2.2;
    public static final double ch = 1.4;
    private static final ajw<Integer> ci = aka.a(cfy.class, ajy.b);
    private static final akr cj = akr.b("killer_bunny");
    private static final int ck = 3;
    private static final int cl = 5;
    private static final akr cm = akr.b("evil");
    private static final int cn = 8;
    private static final int co = 40;
    private int cp;
    private int cq;
    private boolean cr;
    private int cs;
    int ct;

    public cfy(bsx<? extends cfy> $$0, dcw $$1) {
        super((bsx<? extends cfe>)$$0, $$1);
        this.bU = new c(this);
        this.bT = new d(this);
        this.i(0.0);
    }

    @Override
    protected void B() {
        this.bW.a(1, new cag(this));
        this.bW.a(1, new cab(this, this.dO()));
        this.bW.a(1, new e(this, 2.2));
        this.bW.a(2, new bzy(this, 0.8));
        this.bW.a(3, new cbu(this, 1.0, $$0 -> $$0.a(awn.as), false));
        this.bW.a(4, new a<cmx>(this, cmx.class, 8.0f, 2.2, 2.2));
        this.bW.a(4, new a<cgh>(this, cgh.class, 10.0f, 2.2, 2.2));
        this.bW.a(4, new a<ckd>(this, ckd.class, 4.0f, 2.2, 2.2));
        this.bW.a(5, new f(this));
        this.bW.a(6, new cbz(this, 0.6));
        this.bW.a(11, new cau(this, cmx.class, 10.0f));
    }

    @Override
    protected float fd() {
        eps $$1;
        float $$0 = 0.3f;
        if (this.Q || this.bT.b() && this.bT.e() > this.dv() + 0.5) {
            $$0 = 0.5f;
        }
        if (($$1 = this.bV.j()) != null && !$$1.c()) {
            exc $$2 = $$1.a(this);
            if ($$2.d > this.dv() + 0.5) {
                $$0 = 0.5f;
            }
        }
        if (this.bT.c() <= 0.6) {
            $$0 = 0.2f;
        }
        return super.y($$0 / 0.42f);
    }

    @Override
    public void ff() {
        double $$1;
        super.ff();
        double $$0 = this.bT.c();
        if ($$0 > 0.0 && ($$1 = this.dr().i()) < 0.01) {
            this.a(0.1f, new exc(0.0, 0.0, 1.0));
        }
        if (!this.dO().B) {
            this.dO().a((bsr)this, (byte)1);
        }
    }

    public float H(float $$0) {
        if (this.cq == 0) {
            return 0.0f;
        }
        return ((float)this.cp + $$0) / (float)this.cq;
    }

    public void i(double $$0) {
        this.N().a($$0);
        this.bT.a(this.bT.d(), this.bT.e(), this.bT.f(), $$0);
    }

    @Override
    public void t(boolean $$0) {
        super.t($$0);
        if ($$0) {
            this.a(this.x(), this.fa(), ((this.ah.i() - this.ah.i()) * 0.2f + 1.0f) * 0.8f);
        }
    }

    public void s() {
        this.t(true);
        this.cq = 10;
        this.cp = 0;
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(ci, g.a.j);
    }

    @Override
    public void ab() {
        if (this.cs > 0) {
            --this.cs;
        }
        if (this.ct > 0) {
            this.ct -= this.ah.a(3);
            if (this.ct < 0) {
                this.ct = 0;
            }
        }
        if (this.aF()) {
            c $$1;
            btn $$0;
            if (!this.cr) {
                this.t(false);
                this.go();
            }
            if (this.gk() == g.g && this.cs == 0 && ($$0 = this.p()) != null && this.g((bsr)$$0) < 16.0) {
                this.c($$0.dt(), $$0.dz());
                this.bT.a($$0.dt(), $$0.dv(), $$0.dz(), this.bT.c());
                this.s();
                this.cr = true;
            }
            if (!($$1 = (c)this.bU).c()) {
                if (this.bT.b() && this.cs == 0) {
                    eps $$2 = this.bV.j();
                    exc $$3 = new exc(this.bT.d(), this.bT.e(), this.bT.f());
                    if ($$2 != null && !$$2.c()) {
                        $$3 = $$2.a(this);
                    }
                    this.c($$3.c, $$3.e);
                    this.s();
                }
            } else if (!$$1.d()) {
                this.gl();
            }
        }
        this.cr = this.aF();
    }

    @Override
    public boolean br() {
        return false;
    }

    private void c(double $$0, double $$1) {
        this.t((float)(ayo.d($$1 - this.dz(), $$0 - this.dt()) * 57.2957763671875) - 90.0f);
    }

    private void gl() {
        ((c)this.bU).a(true);
    }

    private void gm() {
        ((c)this.bU).a(false);
    }

    private void gn() {
        this.cs = this.bT.c() < 2.2 ? 10 : 1;
    }

    private void go() {
        this.gn();
        this.gm();
    }

    @Override
    public void m_() {
        super.m_();
        if (this.cp != this.cq) {
            ++this.cp;
        } else if (this.cq != 0) {
            this.cp = 0;
            this.cq = 0;
            this.t(false);
        }
    }

    public static buv.a t() {
        return btp.C().a(buw.s, 3.0).a(buw.v, 0.3f).a(buw.c, 3.0);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("RabbitType", this.gk().j);
        $$0.a("MoreCarrotTicks", this.ct);
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.a(g.a($$0.h("RabbitType")));
        this.ct = $$0.h("MoreCarrotTicks");
    }

    protected avo x() {
        return avp.vb;
    }

    @Override
    protected avo v() {
        return avp.uX;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.va;
    }

    @Override
    protected avo n_() {
        return avp.uZ;
    }

    @Override
    public void gd() {
        if (this.gk() == g.g) {
            this.a(avp.uY, 1.0f, (this.ah.i() - this.ah.i()) * 0.2f + 1.0f);
        }
    }

    @Override
    public avq de() {
        return this.gk() == g.g ? avq.f : avq.g;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public cfy b(aqu $$0, bsl $$1) {
        block2: {
            block3: {
                $$2 = bsx.aG.a($$0);
                if ($$2 == null) break block2;
                $$3 = cfy.a($$0, this.do());
                if (this.ah.a(20) == 0) break block3;
                if (!($$1 instanceof cfy)) ** GOTO lbl-1000
                $$4 = (cfy)$$1;
                if (this.ah.h()) {
                    $$3 = $$4.gk();
                } else lbl-1000:
                // 2 sources

                {
                    $$3 = this.gk();
                }
            }
            $$2.a($$3);
        }
        return $$2;
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.as);
    }

    public g gk() {
        return g.a(this.ao.a(ci));
    }

    @Override
    public void a(g $$0) {
        if ($$0 == g.g) {
            this.f(buw.a).a(8.0);
            this.bW.a(4, new caw(this, 1.4, true));
            this.bX.a(1, new cce(this, new Class[0]).a(new Class[0]));
            this.bX.a(2, new ccf<cmx>((btp)this, cmx.class, true));
            this.bX.a(2, new ccf<cgh>((btp)this, cgh.class, true));
            this.f(buw.c).a(new buu(cm, 5.0, buu.a.a));
            if (!this.ai()) {
                this.b(wz.c(ad.a("entity", cj)));
            }
        } else {
            this.f(buw.c).c(cm);
        }
        this.ao.a(ci, $$0.j);
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        g $$4 = cfy.a($$0, this.do());
        if ($$3 instanceof b) {
            $$4 = ((b)$$3).a;
        } else {
            $$3 = new b($$4);
        }
        this.a($$4);
        return super.a($$0, $$1, $$2, $$3);
    }

    private static g a(dcx $$0, jd $$1) {
        jm<ddw> $$2 = $$0.t($$1);
        int $$3 = $$0.E_().a(100);
        if ($$2.a(awd.al)) {
            return $$3 < 80 ? g.b : g.d;
        }
        if ($$2.a(awd.ak)) {
            return g.e;
        }
        return $$3 < 50 ? g.a : ($$3 < 90 ? g.f : g.c);
    }

    public static boolean c(bsx<cfy> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        return $$1.a_($$3.e()).a(awe.ce) && cfy.a($$1, $$3);
    }

    boolean gu() {
        return this.ct <= 0;
    }

    @Override
    public void b(byte $$0) {
        if ($$0 == 1) {
            this.bs();
            this.cq = 10;
            this.cp = 0;
        } else {
            super.b($$0);
        }
    }

    @Override
    public exc cM() {
        return new exc(0.0, 0.6f * this.cL(), this.dj() * 0.4f);
    }

    @Override
    @Nullable
    public /* synthetic */ bsl a(aqu aqu2, bsl bsl2) {
        return this.b(aqu2, bsl2);
    }

    @Override
    public /* synthetic */ Object d() {
        return this.gk();
    }

    public static class c
    extends bzn {
        private final cfy b;
        private boolean c;

        public c(cfy $$0) {
            super($$0);
            this.b = $$0;
        }

        public boolean c() {
            return this.a;
        }

        public boolean d() {
            return this.c;
        }

        public void a(boolean $$0) {
            this.c = $$0;
        }

        @Override
        public void b() {
            if (this.a) {
                this.b.s();
                this.a = false;
            }
        }
    }

    static class d
    extends bzp {
        private final cfy l;
        private double m;

        public d(cfy $$0) {
            super($$0);
            this.l = $$0;
        }

        @Override
        public void a() {
            if (this.l.aF() && !this.l.bn && !((c)this.l.bU).c()) {
                this.l.i(0.0);
            } else if (this.b()) {
                this.l.i(this.m);
            }
            super.a();
        }

        @Override
        public void a(double $$0, double $$1, double $$2, double $$3) {
            if (this.l.bf()) {
                $$3 = 1.5;
            }
            super.a($$0, $$1, $$2, $$3);
            if ($$3 > 0.0) {
                this.m = $$3;
            }
        }
    }

    static class e
    extends cbf {
        private final cfy a;

        public e(cfy $$0, double $$1) {
            super($$0, $$1);
            this.a = $$0;
        }

        @Override
        public void a() {
            super.a();
            this.a.i(this.d);
        }
    }

    static class a<T extends btn>
    extends bzt<T> {
        private final cfy i;

        public a(cfy $$0, Class<T> $$1, float $$2, double $$3, double $$4) {
            super($$0, $$1, $$2, $$3, $$4);
            this.i = $$0;
        }

        @Override
        public boolean b() {
            return this.i.gk() != g.g && super.b();
        }
    }

    static class f
    extends caz {
        private final cfy g;
        private boolean h;
        private boolean i;

        public f(cfy $$0) {
            super($$0, 0.7f, 16);
            this.g = $$0;
        }

        @Override
        public boolean b() {
            if (this.c <= 0) {
                if (!this.g.dO().ab().b(dcs.c)) {
                    return false;
                }
                this.i = false;
                this.h = this.g.gu();
            }
            return super.b();
        }

        @Override
        public boolean c() {
            return this.i && super.c();
        }

        @Override
        public void a() {
            super.a();
            this.g.I().a((double)this.e.u() + 0.5, this.e.v() + 1, (double)this.e.w() + 0.5, 10.0f, this.g.ac());
            if (this.m()) {
                dcw $$0 = this.g.dO();
                jd $$1 = this.e.d();
                dtc $$2 = $$0.a_($$1);
                dfy $$3 = $$2.b();
                if (this.i && $$3 instanceof dgq) {
                    int $$4 = $$2.c(dgq.f);
                    if ($$4 == 0) {
                        $$0.a($$1, dga.a.o(), 2);
                        $$0.a($$1, true, this.g);
                    } else {
                        $$0.a($$1, (dtc)$$2.a(dgq.f, $$4 - 1), 2);
                        $$0.a(dxz.c, $$1, dxz.a.a(this.g));
                        $$0.c(2001, $$1, dfy.i($$2));
                    }
                    this.g.ct = 40;
                }
                this.i = false;
                this.c = 10;
            }
        }

        @Override
        protected boolean a(dcz $$0, jd $$1) {
            dtc $$2 = $$0.a_($$1);
            if ($$2.a(dga.cC) && this.h && !this.i && ($$2 = $$0.a_($$1.d())).b() instanceof dgq && ((dgq)$$2.b()).h($$2)) {
                this.i = true;
                return true;
            }
            return false;
        }
    }

    public static final class g
    extends Enum<g>
    implements azk {
        public static final /* enum */ g a = new g(0, "brown");
        public static final /* enum */ g b = new g(1, "white");
        public static final /* enum */ g c = new g(2, "black");
        public static final /* enum */ g d = new g(3, "white_splotched");
        public static final /* enum */ g e = new g(4, "gold");
        public static final /* enum */ g f = new g(5, "salt");
        public static final /* enum */ g g = new g(99, "evil");
        private static final IntFunction<g> i;
        public static final Codec<g> h;
        final int j;
        private final String k;
        private static final /* synthetic */ g[] l;

        public static g[] values() {
            return (g[])l.clone();
        }

        public static g valueOf(String $$0) {
            return Enum.valueOf(g.class, $$0);
        }

        private g(int $$0, String $$1) {
            this.j = $$0;
            this.k = $$1;
        }

        @Override
        public String c() {
            return this.k;
        }

        public int a() {
            return this.j;
        }

        public static g a(int $$0) {
            return i.apply($$0);
        }

        private static /* synthetic */ g[] b() {
            return new g[]{a, b, c, d, e, f, g};
        }

        static {
            l = cfy$g.b();
            i = axe.a(g::a, cfy$g.values(), a);
            h = azk.a(g::values);
        }
    }

    public static class b
    extends bsl.a {
        public final g a;

        public b(g $$0) {
            super(1.0f);
            this.a = $$0;
        }
    }
}

