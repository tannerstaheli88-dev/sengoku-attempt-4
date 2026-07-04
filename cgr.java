/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public class cgr {
    private static final bqc a = bqc.a(5, 16);
    private static final float b = 0.2f;
    private static final float c = 0.15f;
    private static final float d = 0.5f;
    private static final float e = 0.6f;
    private static final float f = 0.6f;

    protected static buq<?> a(buq<cgq> $$0) {
        cgr.d($$0);
        cgr.e($$0);
        cgr.c($$0);
        cgr.b($$0);
        $$0.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$0.b(com.b);
        $$0.f();
        return $$0;
    }

    private static void b(buq<cgq> $$0) {
        $$0.a(com.p, (ImmutableList<Pair<Integer, bvi<cgq>>>)ImmutableList.of((Object)Pair.of((Object)0, (Object)new cgs()), (Object)Pair.of((Object)1, bvt.a(bvj::a, ccs.N))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.N, (Object)((Object)cct.a))), (Set<ccs<?>>)ImmutableSet.of(ccs.N));
    }

    private static void c(buq<cgq> $$0) {
        $$0.a(com.k, 0, (ImmutableList<bvi<cgq>>)ImmutableList.of(bxw.a(cgq::a), bxm.a(cgr::b), bwo.a(20), bvt.a(bvj::a, ccs.o)), ccs.o);
    }

    private static void d(buq<cgq> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<cgq>>)ImmutableList.of((Object)new bwn(45, 90), (Object)new bwr(), cgt.a(), (Object)new bvn(ccs.P)));
    }

    private static void e(buq<cgq> $$0) {
        $$0.a(com.b, (ImmutableList<Pair<Integer, bvi<cgq>>>)ImmutableList.of((Object)Pair.of((Object)0, bxh.a(bsx.by, 6.0f, bqc.a(30, 60))), (Object)Pair.of((Object)1, (Object)new bvb(bsx.f, 0.2f, 2)), (Object)Pair.of((Object)2, new bxe(ImmutableList.of((Object)Pair.of((Object)new bvu(cgr::d), (Object)1), (Object)Pair.of(bve.a(a, cgr::c), (Object)1)))), (Object)Pair.of((Object)3, bxt.a(cgr::b)), (Object)Pair.of((Object)3, byg.a(6, 0.15f)), (Object)Pair.of((Object)4, new bvv((Map<ccs<?>, cct>)ImmutableMap.of(ccs.m, (Object)((Object)cct.b)), (Set<ccs<?>>)ImmutableSet.of(), bvv.a.a, bvv.b.b, ImmutableList.of((Object)Pair.of(bwz.c(0.5f), (Object)2), (Object)Pair.of(bwz.a(0.15f, false), (Object)2), (Object)Pair.of(bxo.a(cgr::a, cgr::d, 3), (Object)3), (Object)Pair.of(byu.a(bsr::bi), (Object)5), (Object)Pair.of(byu.a(bsr::aF), (Object)5))))));
    }

    private static boolean a(btn $$0) {
        dcw $$1 = $$0.dO();
        Optional<bwv> $$2 = $$0.dT().c(ccs.n);
        if ($$2.isPresent()) {
            jd $$3 = $$2.get().b();
            return $$1.z($$3) == $$0.bi();
        }
        return false;
    }

    public static void a(cgq $$0) {
        buq<cgq> $$1 = $$0.dT();
        com $$2 = $$1.g().orElse(null);
        if ($$2 != com.p) {
            $$1.a((List<com>)ImmutableList.of((Object)com.p, (Object)com.k, (Object)com.b));
            if ($$2 == com.k && $$1.g().orElse(null) != com.k) {
                $$1.a(ccs.U, true, 2400L);
            }
        }
    }

    private static float b(btn $$0) {
        return $$0.bi() ? 0.6f : 0.15f;
    }

    private static float c(btn $$0) {
        return $$0.bi() ? 0.6f : 0.15f;
    }

    private static float d(btn $$0) {
        return $$0.bi() ? 0.5f : 0.15f;
    }

    private static Optional<? extends btn> b(cgq $$0) {
        if (bvj.a($$0)) {
            return Optional.empty();
        }
        return $$0.dT().c(ccs.B);
    }

    public static Predicate<cuq> a() {
        return $$0 -> $$0.a(awn.ay);
    }
}

