/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Dynamic
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class cmc {
    private static final float d = 0.5f;
    private static final float e = 0.7f;
    private static final float f = 1.2f;
    private static final int g = 18;
    private static final int h = ayo.f(100.0f);
    public static final int a = ayo.f(133.59999f);
    public static final int b = ayo.f(84.0f);
    private static final int i = ayo.f(83.2f);
    public static final int c = 1200;
    private static final int j = 100;
    private static final List<cdz<? extends cdy<? super cmb>>> k = List.of(cdz.d, cdz.x);
    private static final List<ccs<?>> l = List.of(ccs.g, ccs.h, ccs.k, ccs.l, ccs.M, ccs.n, ccs.m, ccs.E, ccs.t, ccs.o, ccs.p, ccs.B, ccs.ay, ccs.az, ccs.aA, ccs.aB, ccs.aC, ccs.aD, ccs.aE, ccs.aF, ccs.aG, ccs.aH, ccs.aI, ccs.aJ, ccs.aK, ccs.aL);
    private static final bvi<cmb> m = byu.a((byu.b<E> $$0) -> $$0.group($$0.a(ccs.aE)).apply((Applicative)$$0, $$1 -> ($$2, $$3, $$4) -> {
        if ($$0.a($$1).isPresent()) {
            $$1.a(azs.a, 1200L);
        }
        return true;
    }));

    public static void a(cmb $$0) {
        $$0.dT().a((List<com>)ImmutableList.of((Object)com.y, (Object)com.z, (Object)com.x, (Object)com.k, (Object)com.w, (Object)com.v, (Object)com.b));
    }

    protected static buq<?> a(cmb $$0, Dynamic<?> $$1) {
        buq.b $$2 = buq.a(l, k);
        buq<cmb> $$3 = $$2.a($$1);
        cmc.a($$3);
        cmc.b($$3);
        cmc.c($$3);
        cmc.d($$3);
        cmc.g($$3);
        cmc.a($$0, $$3);
        cmc.e($$3);
        cmc.f($$3);
        $$3.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$3.b(com.b);
        $$3.f();
        return $$3;
    }

    private static void a(buq<cmb> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<cmb>>)ImmutableList.of((Object)new byb(0.8f), bzf.a(), (Object)new bwn(45, 90), (Object)new bwr()));
    }

    private static void b(buq<cmb> $$0) {
        $$0.a(com.y, 5, (ImmutableList<bvi<cmb>>)ImmutableList.of(new bzb(a)), ccs.aC);
    }

    private static void c(buq<cmb> $$0) {
        $$0.a(com.z, (ImmutableList<Pair<Integer, bvi<cmb>>>)ImmutableList.of((Object)Pair.of((Object)0, (Object)new bzc()), (Object)Pair.of((Object)1, new bza(h))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.ay, (Object)((Object)cct.b)), (Object)Pair.of(ccs.aE, (Object)((Object)cct.b))));
    }

    private static void d(buq<cmb> $$0) {
        $$0.a(com.b, 10, (ImmutableList<bvi<cmb>>)ImmutableList.of(bze.a(cmb::gk), bzi.a(), new bxe((Map<ccs<?>, cct>)ImmutableMap.of(ccs.aB, (Object)((Object)cct.b)), ImmutableList.of((Object)Pair.of(bwz.a(0.5f), (Object)2), (Object)Pair.of((Object)new bvr(30, 60), (Object)1)))));
    }

    private static void e(buq<cmb> $$0) {
        $$0.a(com.w, 5, (ImmutableList<bvi<cmb>>)ImmutableList.of(bze.a(cmb::gk), bwa.a(ccs.az, 2, 0.7f)), ccs.az);
    }

    private static void f(buq<cmb> $$0) {
        $$0.a(com.v, 5, (ImmutableList<bvi<cmb>>)ImmutableList.of(bze.a(cmb::gk), new bzg(i)), ccs.aB);
    }

    private static void g(buq<cmb> $$0) {
        $$0.a(com.x, 10, (ImmutableList<bvi<cmb>>)ImmutableList.of((Object)new bzd()), ccs.ay);
    }

    private static void a(cmb $$0, buq<cmb> $$12) {
        $$12.a(com.k, 10, (ImmutableList<bvi<cmb>>)ImmutableList.of(m, bxw.a($$1 -> !$$0.x().d() || !$$0.c((bsr)$$1), cmc::b, false), bxg.a((btn $$1) -> cmc.a($$0, $$1), (float)$$0.g(buw.m)), bxm.a(1.2f), (Object)new bzh(), bwo.a(18)), ccs.o);
    }

    private static boolean a(cmb $$0, btn $$12) {
        return $$0.dT().c(ccs.o).filter($$1 -> $$1 == $$12).isPresent();
    }

    private static void b(cmb $$0, btn $$1) {
        if (!$$0.c((bsr)$$1)) {
            $$0.d((bsr)$$1);
        }
        cmc.a((btn)$$0);
    }

    public static void a(btn $$0) {
        if ($$0.dT().a(ccs.aE)) {
            $$0.dT().a(ccs.aE, azs.a, 1200L);
        }
    }

    public static void a(cmb $$0, jd $$1) {
        if (!$$0.dO().C_().a($$1) || $$0.gk().isPresent() || $$0.dT().c(ccs.o).isPresent()) {
            return;
        }
        cmc.a((btn)$$0);
        $$0.dT().a(ccs.aG, azs.a, 100L);
        $$0.dT().a(ccs.n, new bvk($$1), 100L);
        $$0.dT().a(ccs.az, $$1, 100L);
        $$0.dT().b(ccs.m);
    }
}

