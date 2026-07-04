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

public class cgw {
    private static final float a = 4.0f;
    private static final float b = 2.0f;
    private static final float c = 2.5f;
    private static final float d = 2.5f;
    private static final float e = 1.0f;
    private static final bqc f = bqc.a(5, 16);
    private static final ImmutableList<cdz<? extends cdy<? super cgv>>> g = ImmutableList.of(cdz.c, cdz.f, cdz.t, cdz.o);
    private static final ImmutableList<ccs<?>> h = ImmutableList.of(ccs.Z, ccs.x, ccs.y, ccs.m, ccs.n, ccs.E, ccs.t, ccs.h, ccs.O, ccs.P, ccs.Q, ccs.R, (Object[])new ccs[]{ccs.r, ccs.K});

    protected static void a(cgv $$0, ayw $$1) {
    }

    public static buq.b<cgv> a() {
        return buq.a(h, g);
    }

    protected static buq<?> a(buq<cgv> $$0) {
        cgw.b($$0);
        cgw.c($$0);
        $$0.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$0.b(com.b);
        $$0.f();
        return $$0;
    }

    private static void b(buq<cgv> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<cgv>>)ImmutableList.of((Object)new byb(0.8f), (Object)new a(4.0f), (Object)new bwn(45, 90), (Object)new bwr(), (Object)new bvn(ccs.P), (Object)new bvn(ccs.Q)));
    }

    private static void c(buq<cgv> $$02) {
        $$02.a(com.b, (ImmutableList<Pair<Integer, bvi<cgv>>>)ImmutableList.of((Object)Pair.of((Object)0, bxh.a(bsx.by, 6.0f, bqc.a(30, 60))), (Object)Pair.of((Object)1, (Object)new bvb(bsx.o)), (Object)Pair.of((Object)2, new bxe(ImmutableList.of((Object)Pair.of((Object)new bvu($$0 -> Float.valueOf(2.5f), $$0 -> $$0.o_() ? 2.5 : 3.5), (Object)1), (Object)Pair.of(byu.a(Predicate.not(cgv::t), bve.a(f, 2.5f)), (Object)1)))), (Object)Pair.of((Object)3, (Object)new bwy(bqc.a(150, 250), 30.0f, 0.0f, 0.0f)), (Object)Pair.of((Object)4, new bxe((Map<ccs<?>, cct>)ImmutableMap.of(ccs.m, (Object)((Object)cct.b)), ImmutableList.of((Object)Pair.of(byu.a(Predicate.not(cgv::t), bwz.a(2.0f)), (Object)1), (Object)Pair.of(byu.a(Predicate.not(cgv::t), bxo.a(2.0f, 3)), (Object)1), (Object)Pair.of((Object)new b(20), (Object)1), (Object)Pair.of((Object)new bvr(30, 60), (Object)1))))));
    }

    public static void a(cgv $$0) {
        $$0.dT().a((List<com>)ImmutableList.of((Object)com.b));
    }

    public static Predicate<cuq> b() {
        return $$0 -> $$0.a(awn.ah);
    }

    public static class a
    extends bvc<cgv> {
        public a(float $$0) {
            super($$0);
        }

        protected void a(aqu $$0, cgv $$1, long $$2) {
            $$1.gx();
            super.b($$0, $$1, $$2);
        }

        @Override
        protected /* synthetic */ void b(aqu aqu2, btw btw2, long l2) {
            this.a(aqu2, (cgv)btw2, l2);
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.a(aqu2, (cgv)btn2, l2);
        }
    }

    public static class b
    extends bvh<cgv> {
        private final int c;

        public b(int $$0) {
            super((Map<ccs<?>, cct>)ImmutableMap.of());
            this.c = $$0 * 20;
        }

        @Override
        protected boolean a(aqu $$0, cgv $$1) {
            return !$$1.bf() && $$1.gy() >= (long)this.c && !$$1.N_() && $$1.aF() && !$$1.cR() && $$1.gk();
        }

        protected void a(aqu $$0, cgv $$1, long $$2) {
            if ($$1.gn()) {
                $$1.gw();
            } else if (!$$1.gh()) {
                $$1.gv();
            }
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.a(aqu2, (cgv)btn2, l2);
        }
    }
}

