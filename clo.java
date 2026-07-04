/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.util.Pair
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class clo {
    public static final int a = 8;
    public static final int b = 4;
    public static final cul c = cut.oJ;
    private static final int e = 16;
    private static final int f = 600;
    private static final int g = 119;
    private static final int h = 9;
    private static final int i = 200;
    private static final int j = 200;
    private static final int k = 300;
    protected static final bqc d = azp.a(30, 120);
    private static final int l = 100;
    private static final int m = 400;
    private static final int n = 8;
    private static final bqc o = azp.a(10, 40);
    private static final bqc p = azp.a(10, 30);
    private static final bqc q = azp.a(5, 20);
    private static final int r = 20;
    private static final int s = 200;
    private static final int t = 12;
    private static final int u = 8;
    private static final int v = 14;
    private static final int w = 8;
    private static final int x = 5;
    private static final float y = 0.75f;
    private static final int z = 6;
    private static final bqc A = azp.a(5, 7);
    private static final bqc B = azp.a(5, 7);
    private static final float C = 0.1f;
    private static final float D = 1.0f;
    private static final float E = 1.0f;
    private static final float F = 0.8f;
    private static final float G = 1.0f;
    private static final float H = 1.0f;
    private static final float I = 0.6f;
    private static final float J = 0.6f;

    protected static buq<?> a(cln $$0, buq<cln> $$1) {
        clo.a($$1);
        clo.b($$1);
        clo.d($$1);
        clo.b($$0, $$1);
        clo.c($$1);
        clo.e($$1);
        clo.f($$1);
        $$1.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$1.b(com.b);
        $$1.f();
        return $$1;
    }

    protected static void a(cln $$0, ayw $$1) {
        int $$2 = d.a($$1);
        $$0.dT().a(ccs.ah, true, $$2);
    }

    private static void a(buq<cln> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<cln>>)ImmutableList.of((Object)new bwn(45, 90), (Object)new bwr(), bwf.a(), clo.e(), clo.f(), clx.a(), clt.a(119), bxu.a(300, clo::a), bxx.a()));
    }

    private static void b(buq<cln> $$0) {
        $$0.a(com.b, 10, (ImmutableList<bvi<cln>>)ImmutableList.of(bxg.a(clo::b, 14.0f), bxt.a(clm::gl, clo::i), byu.a(cln::s, clu.a()), clo.d(), clo.g(), clo.b(), clo.c(), bxj.a(bsx.by, 4)));
    }

    private static void b(cln $$0, buq<cln> $$12) {
        $$12.a(com.k, 10, (ImmutableList<bvi<cln>>)ImmutableList.of(bxw.a((btn $$1) -> !clo.b($$0, $$1)), byu.a(clo::c, bvf.a(5, 0.75f)), bxm.a(1.0f), bwo.a(20), new bvp(), cls.a(), bvt.a(clo::h, ccs.o)), ccs.o);
    }

    private static void c(buq<cln> $$02) {
        $$02.a(com.l, 10, (ImmutableList<bvi<cln>>)ImmutableList.of(clo.d(), bxg.a(clo::b, 14.0f), bxt.a(clm::gl, clo::i), byu.a((E $$0) -> !$$0.gs(), bwa.a(ccs.ai, 2, 1.0f)), byu.a(cln::gs, bwa.a(ccs.ai, 4, 0.6f)), new bxe(ImmutableList.of((Object)Pair.of(bxg.a(bsx.aA, 8.0f), (Object)1), (Object)Pair.of(bwz.a(0.6f, 2, 1), (Object)1), (Object)Pair.of((Object)new bvr(10, 20), (Object)1)))), ccs.ai);
    }

    private static void d(buq<cln> $$0) {
        $$0.a(com.m, 10, (ImmutableList<bvi<cln>>)ImmutableList.of(bwb.a(clo::v, 1.0f, true, 9), clv.a(9), clw.a(200, 200)), ccs.ad);
    }

    private static void e(buq<cln> $$0) {
        $$0.a(com.n, 10, (ImmutableList<bvi<cln>>)ImmutableList.of(bxl.b(ccs.z, 1.0f, 12, true), clo.b(), clo.c(), bvt.a(clo::l, ccs.z)), ccs.z);
    }

    private static void f(buq<cln> $$02) {
        $$02.a(com.o, 10, (ImmutableList<bvi<cln>>)ImmutableList.of(bwp.a(0.8f), bxg.a(clo::b, 8.0f), byu.a(byu.a(bsr::bS), byd.a(ImmutableList.builder().addAll(clo.a()).add((Object)Pair.of(byu.a((E $$0) -> true), (Object)1)).build())), bvq.a(8, clo::a)), ccs.s);
    }

    private static ImmutableList<Pair<bws<btn>, Integer>> a() {
        return ImmutableList.of((Object)Pair.of(bxg.a(bsx.by, 8.0f), (Object)1), (Object)Pair.of(bxg.a(bsx.aA, 8.0f), (Object)1), (Object)Pair.of(bxg.a(8.0f), (Object)1));
    }

    private static bxe<btn> b() {
        return new bxe<btn>((List<Pair<bvi<btn>, Integer>>)ImmutableList.builder().addAll(clo.a()).add((Object)Pair.of((Object)new bvr(30, 60), (Object)1)).build());
    }

    private static bxe<cln> c() {
        return new bxe<cln>((List<Pair<bvi<cln>, Integer>>)ImmutableList.of((Object)Pair.of(bwz.a(0.6f), (Object)2), (Object)Pair.of(bwe.a(bsx.aA, 8, ccs.q, 0.6f, 2), (Object)2), (Object)Pair.of(byu.a(clo::f, bxo.a(0.6f, 3)), (Object)2), (Object)Pair.of((Object)new bvr(30, 60), (Object)1)));
    }

    private static bvi<btw> d() {
        return bxl.a(ccs.aw, 1.0f, 8, false);
    }

    private static bvi<cln> e() {
        return bvm.a(cln::o_, ccs.M, ccs.z, B);
    }

    private static bvi<cln> f() {
        return bvm.a(clo::h, ccs.ar, ccs.z, A);
    }

    protected static void a(cln $$0) {
        buq<cln> $$1 = $$0.dT();
        com $$2 = $$1.g().orElse(null);
        $$1.a((List<com>)ImmutableList.of((Object)com.m, (Object)com.k, (Object)com.n, (Object)com.l, (Object)com.o, (Object)com.b));
        com $$3 = $$1.g().orElse(null);
        if ($$2 != $$3) {
            clo.c($$0).ifPresent($$0::b);
        }
        $$0.w($$1.a(ccs.o));
        if (!$$1.a(ccs.s) && clo.f($$0)) {
            $$0.ad();
        }
        if (!$$1.a(ccs.ai)) {
            $$1.b(ccs.aj);
        }
        $$0.y($$1.a(ccs.aj));
    }

    private static boolean f(cln $$0) {
        if (!$$0.o_()) {
            return false;
        }
        bsr $$1 = $$0.dc();
        return $$1 instanceof cln && ((cln)$$1).o_() || $$1 instanceof clh && ((clh)$$1).o_();
    }

    protected static void a(cln $$0, cjh $$1) {
        boolean $$4;
        cuq $$3;
        clo.k($$0);
        if ($$1.p().a(cut.si)) {
            $$0.a((bsr)$$1, $$1.p().H());
            cuq $$2 = $$1.p();
            $$1.aq();
        } else {
            $$0.a((bsr)$$1, 1);
            $$3 = clo.a($$1);
        }
        if (clo.a($$3)) {
            $$0.dT().b(ccs.ae);
            clo.c($$0, $$3);
            clo.d((btn)$$0);
            return;
        }
        if (clo.c($$3) && !clo.q($$0)) {
            clo.o($$0);
            return;
        }
        boolean bl2 = $$4 = !$$0.i($$3).equals(cuq.l);
        if ($$4) {
            return;
        }
        clo.d($$0, $$3);
    }

    private static void c(cln $$0, cuq $$1) {
        if (clo.u($$0)) {
            $$0.b($$0.b(bqq.b));
        }
        $$0.q($$1);
    }

    private static cuq a(cjh $$0) {
        cuq $$1 = $$0.p();
        cuq $$2 = $$1.a(1);
        if ($$1.e()) {
            $$0.aq();
        } else {
            $$0.a($$1);
        }
        return $$2;
    }

    protected static void a(cln $$0, boolean $$1) {
        cuq $$2 = $$0.b(bqq.b);
        $$0.a(bqq.b, cuq.l);
        if ($$0.gl()) {
            boolean $$3 = clo.b($$2);
            if ($$1 && $$3) {
                clo.a($$0, clo.g($$0));
            } else if (!$$3) {
                boolean $$4;
                boolean bl2 = $$4 = !$$0.i($$2).e();
                if (!$$4) {
                    clo.d($$0, $$2);
                }
            }
        } else {
            boolean $$5;
            boolean bl3 = $$5 = !$$0.i($$2).e();
            if (!$$5) {
                cuq $$6 = $$0.eT();
                if (clo.a($$6)) {
                    clo.d($$0, $$6);
                } else {
                    clo.a($$0, Collections.singletonList($$6));
                }
                $$0.p($$2);
            }
        }
    }

    protected static void b(cln $$0) {
        if (clo.r($$0) && !$$0.eU().e()) {
            $$0.b($$0.eU());
            $$0.a(bqq.b, cuq.l);
        }
    }

    private static void d(cln $$0, cuq $$1) {
        cuq $$2 = $$0.n($$1);
        clo.b($$0, Collections.singletonList($$2));
    }

    private static void a(cln $$0, List<cuq> $$1) {
        Optional<cmx> $$2 = $$0.dT().c(ccs.k);
        if ($$2.isPresent()) {
            clo.a($$0, $$2.get(), $$1);
        } else {
            clo.b($$0, $$1);
        }
    }

    private static void b(cln $$0, List<cuq> $$1) {
        clo.a($$0, $$1, clo.p($$0));
    }

    private static void a(cln $$0, cmx $$1, List<cuq> $$2) {
        clo.a($$0, $$2, $$1.dm());
    }

    private static void a(cln $$0, List<cuq> $$1, exc $$2) {
        if (!$$1.isEmpty()) {
            $$0.a(bqq.b);
            for (cuq $$3 : $$1) {
                bvj.a((btn)$$0, $$3, $$2.b(0.0, 1.0, 0.0));
            }
        }
    }

    private static List<cuq> g(cln $$0) {
        erw $$1 = $$0.dO().o().be().b(ern.aW);
        ObjectArrayList<cuq> $$2 = $$1.a(new eru.a((aqu)$$0.dO()).a(eun.a, $$0).a(eum.k));
        return $$2;
    }

    private static boolean a(btn $$0, btn $$1) {
        if ($$1.am() != bsx.Z) {
            return false;
        }
        return ayw.a($$0.dO().Z()).i() < 0.1f;
    }

    protected static boolean a(cln $$0, cuq $$1) {
        if ($$0.o_() && $$1.a(awn.V)) {
            return false;
        }
        if ($$1.a(awn.T)) {
            return false;
        }
        if (clo.t($$0) && $$0.dT().a(ccs.o)) {
            return false;
        }
        if (clo.b($$1)) {
            return clo.v($$0);
        }
        boolean $$2 = $$0.o($$1);
        if ($$1.a(cut.si)) {
            return $$2;
        }
        if (clo.c($$1)) {
            return !clo.q($$0) && $$2;
        }
        if (clo.a($$1)) {
            return clo.v($$0) && $$2;
        }
        return $$0.r($$1);
    }

    protected static boolean a(cuq $$0) {
        return $$0.a(awn.U);
    }

    private static boolean a(cln $$0, bsr $$1) {
        if ($$1 instanceof btp) {
            btp $$2 = (btp)$$1;
            return !$$2.o_() || !$$2.bE() || clo.g((btn)$$0) || clo.g($$2) || $$2 instanceof cln && $$2.dc() == null;
        }
        return false;
    }

    private static boolean b(cln $$0, btn $$12) {
        return clo.i($$0).filter($$1 -> $$1 == $$12).isPresent();
    }

    private static boolean h(cln $$0) {
        buq<cln> $$1 = $$0.dT();
        if ($$1.a(ccs.ar)) {
            btn $$2 = $$1.c(ccs.ar).get();
            return $$0.a((bsr)$$2, 6.0);
        }
        return false;
    }

    private static Optional<? extends btn> i(cln $$0) {
        Optional<cmx> $$3;
        buq<cln> $$1 = $$0.dT();
        if (clo.h($$0)) {
            return Optional.empty();
        }
        Optional<btn> $$2 = bvj.a((btn)$$0, ccs.ab);
        if ($$2.isPresent() && cdy.d($$0, $$2.get())) {
            return $$2;
        }
        if ($$1.a(ccs.ac) && ($$3 = $$1.c(ccs.l)).isPresent()) {
            return $$3;
        }
        Optional<btp> $$4 = $$1.c(ccs.M);
        if ($$4.isPresent()) {
            return $$4;
        }
        Optional<cmx> $$5 = $$1.c(ccs.am);
        if ($$5.isPresent() && cdy.c($$0, $$5.get())) {
            return $$5;
        }
        return Optional.empty();
    }

    public static void a(cmx $$0, boolean $$12) {
        List<cln> $$22 = $$0.dO().a(cln.class, $$0.cK().g(16.0));
        $$22.stream().filter(clo::d).filter($$2 -> !$$12 || bvj.b($$2, (btn)$$0)).forEach($$1 -> {
            if ($$1.dO().ab().b(dcs.O)) {
                clo.d((clm)$$1, (btn)$$0);
            } else {
                clo.c((clm)$$1, (btn)$$0);
            }
        });
    }

    public static bqr a(cln $$0, cmx $$1, bqq $$2) {
        cuq $$3 = $$1.b($$2);
        if (clo.b($$0, $$3)) {
            cuq $$4 = $$3.b(1, (btn)$$1);
            clo.c($$0, $$4);
            clo.d((btn)$$0);
            clo.k($$0);
            return bqr.c;
        }
        return bqr.e;
    }

    protected static boolean b(cln $$0, cuq $$1) {
        return !clo.t($$0) && !clo.r($$0) && $$0.gl() && clo.b($$1);
    }

    protected static void a(cln $$0, btn $$1) {
        if ($$1 instanceof cln) {
            return;
        }
        if (clo.u($$0)) {
            clo.a($$0, false);
        }
        buq<cln> $$22 = $$0.dT();
        $$22.b(ccs.ai);
        $$22.b(ccs.aj);
        $$22.b(ccs.ad);
        if ($$1 instanceof cmx) {
            $$22.a(ccs.ag, true, 400L);
        }
        clo.e($$0).ifPresent($$2 -> {
            if ($$2.am() != $$1.am()) {
                $$22.b(ccs.z);
            }
        });
        if ($$0.o_()) {
            $$22.a(ccs.z, $$1, 100L);
            if (cdy.d($$0, $$1)) {
                clo.b((clm)$$0, $$1);
            }
            return;
        }
        if ($$1.am() == bsx.Z && clo.n($$0)) {
            clo.e($$0, $$1);
            clo.c($$0, $$1);
            return;
        }
        clo.a((clm)$$0, $$1);
    }

    protected static void a(clm $$0, btn $$1) {
        if ($$0.dT().c(com.n)) {
            return;
        }
        if (!cdy.d($$0, $$1)) {
            return;
        }
        if (bvj.a((btn)$$0, $$1, 4.0)) {
            return;
        }
        if ($$1.am() == bsx.by && $$0.dO().ab().b(dcs.O)) {
            clo.d($$0, $$1);
            clo.a($$0);
        } else {
            clo.c($$0, $$1);
            clo.b($$0, $$1);
        }
    }

    public static Optional<avo> c(cln $$0) {
        return $$0.dT().g().map($$1 -> clo.a($$0, $$1));
    }

    private static avo a(cln $$0, com $$1) {
        if ($$1 == com.k) {
            return avp.tH;
        }
        if ($$0.gk()) {
            return avp.tM;
        }
        if ($$1 == com.n && clo.j($$0)) {
            return avp.tM;
        }
        if ($$1 == com.m) {
            return avp.tF;
        }
        if ($$1 == com.l) {
            return avp.tI;
        }
        if (clo.e((btn)$$0)) {
            return avp.tK;
        }
        if (clo.s($$0)) {
            return avp.tM;
        }
        return avp.tG;
    }

    private static boolean j(cln $$0) {
        buq<cln> $$1 = $$0.dT();
        if (!$$1.a(ccs.z)) {
            return false;
        }
        return $$1.c(ccs.z).get().a((bsr)$$0, 12.0);
    }

    protected static List<clm> d(cln $$0) {
        return $$0.dT().c(ccs.ao).orElse((List<clm>)ImmutableList.of());
    }

    private static List<clm> e(clm $$0) {
        return $$0.dT().c(ccs.an).orElse((List<clm>)ImmutableList.of());
    }

    public static boolean a(btn $$0) {
        Iterable<cuq> $$1 = $$0.eX();
        for (cuq $$2 : $$1) {
            cul $$3 = $$2.g();
            if (!($$3 instanceof csf) || !((csf)$$3).h().a(csh.d)) continue;
            return true;
        }
        return false;
    }

    private static void k(cln $$0) {
        $$0.dT().b(ccs.m);
        $$0.N().n();
    }

    private static bvi<btn> g() {
        bxh.a $$0 = new bxh.a(o);
        return bvm.a($$1 -> $$1.o_() && $$0.a($$1.dO().z), ccs.al, ccs.s, p);
    }

    protected static void b(clm $$0, btn $$12) {
        clo.e($$0).forEach($$1 -> {
            if (!($$12.am() != bsx.Z || $$1.s() && ((clh)$$12).gl())) {
                return;
            }
            clo.e($$1, $$12);
        });
    }

    protected static void a(clm $$02) {
        clo.e($$02).forEach($$0 -> clo.b($$0).ifPresent($$1 -> clo.c($$0, (btn)$$1)));
    }

    protected static void c(clm $$0, btn $$1) {
        if (!cdy.d($$0, $$1)) {
            return;
        }
        $$0.dT().b(ccs.E);
        $$0.dT().a(ccs.ab, $$1.cz(), 600L);
        if ($$1.am() == bsx.Z && $$0.s()) {
            clo.c($$0);
        }
        if ($$1.am() == bsx.by && $$0.dO().ab().b(dcs.O)) {
            $$0.dT().a(ccs.ac, true, 600L);
        }
    }

    private static void d(clm $$0, btn $$1) {
        Optional<cmx> $$2 = clo.b($$0);
        if ($$2.isPresent()) {
            clo.c($$0, (btn)$$2.get());
        } else {
            clo.c($$0, $$1);
        }
    }

    private static void e(clm $$0, btn $$1) {
        Optional<btn> $$2 = clo.f($$0);
        btn $$3 = bvj.a((btn)$$0, $$2, $$1);
        if ($$2.isPresent() && $$2.get() == $$3) {
            return;
        }
        clo.c($$0, $$3);
    }

    private static Optional<btn> f(clm $$0) {
        return bvj.a((btn)$$0, ccs.ab);
    }

    public static Optional<btn> e(cln $$0) {
        if ($$0.dT().a(ccs.z)) {
            return $$0.dT().c(ccs.z);
        }
        return Optional.empty();
    }

    public static Optional<cmx> b(clm $$0) {
        if ($$0.dT().a(ccs.l)) {
            return $$0.dT().c(ccs.l);
        }
        return Optional.empty();
    }

    private static void c(cln $$02, btn $$12) {
        clo.d($$02).stream().filter($$0 -> $$0 instanceof cln).forEach($$1 -> clo.d((cln)$$1, $$12));
    }

    private static void d(cln $$0, btn $$1) {
        buq<cln> $$2 = $$0.dT();
        btn $$3 = $$1;
        $$3 = bvj.a((btn)$$0, $$2.c(ccs.z), $$3);
        $$3 = bvj.a((btn)$$0, $$2.c(ccs.o), $$3);
        clo.e($$0, $$3);
    }

    private static boolean l(cln $$0) {
        buq<cln> $$1 = $$0.dT();
        if (!$$1.a(ccs.z)) {
            return true;
        }
        btn $$2 = $$1.c(ccs.z).get();
        bsx<?> $$3 = $$2.am();
        if ($$3 == bsx.Z) {
            return clo.m($$0);
        }
        if (clo.a($$3)) {
            return !$$1.b(ccs.ar, $$2);
        }
        return false;
    }

    private static boolean m(cln $$0) {
        return !clo.n($$0);
    }

    private static boolean n(cln $$0) {
        int $$1 = $$0.dT().c(ccs.as).orElse(0) + 1;
        int $$2 = $$0.dT().c(ccs.at).orElse(0);
        return $$2 > $$1;
    }

    private static void e(cln $$0, btn $$1) {
        $$0.dT().b(ccs.ab);
        $$0.dT().b(ccs.o);
        $$0.dT().b(ccs.m);
        $$0.dT().a(ccs.z, $$1, q.a($$0.dO().z));
        clo.c((clm)$$0);
    }

    protected static void c(clm $$0) {
        $$0.dT().a(ccs.ah, true, d.a($$0.dO().z));
    }

    private static void o(cln $$0) {
        $$0.dT().a(ccs.av, true, 200L);
    }

    private static exc p(cln $$0) {
        exc $$1 = cem.a($$0, 4, 2);
        return $$1 == null ? $$0.dm() : $$1;
    }

    private static boolean q(cln $$0) {
        return $$0.dT().a(ccs.av);
    }

    protected static boolean d(clm $$0) {
        return $$0.dT().c(com.b);
    }

    private static boolean c(btn $$0) {
        return $$0.b(cut.vW);
    }

    private static void d(btn $$0) {
        $$0.dT().a(ccs.ad, true, 119L);
    }

    private static boolean r(cln $$0) {
        return $$0.dT().a(ccs.ad);
    }

    private static boolean b(cuq $$0) {
        return $$0.a(c);
    }

    private static boolean c(cuq $$0) {
        return $$0.a(awn.Y);
    }

    private static boolean s(cln $$0) {
        return $$0.dT().a(ccs.aw);
    }

    private static boolean e(btn $$0) {
        return $$0.dT().a(ccs.au);
    }

    private static boolean f(btn $$0) {
        return !clo.e($$0);
    }

    public static boolean b(btn $$0) {
        return $$0.am() == bsx.by && $$0.b(clo::a);
    }

    private static boolean t(cln $$0) {
        return $$0.dT().a(ccs.ag);
    }

    private static boolean g(btn $$0) {
        return $$0.dT().a(ccs.x);
    }

    private static boolean u(cln $$0) {
        return !$$0.eU().e();
    }

    private static boolean v(cln $$0) {
        return $$0.eU().e() || !clo.a($$0.eU());
    }

    public static boolean a(bsx<?> $$0) {
        return $$0 == bsx.bx || $$0 == bsx.bt;
    }
}

