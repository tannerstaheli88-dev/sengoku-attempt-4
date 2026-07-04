/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Dynamic
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;

public class ckv
extends ckd
implements cjv,
clj {
    private static final ajw<Boolean> d = aka.a(ckv.class, ajy.k);
    private static final int e = 40;
    private static final int cc = 1;
    private static final float cd = 0.6f;
    private static final int ce = 6;
    private static final float cf = 0.5f;
    private static final int cg = 40;
    private static final int ch = 15;
    private static final int ci = 200;
    private static final float cj = 0.3f;
    private static final float ck = 0.4f;
    private int cl;
    protected static final ImmutableList<? extends cdz<? extends cdy<? super ckv>>> b = ImmutableList.of(cdz.c, cdz.d);
    protected static final ImmutableList<? extends ccs<?>> c = ImmutableList.of(ccs.g, ccs.h, ccs.k, ccs.l, ccs.n, ccs.m, ccs.E, ccs.t, ccs.o, ccs.p);

    public ckv(bsx<? extends ckv> $$0, dcw $$1) {
        super((bsx<? extends ckd>)$$0, $$1);
        this.bR = 5;
    }

    protected buq.b<ckv> dU() {
        return buq.a(c, b);
    }

    @Override
    protected buq<?> a(Dynamic<?> $$0) {
        buq<ckv> $$1 = this.dU().a($$0);
        ckv.a($$1);
        ckv.b($$1);
        ckv.c($$1);
        $$1.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$1.b(com.b);
        $$1.f();
        return $$1;
    }

    private static void a(buq<ckv> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<ckv>>)ImmutableList.of((Object)new bwn(45, 90), (Object)new bwr()));
    }

    private static void b(buq<ckv> $$0) {
        $$0.a(com.b, 10, (ImmutableList<bvi<ckv>>)ImmutableList.of(bxt.a(ckv::gm), bxh.a(8.0f, bqc.a(30, 60)), new bxe(ImmutableList.of((Object)Pair.of(bwz.a(0.4f), (Object)2), (Object)Pair.of(bxo.a(0.4f, 3), (Object)2), (Object)Pair.of((Object)new bvr(30, 60), (Object)1)))));
    }

    private static void c(buq<ckv> $$0) {
        $$0.a(com.k, 10, (ImmutableList<bvi<ckv>>)ImmutableList.of(bxm.a(1.0f), byu.a(ckv::t, bwo.a(40)), byu.a(ckv::o_, bwo.a(15)), bxw.a()), ccs.o);
    }

    private Optional<? extends btn> gm() {
        return this.dT().c(ccs.h).orElse(ccu.a()).a(this::j);
    }

    private boolean j(btn $$0) {
        bsx<?> $$1 = $$0.am();
        return $$1 != bsx.bt && $$1 != bsx.x && cdy.c(this, $$0);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(d, false);
    }

    @Override
    public void a(ajw<?> $$0) {
        super.a($$0);
        if (d.equals($$0)) {
            this.i_();
        }
    }

    public static buv.a s() {
        return ckd.gq().a(buw.s, 40.0).a(buw.v, 0.3f).a(buw.p, 0.6f).a(buw.d, 1.0).a(buw.c, 6.0);
    }

    public boolean t() {
        return !this.o_();
    }

    @Override
    public boolean D(bsr $$0) {
        if (!($$0 instanceof btn)) {
            return false;
        }
        this.cl = 10;
        this.dO().a((bsr)this, (byte)4);
        this.b(avp.Dp);
        return clj.a(this, (btn)$$0);
    }

    @Override
    public boolean y() {
        return true;
    }

    @Override
    protected void e(btn $$0) {
        if (!this.o_()) {
            clj.b(this, $$0);
        }
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        boolean $$2 = super.a($$0, $$1);
        if (this.dO().B) {
            return false;
        }
        if (!$$2 || !($$0.d() instanceof btn)) {
            return $$2;
        }
        btn $$3 = (btn)$$0.d();
        if (this.c($$3) && !bvj.a((btn)this, $$3, 4.0)) {
            this.k($$3);
        }
        return $$2;
    }

    private void k(btn $$0) {
        this.bF.b(ccs.E);
        this.bF.a(ccs.o, $$0, 200L);
    }

    public buq<ckv> dT() {
        return super.dT();
    }

    protected void x() {
        com $$0 = this.bF.g().orElse(null);
        this.bF.a((List<com>)ImmutableList.of((Object)com.k, (Object)com.b));
        com $$1 = this.bF.g().orElse(null);
        if ($$1 == com.k && $$0 != com.k) {
            this.gl();
        }
        this.w(this.bF.a(ccs.o));
    }

    @Override
    protected void ab() {
        this.dO().ag().a("zoglinBrain");
        this.dT().a((aqu)this.dO(), this);
        this.dO().ag().c();
        this.x();
    }

    @Override
    public void a(boolean $$0) {
        this.ar().a(d, $$0);
        if (!this.dO().B && $$0) {
            this.f(buw.c).a(0.5);
        }
    }

    @Override
    public boolean o_() {
        return this.ar().a(d);
    }

    @Override
    public void m_() {
        if (this.cl > 0) {
            --this.cl;
        }
        super.m_();
    }

    @Override
    public void b(byte $$0) {
        if ($$0 == 4) {
            this.cl = 10;
            this.b(avp.Dp);
        } else {
            super.b($$0);
        }
    }

    @Override
    public int gk() {
        return this.cl;
    }

    @Override
    protected avo v() {
        if (this.dO().B) {
            return null;
        }
        if (this.bF.a(ccs.o)) {
            return avp.Do;
        }
        return avp.Dn;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.Dr;
    }

    @Override
    protected avo n_() {
        return avp.Dq;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(avp.Ds, 0.15f, 1.0f);
    }

    protected void gl() {
        this.b(avp.Do);
    }

    @Override
    @Nullable
    public btn p() {
        return this.P();
    }

    @Override
    protected void aa() {
        super.aa();
        agf.a(this);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        if (this.o_()) {
            $$0.a("IsBaby", true);
        }
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        if ($$0.q("IsBaby")) {
            this.a(true);
        }
    }
}

