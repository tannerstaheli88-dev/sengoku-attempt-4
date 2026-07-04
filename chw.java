/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import org.slf4j.Logger;

public class chw {
    private static final Logger c = LogUtils.getLogger();
    private static final int d = 6;
    static final List<cdz<? extends cdy<? super chv>>> a = ImmutableList.of(cdz.c, cdz.f, cdz.d, cdz.y);
    static final List<ccs<?>> b = ImmutableList.of(ccs.n, ccs.m, ccs.E, ccs.t, ccs.Z, ccs.aR, ccs.aS, ccs.aT, ccs.aG, ccs.aQ, ccs.h, ccs.r, (Object[])new ccs[]{ccs.O, ccs.P, ccs.R});
    private static final int e = 9600;
    private static final float f = 1.0f;
    private static final float g = 2.0f;
    private static final float h = 1.25f;
    private static final float i = 1.25f;

    public static Predicate<cuq> a() {
        return $$0 -> $$0.a(awn.X);
    }

    protected static buq<?> a(buq<chv> $$0) {
        chw.b($$0);
        chw.e($$0);
        chw.c($$0);
        chw.d($$0);
        $$0.a(Set.of(com.a));
        $$0.b(com.b);
        $$0.f();
        return $$0;
    }

    static chv b(chv $$0) {
        $$0.dT().b(ccs.aS);
        $$0.dT().b(ccs.aR);
        return $$0.a(chv.a.a);
    }

