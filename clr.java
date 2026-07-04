/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class clr {
    private static final int a = 600;
    private static final int b = 20;
    private static final double c = 0.0125;
    private static final int d = 8;
    private static final int e = 8;
    private static final double f = 12.0;
    private static final float g = 0.6f;
    private static final int h = 2;
    private static final int i = 100;
    private static final int j = 5;

    protected static buq<?> a(clq $$0, buq<clq> $$1) {
        clr.b($$0, $$1);
        clr.c($$0, $$1);
        clr.d($$0, $$1);
        $$1.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$1.b(com.b);
        $$1.f();
        return $$1;
    }

    protected static void a(clq $$0) {
        jl $$1 = jl.a($$0.dO().af(), $$0.do());
        $$0.dT().a(ccs.b, $$1);
    }

    private static void b(clq $$0, buq<clq> $$1) {
        $$1.a(com.a, 0, (ImmutableList<bvi<clq>>)ImmutableList.of((Object)new bwn(45, 90), (Object)new bwr(), bwf.a(), bxx.a()));
    }

    private static void c(clq $$0, buq<clq> $$1) {
        $$1.a(com.b, 10, (ImmutableList<bvi<clq>>)ImmutableList.of(bxt.a(clr::a), clr.a(), clr.b(), bxj.a(bsx.by, 4)));
    }

    private static void d(clq $$0, buq<clq> $$12) {
        $$12.a(com.k, 10, (ImmutableList<bvi<clq>>)ImmutableList.of(bxw.a((btn $$1) -> !clr.a((clm)$$0, $$1)), bxm.a(1.0f), bwo.a(20)), ccs.o);
    }

    private static bxe<clq> a() {
        return new bxe<clq>((List<Pair<bvi<clq>, Integer>>)ImmutableList.of((Object)Pair.of(bxg.a(bsx.by, 8.0f), (Object)1), (Object)Pair.of(bxg.a(bsx.aA, 8.0f), (Object)1), (Object)Pair.of(bxg.a(bsx.aB, 8.0f), (Object)1), (Object)Pair.of(bxg.a(8.0f), (Object)1), (Object)Pair.of((Object)new bvr(30, 60), (Object)1)));
    }

    private static bxe<clq> b() {
        return new bxe<clq>((List<Pair<bvi<clq>, Integer>>)ImmutableList.of((Object)Pair.of(bwz.a(0.6f), (Object)2), (Object)Pair.of(bwe.a(bsx.aA, 8, ccs.q, 0.6f, 2), (Object)2), (Object)Pair.of(bwe.a(bsx.aB, 8, ccs.q, 0.6f, 2), (Object)2), (Object)Pair.of(bxz.a(ccs.b, 0.6f, 2, 100), (Object)2), (Object)Pair.of(bxy.a(ccs.b, 0.6f, 5), (Object)2), (Object)Pair.of((Object)new bvr(30, 60), (Object)1)));
    }

    protected static void b(clq $$0) {
        buq<clq> $$1 = $$0.dT();
        com $$2 = $$1.g().orElse(null);
        $$1.a((List<com>)ImmutableList.of((Object)com.k, (Object)com.b));
        com $$3 = $$1.g().orElse(null);
        if ($$2 != $$3) {
            clr.d($$0);
        }
        $$0.w($$1.a(ccs.o));
    }

    private static boolean a(clm $$0, btn $$12) {
        return clr.a($$0).filter($$1 -> $$1 == $$12).isPresent();
    }

    private static Optional<? extends btn> a(clm $$0) {
        Optional<btn> $$1 = bvj.a((btn)$$0, ccs.ab);
        if ($$1.isPresent() && cdy.d($$0, $$1.get())) {
            return $$1;
        }
        Optional<? extends btn> $$2 = clr.a($$0, ccs.l);
        if ($$2.isPresent()) {
            return $$2;
        }
        return $$0.dT().c(ccs.M);
    }

    private static Optional<? extends btn> a(clm $$0, ccs<? extends btn> $$12) {
        return $$0.dT().c($$12).filter($$1 -> $$1.a((bsr)$$0, 12.0));
    }

    protected static void a(clq $$0, btn $$1) {
        if ($$1 instanceof clm) {
            return;
        }
        clo.a((clm)$$0, $$1);
    }

    protected static void b(clq $$0, btn $$1) {
        $$0.dT().b(ccs.E);
        $$0.dT().a(ccs.ab, $$1.cz(), 600L);
    }

    protected static void c(clq $$0) {
        if ((double)$$0.dO().z.i() < 0.0125) {
            clr.d($$0);
        }
    }

    private static void d(clq $$0) {
        $$0.dT().g().ifPresent($$1 -> {
            if ($$1 == com.k) {
                $$0.gr();
            }
        });
    }
}

