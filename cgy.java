/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.serialization.Dynamic
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Dynamic;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import javax.annotation.Nullable;

public class cgy
extends cfe
implements buo<jm<cfp>> {
    protected static final ImmutableList<cdz<? extends cdy<? super cgy>>> cc = ImmutableList.of(cdz.c, cdz.f, cdz.v, cdz.s, cdz.w);
    protected static final ImmutableList<ccs<?>> cd = ImmutableList.of(ccs.n, ccs.g, ccs.h, ccs.m, ccs.E, ccs.t, ccs.r, ccs.S, ccs.T, ccs.o, ccs.O, ccs.P, (Object[])new ccs[]{ccs.R, ccs.x, ccs.y, ccs.B, ccs.X, ccs.Y, ccs.Z, ccs.aa});
    private static final ajw<jm<cfp>> ck = aka.a(cgy.class, ajy.z);
    private static final ajw<OptionalInt> cl = aka.a(cgy.class, ajy.v);
    private static final int cm = 5;
    public static final String ce = "variant";
    private static final akq<cfp> cn = cfp.b;
    public final bsm cg = new bsm();
    public final bsm ch = new bsm();
    public final bsm ci = new bsm();
    public final bsm cj = new bsm();

    public cgy(bsx<? extends cfe> $$0, dcw $$1) {
        super($$0, $$1);
        this.bS = new a(this);
        this.a(epv.j, 4.0f);
        this.a(epv.e, -1.0f);
        this.bT = new bzr(this, 85, 10, 0.02f, 0.1f, true);
    }

    protected buq.b<cgy> dU() {
        return buq.a(cd, cc);
    }

    @Override
    protected buq<?> a(Dynamic<?> $$0) {
        return cgz.a(this.dU().a($$0));
    }

    public buq<cgy> dT() {
        return super.dT();
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(ck, lt.aj.g(cn));
        $$0.a(cl, OptionalInt.empty());
    }

    public void s() {
        this.ao.a(cl, OptionalInt.empty());
    }

    public Optional<bsr> t() {
        return this.ao.a(cl).stream().mapToObj(this.dO()::a).filter(Objects::nonNull).findFirst();
    }

    public void c(bsr $$0) {
        this.ao.a(cl, OptionalInt.of($$0.an()));
    }

    @Override
    public int fM() {
        return 35;
    }

    @Override
    public int ae() {
        return 5;
    }

    public jm<cfp> x() {
        return this.ao.a(ck);
    }

    public void i(jm<cfp> $$0) {
        this.ao.a(ck, $$0);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a(ce, this.x().e().orElse(cn).a().toString());
    }

    @Override
    public void a(ub $$02) {
        super.a($$02);
        Optional.ofNullable(akr.c($$02.l(ce))).map($$0 -> akq.a(lu.F, $$0)).flatMap(lt.aj::b).ifPresent(this::i);
    }

    @Override
    protected void ab() {
        this.dO().ag().a("frogBrain");
        this.dT().a((aqu)this.dO(), this);
        this.dO().ag().c();
        this.dO().ag().a("frogActivityUpdate");
        cgz.a(this);
        this.dO().ag().c();
        super.ab();
    }

    @Override
    public void l() {
        if (this.dO().x_()) {
            this.cj.a(this.bi() && !this.aU.c(), this.ai);
        }
        super.l();
    }

    @Override
    public void a(ajw<?> $$0) {
        if (at.equals($$0)) {
            bua $$1 = this.at();
            if ($$1 == bua.g) {
                this.cg.a(this.ai);
            } else {
                this.cg.a();
            }
            if ($$1 == bua.i) {
                this.ch.a(this.ai);
            } else {
                this.ch.a();
            }
            if ($$1 == bua.j) {
                this.ci.a(this.ai);
            } else {
                this.ci.a();
            }
        }
        super.a($$0);
    }

    @Override
    protected void z(float $$0) {
        float $$2;
        if (this.cg.c()) {
            float $$1 = 0.0f;
        } else {
            $$2 = Math.min($$0 * 25.0f, 1.0f);
        }
        this.aU.a($$2, 0.4f);
    }

    @Override
    @Nullable
    public bsl a(aqu $$0, bsl $$1) {
        cgy $$2 = bsx.R.a($$0);
        if ($$2 != null) {
            cgz.a($$2, $$0.E_());
        }
        return $$2;
    }

    @Override
    public boolean o_() {
        return false;
    }

    @Override
    public void a(boolean $$0) {
    }

    @Override
    public void a(aqu $$0, cfe $$1) {
        this.a($$0, $$1, null);
        this.dT().a(ccs.Y, azs.a);
    }

    @Override
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        jm<ddw> $$4 = $$0.t(this.do());
        if ($$4.a(awd.ai)) {
            this.i(lt.aj.g(cfp.d));
        } else if ($$4.a(awd.aj)) {
            this.i(lt.aj.g(cfp.c));
        } else {
            this.i(lt.aj.g(cn));
        }
        cgz.a(this, $$0.E_());
        return super.a($$0, $$1, $$2, $$3);
    }

    public static buv.a gk() {
        return btp.C().a(buw.v, 1.0).a(buw.s, 10.0).a(buw.c, 10.0).a(buw.B, 1.0);
    }

    @Override
    @Nullable
    protected avo v() {
        return avp.jL;
    }

    @Override
    @Nullable
    protected avo d(brk $$0) {
        return avp.jO;
    }

    @Override
    @Nullable
    protected avo n_() {
        return avp.jM;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(avp.jR, 0.15f, 1.0f);
    }

    @Override
    public boolean cC() {
        return false;
    }

    @Override
    protected void aa() {
        super.aa();
        agf.a(this);
    }

    @Override
    protected int e(float $$0, float $$1) {
        return super.e($$0, $$1) - 5;
    }

    @Override
    public void a(exc $$0) {
        if (this.da() && this.bf()) {
            this.a(this.fj(), $$0);
            this.a(bts.a, this.dr());
            this.i(this.dr().a(0.9));
        } else {
            super.a($$0);
        }
    }

    public static boolean j(btn $$0) {
        ckm $$1;
        if ($$0 instanceof ckm && ($$1 = (ckm)$$0).gl() != 1) {
            return false;
        }
        return $$0.am().a(awi.n);
    }

    @Override
    protected cda b(dcw $$0) {
        return new c(this, $$0);
    }

    @Override
    @Nullable
    public btn p() {
        return this.P();
    }

    @Override
    public boolean o(cuq $$0) {
        return $$0.a(awn.al);
    }

    public static boolean c(bsx<? extends cfe> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        return $$1.a_($$3.e()).a(awe.ch) && cgy.a($$1, $$3);
    }

    @Override
    public /* synthetic */ Object d() {
        return this.x();
    }

    @Override
    public /* synthetic */ void a(Object object) {
        this.i((jm)object);
    }

    class a
    extends bzo {
        a(btp $$0) {
            super($$0);
        }

        @Override
        protected boolean c() {
            return cgy.this.t().isEmpty();
        }
    }

    static class c
    extends ccx {
        c(cgy $$0, dcw $$1) {
            super($$0, $$1);
        }

        @Override
        public boolean b(epv $$0) {
            return $$0 != epv.k && super.b($$0);
        }

        @Override
        protected epu a(int $$0) {
            this.o = new b(true);
            this.o.a(true);
            return new epu(this.o, $$0);
        }
    }

    static class b
    extends epn {
        private final jd.a l = new jd.a();

        public b(boolean $$0) {
            super($$0);
        }

        @Override
        public epq a() {
            if (!this.b.bf()) {
                return super.a();
            }
            return this.c(new jd(ayo.a(this.b.cK().a), ayo.a(this.b.cK().b), ayo.a(this.b.cK().c)));
        }

        @Override
        public epv a(epx $$0, int $$1, int $$2, int $$3) {
            this.l.d($$1, $$2 - 1, $$3);
            dtc $$4 = $$0.a(this.l);
            if ($$4.a(awe.bS)) {
                return epv.b;
            }
            return super.a($$0, $$1, $$2, $$3);
        }
    }
}

