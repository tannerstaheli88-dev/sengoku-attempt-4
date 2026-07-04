/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class cew {
    public static final akq<cev> a = cew.a("armorer");
    public static final akq<cev> b = cew.a("butcher");
    public static final akq<cev> c = cew.a("cartographer");
    public static final akq<cev> d = cew.a("cleric");
    public static final akq<cev> e = cew.a("farmer");
    public static final akq<cev> f = cew.a("fisherman");
    public static final akq<cev> g = cew.a("fletcher");
    public static final akq<cev> h = cew.a("leatherworker");
    public static final akq<cev> i = cew.a("librarian");
    public static final akq<cev> j = cew.a("mason");
    public static final akq<cev> k = cew.a("shepherd");
    public static final akq<cev> l = cew.a("toolsmith");
    public static final akq<cev> m = cew.a("weaponsmith");
    public static final akq<cev> n = cew.a("home");
    public static final akq<cev> o = cew.a("meeting");
    public static final akq<cev> p = cew.a("beehive");
    public static final akq<cev> q = cew.a("bee_nest");
    public static final akq<cev> r = cew.a("nether_portal");
    public static final akq<cev> s = cew.a("lodestone");
    public static final akq<cev> t = cew.a("lightning_rod");
    private static final Set<dtc> u = (Set)ImmutableList.of((Object)dga.bn, (Object)dga.bo, (Object)dga.bk, (Object)dga.bl, (Object)dga.bi, (Object)dga.bg, (Object)dga.bm, (Object)dga.bc, (Object)dga.bh, (Object)dga.be, (Object)dga.bb, (Object)dga.ba, (Object[])new dfy[]{dga.bf, dga.bj, dga.aZ, dga.bd}).stream().flatMap($$0 -> $$0.l().a().stream()).filter($$0 -> $$0.c(dfr.b) == dtp.a).collect(ImmutableSet.toImmutableSet());
    private static final Set<dtc> v = (Set)ImmutableList.of((Object)dga.ft, (Object)dga.fv, (Object)dga.fu, (Object)dga.fw).stream().flatMap($$0 -> $$0.l().a().stream()).collect(ImmutableSet.toImmutableSet());
    private static final Map<dtc, jm<cev>> w = Maps.newHashMap();

    private static Set<dtc> a(dfy $$0) {
        return ImmutableSet.copyOf($$0.l().a());
    }

    private static akq<cev> a(String $$0) {
        return akq.a(lu.aa, akr.b($$0));
    }

    private static cev a(jz<cev> $$0, akq<cev> $$1, Set<dtc> $$2, int $$3, int $$4) {
        cev $$5 = new cev($$2, $$3, $$4);
        jz.a($$0, $$1, $$5);
        cew.a($$0.g($$1), $$2);
        return $$5;
    }

    private static void a(jm<cev> $$0, Set<dtc> $$12) {
        $$12.forEach($$1 -> {
            jm<cev> $$2 = w.put((dtc)$$1, $$0);
            if ($$2 != null) {
                throw ad.b(new IllegalStateException(String.format(Locale.ROOT, "%s is defined in more than one PoI type", $$1)));
            }
        });
    }

    public static Optional<jm<cev>> a(dtc $$0) {
        return Optional.ofNullable(w.get($$0));
    }

    public static boolean b(dtc $$0) {
        return w.containsKey($$0);
    }

    public static cev a(jz<cev> $$0) {
        cew.a($$0, a, cew.a(dga.nW), 1, 1);
        cew.a($$0, b, cew.a(dga.nV), 1, 1);
        cew.a($$0, c, cew.a(dga.nX), 1, 1);
        cew.a($$0, d, cew.a(dga.fs), 1, 1);
        cew.a($$0, e, cew.a(dga.pc), 1, 1);
        cew.a($$0, f, cew.a(dga.nU), 1, 1);
        cew.a($$0, g, cew.a(dga.nY), 1, 1);
        cew.a($$0, h, v, 1, 1);
        cew.a($$0, i, cew.a(dga.oa), 1, 1);
        cew.a($$0, j, cew.a(dga.oc), 1, 1);
        cew.a($$0, k, cew.a(dga.nT), 1, 1);
        cew.a($$0, l, cew.a(dga.ob), 1, 1);
        cew.a($$0, m, cew.a(dga.nZ), 1, 1);
        cew.a($$0, n, u, 1, 1);
        cew.a($$0, o, cew.a(dga.od), 32, 6);
        cew.a($$0, p, cew.a(dga.pf), 0, 1);
        cew.a($$0, q, cew.a(dga.pe), 0, 1);
        cew.a($$0, r, cew.a(dga.ed), 0, 1);
        cew.a($$0, s, cew.a(dga.pq), 0, 1);
        return cew.a($$0, t, cew.a(dga.ss), 0, 1);
    }
}

