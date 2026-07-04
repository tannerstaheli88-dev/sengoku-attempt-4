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

public class cli {
    public static final int a = 8;
    public static final int b = 4;
    private static final bqc c = azp.a(5, 20);
    private static final int d = 200;
    private static final int e = 8;
    private static final int f = 15;
    private static final int g = 40;
    private static final int h = 15;
    private static final int i = 200;
    private static final bqc j = bqc.a(5, 16);
    private static final float k = 1.0f;
    private static final float l = 1.3f;
    private static final float m = 0.6f;
    private static final float n = 0.4f;
    private static final float o = 0.6f;

    protected static buq<?> a(buq<clh> $$0) {
        cli.b($$0);
        cli.c($$0);
        cli.d($$0);
        cli.e($$0);
        $$0.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$0.b(com.b);
        $$0.f();
        return $$0;
    }

    private static void b(buq<clh> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<clh>>)ImmutableList.of((Object)new bwn(45, 90), (Object)new bwr()));
    }

    private static void c(buq<clh> $$0) {
        $$0.a(com.b, 10, (ImmutableList<bvi<clh>>)ImmutableList.of(bvg.a(ccs.aw, 200), (Object)new bvb(bsx.Z, 0.6f, 2), bxl.a(ccs.aw, 1.0f, 8, true), bxt.a(cli::d), byu.a(clh::t, bxl.b(ccs.aq, 0.4f, 8, false)), bxh.a(8.0f, bqc.a(30, 60)), bve.a(j, 0.6f), cli.a()));
    }

    private static void d(buq<clh> $$0) {
        $$0.a(com.k, 10, (ImmutableList<bvi<clh>>)ImmutableList.of(bvg.a(ccs.aw, 200), (Object)new bvb(bsx.Z, 0.6f, 2), bxm.a(1.0f), byu.a(clh::t, bwo.a(40)), byu.a(bsl::o_, bwo.a(15)), bxw.a(), bvt.a(cli::i, ccs.o)), ccs.o);
    }

    private static void e(buq<clh> $$0) {
        $$0.a(com.n, 10, (ImmutableList<bvi<clh>>)ImmutableList.of(bxl.b(ccs.z, 1.3f, 15, false), cli.a(), bxh.a(8.0f, bqc.a(30, 60)), bvt.a(cli::e, ccs.z)), ccs.z);
    }

    private static bxe<clh> a() {
        return new bxe<clh>((List<Pair<bvi<clh>, Integer>>)ImmutableList.of((Object)Pair.of(bwz.a(0.4f), (Object)2), (Object)Pair.of(bxo.a(0.4f, 3), (Object)2), (Object)Pair.of((Object)new bvr(30, 60), (Object)1)));
    }

    protected static void a(clh $$0) {
        buq<clh> $$1 = $$0.dT();
        com $$2 = $$1.g().orElse(null);
        $$1.a((List<com>)ImmutableList.of((Object)com.k, (Object)com.n, (Object)com.b));
        com $$3 = $$1.g().orElse(null);
        if ($$2 != $$3) {
            cli.b($$0).ifPresent($$0::b);
        }
        $$0.w($$1.a(ccs.o));
    }

    protected static void a(clh $$0, btn $$1) {
        if ($$0.o_()) {
            return;
        }
        if ($$1.am() == bsx.aA && cli.f($$0)) {
            cli.e($$0, $$1);
            cli.c($$0, $$1);
            return;
        }
        cli.h($$0, $$1);
    }

    private static void c(clh $$0, btn $$12) {
        cli.g($$0).forEach($$1 -> cli.d($$1, $$12));
    }

    private static void d(clh $$0, btn $$1) {
        btn $$2 = $$1;
        buq<clh> $$3 = $$0.dT();
        $$2 = bvj.a((btn)$$0, $$3.c(ccs.z), $$2);
        $$2 = bvj.a((btn)$$0, $$3.c(ccs.o), $$2);
        cli.e($$0, $$2);
    }

    private static void e(clh $$0, btn $$1) {
        $$0.dT().b(ccs.o);
        $$0.dT().b(ccs.m);
        $$0.dT().a(ccs.z, $$1, c.a($$0.dO().z));
    }

    private static Optional<? extends btn> d(clh $$0) {
        if (cli.c($$0) || cli.i($$0)) {
            return Optional.empty();
        }
        return $$0.dT().c(ccs.l);
    }

    static boolean a(clh $$0, jd $$1) {
        Optional<jd> $$2 = $$0.dT().c(ccs.aw);
        return $$2.isPresent() && $$2.get().a($$1, 8.0);
    }

    private static boolean e(clh $$0) {
        return $$0.t() && !cli.f($$0);
    }

    private static boolean f(clh $$0) {
        int $$2;
        if ($$0.o_()) {
            return false;
        }
        int $$1 = $$0.dT().c(ccs.as).orElse(0);
        return $$1 > ($$2 = $$0.dT().c(ccs.at).orElse(0) + 1);
    }

    protected static void b(clh $$0, btn $$1) {
        buq<clh> $$2 = $$0.dT();
        $$2.b(ccs.ax);
        $$2.b(ccs.r);
        if ($$0.o_()) {
            cli.d($$0, $$1);
            return;
        }
        cli.f($$0, $$1);
    }

    private static void f(clh $$0, btn $$1) {
        if ($$0.dT().c(com.n) && $$1.am() == bsx.aA) {
            return;
        }
        if ($$1.am() == bsx.Z) {
            return;
        }
        if (bvj.a((btn)$$0, $$1, 4.0)) {
            return;
        }
        if (!cdy.c($$0, $$1)) {
            return;
        }
        cli.g($$0, $$1);
        cli.h($$0, $$1);
    }

    private static void g(clh $$0, btn $$1) {
        buq<clh> $$2 = $$0.dT();
        $$2.b(ccs.E);
        $$2.b(ccs.r);
        $$2.a(ccs.o, $$1, 200L);
    }

    private static void h(clh $$0, btn $$12) {
        cli.g($$0).forEach($$1 -> cli.i($$1, $$12));
    }

    private static void i(clh $$0, btn $$1) {
        if (cli.c($$0)) {
            return;
        }
        Optional<btn> $$2 = $$0.dT().c(ccs.o);
        btn $$3 = bvj.a((btn)$$0, $$2, $$1);
        cli.g($$0, $$3);
    }

    public static Optional<avo> b(clh $$0) {
        return $$0.dT().g().map($$1 -> cli.a($$0, $$1));
    }

    private static avo a(clh $$0, com $$1) {
        if ($$1 == com.n || $$0.x()) {
            return avp.mu;
        }
        if ($$1 == com.k) {
            return avp.mp;
        }
        if (cli.h($$0)) {
            return avp.mu;
        }
        return avp.mo;
    }

    private static List<clh> g(clh $$0) {
        return $$0.dT().c(ccs.ap).orElse((List<clh>)ImmutableList.of());
    }

    private static boolean h(clh $$0) {
        return $$0.dT().a(ccs.aw);
    }

    private static boolean i(clh $$0) {
        return $$0.dT().a(ccs.r);
    }

    protected static boolean c(clh $$0) {
        return $$0.dT().a(ccs.ax);
    }
}