    private static void b(buq<chv> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<chv>>)ImmutableList.of((Object)new byb(0.8f), (Object)new bvc<chv>(2.0f){

            protected void a(aqu $$0, chv $$1, long $$2) {
                chw.b($$1);
                super.b($$0, $$1, $$2);
            }

            @Override
            protected /* synthetic */ void b(aqu aqu2, btw btw2, long l2) {
                this.a(aqu2, (chv)btw2, l2);
            }

            @Override
            protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
                this.a(aqu2, (chv)btn2, l2);
            }
        }, (Object)new bwr(500, 700), (Object)new bvn(ccs.P)));
    }

    private static void c(buq<chv> $$0) {
        $$0.a(com.v, (ImmutableList<Pair<Integer, bvi<chv>>>)ImmutableList.of((Object)Pair.of((Object)0, (Object)new e())), Set.of(Pair.of(ccs.Z, (Object)((Object)cct.b)), Pair.of(ccs.aR, (Object)((Object)cct.a)), Pair.of(ccs.m, (Object)((Object)cct.a))));
    }

    private static void d(buq<chv> $$0) {
        $$0.a(com.z, (ImmutableList<Pair<Integer, bvi<chv>>>)ImmutableList.of((Object)Pair.of((Object)0, (Object)new a(160, 180)), (Object)Pair.of((Object)0, (Object)new c(40))), Set.of(Pair.of(ccs.Z, (Object)((Object)cct.b)), Pair.of(ccs.m, (Object)((Object)cct.b)), Pair.of(ccs.aS, (Object)((Object)cct.a))));
    }

    private static void e(buq<chv> $$02) {
        $$02.a(com.b, (ImmutableList<Pair<Integer, bvi<chv>>>)ImmutableList.of((Object)Pair.of((Object)0, (Object)new bvb(bsx.aR){

            @Override
            protected void a(aqu $$0, cfe $$1, long $$2) {
                chw.b((chv)$$1);
                super.a($$0, $$1, $$2);
            }

            @Override
            protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
                this.a(aqu2, (cfe)btn2, l2);
            }
        }), (Object)Pair.of((Object)1, (Object)new bvu($$0 -> Float.valueOf(1.25f), $$0 -> $$0.o_() ? 2.5 : 3.5){

            @Override
            protected void b(aqu $$0, btw $$1, long $$2) {
                chw.b((chv)$$1);
                super.b($$0, $$1, $$2);
            }

            @Override
            protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
                this.b(aqu2, (btw)btn2, l2);
            }
        }), (Object)Pair.of((Object)2, (Object)new bwn(45, 90)), (Object)Pair.of((Object)3, (Object)new b(40, 100)), (Object)Pair.of((Object)4, new bxe(ImmutableList.of((Object)Pair.of(bxo.a(1.0f, 3), (Object)2), (Object)Pair.of((Object)new d(40, 80), (Object)1), (Object)Pair.of((Object)new f(40, 80), (Object)1), (Object)Pair.of(bxg.a(bsx.by, 6.0f), (Object)1), (Object)Pair.of(bwz.a(1.0f), (Object)1), (Object)Pair.of((Object)new bvr(5, 20), (Object)2))))), Set.of(Pair.of(ccs.aS, (Object)((Object)cct.b))));
    }

    static void a(chv $$0) {
        $$0.dT().a((List<com>)ImmutableList.of((Object)com.z, (Object)com.v, (Object)com.b));
    }

    static class e
    extends bvh<chv> {
        e() {
            super(Map.of(ccs.m, cct.a, ccs.Z, cct.b, ccs.aR, cct.a), 600);
        }

        @Override
        protected boolean a(aqu $$0, chv $$1) {
            return $$1.gk();
        }

        @Override
        protected boolean a(aqu $$0, chv $$1, long $$2) {
            if (!$$1.gk()) {
                $$1.a(chv.a.a);
                return false;
            }
            Optional<jd> $$3 = $$1.dT().c(ccs.m).map(ccv::a).map(bwv::b);
            Optional<jd> $$4 = $$1.dT().c(ccs.aR);
            if ($$3.isEmpty() || $$4.isEmpty()) {
                return false;
            }
            return $$4.get().equals($$3.get());
        }

        @Override
        protected void b(aqu $$0, chv $$1, long $$2) {
            $$1.a(chv.a.e);
        }

        @Override
        protected void c(aqu $$0, chv $$1, long $$2) {
            if ($$1.gn() && $$1.gk()) {
                $$1.dT().a(ccs.aS, true);
            }
            $$1.dT().b(ccs.m);
            $$1.dT().b(ccs.aR);
        }

        @Override
        protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
            this.c(aqu2, (chv)btn2, l2);
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.b(aqu2, (chv)btn2, l2);
        }
    }

    static class a
    extends bvh<chv> {
        a(int $$0, int $$1) {
            super(Map.of(ccs.Z, cct.b, ccs.m, cct.b, ccs.aS, cct.a, ccs.aG, cct.b), $$0, $$1);
        }

        @Override
        protected boolean a(aqu $$0, chv $$1) {
            return $$1.gk();
        }

        @Override
        protected boolean a(aqu $$0, chv $$1, long $$2) {
            return $$1.dT().c(ccs.aS).isPresent() && $$1.gn() && !$$1.gs();
        }

        @Override
        protected void b(aqu $$0, chv $$1, long $$2) {
            $$1.a(chv.a.f);
        }

        @Override
        protected void c(aqu $$0, chv $$1, long $$2) {
            boolean $$3 = this.a($$2);
            if ($$3) {
                $$1.dT().a(ccs.aG, azs.a, 9600L);
            } else {
                chw.b($$1);
            }
        }

        @Override
        protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
            this.c(aqu2, (chv)btn2, l2);
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.b(aqu2, (chv)btn2, l2);
        }
    }

    static class c
    extends bvh<chv> {
        c(int $$0) {
            super(Map.of(ccs.Z, cct.b, ccs.m, cct.b, ccs.aS, cct.a, ccs.aG, cct.a), $$0, $$0);
        }

        @Override
        protected boolean a(aqu $$0, chv $$1) {
            return true;
        }

        @Override
        protected boolean a(aqu $$0, chv $$1, long $$2) {
            return $$1.dT().c(ccs.aS).isPresent();
        }

        @Override
        protected void b(aqu $$0, chv $$1, long $$2) {
            $$1.a(chv.a.g);
        }

        @Override
        protected void c(aqu $$0, chv $$1, long $$2) {
            boolean $$3 = this.a($$2);
            $$1.a(chv.a.a).x($$3);
            $$1.dT().b(ccs.aS);
            $$1.dT().a(ccs.aT, true);
        }

        @Override
        protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
            this.c(aqu2, (chv)btn2, l2);
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.b(aqu2, (chv)btn2, l2);
        }
    }

    static class b
    extends bvh<chv> {
        b(int $$0, int $$1) {
            super(Map.of(ccs.aT, cct.a), $$0, $$1);
        }

        @Override
        protected boolean a(aqu $$0, chv $$1, long $$2) {
            return true;
        }

        @Override
        protected void b(aqu $$0, chv $$1, long $$2) {
            $$1.a(chv.a.b);
        }

        @Override
        protected void c(aqu $$0, chv $$1, long $$2) {
            $$1.a(chv.a.a);
            $$1.dT().b(ccs.aT);
        }

        @Override
        protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
            this.c(aqu2, (chv)btn2, l2);
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.b(aqu2, (chv)btn2, l2);
        }
    }

    static class d
    extends bvh<chv> {
        d(int $$0, int $$1) {
            super(Map.of(ccs.Z, cct.b, ccs.aS, cct.b, ccs.aR, cct.b, ccs.aT, cct.b, ccs.r, cct.b), $$0, $$1);
        }

        @Override
        protected boolean a(aqu $$0, chv $$1) {
            return !$$1.x();
        }

        @Override
        protected boolean a(aqu $$0, chv $$1, long $$2) {
            return true;
        }

        @Override
        protected void b(aqu $$0, chv $$1, long $$2) {
            $$1.a(chv.a.c);
        }

        @Override
        protected void c(aqu $$0, chv $$1, long $$2) {
            $$1.a(chv.a.a);
        }

        @Override
        protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
            this.c(aqu2, (chv)btn2, l2);
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.b(aqu2, (chv)btn2, l2);
        }
    }

    static class f
    extends bvh<chv> {
        f(int $$0, int $$1) {
            super(Map.of(ccs.m, cct.b, ccs.aR, cct.b, ccs.aG, cct.b), $$0, $$1);
        }

        @Override
        protected boolean a(aqu $$0, chv $$1) {
            return !$$1.o_() && $$1.gk();
        }

        @Override
        protected boolean a(aqu $$0, chv $$1, long $$2) {
            return $$1.gk();
        }

        @Override
        protected void b(aqu $$0, chv $$1, long $$2) {
            $$1.a(chv.a.d);
        }

        @Override
        protected void c(aqu $$0, chv $$12, long $$2) {
            boolean $$3 = this.a($$2);
            $$12.a(chv.a.a);
            if ($$3) {
                $$12.gm().ifPresent($$1 -> {
                    $$12.dT().a(ccs.aR, $$1);
                    $$12.dT().a(ccs.m, new ccv((jd)$$1, 1.25f, 0));
                });
            }
        }

        @Override
        protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
            this.c(aqu2, (chv)btn2, l2);
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.b(aqu2, (chv)btn2, l2);
        }
    }
}

