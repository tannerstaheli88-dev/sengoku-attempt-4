/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  it.unimi.dsi.fastutil.ints.IntArraySet
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 *  it.unimi.dsi.fastutil.objects.ObjectArraySet
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
import com.google.common.base.Suppliers;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class duz {
    public static final Codec<duz> a = lt.aa.r().dispatchStable(duz::b, Function.identity());
    protected final dea b;
    private final Supplier<List<deg.b>> c;
    private final Function<jm<ddw>, ddx> d;

    public duz(dea $$02) {
        this($$02, $$0 -> ((ddw)$$0.a()).d());
    }

    public duz(dea $$0, Function<jm<ddw>, ddx> $$1) {
        this.b = $$0;
        this.d = $$1;
        this.c = Suppliers.memoize(() -> deg.a(List.copyOf($$0.c()), (T $$1) -> ((ddx)$$1.apply((jm<ddw>)$$1)).b(), true));
    }

    public void a() {
        this.c.get();
    }

    protected abstract MapCodec<? extends duz> b();

    public dva a(jo<ejx> $$0, dzm $$1, long $$2) {
        return dva.a($$1, $$2, this.b, $$0);
    }

    public Optional<akq<MapCodec<? extends duz>>> c() {
        return lt.aa.d(this.b());
    }

    public CompletableFuture<duy> a(dzm $$0, eaa $$1, ddq $$2, duy $$3) {
        return CompletableFuture.supplyAsync(ad.a("init_biomes", () -> {
            $$3.a(this.b, $$0.b());
            return $$3;
        }), ad.g());
    }

    public abstract void a(arb var1, long var2, dzm var4, ddy var5, ddq var6, duy var7, dyu.a var8);

    @Nullable
    public Pair<jd, jm<ejr>> a(aqu $$02, jq<ejr> $$1, jd $$2, int $$3, boolean $$4) {
        dva $$5 = $$02.l().h();
        Object2ObjectArrayMap $$6 = new Object2ObjectArrayMap();
        for (jm jm2 : $$1) {
            for (eko $$8 : $$5.a(jm2)) {
                $$6.computeIfAbsent($$8, $$0 -> new ObjectArraySet()).add(jm2);
            }
        }
        if ($$6.isEmpty()) {
            return null;
        }
        Pair<jd, jm<ejr>> $$9 = null;
        double d2 = Double.MAX_VALUE;
        ddq $$11 = $$02.a();
        ArrayList $$12 = new ArrayList($$6.size());
        for (Map.Entry $$13 : $$6.entrySet()) {
            eko $$14 = (eko)$$13.getKey();
            if ($$14 instanceof ekl) {
                jd jd2;
                double $$18;
                ekl $$15 = (ekl)$$14;
                Pair<jd, jm<ejr>> $$16 = this.a((Set)$$13.getValue(), $$02, $$11, $$2, $$4, $$15);
                if ($$16 == null || !(($$18 = $$2.j(jd2 = (jd)$$16.getFirst())) < d2)) continue;
                d2 = $$18;
                $$9 = $$16;
                continue;
            }
            if (!($$14 instanceof ekm)) continue;
            $$12.add($$13);
        }
        if (!$$12.isEmpty()) {
            int $$19 = kf.a($$2.u());
            int $$20 = kf.a($$2.w());
            for (int $$21 = 0; $$21 <= $$3; ++$$21) {
                boolean $$22 = false;
                for (Map.Entry entry : $$12) {
                    ekm $$24 = (ekm)entry.getKey();
                    Pair<jd, jm<ejr>> $$25 = duz.a((Set)entry.getValue(), $$02, $$11, $$19, $$20, $$21, $$4, $$5.d(), $$24);
                    if ($$25 == null) continue;
                    $$22 = true;
                    double $$26 = $$2.j((kh)$$25.getFirst());
                    if (!($$26 < d2)) continue;
                    d2 = $$26;
                    $$9 = $$25;
                }
                if (!$$22) continue;
                return $$9;
            }
        }
        return $$9;
    }

    @Nullable
    private Pair<jd, jm<ejr>> a(Set<jm<ejr>> $$0, aqu $$1, ddq $$2, jd $$3, boolean $$4, ekl $$5) {
        List<dcd> $$6 = $$1.l().h().a($$5);
        if ($$6 == null) {
            throw new IllegalStateException("Somehow tried to find structures for a placement that doesn't exist");
        }
        Pair<jd, jm<ejr>> $$7 = null;
        double $$8 = Double.MAX_VALUE;
        jd.a $$9 = new jd.a();
        for (dcd $$10 : $$6) {
            Pair<jd, jm<ejr>> $$13;
            $$9.d(kf.a($$10.e, 8), 32, kf.a($$10.f, 8));
            double $$11 = $$9.j($$3);
            boolean $$12 = $$7 == null || $$11 < $$8;
            if (!$$12 || ($$13 = duz.a($$0, $$1, $$2, $$4, $$5, $$10)) == null) continue;
            $$7 = $$13;
            $$8 = $$11;
        }
        return $$7;
    }

    @Nullable
    private static Pair<jd, jm<ejr>> a(Set<jm<ejr>> $$0, dcz $$1, ddq $$2, int $$3, int $$4, int $$5, boolean $$6, long $$7, ekm $$8) {
        int $$9 = $$8.a();
        for (int $$10 = -$$5; $$10 <= $$5; ++$$10) {
            boolean $$11 = $$10 == -$$5 || $$10 == $$5;
            for (int $$12 = -$$5; $$12 <= $$5; ++$$12) {
                int $$15;
                int $$14;
                dcd $$16;
                Pair<jd, jm<ejr>> $$17;
                boolean $$13;
                boolean bl2 = $$13 = $$12 == -$$5 || $$12 == $$5;
                if (!$$11 && !$$13 || ($$17 = duz.a($$0, $$1, $$2, $$6, $$8, $$16 = $$8.a($$7, $$14 = $$3 + $$9 * $$10, $$15 = $$4 + $$9 * $$12))) == null) continue;
                return $$17;
            }
        }
        return null;
    }

    @Nullable
    private static Pair<jd, jm<ejr>> a(Set<jm<ejr>> $$0, dcz $$1, ddq $$2, boolean $$3, eko $$4, dcd $$5) {
        for (jm<ejr> $$6 : $$0) {
            ejt $$7 = $$2.a($$5, $$6.a(), $$4, $$3);
            if ($$7 == ejt.b) continue;
            if (!$$3 && $$7 == ejt.a) {
                return Pair.of((Object)$$4.a($$5), $$6);
            }
            duy $$8 = $$1.a($$5.e, $$5.f, dvz.d);
            ejz $$9 = $$2.a(kf.a($$8), $$6.a(), $$8);
            if ($$9 == null || !$$9.b() || $$3 && !duz.a($$2, $$9)) continue;
            return Pair.of((Object)$$4.a($$9.c()), $$6);
        }
        return null;
    }

    private static boolean a(ddq $$0, ejz $$1) {
        if ($$1.d()) {
            $$0.a($$1);
            return true;
        }
        return false;
    }

    public void a(dds $$02, duy $$1, ddq $$2) {
        dcd $$3 = $$1.f();
        if (ab.a($$3)) {
            return;
        }
        kf $$4 = kf.a($$3, $$02.ao());
        jd $$52 = $$4.j();
        jz<ejr> $$6 = $$02.H_().d(lu.aR);
        Map<Integer, List<ejr>> $$7 = $$6.t().collect(Collectors.groupingBy($$0 -> $$0.c().ordinal()));
        List<deg.b> $$8 = this.c.get();
        dzx $$9 = new dzx(new dzz(dzn.a()));
        long $$10 = $$9.a($$02.C(), $$52.u(), $$52.w());
        ObjectArraySet $$11 = new ObjectArraySet();
        dcd.a($$4.r(), 1).forEach(arg_0 -> duz.a($$02, (Set)$$11, arg_0));
        $$11.retainAll(this.b.c());
        int $$12 = $$8.size();
        try {
            jz<eiv> $$13 = $$02.H_().d(lu.aQ);
            int $$14 = Math.max(dyu.b.values().length, $$12);
            for (int $$15 = 0; $$15 < $$14; ++$$15) {
                int $$16 = 0;
                if ($$2.a()) {
                    List $$17 = $$7.getOrDefault($$15, Collections.emptyList());
                    for (ejr $$18 : $$17) {
                        $$9.b($$10, $$16, $$15);
                        Supplier<String> $$19 = () -> $$6.d($$18).map(Object::toString).orElseGet($$18::toString);
                        try {
                            $$02.a($$19);
                            $$2.a($$4, $$18).forEach($$5 -> $$5.a($$02, $$2, this, $$9, duz.a($$1), $$3));
                        }
                        catch (Exception $$20) {
                            o $$21 = o.a($$20, "Feature placement");
                            $$21.a("Feature").a("Description", $$19::get);
                            throw new z($$21);
                        }
                        ++$$16;
                    }
                }
                if ($$15 >= $$12) continue;
                IntArraySet $$22 = new IntArraySet();
                for (jm $$23 : $$11) {
                    List<jq<eiv>> $$24 = this.d.apply($$23).b();
                    if ($$15 >= $$24.size()) continue;
                    jq<eiv> $$25 = $$24.get($$15);
                    deg.b $$26 = $$8.get($$15);
                    $$25.a().map(jm::a).forEach(arg_0 -> duz.a((IntSet)$$22, $$26, arg_0));
                }
                int $$27 = $$22.size();
                int[] $$28 = $$22.toIntArray();
                Arrays.sort($$28);
                deg.b $$29 = $$8.get($$15);
                for (int $$30 = 0; $$30 < $$27; ++$$30) {
                    int $$31 = $$28[$$30];
                    eiv $$32 = $$29.a().get($$31);
                    Supplier<String> $$33 = () -> $$13.d($$32).map(Object::toString).orElseGet($$32::toString);
                    $$9.b($$10, $$31, $$15);
                    try {
                        $$02.a($$33);
                        $$32.b($$02, this, $$9, $$52);
                        continue;
                    }
                    catch (Exception $$34) {
                        o $$35 = o.a($$34, "Feature placement");
                        $$35.a("Feature").a("Description", $$33::get);
                        throw new z($$35);
                    }
                }
            }
            $$02.a((Supplier<String>)null);
        }
        catch (Exception $$36) {
            o $$37 = o.a($$36, "Biome decoration");
            $$37.a("Generation").a("CenterX", $$3.e).a("CenterZ", $$3.f).a("Decoration Seed", $$10);
            throw new z($$37);
        }
    }

    private static ejj a(duy $$0) {
        dcd $$1 = $$0.f();
        int $$2 = $$1.d();
        int $$3 = $$1.e();
        dcy $$4 = $$0.z();
        int $$5 = $$4.I_() + 1;
        int $$6 = $$4.am() - 1;
        return new ejj($$2, $$5, $$3, $$2 + 15, $$6, $$3 + 15);
    }

    public abstract void a(arb var1, ddq var2, dzm var3, duy var4);

    public abstract void a(arb var1);

    public int a(dcy $$0) {
        return 64;
    }

    public dea d() {
        return this.b;
    }

    public abstract int e();

    public bpf<dei.c> a(jm<ddw> $$0, ddq $$12, btq $$22, jd $$3) {
        Map<ejr, LongSet> $$4 = $$12.b($$3);
        for (Map.Entry<ejr, LongSet> $$5 : $$4.entrySet()) {
            ejr $$6 = $$5.getKey();
            ejy $$7 = $$6.b().get($$22);
            if ($$7 == null) continue;
            MutableBoolean $$8 = new MutableBoolean(false);
            Predicate<ejz> $$9 = $$7.a() == ejy.a.a ? $$2 -> $$12.a($$3, (ejz)$$2) : $$1 -> $$1.a().b($$3);
            $$12.a($$6, $$5.getValue(), (ejz $$2) -> {
                if ($$8.isFalse() && $$9.test((ejz)$$2)) {
                    $$8.setTrue();
                }
            });
            if (!$$8.isTrue()) continue;
            return $$7.b();
        }
        return $$0.a().b().a($$22);
    }

    public void a(ka $$0, dva $$1, ddq $$2, duy $$3, enu $$4) {
        dcd $$5 = $$3.f();
        kf $$6 = kf.a($$3);
        dzm $$7 = $$1.c();
        $$1.a().forEach($$8 -> {
            eko $$9 = ((ejx)$$8.a()).b();
            List<ejx.a> $$10 = ((ejx)$$8.a()).a();
            for (ejx.a $$11 : $$10) {
                ejz $$12 = $$2.a($$6, $$11.a().a(), $$3);
                if ($$12 == null || !$$12.b()) continue;
                return;
            }
            if (!$$9.b($$1, $$4.e, $$4.f)) {
                return;
            }
            if ($$10.size() == 1) {
                this.a($$10.get(0), $$2, $$0, $$7, $$4, $$1.d(), $$3, $$5, $$6);
                return;
            }
            ArrayList<ejx.a> $$13 = new ArrayList<ejx.a>($$10.size());
            $$13.addAll($$10);
            dzx $$14 = new dzx(new dyz(0L));
            $$14.c($$1.d(), $$4.e, $$4.f);
            int $$15 = 0;
            for (ejx.a $$16 : $$13) {
                $$15 += $$16.b();
            }
            while (!$$13.isEmpty()) {
                ejx.a $$19;
                int $$17 = $$14.a($$15);
                int $$18 = 0;
                Iterator iterator = $$13.iterator();
                while (iterator.hasNext() && ($$17 -= ($$19 = (ejx.a)iterator.next()).b()) >= 0) {
                    ++$$18;
                }
                ejx.a $$20 = (ejx.a)$$13.get($$18);
                if (this.a($$20, $$2, $$0, $$7, $$4, $$1.d(), $$3, $$5, $$6)) {
                    return;
                }
                $$13.remove($$18);
                $$15 -= $$20.b();
            }
        });
    }

    private boolean a(ejx.a $$0, ddq $$1, ka $$2, dzm $$3, enu $$4, long $$5, duy $$6, dcd $$7, kf $$8) {
        ejr $$9 = $$0.a().a();
        int $$10 = duz.a($$1, $$6, $$8, $$9);
        jq<ddw> $$11 = $$9.a();
        Predicate<jm<ddw>> $$12 = $$11::a;
        ejz $$13 = $$9.a($$2, this, this.b, $$3, $$4, $$5, $$7, $$10, $$6, $$12);
        if ($$13.b()) {
            $$1.a($$8, $$9, $$13, (dvu)$$6);
            return true;
        }
        return false;
    }

    private static int a(ddq $$0, duy $$1, kf $$2, ejr $$3) {
        ejz $$4 = $$0.a($$2, $$3, $$1);
        return $$4 != null ? $$4.f() : 0;
    }

    public void a(dds $$0, ddq $$1, duy $$2) {
        int $$3 = 8;
        dcd $$4 = $$2.f();
        int $$5 = $$4.e;
        int $$6 = $$4.f;
        int $$7 = $$4.d();
        int $$8 = $$4.e();
        kf $$9 = kf.a($$2);
        for (int $$10 = $$5 - 8; $$10 <= $$5 + 8; ++$$10) {
            for (int $$11 = $$6 - 8; $$11 <= $$6 + 8; ++$$11) {
                long $$12 = dcd.c($$10, $$11);
                for (ejz $$13 : $$0.a($$10, $$11).g().values()) {
                    try {
                        if (!$$13.b() || !$$13.a().a($$7, $$8, $$7 + 15, $$8 + 15)) continue;
                        $$1.a($$9, $$13.h(), $$12, (dvu)$$2);
                        agf.a($$0, $$13);
                    }
                    catch (Exception $$14) {
                        o $$15 = o.a($$14, "Generating structure reference");
                        p $$16 = $$15.a("Structure");
                        Optional<jz<ejr>> $$17 = $$0.H_().c(lu.aR);
                        $$16.a("Id", () -> $$17.map($$1 -> $$1.b($$13.h()).toString()).orElse("UNKNOWN"));
                        $$16.a("Name", () -> lt.R.b($$13.h().e()).toString());
                        $$16.a("Class", () -> $$13.h().getClass().getCanonicalName());
                        throw new z($$15);
                    }
                }
            }
        }
    }

    public abstract CompletableFuture<duy> a(eaa var1, dzm var2, ddq var3, duy var4);

    public abstract int f();

    public abstract int g();

    public abstract int a(int var1, int var2, dyy.a var3, dcy var4, dzm var5);

    public abstract ddi a(int var1, int var2, dcy var3, dzm var4);

    public int b(int $$0, int $$1, dyy.a $$2, dcy $$3, dzm $$4) {
        return this.a($$0, $$1, $$2, $$3, $$4);
    }

    public int c(int $$0, int $$1, dyy.a $$2, dcy $$3, dzm $$4) {
        return this.a($$0, $$1, $$2, $$3, $$4) - 1;
    }

    public abstract void a(List<String> var1, dzm var2, jd var3);

    @Deprecated
    public ddx a(jm<ddw> $$0) {
        return this.d.apply($$0);
    }

    private static /* synthetic */ void a(IntSet $$0, deg.b $$1, eiv $$2) {
        $$0.add($$1.b().applyAsInt($$2));
    }

    private static /* synthetic */ void a(dds $$0, Set $$1, dcd $$2) {
        duy $$3 = $$0.a($$2.e, $$2.f);
        for (dvj $$4 : $$3.d()) {
            $$4.i().a($$1::add);
        }
    }
}

