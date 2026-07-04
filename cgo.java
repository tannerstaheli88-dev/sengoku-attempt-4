/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

public class cgo {
    private static final float a = 2.0f;
    private static final float b = 1.0f;
    private static final float c = 1.25f;
    private static final float d = 1.25f;
    private static final float e = 1.0f;
    private static final double f = 2.0;
    private static final double g = 1.0;
    private static final bqc h = bqc.a(5, 16);
    private static final ImmutableList<cdz<? extends cdy<? super cgn>>> i = ImmutableList.of(cdz.c, cdz.f, cdz.u, cdz.o, cdz.k);
    private static final ImmutableList<ccs<?>> j = ImmutableList.of(ccs.Z, ccs.x, ccs.y, ccs.m, ccs.n, ccs.E, ccs.t, ccs.h, ccs.O, ccs.P, ccs.Q, ccs.R, (Object[])new ccs[]{ccs.r, ccs.K, ccs.G});
    private static final bws<cgn> k = byu.a((byu.b<E> $$0) -> $$0.group($$0.c(ccs.G)).apply((Applicative)$$0, $$02 -> ($$0, $$1, $$2) -> {
        if ($$1.t()) {
            $$1.gn();
            return true;
        }
        return false;
    }));

    public static buq.b<cgn> a() {
        return buq.a(j, i);
    }

    protected static buq<?> a(buq<cgn> $$0) {
        cgo.b($$0);
        cgo.c($$0);
        cgo.d($$0);
        $$0.a(Set.of(com.a));
        $$0.b(com.b);
        $$0.f();
        return $$0;
    }

    private static void b(buq<cgn> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<cgn>>)ImmutableList.of((Object)new byb(0.8f), (Object)new b(2.0f), (Object)new bwn(45, 90), (Object)new bwr(){

            @Override
            protected boolean a(aqu $$0, btp $$1) {
                cgn $$2;
                if ($$1 instanceof cgn && ($$2 = (cgn)$$1).t()) {
                    return false;
                }
                return super.a($$0, $$1);
            }
        }, (Object)new bvn(ccs.P), (Object)new bvn(ccs.Q), k));
    }

    private static void c(buq<cgn> $$02) {
        $$02.a(com.b, (ImmutableList<Pair<Integer, bvi<cgn>>>)ImmutableList.of((Object)Pair.of((Object)0, bxh.a(bsx.by, 6.0f, bqc.a(30, 60))), (Object)Pair.of((Object)1, (Object)new bvb(bsx.c, 1.0f, 1)), (Object)Pair.of((Object)2, new bxe(ImmutableList.of((Object)Pair.of((Object)new bvu($$0 -> Float.valueOf(1.25f), $$0 -> $$0.o_() ? 1.0 : 2.0), (Object)1), (Object)Pair.of(bve.a(h, 1.25f), (Object)1)))), (Object)Pair.of((Object)3, (Object)new bwy(bqc.a(150, 250), 30.0f, 0.0f, 0.0f)), (Object)Pair.of((Object)4, new bxe((Map<ccs<?>, cct>)ImmutableMap.of(ccs.m, (Object)((Object)cct.b)), ImmutableList.of((Object)Pair.of(bwz.a(1.0f), (Object)1), (Object)Pair.of(bxo.a(1.0f, 3), (Object)1), (Object)Pair.of((Object)new bvr(30, 60), (Object)1))))));
    }

    private static void d(buq<cgn> $$0) {
        $$0.a(com.g, (ImmutableList<Pair<Integer, bvi<cgn>>>)ImmutableList.of((Object)Pair.of((Object)0, (Object)new a())), Set.of(Pair.of(ccs.G, (Object)((Object)cct.a)), Pair.of(ccs.Z, (Object)((Object)cct.b))));
    }

    public static void a(cgn $$0) {
        $$0.dT().a((List<com>)ImmutableList.of((Object)com.g, (Object)com.b));
    }

    public static Predicate<cuq> b() {
        return $$0 -> $$0.a(awn.ai);
    }

    public static class b
    extends bvc<cgn> {
        public b(float $$02) {
            super($$02, $$0 -> awg.G);
        }

        protected void a(aqu $$0, cgn $$1, long $$2) {
            $$1.gn();
            super.b($$0, $$1, $$2);
        }

        @Override
        protected /* synthetic */ void b(aqu aqu2, btw btw2, long l2) {
            this.a(aqu2, (cgn)btw2, l2);
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.a(aqu2, (cgn)btn2, l2);
        }
    }

    public static class a
    extends bvh<cgn> {
        static final int c = 5 * azp.e * 20;
        static final int d = 5;
        static final int e = 75;
        int f = 0;
        boolean g;

        public a() {
            super(Map.of(), c);
        }

        protected void a(aqu $$0, cgn $$1, long $$2) {
            boolean $$5;
            super.c($$0, $$1, $$2);
            if (this.f > 0) {
                --this.f;
            }
            if ($$1.gk()) {
                $$1.a(cgn.a.c);
                if ($$1.aF()) {
                    $$1.a(avp.aj);
                }
                return;
            }
            cgn.a $$3 = $$1.gl();
            long $$4 = $$1.dT().e(ccs.G);
            boolean bl2 = $$5 = $$4 > 75L;
            if ($$5 != this.g) {
                this.f = this.a($$1);
            }
            this.g = $$5;
            if ($$3 == cgn.a.c) {
                if (this.f == 0 && $$1.aF() && $$5) {
                    $$0.a((bsr)$$1, (byte)64);
                    this.f = this.a($$1);
                }
                if ($$4 < (long)cgn.a.d.b()) {
                    $$1.a(avp.an);
                    $$1.a(cgn.a.d);
                }
            } else if ($$3 == cgn.a.d && $$4 > (long)cgn.a.d.b()) {
                $$1.a(cgn.a.c);
            }
        }

        private int a(cgn $$0) {
            return cgn.a.c.b() + $$0.dR().a(100, 400);
        }

        @Override
        protected boolean a(aqu $$0, cgn $$1) {
            return $$1.aF();
        }

        protected boolean b(aqu $$0, cgn $$1, long $$2) {
            return $$1.gl().a();
        }

        @Override
        protected void c(aqu $$0, cgn $$1, long $$2) {
            $$1.gm();
        }

        @Override
        protected void d(aqu $$0, cgn $$1, long $$2) {
            if (!$$1.gu()) {
                $$1.gn();
            }
        }

        @Override
        protected /* synthetic */ boolean a(aqu aqu2, btn btn2, long l2) {
            return this.b(aqu2, (cgn)btn2, l2);
        }

        @Override
        protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
            this.d(aqu2, (cgn)btn2, l2);
        }

        @Override
        protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
            this.a(aqu2, (cgn)btn2, l2);
        }

        @Override
        protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
            this.c(aqu2, (cgn)btn2, l2);
        }
    }
}

