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
import java.util.Set;
import java.util.function.Predicate;

public class cgz {
    private static final float a = 2.0f;
    private static final float b = 1.0f;
    private static final float c = 1.0f;
    private static final float d = 0.75f;
    private static final bqc e = bqc.a(100, 140);
    private static final int f = 2;
    private static final int g = 4;
    private static final float h = 3.5714288f;
    private static final float i = 1.25f;

    protected static void a(cgy $$0, ayw $$1) {
        $$0.dT().a(ccs.S, Integer.valueOf(e.a($$1)));
    }

    protected static buq<?> a(buq<cgy> $$0) {
        cgz.b($$0);
        cgz.c($$0);
        cgz.d($$0);
        cgz.e($$0);
        cgz.g($$0);
        cgz.f($$0);
        $$0.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$0.b(com.b);
        $$0.f();
        return $$0;
    }

    private static void b(buq<cgy> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<cgy>>)ImmutableList.of(new bvc(2.0f), (Object)new bwn(45, 90), (Object)new bwr(), (Object)new bvn(ccs.P), (Object)new bvn(ccs.S)));
    }

    private static void c(buq<cgy> $$02) {
        $$02.a(com.b, (ImmutableList<Pair<Integer, bvi<cgy>>>)ImmutableList.of((Object)Pair.of((Object)0, bxh.a(bsx.by, 6.0f, bqc.a(30, 60))), (Object)Pair.of((Object)0, (Object)new bvb(bsx.R)), (Object)Pair.of((Object)1, (Object)new bvu($$0 -> Float.valueOf(1.25f))), (Object)Pair.of((Object)2, bxt.a(cgz::b, (E $$0) -> $$0.dT().c(ccs.B))), (Object)Pair.of((Object)3, bye.a(6, 1.0f)), (Object)Pair.of((Object)4, new bxe((Map<ccs<?>, cct>)ImmutableMap.of(ccs.m, (Object)((Object)cct.b)), ImmutableList.of((Object)Pair.of(bwz.a(1.0f), (Object)1), (Object)Pair.of(bxo.a(1.0f, 3), (Object)1), (Object)Pair.of((Object)new bvo(), (Object)3), (Object)Pair.of(byu.a(bsr::aF), (Object)2))))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.T, (Object)((Object)cct.b)), (Object)Pair.of(ccs.X, (Object)((Object)cct.b))));
    }

    private static void d(buq<cgy> $$02) {
        $$02.a(com.t, (ImmutableList<Pair<Integer, bvi<cgy>>>)ImmutableList.of((Object)Pair.of((Object)0, bxh.a(bsx.by, 6.0f, bqc.a(30, 60))), (Object)Pair.of((Object)1, (Object)new bvu($$0 -> Float.valueOf(1.25f))), (Object)Pair.of((Object)2, bxt.a(cgz::b, (E $$0) -> $$0.dT().c(ccs.B))), (Object)Pair.of((Object)3, bye.a(8, 1.5f)), (Object)Pair.of((Object)5, new bvv((Map<ccs<?>, cct>)ImmutableMap.of(ccs.m, (Object)((Object)cct.b)), (Set<ccs<?>>)ImmutableSet.of(), bvv.a.a, bvv.b.b, ImmutableList.of((Object)Pair.of(bwz.c(0.75f), (Object)1), (Object)Pair.of(bwz.a(1.0f, true), (Object)1), (Object)Pair.of(bxo.a(1.0f, 3), (Object)1), (Object)Pair.of(byu.a(bsr::bi), (Object)5))))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.T, (Object)((Object)cct.b)), (Object)Pair.of(ccs.X, (Object)((Object)cct.a))));
    }

    private static void e(buq<cgy> $$02) {
        $$02.a(com.u, (ImmutableList<Pair<Integer, bvi<cgy>>>)ImmutableList.of((Object)Pair.of((Object)0, bxh.a(bsx.by, 6.0f, bqc.a(30, 60))), (Object)Pair.of((Object)1, bxt.a(cgz::b, (E $$0) -> $$0.dT().c(ccs.B))), (Object)Pair.of((Object)2, byf.a(8, 1.0f)), (Object)Pair.of((Object)3, byh.a(dga.tn)), (Object)Pair.of((Object)4, new bxe(ImmutableList.of((Object)Pair.of(bwz.a(1.0f), (Object)2), (Object)Pair.of(bxo.a(1.0f, 3), (Object)1), (Object)Pair.of((Object)new bvo(), (Object)2), (Object)Pair.of(byu.a(bsr::aF), (Object)1))))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.T, (Object)((Object)cct.b)), (Object)Pair.of(ccs.Y, (Object)((Object)cct.a))));
    }

    private static void f(buq<cgy> $$02) {
        $$02.a(com.q, (ImmutableList<Pair<Integer, bvi<cgy>>>)ImmutableList.of((Object)Pair.of((Object)0, (Object)new bwi(e, avp.jR)), (Object)Pair.of((Object)1, new bwj<cgy>(e, 2, 4, 3.5714288f, $$0 -> avp.jQ, awe.bS, 0.5f, cgz::a))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.O, (Object)((Object)cct.b)), (Object)Pair.of(ccs.r, (Object)((Object)cct.b)), (Object)Pair.of(ccs.S, (Object)((Object)cct.b)), (Object)Pair.of(ccs.X, (Object)((Object)cct.b))));
    }

    private static void g(buq<cgy> $$0) {
        $$0.a(com.s, 0, (ImmutableList<bvi<cgy>>)ImmutableList.of(bxw.a(), (Object)new cha(avp.jS, avp.jN)), ccs.o);
    }

    private static <E extends btp> boolean a(E $$0, jd $$1) {
        dcw $$2 = $$0.dO();
        jd $$3 = $$1.e();
        if (!($$2.b_($$1).c() && $$2.b_($$3).c() && $$2.b_($$1.d()).c())) {
            return false;
        }
        dtc $$4 = $$2.a_($$1);
        dtc $$5 = $$2.a_($$3);
        if ($$4.a(awe.bS) || $$5.a(awe.bS)) {
            return true;
        }
        epx $$6 = new epx($$0.dO(), $$0);
        epv $$7 = eqa.a($$6, $$1.k());
        epv $$8 = eqa.a($$6, $$3.k());
        if ($$7 == epv.e || $$4.i() && $$8 == epv.e) {
            return true;
        }
        return bwk.a($$0, $$1);
    }

    private static boolean b(cgy $$0) {
        return !bvj.a($$0);
    }

    public static void a(cgy $$0) {
        $$0.dT().a((List<com>)ImmutableList.of((Object)com.s, (Object)com.u, (Object)com.q, (Object)com.t, (Object)com.b));
    }

    public static Predicate<cuq> a() {
        return $$0 -> $$0.a(awn.al);
    }
}

