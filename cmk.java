/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public class cmk
extends cmf
implements bud,
cmm {
    private static final Logger ci = LogUtils.getLogger();
    private static final ajw<cml> cj = aka.a(cmk.class, ajy.u);
    public static final int ce = 12;
    public static final Map<cul, Integer> cf = ImmutableMap.of((Object)cut.px, (Object)4, (Object)cut.ug, (Object)1, (Object)cut.uf, (Object)1, (Object)cut.vk, (Object)1);
    private static final int ck = 2;
    private static final Set<cul> cl = ImmutableSet.of((Object)cut.px, (Object)cut.ug, (Object)cut.uf, (Object)cut.pw, (Object)cut.pv, (Object)cut.vk, (Object[])new cul[]{cut.vl, cut.vi, cut.vj});
    private static final int cm = 10;
    private static final int cn = 1200;
    private static final int co = 24000;
    private static final int cp = 25;
    private static final int cq = 10;
    private static final int cr = 5;
    private static final long cs = 24000L;
    @VisibleForTesting
    public static final float cg = 0.5f;
    private int ct;
    private boolean cu;
    @Nullable
    private cmx cv;
    private boolean cw;
    private int cx;
    private final cco cy = new cco();
    private long cz;
    private long cA;
    private int cB;
    private long cD;
    private int cE;
    private long cF;
    private boolean cG;
    private static final ImmutableList<ccs<?>> cH = ImmutableList.of(ccs.b, ccs.c, ccs.d, ccs.e, ccs.g, ccs.h, ccs.i, ccs.j, ccs.k, ccs.l, ccs.L, ccs.aP, (Object[])new ccs[]{ccs.m, ccs.n, ccs.q, ccs.r, ccs.t, ccs.v, ccs.w, ccs.x, ccs.y, ccs.A, ccs.f, ccs.C, ccs.D, ccs.E, ccs.H, ccs.I, ccs.J, ccs.F});
    private static final ImmutableList<cdz<? extends cdy<? super cmk>>> cI = ImmutableList.of(cdz.c, cdz.d, cdz.b, cdz.e, cdz.f, cdz.g, cdz.h, cdz.i, cdz.j);
    public static final Map<ccs<jl>, BiPredicate<cmk, jm<cev>>> ch = ImmutableMap.of(ccs.b, ($$0, $$1) -> $$1.a(cew.n), ccs.c, ($$0, $$1) -> $$0.gv().b().b().test((jm<cev>)$$1), ccs.d, ($$0, $$1) -> cmn.a.test((jm<cev>)$$1), ccs.e, ($$0, $$1) -> $$1.a(cew.o));

    public cmk(bsx<? extends cmk> $$0, dcw $$1) {
        this($$0, $$1, cmp.c);
    }

    public cmk(bsx<? extends cmk> $$0, dcw $$1, cmp $$2) {
        super((bsx<? extends cmf>)$$0, $$1);
        ((ccz)this.N()).b(true);
        this.N().a(true);
        this.a_(true);
        this.a(this.gv().a($$2).a(cmn.b));
    }

    public buq<cmk> dT() {
        return super.dT();
    }

    protected buq.b<cmk> dU() {
        return buq.a(cH, cI);
    }

    @Override
    protected buq<?> a(Dynamic<?> $$0) {
        buq<cmk> $$1 = this.dU().a($$0);
        this.a($$1);
        return $$1;
    }

    @Override
    public void a(aqu $$0) {
        buq<cmk> $$1 = this.dT();
        $$1.b($$0, this);
        this.bF = $$1.i();
        this.a(this.dT());
    }

    @Override
    private void a(buq<cmk> $$0) {
        cmn $$1 = this.gv().b();
        if (this.o_()) {
            $$0.a(cop.e);
            $$0.a(com.d, byn.a(0.5f));
        } else {
            $$0.a(cop.f);
            $$0.a(com.c, (ImmutableList<Pair<Integer, bvi<cmk>>>)byn.b($$1, 0.5f), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.c, (Object)((Object)cct.a))));
        }
        $$0.a(com.a, byn.a($$1, 0.5f));
        $$0.a(com.f, (ImmutableList<Pair<Integer, bvi<cmk>>>)byn.d($$1, 0.5f), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.e, (Object)((Object)cct.a))));
        $$0.a(com.e, byn.c($$1, 0.5f));
        $$0.a(com.b, byn.e($$1, 0.5f));
        $$0.a(com.g, byn.f($$1, 0.5f));
        $$0.a(com.i, byn.g($$1, 0.5f));
        $$0.a(com.h, byn.h($$1, 0.5f));
        $$0.a(com.j, byn.i($$1, 0.5f));
        $$0.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$0.b(com.b);
        $$0.a(com.b);
        $$0.a(this.dO().aa(), this.dO().Z());
    }

    @Override
    protected void k() {
        super.k();
        if (this.dO() instanceof aqu) {
            this.a((aqu)this.dO());
        }
    }

    public static buv.a gt() {
        return btp.C().a(buw.v, 0.5).a(buw.m, 48.0);
    }

    public boolean gu() {
        return this.cG;
    }

    @Override
    protected void ab() {
        coi $$0;
        this.dO().ag().a("villagerBrain");
        this.dT().a((aqu)this.dO(), this);
        this.dO().ag().c();
        if (this.cG) {
            this.cG = false;
        }
        if (!this.gl() && this.ct > 0) {
            --this.ct;
            if (this.ct <= 0) {
                if (this.cu) {
                    this.gR();
                    this.cu = false;
                }
                this.b(new brz(bsb.j, 200, 0));
            }
        }
        if (this.cv != null && this.dO() instanceof aqu) {
            ((aqu)this.dO()).a(cep.e, (bsr)this.cv, this);
            this.dO().a((bsr)this, (byte)14);
            this.cv = null;
        }
        if (!this.fZ() && this.ah.a(100) == 0 && ($$0 = ((aqu)this.dO()).d(this.do())) != null && $$0.u() && !$$0.a()) {
            this.dO().a((bsr)this, (byte)42);
        }
        if (this.gv().b() == cmn.b && this.gl()) {
            this.gq();
        }
        super.ab();
    }

    @Override
    public void l() {
        super.l();
        if (this.s() > 0) {
            this.s(this.s() - 1);
        }
        this.gT();
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        cuq $$2 = $$0.b($$1);
        if (!$$2.a(cut.tJ) && this.bE() && !this.gl() && !this.fH()) {
            if (this.o_()) {
                this.gG();
                return bqr.a(this.dO().B);
            }
            if (!this.dO().B) {
                boolean $$3 = this.gm().isEmpty();
                if ($$1 == bqq.a) {
                    if ($$3) {
                        this.gG();
                    }
                    $$0.a(avz.S);
                }
                if ($$3) {
                    return bqr.c;
                }
                this.g($$0);
            }
            return bqr.a(this.dO().B);
        }
        return super.b($$0, $$1);
    }

    private void gG() {
        this.s(40);
        if (!this.dO().x_()) {
            this.b(avp.AW);
        }
    }

    private void g(cmx $$0) {
        this.h($$0);
        this.a($$0);
        this.a($$0, this.S_(), this.gv().c());
    }

    @Override
    public void a(@Nullable cmx $$0) {
        boolean $$1 = this.gk() != null && $$0 == null;
        super.a($$0);
        if ($$1) {
            this.gq();
        }
    }

    @Override
    protected void gq() {
        super.gq();
        this.gH();
    }

    private void gH() {
        if (this.dO().x_()) {
            return;
        }
        for (dbu $$0 : this.gm()) {
            $$0.n();
        }
    }

    @Override
    public boolean gw() {
        return true;
    }

    @Override
    public boolean gs() {
        return this.dO().B;
    }

    public void gx() {
        this.gM();
        for (dbu $$0 : this.gm()) {
            $$0.j();
        }
        this.gI();
        this.cD = this.dO().Z();
        ++this.cE;
    }

    private void gI() {
        dbv $$0 = this.gm();
        cmx $$1 = this.gk();
        if ($$1 != null && !$$0.isEmpty()) {
            $$1.a($$1.cd.j, $$0, this.gv().c(), this.t(), this.gn(), this.gw());
        }
    }

    private boolean gJ() {
        for (dbu $$0 : this.gm()) {
            if (!$$0.t()) continue;
            return true;
        }
        return false;
    }

    private boolean gK() {
        return this.cE == 0 || this.cE < 2 && this.dO().Z() > this.cD + 2400L;
    }

    public boolean gy() {
        long $$0 = this.cD + 12000L;
        long $$1 = this.dO().Z();
        boolean $$2 = $$1 > $$0;
        long $$3 = this.dO().aa();
        if (this.cF > 0L) {
            long $$5 = $$3 / 24000L;
            long $$4 = this.cF / 24000L;
            $$2 |= $$5 > $$4;
        }
        this.cF = $$3;
        if ($$2) {
            this.cD = $$1;
            this.gU();
        }
        return this.gK() && this.gJ();
    }

    private void gL() {
        int $$0 = 2 - this.cE;
        if ($$0 > 0) {
            for (dbu $$1 : this.gm()) {
                $$1.j();
            }
        }
        for (int $$2 = 0; $$2 < $$0; ++$$2) {
            this.gM();
        }
        this.gI();
    }

    private void gM() {
        for (dbu $$0 : this.gm()) {
            $$0.g();
        }
    }

    private void h(cmx $$0) {
        int $$1 = this.f($$0);
        if ($$1 != 0) {
            for (dbu $$2 : this.gm()) {
                $$2.a(-ayo.d((float)$$1 * $$2.p()));
            }
        }
        if ($$0.b(bsb.F)) {
            brz $$3 = $$0.c(bsb.F);
            int $$4 = $$3.e();
            for (dbu $$5 : this.gm()) {
                double $$6 = 0.3 + 0.0625 * (double)$$4;
                int $$7 = (int)Math.floor($$6 * (double)$$5.a().H());
                $$5.a(-Math.max($$7, 1));
            }
        }
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cj, new cml(cmp.c, cmn.b, 1));
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        cml.c.encodeStart((DynamicOps)up.a, (Object)this.gv()).resultOrPartial(arg_0 -> ((Logger)ci).error(arg_0)).ifPresent($$1 -> $$0.a("VillagerData", (uy)$$1));
        $$0.a("FoodLevel", (byte)this.cx);
        $$0.a("Gossips", this.cy.a(up.a));
        $$0.a("Xp", this.cB);
        $$0.a("LastRestock", this.cD);
        $$0.a("LastGossipDecay", this.cA);
        $$0.a("RestocksToday", this.cE);
        if (this.cG) {
            $$0.a("AssignProfessionWhenSpawned", true);
        }
    }

    @Override
    public void a(ub $$02) {
        super.a($$02);
        if ($$02.b("VillagerData", 10)) {
            cml.c.parse((DynamicOps)up.a, (Object)$$02.c("VillagerData")).resultOrPartial(arg_0 -> ((Logger)ci).error(arg_0)).ifPresent($$0 -> this.ao.a(cj, $$0));
        }
        if ($$02.b("FoodLevel", 1)) {
            this.cx = $$02.f("FoodLevel");
        }
        uh $$1 = $$02.c("Gossips", 10);
        this.cy.a(new Dynamic((DynamicOps)up.a, (Object)$$1));
        if ($$02.b("Xp", 3)) {
            this.cB = $$02.h("Xp");
        }
        this.cD = $$02.i("LastRestock");
        this.cA = $$02.i("LastGossipDecay");
        this.a_(true);
        if (this.dO() instanceof aqu) {
            this.a((aqu)this.dO());
        }
        this.cE = $$02.h("RestocksToday");
        if ($$02.e("AssignProfessionWhenSpawned")) {
            this.cG = $$02.q("AssignProfessionWhenSpawned");
        }
    }

    @Override
    public boolean h(double $$0) {
        return false;
    }

    @Override
    @Nullable
    protected avo v() {
        if (this.fH()) {
            return null;
        }
        if (this.gl()) {
            return avp.AX;
        }
        return avp.AS;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.AV;
    }

    @Override
    protected avo n_() {
        return avp.AU;
    }

    public void gz() {
        this.b(this.gv().b().f());
    }

    @Override
    public void a(cml $$0) {
        cml $$1 = this.gv();
        if ($$1.b() != $$0.b()) {
            this.cd = null;
        }
        this.ao.a(cj, $$0);
    }

    @Override
    public cml gv() {
        return this.ao.a(cj);
    }

    @Override
    protected void b(dbu $$0) {
        int $$1 = 3 + this.ah.a(4);
        this.cB += $$0.q();
        this.cv = this.gk();
        if (this.gQ()) {
            this.ct = 40;
            this.cu = true;
            $$1 += 5;
        }
        if ($$0.u()) {
            this.dO().b(new btc(this.dO(), this.dt(), this.dv() + 0.5, this.dz(), $$1));
        }
    }

    public void y(boolean $$0) {
        this.cw = $$0;
    }

    public boolean gA() {
        return this.cw;
    }

    @Override
    public void a(@Nullable btn $$0) {
        if ($$0 != null && this.dO() instanceof aqu) {
            ((aqu)this.dO()).a(cep.c, (bsr)$$0, this);
            if (this.bE() && $$0 instanceof cmx) {
                this.dO().a((bsr)this, (byte)13);
            }
        }
        super.a($$0);
    }

    @Override
    public void a(brk $$0) {
        ci.info("Villager {} died, message: '{}'", (Object)this, (Object)$$0.a(this).getString());
        bsr $$1 = $$0.d();
        if ($$1 != null) {
            this.c($$1);
        }
        this.gN();
        super.a($$0);
    }

    private void gN() {
        this.a(ccs.b);
        this.a(ccs.c);
        this.a(ccs.d);
        this.a(ccs.e);
    }

    /*
     * WARNING - void declaration
     */
    private void c(bsr $$0) {
        void $$2;
        dcw dcw2 = this.dO();
        if (!(dcw2 instanceof aqu)) {
            return;
        }
        aqu $$1 = (aqu)dcw2;
        Optional<ccu> $$3 = this.bF.c(ccs.h);
        if ($$3.isEmpty()) {
            return;
        }
        $$3.get().b(bud.class::isInstance).forEach(arg_0 -> cmk.a((aqu)$$2, $$0, arg_0));
    }

    @Override
    public void a(ccs<jl> $$0) {
        if (!(this.dO() instanceof aqu)) {
            return;
        }
        MinecraftServer $$1 = ((aqu)this.dO()).o();
        this.bF.c($$0).ifPresent($$2 -> {
            aqu $$3 = $$1.a($$2.a());
            if ($$3 == null) {
                return;
            }
            ces $$4 = $$3.y();
            Optional<jm<cev>> $$5 = $$4.c($$2.b());
            BiPredicate<cmk, jm<cev>> $$6 = ch.get($$0);
            if ($$5.isPresent() && $$6.test(this, $$5.get())) {
                $$4.b($$2.b());
                agf.c($$3, $$2.b());
            }
        });
    }

    @Override
    public boolean ab_() {
        return this.cx + this.gS() >= 12 && !this.fH() && this.g() == 0;
    }

    private boolean gO() {
        return this.cx < 12;
    }

    private void gP() {
        if (!this.gO() || this.gS() == 0) {
            return;
        }
        for (int $$0 = 0; $$0 < this.x().b(); ++$$0) {
            int $$3;
            Integer $$2;
            cuq $$1 = this.x().a($$0);
            if ($$1.e() || ($$2 = cf.get($$1.g())) == null) continue;
            for (int $$4 = $$3 = $$1.H(); $$4 > 0; --$$4) {
                this.cx += $$2.intValue();
                this.x().a($$0, 1);
                if (this.gO()) continue;
                return;
            }
        }
    }

    public int f(cmx $$02) {
        return this.cy.a($$02.cz(), (ccp $$0) -> true);
    }

    private void v(int $$0) {
        this.cx -= $$0;
    }

    public void gB() {
        this.gP();
        this.v(12);
    }

    public void b(dbv $$0) {
        this.cd = $$0;
    }

    private boolean gQ() {
        int $$0 = this.gv().c();
        return cml.d($$0) && this.cB >= cml.c($$0);
    }

    private void gR() {
        this.a(this.gv().a(this.gv().c() + 1));
        this.gr();
    }

    @Override
    protected wz cs() {
        return wz.c(this.am().g() + "." + lt.x.b(this.gv().b()).a());
    }

    @Override
    public void b(byte $$0) {
        if ($$0 == 12) {
            this.a(lm.Q);
        } else if ($$0 == 13) {
            this.a(lm.a);
        } else if ($$0 == 14) {
            this.a(lm.O);
        } else if ($$0 == 42) {
            this.a(lm.am);
        } else {
            super.b($$0);
        }
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        if ($$2 == btr.e) {
            this.a(this.gv().a(cmn.b));
        }
        if ($$2 == btr.n || $$2 == btr.m || btr.a($$2) || $$2 == btr.o) {
            this.a(this.gv().a(cmp.a($$0.t(this.do()))));
        }
        if ($$2 == btr.d) {
            this.cG = true;
        }
        return super.a($$0, $$1, $$2, $$3);
    }

    @Nullable
    public cmk b(aqu $$0, bsl $$1) {
        cmp $$5;
        double $$2 = this.ah.j();
        if ($$2 < 0.5) {
            cmp $$3 = cmp.a($$0.t(this.do()));
        } else if ($$2 < 0.75) {
            cmp $$4 = this.gv().a();
        } else {
            $$5 = ((cmk)$$1).gv().a();
        }
        cmk $$6 = new cmk(bsx.bj, $$0, $$5);
        $$6.a((ddl)$$0, $$0.d_($$6.do()), btr.e, null);
        return $$6;
    }

    @Override
    public void a(aqu $$0, btm $$1) {
        if ($$0.al() != bqo.a) {
            ci.info("Villager {} was struck by lightning {}.", (Object)this, (Object)$$1);
            ckt $$2 = bsx.bo.a($$0);
            if ($$2 != null) {
                $$2.b(this.dt(), this.dv(), this.dz(), this.dE(), this.dG());
                $$2.a((ddl)$$0, $$0.d_($$2.do()), btr.i, null);
                $$2.u(this.fZ());
                if (this.ai()) {
                    $$2.b(this.aj());
                    $$2.p(this.cE());
                }
                $$2.fR();
                $$0.a_($$2);
                this.gN();
                this.aq();
            } else {
                super.a($$0, $$1);
            }
        } else {
            super.a($$0, $$1);
        }
    }

    @Override
    protected void b(cjh $$0) {
        cmi.a(this, this, $$0);
    }

    @Override
    public boolean k(cuq $$0) {
        cul $$1 = $$0.g();
        return (cl.contains($$1) || this.gv().b().d().contains((Object)$$1)) && this.x().c($$0);
    }

    public boolean gC() {
        return this.gS() >= 24;
    }

    public boolean gD() {
        return this.gS() < 12;
    }

    private int gS() {
        bra $$0 = this.x();
        return cf.entrySet().stream().mapToInt($$1 -> $$0.a_((cul)$$1.getKey()) * (Integer)$$1.getValue()).sum();
    }

    public boolean gE() {
        return this.x().a_((cuq $$0) -> $$0.a(awn.bw));
    }

    @Override
    protected void gr() {
        Int2ObjectMap<cmo.g[]> $$3;
        cml $$0 = this.gv();
        if (this.dO().J().b(cpn.c)) {
            Int2ObjectMap<cmo.g[]> $$1 = cmo.c.get($$0.b());
            Int2ObjectMap<cmo.g[]> $$2 = $$1 != null ? $$1 : cmo.a.get($$0.b());
        } else {
            $$3 = cmo.a.get($$0.b());
        }
        if ($$3 == null || $$3.isEmpty()) {
            return;
        }
        cmo.g[] $$4 = (cmo.g[])$$3.get($$0.c());
        if ($$4 == null) {
            return;
        }
        dbv $$5 = this.gm();
        this.a($$5, $$4, 2);
    }

    public void a(aqu $$0, cmk $$1, long $$2) {
        if ($$2 >= this.cz && $$2 < this.cz + 1200L || $$2 >= $$1.cz && $$2 < $$1.cz + 1200L) {
            return;
        }
        this.cy.a($$1.cy, this.ah, 10);
        this.cz = $$2;
        $$1.cz = $$2;
        this.a($$0, $$2, 5);
    }

    private void gT() {
        long $$0 = this.dO().Z();
        if (this.cA == 0L) {
            this.cA = $$0;
            return;
        }
        if ($$0 < this.cA + 24000L) {
            return;
        }
        this.cy.b();
        this.cA = $$0;
    }

    public void a(aqu $$0, long $$12, int $$2) {
        if (!this.a($$12)) {
            return;
        }
        ewx $$3 = this.cK().c(10.0, 10.0, 10.0);
        List<cmk> $$4 = $$0.a(cmk.class, $$3);
        List $$5 = $$4.stream().filter($$1 -> $$1.a($$12)).limit(5L).collect(Collectors.toList());
        if ($$5.size() < $$2) {
            return;
        }
        if (azh.a(bsx.af, btr.f, $$0, this.do(), 10, 8, 6, azh.a.a).isEmpty()) {
            return;
        }
        $$4.forEach(cdk::b);
    }

    public boolean a(long $$0) {
        if (!this.b(this.dO().Z())) {
            return false;
        }
        return !this.bF.a(ccs.F);
    }

    @Override
    public void a(cep $$0, bsr $$1) {
        if ($$0 == cep.a) {
            this.cy.a($$1.cz(), ccp.d, 20);
            this.cy.a($$1.cz(), ccp.c, 25);
        } else if ($$0 == cep.e) {
            this.cy.a($$1.cz(), ccp.e, 2);
        } else if ($$0 == cep.c) {
            this.cy.a($$1.cz(), ccp.b, 25);
        } else if ($$0 == cep.d) {
            this.cy.a($$1.cz(), ccp.a, 25);
        }
    }

    @Override
    public int t() {
        return this.cB;
    }

    public void u(int $$0) {
        this.cB = $$0;
    }

    private void gU() {
        this.gL();
        this.cE = 0;
    }

    public cco gF() {
        return this.cy;
    }

    @Override
    public void a(uy $$0) {
        this.cy.a(new Dynamic((DynamicOps)up.a, (Object)$$0));
    }

    @Override
    protected void aa() {
        super.aa();
        agf.a(this);
    }

    @Override
    public void b(jd $$0) {
        super.b($$0);
        this.bF.a(ccs.H, Long.valueOf(this.dO().Z()));
        this.bF.b(ccs.m);
        this.bF.b(ccs.E);
    }

    @Override
    public void fI() {
        super.fI();
        this.bF.a(ccs.I, Long.valueOf(this.dO().Z()));
    }

    private boolean b(long $$0) {
        Optional<Long> $$1 = this.bF.c(ccs.H);
        if ($$1.isPresent()) {
            return $$0 - $$1.get() < 24000L;
        }
        return false;
    }

    @Override
    @Nullable
    public /* synthetic */ bsl a(aqu aqu2, bsl bsl2) {
        return this.b(aqu2, bsl2);
    }

    private static /* synthetic */ void a(aqu $$0, bsr $$1, btn $$2) {
        $$0.a(cep.d, $$1, (bud)((Object)$$2));
    }
}

