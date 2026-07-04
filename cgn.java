/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Dynamic
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Dynamic;
import io.netty.buffer.ByteBuf;
import java.util.function.IntFunction;
import javax.annotation.Nullable;

public class cgn
extends cfe {
    public static final float cc = 0.6f;
    public static final float cd = 32.5f;
    public static final int ce = 80;
    private static final double cj = 7.0;
    private static final double ck = 2.0;
    private static final ajw<a> cl = aka.a(cgn.class, ajy.B);
    private long cm = 0L;
    public final bsm cg = new bsm();
    public final bsm ch = new bsm();
    public final bsm ci = new bsm();
    private int cn;
    private boolean co = false;

    public cgn(bsx<? extends cfe> $$0, dcw $$1) {
        super($$0, $$1);
        this.N().a(true);
        this.cn = this.gv();
    }

    @Override
    @Nullable
    public bsl a(aqu $$0, bsl $$1) {
        return bsx.c.a($$0);
    }

    public static buv.a s() {
        return btp.C().a(buw.s, 12.0).a(buw.v, 0.14);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cl, a.a);
    }

    public boolean t() {
        return this.ao.a(cl) != a.a;
    }

    public boolean x() {
        return this.gl().a(this.cm);
    }

    public boolean gk() {
        return this.gl() == a.b && this.cm > (long)a.b.b();
    }

    public a gl() {
        return this.ao.a(cl);
    }

    @Override
    protected void aa() {
        super.aa();
        agf.a(this);
    }

    public void a(a $$0) {
        this.ao.a(cl, $$0);
    }

    @Override
    public void a(ajw<?> $$0) {
        if (cl.equals($$0)) {
            this.cm = 0L;
        }
        super.a($$0);
    }

    protected buq.b<cgn> dU() {
        return cgo.a();
    }

    @Override
    protected buq<?> a(Dynamic<?> $$0) {
        return cgo.a(this.dU().a($$0));
    }

    @Override
    protected void ab() {
        this.dO().ag().a("armadilloBrain");
        this.bF.a((aqu)this.dO(), this);
        this.dO().ag().c();
        this.dO().ag().a("armadilloActivityUpdate");
        cgo.a(this);
        this.dO().ag().c();
        if (this.bE() && !this.o_() && --this.cn <= 0) {
            this.a(avp.ak, 1.0f, (this.ah.i() - this.ah.i()) * 0.2f + 1.0f);
            this.a((dcv)cut.oq);
            ((bsr)this).a(dxz.t);
            this.cn = this.gv();
        }
        super.ab();
    }

    private int gv() {
        return this.ah.a(20 * azp.e * 5) + 20 * azp.e * 5;
    }

    @Override
    public void l() {
        super.l();
        if (this.dO().x_()) {
            this.gw();
        }
        if (this.t()) {
            this.af();
        }
        ++this.cm;
    }

    @Override
    public float ea() {
        return this.o_() ? 0.6f : 1.0f;
    }

    private void gw() {
        switch (this.gl().ordinal()) {
            case 0: {
                this.cg.a();
                this.ch.a();
                this.ci.a();
                break;
            }
            case 3: {
                this.cg.b(this.ai);
                this.ch.a();
                this.ci.a();
                break;
            }
            case 1: {
                this.cg.a();
                this.ch.b(this.ai);
                this.ci.a();
                break;
            }
            case 2: {
                this.cg.a();
                this.ch.a();
                if (this.co) {
                    this.ci.a();
                    this.co = false;
                }
                if (this.cm == 0L) {
                    this.ci.a(this.ai);
                    this.ci.a(a.c.b(), 1.0f);
                    break;
                }
                this.ci.b(this.ai);
            }
        }
    }

    @Override
    public void b(byte $$0) {
        if ($$0 == 64 && this.dO().B) {
            this.co = true;
            this.dO().a(this.dt(), this.dv(), this.dz(), avp.am, this.de(), 1.0f, 1.0f, false);
        } else {
            super.b($$0);
        }
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.ai);
    }

    public static boolean c(bsx<cgn> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        return $$1.a_($$3.e()).a(awe.bY) && cgn.a($$1, $$3);
    }

    public boolean j(btn $$0) {
        if (!this.cK().c(7.0, 2.0, 7.0).c($$0.cK())) {
            return false;
        }
        if ($$0.am().a(awi.d)) {
            return true;
        }
        if (this.ei() == $$0) {
            return true;
        }
        if ($$0 instanceof cmx) {
            cmx $$1 = (cmx)$$0;
            if ($$1.R_()) {
                return false;
            }
            return $$1.cc() || $$1.bS();
        }
        return false;
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("state", this.gl().c());
        $$0.a("scute_time", this.cn);
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.a(a.a($$0.l("state")));
        if ($$0.e("scute_time")) {
            this.cn = $$0.h("scute_time");
        }
    }

    public void gm() {
        if (this.t()) {
            return;
        }
        this.W();
        this.gt();
        ((bsr)this).a(dxz.u);
        this.b(avp.ai);
        this.a(a.b);
    }

    public void gn() {
        if (!this.t()) {
            return;
        }
        ((bsr)this).a(dxz.u);
        this.b(avp.al);
        this.a(a.a);
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        if (this.t()) {
            $$1 = ($$1 - 1.0f) / 2.0f;
        }
        return super.a($$0, $$1);
    }

    @Override
    protected void f(brk $$0, float $$1) {
        super.f($$0, $$1);
        if (this.fZ() || this.ex()) {
            return;
        }
        if ($$0.d() instanceof btn) {
            this.dT().a(ccs.G, true, 80L);
            if (this.gu()) {
                this.gm();
            }
        } else if ($$0.a(awg.G)) {
            this.gn();
        }
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        cuq $$2 = $$0.b($$1);
        if ($$2.a(cut.xu) && this.go()) {
            $$2.a(16, (btn)$$0, cgn.d($$1));
            return bqr.a(this.dO().B);
        }
        if (this.t()) {
            return bqr.f;
        }
        return super.b($$0, $$1);
    }

    @Override
    public void a(int $$0, boolean $$1) {
        if (this.o_() && $$1) {
            this.b(avp.ac);
        }
        super.a($$0, $$1);
    }

    public boolean go() {
        if (this.o_()) {
            return false;
        }
        this.b(new cuq(cut.oq));
        ((bsr)this).a(dxz.r);
        this.a(avp.ao);
        return true;
    }

    public boolean gu() {
        return !this.gh() && !this.bj() && !this.N_() && !this.bS() && !this.bT();
    }

    @Override
    public void f(@Nullable cmx $$0) {
        super.f($$0);
        this.b(avp.ac);
    }

    @Override
    public boolean gp() {
        return super.gp() && !this.t();
    }

    @Override
    public avo d(cuq $$0) {
        return avp.ac;
    }

    @Override
    protected avo v() {
        if (this.t()) {
            return null;
        }
        return avp.af;
    }

    @Override
    protected avo n_() {
        return avp.ah;
    }

    @Override
    protected avo d(brk $$0) {
        if (this.t()) {
            return avp.ae;
        }
        return avp.ad;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(avp.ag, 0.15f, 1.0f);
    }

    @Override
    public int ae() {
        if (this.t()) {
            return 0;
        }
        return 32;
    }

    @Override
    protected bzk H() {
        return new bzk(this){

            @Override
            public void a() {
                if (!cgn.this.t()) {
                    super.a();
                }
            }
        };
    }

    public static abstract sealed class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("idle", false, 0, 0){

            @Override
            public boolean a(long $$0) {
                return false;
            }
        };
        public static final /* enum */ a b = new a("rolling", true, 10, 1){

            @Override
            public boolean a(long $$0) {
                return $$0 > 5L;
            }
        };
        public static final /* enum */ a c = new a("scared", true, 50, 2){

            @Override
            public boolean a(long $$0) {
                return true;
            }
        };
        public static final /* enum */ a d = new a("unrolling", true, 30, 3){

            @Override
            public boolean a(long $$0) {
                return $$0 < 26L;
            }
        };
        private static final azk.a<a> f;
        private static final IntFunction<a> g;
        public static final yx<ByteBuf, a> e;
        private final String h;
        private final boolean i;
        private final int j;
        private final int k;
        private static final /* synthetic */ a[] l;

        public static a[] values() {
            return (a[])l.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        a(String $$0, boolean $$1, int $$2, int $$3) {
            this.h = $$0;
            this.i = $$1;
            this.j = $$2;
            this.k = $$3;
        }

        public static a a(String $$0) {
            return f.a($$0, a);
        }

        @Override
        public String c() {
            return this.h;
        }

        private int d() {
            return this.k;
        }

        public abstract boolean a(long var1);

        public boolean a() {
            return this.i;
        }

        public int b() {
            return this.j;
        }

        private static /* synthetic */ a[] e() {
            return new a[]{a, b, c, d};
        }

        static {
            l = cgn$a.e();
            f = azk.a(a::values);
            g = axe.a(a::d, cgn$a.values(), axe.a.a);
            e = yv.a(g, a::d);
        }
    }
}

