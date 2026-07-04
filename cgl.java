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
import java.util.UUID;
import java.util.function.Predicate;

public class cgl {
    private static final float a = 1.0f;
    private static final float b = 2.25f;
    private static final float c = 1.75f;
    private static final float d = 2.5f;
    private static final int e = 4;
    private static final int f = 16;
    private static final int g = 6;
    private static final int h = 30;
    private static final int i = 60;
    private static final int j = 600;
    private static final int k = 32;
    private static final int l = 20;

    protected static buq<?> a(buq<cgk> $$0) {
        cgl.b($$0);
        cgl.c($$0);
        $$0.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$0.b(com.b);
        $$0.f();
        return $$0;
    }

    private static void b(buq<cgk> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<cgk>>)ImmutableList.of((Object)new byb(0.8f), new bvc(2.5f), (Object)new bwn(45, 90), (Object)new bwr(), (Object)new bvn(ccs.aO), (Object)new bvn(ccs.aP)));
    }

    private static void c(buq<cgk> $$02) {
        $$02.a(com.b, (ImmutableList<Pair<Integer, bvi<cgk>>>)ImmutableList.of((Object)Pair.of((Object)0, bwb.a($$0 -> true, 1.75f, true, 32)), (Object)Pair.of((Object)1, new bvx(cgl::b, 2.25f, 20)), (Object)Pair.of((Object)2, bxv.a(cgl::b, Predicate.not(cgl::c), 4, 16, 2.25f)), (Object)Pair.of((Object)3, bxh.a(6.0f, bqc.a(30, 60))), (Object)Pair.of((Object)4, new bxe(ImmutableList.of((Object)Pair.of(bwz.b(1.0f), (Object)2), (Object)Pair.of(bxo.a(1.0f, 3), (Object)2), (Object)Pair.of((Object)new bvr(30, 60), (Object)1))))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of());
    }

    public static void a(cgk $$0) {
        $$0.dT().a((List<com>)ImmutableList.of((Object)com.b));
    }

    public static void a(btn $$0, jd $$1) {
        buq<?> $$2 = $$0.dT();
        jl $$3 = jl.a($$0.dO().af(), $$1);
        Optional<jl> $$4 = $$2.c(ccs.aN);
        if ($$4.isEmpty()) {
            $$2.a(ccs.aN, $$3);
            $$2.a(ccs.aO, Integer.valueOf(600));
        } else if ($$4.get().equals($$3)) {
            $$2.a(ccs.aO, Integer.valueOf(600));
        }
    }

    private static Optional<bwv> b(btn $$0) {
        buq<?> $$1 = $$0.dT();
        Optional<jl> $$2 = $$1.c(ccs.aN);
        if ($$2.isPresent()) {
            jl $$3 = $$2.get();
            if (cgl.a($$0, $$1, $$3)) {
                return Optional.of(new bvk($$3.b().d()));
            }
            $$1.b(ccs.aN);
        }
        return cgl.d($$0);
    }

    private static boolean c(btn $$0) {
        buq<cjh> $$1 = $$0.dT();
        return $$1.a(ccs.L);
    }

    private static boolean a(btn $$0, buq<?> $$1, jl $$2) {
        Optional<Integer> $$3 = $$1.c(ccs.aO);
        dcw $$4 = $$0.dO();
        return $$4.af() == $$2.a() && $$4.a_($$2.b()).a(dga.aY) && $$3.isPresent();
    }

    private static Optional<bwv> d(btn $$02) {
        return cgl.a($$02).map($$0 -> new bvs((bsr)$$0, true));
    }

    public static Optional<aqv> a(btn $$0) {
        dcw $$1 = $$0.dO();
        if (!$$1.x_() && $$1 instanceof aqu) {
            aqu $$2 = (aqu)$$1;
            Optional<UUID> $$3 = $$0.dT().c(ccs.aM);
            if ($$3.isPresent()) {
                bsr $$4 = $$2.a($$3.get());
                if ($$4 instanceof aqv) {
                    aqv $$5 = (aqv)$$4;
                    if (($$5.e.d() || $$5.e.e()) && $$5.a((bsr)$$0, 64.0)) {
                        return Optional.of($$5);
                    }
                }
                return Optional.empty();
            }
        }
        return Optional.empty();
    }
}

