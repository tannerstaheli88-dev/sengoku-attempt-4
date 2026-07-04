/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.Set;

public class cla {
    public static final float a = 0.6f;
    public static final float b = 4.0f;
    public static final float c = 8.0f;
    public static final float d = 20.0f;
    static final List<cdz<? extends cdy<? super ckz>>> e = ImmutableList.of(cdz.c, cdz.f, cdz.d, cdz.z);
    static final List<ccs<?>> f = ImmutableList.of(ccs.n, ccs.h, ccs.B, ccs.E, ccs.o, ccs.m, ccs.aU, ccs.aZ, ccs.aV, ccs.aW, ccs.aX, ccs.aY, (Object[])new ccs[]{ccs.ba, ccs.bb, ccs.x, ccs.y, ccs.t});

    protected static buq<?> a(ckz $$0, buq<ckz> $$1) {
        cla.a($$1);
        cla.b($$1);
        cla.b($$0, $$1);
        $$1.a(Set.of(com.a));
        $$1.b(com.k);
        $$1.f();
        return $$1;
    }

    private static void a(buq<ckz> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<ckz>>)ImmutableList.of((Object)new byb(0.8f), (Object)new bwn(45, 90)));
    }

    private static void b(buq<ckz> $$02) {
        $$02.a(com.b, (ImmutableList<Pair<Integer, bvi<ckz>>>)ImmutableList.of((Object)Pair.of((Object)0, bxt.a((E $$0) -> $$0.dT().c(ccs.B))), (Object)Pair.of((Object)1, bxt.a(ckz::gl)), (Object)Pair.of((Object)2, (Object)new a(20, 40)), (Object)Pair.of((Object)3, new bxe(ImmutableList.of((Object)Pair.of((Object)new bvr(20, 100), (Object)1), (Object)Pair.of(bwz.a(0.6f), (Object)2))))));
    }

    private static void b(ckz $$0, buq<ckz> $$12) {
        $$12.a(com.k, (ImmutableList<Pair<Integer, bvi<ckz>>>)ImmutableList.of((Object)Pair.of((Object)0, bxw.a((btn $$1) -> !cdy.c($$0, $$1))), (Object)Pair.of((Object)1, (Object)new cld()), (Object)Pair.of((Object)2, (Object)new clc()), (Object)Pair.of((Object)3, (Object)new cle()), (Object)Pair.of((Object)4, (Object)new clf())), (Set<Pair<ccs<?>, cct>>)ImmutableSet.of((Object)Pair.of(ccs.o, (Object)((Object)cct.a)), (Object)Pair.of(ccs.m, (Object)((Object)cct.b))));
    }

    static void a(ckz $$0) {
        $$0.dT().a((List<com>)ImmutableList.of((Object)com.k, (Object)com.b));
    }

    public static class a
    extends bwr {
        @VisibleForTesting
        public a(int $$0, int $$1) {
            super($$0, $$1);
        }

        @Override
        protected void c(aqu $$0, btp $$1, long $$2) {
            super.c($$0, $$1, $$2);
            $$1.a(avp.cM);
            $$1.b(bua.p);
        }

        @Override
        protected void b(aqu $$0, btp $$1, long $$2) {
            super.b($$0, $$1, $$2);
            $$1.b(bua.a);
            if ($$1.dT().a(ccs.o)) {
                $$1.dT().a(ccs.aV, azs.a, 60L);
            }
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.c(aqu2, (btp)btn2, l2);
        }
    }
}

