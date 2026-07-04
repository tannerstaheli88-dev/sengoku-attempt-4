/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.Maps;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.datafixers.util.Pair;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;

public class aol {
    private static final Map<Pair<jm<csg>, bsy>, cul> a = ad.a(Maps.newHashMap(), (? super T $$0) -> {
        $$0.put(Pair.of(csh.b, (Object)bsy.f), cut.pC);
        $$0.put(Pair.of(csh.b, (Object)bsy.e), cut.pD);
        $$0.put(Pair.of(csh.b, (Object)bsy.d), cut.pE);
        $$0.put(Pair.of(csh.b, (Object)bsy.c), cut.pF);
        $$0.put(Pair.of(csh.c, (Object)bsy.f), cut.pG);
        $$0.put(Pair.of(csh.c, (Object)bsy.e), cut.pH);
        $$0.put(Pair.of(csh.c, (Object)bsy.d), cut.pI);
        $$0.put(Pair.of(csh.c, (Object)bsy.c), cut.pJ);
        $$0.put(Pair.of(csh.d, (Object)bsy.f), cut.pO);
        $$0.put(Pair.of(csh.d, (Object)bsy.e), cut.pP);
        $$0.put(Pair.of(csh.d, (Object)bsy.d), cut.pQ);
        $$0.put(Pair.of(csh.d, (Object)bsy.c), cut.pR);
        $$0.put(Pair.of(csh.g, (Object)bsy.f), cut.pS);
        $$0.put(Pair.of(csh.g, (Object)bsy.e), cut.pT);
        $$0.put(Pair.of(csh.g, (Object)bsy.d), cut.pU);
        $$0.put(Pair.of(csh.g, (Object)bsy.c), cut.pV);
        $$0.put(Pair.of(csh.e, (Object)bsy.f), cut.pK);
        $$0.put(Pair.of(csh.e, (Object)bsy.e), cut.pL);
        $$0.put(Pair.of(csh.e, (Object)bsy.d), cut.pM);
        $$0.put(Pair.of(csh.e, (Object)bsy.c), cut.pN);
        $$0.put(Pair.of(csh.f, (Object)bsy.f), cut.oo);
    });
    private static final List<akq<cxa>> b = List.of(cxb.a, cxb.b, cxb.c, cxb.d, cxb.e, cxb.f, cxb.g, cxb.h, cxb.i, cxb.j, cxb.k, cxb.l, cxb.m, cxb.n, cxb.o, cxb.p, cxb.q, cxb.r);
    private static final List<akq<cwy>> c = List.of(cwz.a, cwz.b, cwz.c, cwz.d, cwz.e, cwz.f, cwz.g, cwz.h, cwz.i, cwz.j);
    private static final ToIntFunction<akq<cxa>> d = ad.g(b);
    private static final ToIntFunction<akq<cwy>> e = ad.g(c);

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("spawn_armor_trims").requires($$0 -> $$0.c(2))).executes($$0 -> aol.a((et)$$0.getSource(), ((et)$$0.getSource()).h())));
    }

    private static int a(et $$0, cmx $$12) {
        dcw $$2 = $$12.dO();
        jv<cwx> $$32 = jv.a();
        jz<cxa> $$4 = $$2.H_().d(lu.aX);
        jz<cwy> $$5 = $$2.H_().d(lu.aW);
        $$4.t().sorted(Comparator.comparing($$1 -> d.applyAsInt($$4.d((cxa)$$1).orElse(null)))).forEachOrdered($$3 -> $$5.t().sorted(Comparator.comparing($$1 -> e.applyAsInt($$5.d((cwy)$$1).orElse(null)))).forEachOrdered($$4 -> $$32.add(new cwx($$5.e((cwy)$$4), $$4.e((cxa)$$3)))));
        jd $$6 = $$12.do().a($$12.cH(), 5);
        jz<csg> $$7 = $$0.v().d(lu.az);
        int $$8 = $$7.c() - 1;
        double $$9 = 3.0;
        int $$10 = 0;
        int $$11 = 0;
        for (cwx $$122 : $$32) {
            for (csg $$13 : $$7) {
                if ($$13 == csh.a.a()) continue;
                double $$14 = (double)$$6.u() + 0.5 - (double)($$10 % $$5.c()) * 3.0;
                double $$15 = (double)$$6.v() + 0.5 + (double)($$11 % $$8) * 3.0;
                double $$16 = (double)$$6.w() + 0.5 + (double)($$10 / $$5.c() * 10);
                ciw $$17 = new ciw($$2, $$14, $$15, $$16);
                $$17.t(180.0f);
                $$17.f(true);
                for (bsy $$18 : bsy.values()) {
                    csf $$21;
                    cul $$19 = a.get(Pair.of((Object)$$13, (Object)$$18));
                    if ($$19 == null) continue;
                    cuq $$20 = new cuq($$19);
                    $$20.b(kq.K, $$122);
                    $$17.a($$18, $$20);
                    if ($$19 instanceof csf && ($$21 = (csf)$$19).h().a(csh.f)) {
                        $$17.b($$122.a().a().a($$122.b()).f().f(" ").b($$122.b().a().e()));
                        $$17.p(true);
                        continue;
                    }
                    $$17.k(true);
                }
                $$2.b($$17);
                ++$$11;
            }
            ++$$10;
        }
        $$0.a(() -> wz.b("Armorstands with trimmed armor spawned around you"), true);
        return 1;
    }
}

