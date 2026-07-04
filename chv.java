/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Dynamic
 *  io.netty.buffer.ByteBuf
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 */
import com.mojang.serialization.Dynamic;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.IntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class chv
extends cfe {
    private static final int ci = 1700;
    private static final int cj = 6000;
    private static final int ck = 30;
    private static final int cl = 120;
    private static final int cm = 48000;
    private static final float cn = 0.4f;
    private static final bsu co = bsu.b(bsx.aR.l(), bsx.aR.m() - 0.4f).b(0.81f);
    private static final ajw<a> cp = aka.a(chv.class, ajy.C);
    private static final ajw<Integer> cq = aka.a(chv.class, ajy.b);
    public final bsm cc = new bsm();
    public final bsm cd = new bsm();
    public final bsm ce = new bsm();
    public final bsm cg = new bsm();
    public final bsm ch = new bsm();

    public static buv.a s() {
        return btp.C().a(buw.v, 0.1f).a(buw.s, 14.0);
    }

    public chv(bsx<? extends cfe> $$0, dcw $$1) {
        super($$0, $$1);
        this.N().a(true);
        this.a(epv.j, -1.0f);
        this.a(epv.g, -1.0f);
        this.a(epv.y, -1.0f);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cp, a.a);
        $$0.a(cq, 0);
    }

    @Override
    public void E() {
        super.E();
        if (this.bR() || this.bf()) {
            this.a(epv.j, 0.0f);
        }
    }

    @Override
    public void F() {
        this.a(epv.j, -1.0f);
    }

    @Override
    public bsu e(bua $$0) {
        if (this.gv() == a.f) {
            return co.a(this.ea());
        }
        return super.e($$0);
    }

    public boolean t() {
        return this.gv() == a.e;
    }

    public boolean x() {
        return this.bF.c(ccs.R).orElse(false);
    }

    public boolean gk() {
        return !this.x() && !this.gh() && !this.bf() && !this.gs() && this.aF() && !this.bS() && !this.N_();
    }

    public boolean gl() {
        return this.gv() == a.f || this.gv() == a.e;
    }

    private jd go() {
        exc $$0 = this.gu();
        return jd.a($$0.a(), this.dv() + (double)0.2f, $$0.c());
    }

    private exc gu() {
        return this.dm().e(this.bO().a(2.25));
    }

    private a gv() {
        return this.ao.a(cp);
    }

    private chv b(a $$0) {
        this.ao.a(cp, $$0);
        return this;
    }

    @Override
    public void a(ajw<?> $$0) {
        if (cp.equals($$0)) {
            a $$1 = this.gv();
            this.gw();
            switch ($$1.ordinal()) {
                case 2: {
                    this.cd.b(this.ai);
                    break;
                }
                case 3: {
                    this.ce.b(this.ai);
                    break;
                }
                case 5: {
                    this.cg.b(this.ai);
                    break;
                }
                case 6: {
                    this.ch.b(this.ai);
                    break;
                }
                case 1: {
                    this.cc.b(this.ai);
                }
            }
            this.i_();
        }
        super.a($$0);
    }

    private void gw() {
        this.cg.a();
        this.ce.a();
        this.ch.a();
        this.cc.a();
        this.cd.a();
    }

    public chv a(a $$0) {
        switch ($$0.ordinal()) {
            case 0: {
                this.b(a.a);
                break;
            }
            case 2: {
                this.b(a.c).gx();
                break;
            }
            case 3: {
                this.a(avp.ys, 1.0f, 1.0f);
                this.b(a.d);
                break;
            }
            case 4: {
                this.b(a.e);
                break;
            }
            case 5: {
                this.b(a.f).gy();
                break;
            }
            case 6: {
                this.a(avp.yv, 1.0f, 1.0f);
                this.b(a.g);
                break;
            }
            case 1: {
                this.a(avp.yw, 1.0f, 1.0f);
                this.b(a.b);
            }
        }
        return this;
    }

    private chv gx() {
        this.a(avp.yr, 1.0f, this.o_() ? 1.3f : 1.0f);
        return this;
    }

    private chv gy() {
        this.ao.a(cq, this.ai + 120);
        this.dO().a((bsr)this, (byte)63);
        return this;
    }

    public chv x(boolean $$0) {
        if ($$0) {
            this.i(this.aM());
        }
        return this;
    }

    Optional<jd> gm() {
        return IntStream.range(0, 5).mapToObj($$0 -> cem.a(this, 10 + 2 * $$0, 3)).filter(Objects::nonNull).map(jd::a).filter($$0 -> this.dO().C_().a((jd)$$0)).map(jd::e).filter(this::h).findFirst();
    }

    boolean gn() {
        return !this.gh() && !this.x() && !this.o_() && !this.bf() && this.aF() && !this.bS() && this.h(this.go().e());
    }

    private boolean h(jd $$0) {
        return this.dO().a_($$0).a(awe.cs) && this.gA().noneMatch($$1 -> jl.a(this.dO().af(), $$0).equals($$1)) && Optional.ofNullable(this.N().a($$0, 1)).map(eps::j).orElse(false) != false;
    }

    private void gz() {
        if (this.dO().x_() || this.ao.a(cq) != this.ai) {
            return;
        }
        aqu $$0 = (aqu)this.dO();
        erw $$1 = $$0.o().be().b(ern.aU);
        eru $$2 = new eru.a($$0).a(eun.f, this.gu()).a(eun.a, this).a(eum.j);
        ObjectArrayList<cuq> $$3 = $$1.a($$2);
        jd $$4 = this.go();
        for (cuq $$5 : $$3) {
            cjh $$6 = new cjh($$0, $$4.u(), $$4.v(), $$4.w(), $$5);
            $$6.v();
            $$0.b($$6);
        }
        this.a(avp.yq, 1.0f, 1.0f);
    }

    private chv a(bsm $$0) {
        boolean $$1;
        boolean bl2 = $$1 = $$0.b() > 1700L && $$0.b() < 6000L;
        if ($$1) {
            jd $$2 = this.go();
            dtc $$3 = this.dO().a_($$2.e());
            if ($$3.l() != dmf.a) {
                for (int $$4 = 0; $$4 < 30; ++$$4) {
                    exc $$5 = exc.b($$2).b(0.0, -0.65f, 0.0);
                    this.dO().a(new le(lm.b, $$3), $$5.c, $$5.d, $$5.e, 0.0, 0.0, 0.0);
                }
                if (this.ai % 10 == 0) {
                    this.dO().a(this.dt(), this.dv(), this.dz(), $$3.w().f(), this.de(), 0.5f, 0.5f, false);
                }
            }
        }
        if (this.ai % 10 == 0) {
            this.dO().a(dxz.u, this.go(), dxz.a.a(this));
        }
        return this;
    }

    private chv i(jd $$0) {
        List $$1 = this.gA().limit(20L).collect(Collectors.toList());
        $$1.add(0, jl.a(this.dO().af(), $$0));
        this.dT().a(ccs.aQ, $$1);
        return this;
    }

    private Stream<jl> gA() {
        return this.dT().c(ccs.aQ).stream().flatMap(Collection::stream);
    }

    @Override
    public void ff() {
        double $$1;
        super.ff();
        double $$0 = this.bT.c();
        if ($$0 > 0.0 && ($$1 = this.dr().i()) < 0.01) {
            this.a(0.1f, new exc(0.0, 0.0, 1.0));
        }
    }

    @Override
    public void a(aqu $$0, cfe $$1) {
        cuq $$2 = new cuq(cut.kq);
        cjh $$3 = new cjh($$0, this.dm().a(), this.dm().b(), this.dm().c(), $$2);
        $$3.v();
        this.a($$0, $$1, null);
        this.a(avp.yx, 1.0f, (this.ah.i() - this.ah.i()) * 0.2f + 0.5f);
        $$0.b($$3);
    }

    @Override
    public void a(brk $$0) {
        this.a(a.a);
        super.a($$0);
    }

    @Override
    public void l() {
        switch (this.gv().ordinal()) {
            case 5: {
                this.a(this.cg).gz();
                break;
            }
            case 4: {
                this.gB();
            }
        }
        super.l();
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        cuq $$2 = $$0.b($$1);
        boolean $$3 = this.o($$2);
        bqr $$4 = super.b($$0, $$1);
        if ($$4.a() && $$3) {
            this.dO().a(null, this, this.d($$2), avq.g, 1.0f, ayo.b(this.dO().z, 0.8f, 1.2f));
        }
        return $$4;
    }

    private void gB() {
        if (this.dO().x_() && this.ai % 20 == 0) {
            this.dO().a(this.dt(), this.dv(), this.dz(), avp.yt, this.de(), 1.0f, 1.0f, false);
        }
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(avp.yl, 0.15f, 1.0f);
    }

    @Override
    public avo d(cuq $$0) {
        return avp.ym;
    }

    @Override
    protected avo v() {
        return Set.of(a.f, a.e).contains((Object)this.gv()) ? null : avp.yn;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.yo;
    }

    @Override
    protected avo n_() {
        return avp.yp;
    }

    @Override
    public int ae() {
        return 50;
    }

    @Override
    public void a(boolean $$0) {
        this.c_($$0 ? -48000 : 0);
    }

    @Override
    public bsl a(aqu $$0, bsl $$1) {
        return bsx.aR.a($$0);
    }

    @Override
    public boolean a(cfe $$0) {
        if ($$0 instanceof chv) {
            chv $$1 = (chv)$$0;
            Set<a> $$2 = Set.of(a.a, a.c, a.b);
            return $$2.contains((Object)this.gv()) && $$2.contains((Object)$$1.gv()) && super.a($$0);
        }
        return false;
    }

    @Override
    public ewx h_() {
        return super.h_().g(0.6f);
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.X);
    }

    @Override
    protected buq<?> a(Dynamic<?> $$0) {
        return chw.a(this.dU().a($$0));
    }

    public buq<chv> dT() {
        return super.dT();
    }

    protected buq.b<chv> dU() {
        return buq.a(chw.b, chw.a);
    }

    @Override
    protected void ab() {
        this.dO().ag().a("snifferBrain");
        this.dT().a((aqu)this.dO(), this);
        this.dO().ag().b("snifferActivityUpdate");
        chw.a(this);
        this.dO().ag().c();
        super.ab();
    }

    @Override
    protected void aa() {
        super.aa();
        agf.a(this);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(0);
        public static final /* enum */ a b = new a(1);
        public static final /* enum */ a c = new a(2);
        public static final /* enum */ a d = new a(3);
        public static final /* enum */ a e = new a(4);
        public static final /* enum */ a f = new a(5);
        public static final /* enum */ a g = new a(6);
        public static final IntFunction<a> h;
        public static final yx<ByteBuf, a> i;
        private final int j;
        private static final /* synthetic */ a[] k;

        public static a[] values() {
            return (a[])k.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(int $$0) {
            this.j = $$0;
        }

        public int a() {
            return this.j;
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b, c, d, e, f, g};
        }

        static {
            k = chv$a.b();
            h = axe.a(a::a, chv$a.values(), axe.a.a);
            i = yv.a(h, a::a);
        }
    }
}

