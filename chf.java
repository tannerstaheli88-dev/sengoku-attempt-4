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
import java.util.Set;
import java.util.function.Predicate;

public class chf {
    public static final int a = 20;
    public static final int b = 7;
    private static final bqc i = bqc.a(5, 16);
    private static final float j = 1.0f;
    private static final float k = 1.25f;
    private static final float l = 1.25f;
    private static final float m = 2.0f;
    private static final float n = 1.25f;
    private static final bqc o = bqc.a(600, 1200);
    public static final int c = 5;
    public static final int d = 5;
    public static final float e = 3.5714288f;
    private static final bqc p = bqc.a(600, 6000);
    private static final bqc q = bqc.a(100, 300);
    private static final cef r = cef.a().a($$0 -> !$$0.am().equals(bsx.X) && $$0.dO().C_().a($$0.cK()));
    private static final float s = 3.0f;
    public static final int f = 4;
    public static final float g = 2.5f;
    public static final float h = 1.0f;

    protected static void a(che $$0, ayw $$1) {
        $$0.dT().a(ccs.S, Integer.valueOf(o.a($$1)));
        $$0.dT().a(ccs.V, Integer.valueOf(p.a($$1)));
    }

    protected static buq<?> a(buq<che> $$0) {
        chf.b($$0);
        chf.c($$0);
        chf.d($$0);
        chf.e($$0);
        $$0.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$0.b(com.b);
        $$0.f();
        return $$0;
    }

    private static void b(buq<che> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<che>>)ImmutableList.of((Object)new byb(0.8f), new bvc(2.0f), (Object)new bwn(45, 90), (Object)new bwr(), (Object)new bvn(ccs.P), (Object)new bvn(ccs.S), (Object)new bvn(ccs.V)));
    }

    private static void c(buq<che> $$02) {
        $$02.a(com.b, (ImmutableList<Pair<Integer, bvi<che>>>)ImmutableList.of((Object)Pair.of((Object)0, bxh.a(bsx.by, 6.0f, bqc.a(30, 60))), (Object)Pair.of((Object)0, (Object)new bvb(bsx.X)), (Object)Pair.of((Object)1, (Object)new bvu($$0 -> Float.valueOf(1.25f))), (Object)Pair.of((Object)2, bve.a(i, 1.25f)), (Object)Pair.of((Object)3, new bxe(ImmutableList.of((Object)Pair.of(bwz.a(1.0f), (Object)2), (Object)Pair.of(bxo.a(1.0f, 3), (Object)2), (Object)Pair.of((Object)new bvr(30, 60), (Object)1))))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.W, (Object)((Object)cct.b)), (Object)Pair.of(ccs.T, (Object)((Object)cct.b))));
    }

    private static void d(buq<che> $$02) {
        $$02.a(com.q, (ImmutableList<Pair<Integer, bvi<che>>>)ImmutableList.of((Object)Pair.of((Object)0, (Object)new bwi(o, avp.ld)), (Object)Pair.of((Object)1, new bwk<che>(o, 5, 5, 3.5714288f, $$0 -> $$0.gu() ? avp.kY : avp.kO))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.O, (Object)((Object)cct.b)), (Object)Pair.of(ccs.r, (Object)((Object)cct.b)), (Object)Pair.of(ccs.m, (Object)((Object)cct.b)), (Object)Pair.of(ccs.S, (Object)((Object)cct.b))));
    }

    private static void e(buq<che> $$02) {
        $$02.a(com.r, (ImmutableList<Pair<Integer, bvi<che>>>)ImmutableList.of((Object)Pair.of((Object)0, (Object)new bwx($$0 -> $$0.gu() ? q : p, r, 3.0f, $$0 -> $$0.o_() ? 1.0 : 2.5, $$0 -> $$0.gu() ? avp.lb : avp.kR, $$0 -> $$0.gu() ? avp.lc : avp.kS)), (Object)Pair.of((Object)1, new bww<che>($$0 -> $$0.gu() ? q.a() : p.a(), 4, 7, 1.25f, r, 20, $$0 -> $$0.gu() ? avp.la : avp.kQ))), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.O, (Object)((Object)cct.b)), (Object)Pair.of(ccs.r, (Object)((Object)cct.b)), (Object)Pair.of(ccs.V, (Object)((Object)cct.b))));
    }

    public static void a(che $$0) {
        $$0.dT().a((List<com>)ImmutableList.of((Object)com.r, (Object)com.q, (Object)com.b));
    }

    public static Predicate<cuq> a() {
        return $$0 -> $$0.a(awn.ab);
    }
}

