/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2LongMap
 *  it.unimi.dsi.fastutil.longs.Long2LongMap$Entry
 *  it.unimi.dsi.fastutil.longs.Long2LongMaps
 *  it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet
 */
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongMaps;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.LongPredicate;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class eyq<T>
implements eyp<T> {
    private static final Comparator<eyo<?>> a = ($$0, $$1) -> eyt.b.compare($$0.b(), $$1.b());
    private final LongPredicate b;
    private final Supplier<bnf> c;
    private final Long2ObjectMap<eyo<T>> d = new Long2ObjectOpenHashMap();
    private final Long2LongMap e = (Long2LongMap)ad.a(new Long2LongOpenHashMap(), (? super T $$0) -> $$0.defaultReturnValue(Long.MAX_VALUE));
    private final Queue<eyo<T>> f = new PriorityQueue(a);
    private final Queue<eyt<T>> g = new ArrayDeque<eyt<T>>();
    private final List<eyt<T>> h = new ArrayList<eyt<T>>();
    private final Set<eyt<?>> i = new ObjectOpenCustomHashSet(eyt.c);
    private final BiConsumer<eyo<T>, eyt<T>> j = ($$0, $$1) -> {
        if ($$1.equals($$0.b())) {
            this.b((eyt<T>)$$1);
        }
    };

    public eyq(LongPredicate $$02, Supplier<bnf> $$12) {
        this.b = $$02;
        this.c = $$12;
    }

    public void a(dcd $$0, eyo<T> $$1) {
        long $$2 = $$0.a();
        this.d.put($$2, $$1);
        eyt<T> $$3 = $$1.b();
        if ($$3 != null) {
            this.e.put($$2, $$3.c());
        }
        $$1.a(this.j);
    }

    public void a(dcd $$0) {
        long $$1 = $$0.a();
        eyo $$2 = (eyo)this.d.remove($$1);
        this.e.remove($$1);
        if ($$2 != null) {
            $$2.a(null);
        }
    }

    @Override
    public void a(eyt<T> $$0) {
        long $$1 = dcd.a($$0.b());
        eyo $$2 = (eyo)this.d.get($$1);
        if ($$2 == null) {
            ad.b(new IllegalStateException("Trying to schedule tick in not loaded position " + String.valueOf($$0.b())));
            return;
        }
        $$2.a($$0);
    }

    public void a(long $$0, int $$1, BiConsumer<jd, T> $$2) {
        bnf $$3 = this.c.get();
        $$3.a("collect");
        this.a($$0, $$1, $$3);
        $$3.b("run");
        $$3.a("ticksToRun", this.g.size());
        this.a($$2);
        $$3.b("cleanup");
        this.c();
        $$3.c();
    }

    private void a(long $$0, int $$1, bnf $$2) {
        this.a($$0);
        $$2.a("containersToTick", this.f.size());
        this.a($$0, $$1);
        this.b();
    }

    private void a(long $$0) {
        ObjectIterator $$1 = Long2LongMaps.fastIterator((Long2LongMap)this.e);
        while ($$1.hasNext()) {
            Long2LongMap.Entry $$2 = (Long2LongMap.Entry)$$1.next();
            long $$3 = $$2.getLongKey();
            long $$4 = $$2.getLongValue();
            if ($$4 > $$0) continue;
            eyo $$5 = (eyo)this.d.get($$3);
            if ($$5 == null) {
                $$1.remove();
                continue;
            }
            eyt $$6 = $$5.b();
            if ($$6 == null) {
                $$1.remove();
                continue;
            }
            if ($$6.c() > $$0) {
                $$2.setValue($$6.c());
                continue;
            }
            if (!this.b.test($$3)) continue;
            $$1.remove();
            this.f.add($$5);
        }
    }

    private void a(long $$0, int $$1) {
        eyo<T> $$2;
        while (this.a($$1) && ($$2 = this.f.poll()) != null) {
            eyt<T> $$3 = $$2.c();
            this.c($$3);
            this.a(this.f, $$2, $$0, $$1);
            eyt<T> $$4 = $$2.b();
            if ($$4 == null) continue;
            if ($$4.c() <= $$0 && this.a($$1)) {
                this.f.add($$2);
                continue;
            }
            this.b($$4);
        }
    }

    private void b() {
        for (eyo eyo2 : this.f) {
            this.b(eyo2.b());
        }
    }

    private void b(eyt<T> $$0) {
        this.e.put(dcd.a($$0.b()), $$0.c());
    }

    private void a(Queue<eyo<T>> $$0, eyo<T> $$1, long $$2, int $$3) {
        eyt<T> $$6;
        eyt<T> $$5;
        if (!this.a($$3)) {
            return;
        }
        eyo<T> $$4 = $$0.peek();
        eyt<T> eyt2 = $$5 = $$4 != null ? $$4.b() : null;
        while (this.a($$3) && ($$6 = $$1.b()) != null && $$6.c() <= $$2 && ($$5 == null || eyt.b.compare($$6, $$5) <= 0)) {
            $$1.c();
            this.c($$6);
        }
    }

    private void c(eyt<T> $$0) {
        this.g.add($$0);
    }

    private boolean a(int $$0) {
        return this.g.size() < $$0;
    }

    private void a(BiConsumer<jd, T> $$0) {
        while (!this.g.isEmpty()) {
            eyt<T> $$1 = this.g.poll();
            if (!this.i.isEmpty()) {
                this.i.remove($$1);
            }
            this.h.add($$1);
            $$0.accept($$1.b(), (jd)$$1.a());
        }
    }

    private void c() {
        this.g.clear();
        this.f.clear();
        this.h.clear();
        this.i.clear();
    }

    @Override
    public boolean a(jd $$0, T $$1) {
        eyo $$2 = (eyo)this.d.get(dcd.a($$0));
        return $$2 != null && $$2.a($$0, $$1);
    }

    @Override
    public boolean b(jd $$0, T $$1) {
        this.d();
        return this.i.contains(eyt.a($$1, $$0));
    }

    private void d() {
        if (this.i.isEmpty() && !this.g.isEmpty()) {
            this.i.addAll(this.g);
        }
    }

    private void a(ejj $$0, a<T> $$1) {
        int $$2 = kf.a((double)$$0.h());
        int $$3 = kf.a((double)$$0.j());
        int $$4 = kf.a((double)$$0.k());
        int $$5 = kf.a((double)$$0.m());
        for (int $$6 = $$2; $$6 <= $$4; ++$$6) {
            for (int $$7 = $$3; $$7 <= $$5; ++$$7) {
                long $$8 = dcd.c($$6, $$7);
                eyo $$9 = (eyo)this.d.get($$8);
                if ($$9 == null) continue;
                $$1.accept($$8, $$9);
            }
        }
    }

    public void a(ejj $$0) {
        Predicate<eyt> $$12 = $$1 -> $$0.b($$1.b());
        this.a($$0, (long $$1, eyo<T> $$2) -> {
            eyt $$3 = $$2.b();
            $$2.a($$12);
            eyt $$4 = $$2.b();
            if ($$4 != $$3) {
                if ($$4 != null) {
                    this.b($$4);
                } else {
                    this.e.remove($$1);
                }
            }
        });
        this.h.removeIf($$12);
        this.g.removeIf($$12);
    }

    public void a(ejj $$0, kh $$1) {
        this.a(this, $$0, $$1);
    }

    public void a(eyq<T> $$0, ejj $$12, kh $$22) {
        ArrayList $$32 = new ArrayList();
        Predicate<eyt> $$4 = $$1 -> $$12.b($$1.b());
        $$0.h.stream().filter($$4).forEach($$32::add);
        $$0.g.stream().filter($$4).forEach($$32::add);
        $$0.a($$12, (long $$2, eyo<T> $$3) -> $$3.d().filter($$4).forEach($$32::add));
        LongSummaryStatistics $$5 = $$32.stream().mapToLong(eyt::e).summaryStatistics();
        long $$6 = $$5.getMin();
        long $$7 = $$5.getMax();
        $$32.forEach($$3 -> this.a(new eyt($$3.a(), $$3.b().a($$22), $$3.c(), $$3.d(), $$3.e() - $$6 + $$7 + 1L)));
    }

    @Override
    public int a() {
        return this.d.values().stream().mapToInt(eyv::a).sum();
    }

    @FunctionalInterface
    static interface a<T> {
        public void accept(long var1, eyo<T> var3);
    }
}

