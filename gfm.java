/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class gfm {
    private static final Logger a = LogUtils.getLogger();
    private static final ji[] b = ji.values();
    private static final int c = 60;
    private static final double d = Math.ceil(Math.sqrt(3.0) * 16.0);
    private boolean e = true;
    @Nullable
    private Future<?> f;
    @Nullable
    private gfq g;
    private final AtomicReference<b> h = new AtomicReference();
    private final AtomicReference<a> i = new AtomicReference();
    private final AtomicBoolean j = new AtomicBoolean(false);

    public void a(@Nullable gfq $$0) {
        if (this.f != null) {
            try {
                this.f.get();
                this.f = null;
            }
            catch (Exception $$1) {
                a.warn("Full update failed", (Throwable)$$1);
            }
        }
        this.g = $$0;
        if ($$0 != null) {
            this.h.set(new b($$0.f.length));
            this.a();
        } else {
            this.h.set(null);
        }
    }

    public void a() {
        this.e = true;
    }

    public void a(gie $$0, List<gia.b> $$1) {
        for (d $$2 : this.h.get().a().b) {
            if (!$$0.a($$2.a.b())) continue;
            $$1.add($$2.a);
        }
    }

    public boolean b() {
        return this.j.compareAndSet(true, false);
    }

    public void a(dcd $$0) {
        a $$2;
        a $$1 = this.i.get();
        if ($$1 != null) {
            this.a($$1, $$0);
        }
        if (($$2 = this.h.get().b) != $$1) {
            this.a($$2, $$0);
        }
    }

    public void a(gia.b $$0) {
        a $$2;
        a $$1 = this.i.get();
        if ($$1 != null) {
            $$1.b.add($$0);
        }
        if (($$2 = this.h.get().b) != $$1) {
            $$2.b.add($$0);
        }
    }

    public void a(boolean $$0, ffy $$1, gie $$2, List<gia.b> $$3) {
        exc $$4 = $$1.b();
        if (this.e && (this.f == null || this.f.isDone())) {
            this.a($$0, $$1, $$4);
        }
        this.a($$0, $$2, $$3, $$4);
    }

    private void a(boolean $$0, ffy $$1, exc $$2) {
        this.e = false;
        this.f = ad.g().submit(() -> {
            b $$3 = new b(this.g.f.length);
            this.i.set($$3.b);
            ArrayDeque $$4 = Queues.newArrayDeque();
            this.a($$1, $$4);
            $$4.forEach($$1 -> $$0.a.a.a($$1.a, (d)$$1));
            this.a($$3.a, $$2, $$4, $$0, $$0 -> {});
            this.h.set($$3);
            this.i.set(null);
            this.j.set(true);
        });
    }

    private void a(boolean $$0, gie $$1, List<gia.b> $$22, exc $$3) {
        b $$4 = this.h.get();
        this.a($$4);
        if (!$$4.b.b.isEmpty()) {
            ArrayDeque $$5 = Queues.newArrayDeque();
            while (!$$4.b.b.isEmpty()) {
                gia.b $$6 = (gia.b)$$4.b.b.poll();
                d $$7 = $$4.a.a.a($$6);
                if ($$7 == null || $$7.a != $$6) continue;
                $$5.add($$7);
            }
            gie $$8 = gex.a($$1);
            Consumer<gia.b> $$9 = $$2 -> {
                if ($$8.a($$2.b())) {
                    $$22.add((gia.b)$$2);
                }
            };
            this.a($$4.a, $$3, $$5, $$0, $$9);
        }
    }

    private void a(b $$0) {
        LongIterator $$1 = $$0.b.a.iterator();
        while ($$1.hasNext()) {
            long $$2 = $$1.nextLong();
            List $$3 = (List)$$0.a.c.get($$2);
            if ($$3 == null || !((gia.b)$$3.get(0)).a()) continue;
            $$0.b.b.addAll($$3);
            $$0.a.c.remove($$2);
        }
        $$0.b.a.clear();
    }

    private void a(a $$0, dcd $$1) {
        $$0.a.add(dcd.c($$1.e - 1, $$1.f));
        $$0.a.add(dcd.c($$1.e, $$1.f - 1));
        $$0.a.add(dcd.c($$1.e + 1, $$1.f));
        $$0.a.add(dcd.c($$1.e, $$1.f + 1));
    }

    private void a(ffy $$0, Queue<d> $$12) {
        int $$2 = 16;
        exc $$3 = $$0.b();
        jd $$4 = $$0.c();
        gia.b $$5 = this.g.a($$4);
        if ($$5 == null) {
            dcy $$6 = this.g.c();
            boolean $$7 = $$4.v() > $$6.I_();
            int $$8 = $$7 ? $$6.am() - 8 : $$6.I_() + 8;
            int $$9 = ayo.a($$3.c / 16.0) * 16;
            int $$10 = ayo.a($$3.e / 16.0) * 16;
            int $$11 = this.g.b();
            ArrayList $$122 = Lists.newArrayList();
            for (int $$13 = -$$11; $$13 <= $$11; ++$$13) {
                for (int $$14 = -$$11; $$14 <= $$11; ++$$14) {
                    gia.b $$15 = this.g.a(new jd($$9 + kf.a($$13, 8), $$8, $$10 + kf.a($$14, 8)));
                    if ($$15 == null || !this.a($$4, $$15.f())) continue;
                    ji $$16 = $$7 ? ji.a : ji.b;
                    d $$17 = new d($$15, $$16, 0);
                    $$17.a($$17.d, $$16);
                    if ($$13 > 0) {
                        $$17.a($$17.d, ji.f);
                    } else if ($$13 < 0) {
                        $$17.a($$17.d, ji.e);
                    }
                    if ($$14 > 0) {
                        $$17.a($$17.d, ji.d);
                    } else if ($$14 < 0) {
                        $$17.a($$17.d, ji.c);
                    }
                    $$122.add($$17);
                }
            }
            $$122.sort(Comparator.comparingDouble($$1 -> $$4.j($$1.a.f().b(8, 8, 8))));
            $$12.addAll($$122);
        } else {
            $$12.add(new d($$5, null, 0));
        }
    }

    private void a(c $$02, exc $$1, Queue<d> $$2, boolean $$3, Consumer<gia.b> $$4) {
        int $$5 = 16;
        jd $$6 = new jd(ayo.a($$1.c / 16.0) * 16, ayo.a($$1.d / 16.0) * 16, ayo.a($$1.e / 16.0) * 16);
        jd $$7 = $$6.b(8, 8, 8);
        while (!$$2.isEmpty()) {
            d $$8 = $$2.poll();
            gia.b $$9 = $$8.a;
            if ($$02.b.add($$8)) {
                $$4.accept($$8.a);
            }
            boolean $$10 = Math.abs($$9.f().u() - $$6.u()) > 60 || Math.abs($$9.f().v() - $$6.v()) > 60 || Math.abs($$9.f().w() - $$6.w()) > 60;
            for (ji $$11 : b) {
                d $$23;
                gia.b $$12 = this.a($$6, $$9, $$11);
                if ($$12 == null || $$3 && $$8.a($$11.g())) continue;
                if ($$3 && $$8.a()) {
                    gia.a $$13 = $$9.d();
                    boolean $$14 = false;
                    for (int $$15 = 0; $$15 < b.length; ++$$15) {
                        if (!$$8.a($$15) || !$$13.a(b[$$15].g(), $$11)) continue;
                        $$14 = true;
                        break;
                    }
                    if (!$$14) continue;
                }
                if ($$3 && $$10) {
                    jd $$16 = $$12.f();
                    jd $$17 = $$16.b(($$11.o() == ji.a.a ? $$7.u() > $$16.u() : $$7.u() < $$16.u()) ? 16 : 0, ($$11.o() == ji.a.b ? $$7.v() > $$16.v() : $$7.v() < $$16.v()) ? 16 : 0, ($$11.o() == ji.a.c ? $$7.w() > $$16.w() : $$7.w() < $$16.w()) ? 16 : 0);
                    exc $$18 = new exc($$17.u(), $$17.v(), $$17.w());
                    exc $$19 = $$1.d($$18).d().a(d);
                    boolean $$20 = true;
                    while ($$1.d($$18).g() > 3600.0) {
                        $$18 = $$18.e($$19);
                        dcy $$21 = this.g.c();
                        if ($$18.d > (double)$$21.am() || $$18.d < (double)$$21.I_()) break;
                        gia.b $$22 = this.g.a(jd.a($$18.c, $$18.d, $$18.e));
                        if ($$22 != null && $$02.a.a($$22) != null) continue;
                        $$20 = false;
                        break;
                    }
                    if (!$$20) continue;
                }
                if (($$23 = $$02.a.a($$12)) != null) {
                    $$23.b($$11);
                    continue;
                }
                d $$24 = new d($$12, $$11, $$8.b + 1);
                $$24.a($$8.d, $$11);
                if ($$12.a()) {
                    $$2.add($$24);
                    $$02.a.a($$12, $$24);
                    continue;
                }
                if (!this.a($$6, $$12.f())) continue;
                $$02.a.a($$12, $$24);
                ((List)$$02.c.computeIfAbsent(dcd.a($$12.f()), $$0 -> new ArrayList())).add($$12);
            }
        }
    }

    private boolean a(jd $$0, jd $$1) {
        int $$2 = kf.a($$0.u());
        int $$3 = kf.a($$0.w());
        int $$4 = kf.a($$1.u());
        int $$5 = kf.a($$1.w());
        return aqg.a($$2, $$3, this.g.b(), $$4, $$5);
    }

    @Nullable
    private gia.b a(jd $$0, gia.b $$1, ji $$2) {
        jd $$3 = $$1.a($$2);
        if (!this.a($$0, $$3)) {
            return null;
        }
        if (ayo.a($$0.v() - $$3.v()) > this.g.b() * 16) {
            return null;
        }
        return this.g.a($$3);
    }

    @Nullable
    @azt
    protected d b(gia.b $$0) {
        return this.h.get().a.a.a($$0);
    }

    static final class b
    extends Record {
        final c a;
        final a b;

        public b(int $$0) {
            this(new c($$0), new a());
        }

        private b(c $$0, a $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "storage;events", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "storage;events", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "storage;events", "a", "b"}, this, $$0);
        }

        public c a() {
            return this.a;
        }

        public a b() {
            return this.b;
        }
    }

    static class c {
        public final e a;
        public final LinkedHashSet<d> b;
        public final Long2ObjectMap<List<gia.b>> c;

        public c(int $$0) {
            this.a = new e($$0);
            this.b = new LinkedHashSet($$0);
            this.c = new Long2ObjectOpenHashMap();
        }
    }

    @azt
    protected static class d {
        @azt
        protected final gia.b a;
        private byte c;
        byte d;
        @azt
        protected final int b;

        d(gia.b $$0, @Nullable ji $$1, int $$2) {
            this.a = $$0;
            if ($$1 != null) {
                this.b($$1);
            }
            this.b = $$2;
        }

        void a(byte $$0, ji $$1) {
            this.d = (byte)(this.d | ($$0 | 1 << $$1.ordinal()));
        }

        boolean a(ji $$0) {
            return (this.d & 1 << $$0.ordinal()) > 0;
        }

        void b(ji $$0) {
            this.c = (byte)(this.c | (this.c | 1 << $$0.ordinal()));
        }

        @azt
        protected boolean a(int $$0) {
            return (this.c & 1 << $$0) > 0;
        }

        boolean a() {
            return this.c != 0;
        }

        public int hashCode() {
            return this.a.f().hashCode();
        }

        public boolean equals(Object $$0) {
            if (!($$0 instanceof d)) {
                return false;
            }
            d $$1 = (d)$$0;
            return this.a.f().equals($$1.a.f());
        }
    }

    static final class a
    extends Record {
        final LongSet a;
        final BlockingQueue<gia.b> b;

        public a() {
            this((LongSet)new LongOpenHashSet(), new LinkedBlockingQueue<gia.b>());
        }

        private a(LongSet $$0, BlockingQueue<gia.b> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "chunksWhichReceivedNeighbors;sectionsToPropagateFrom", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "chunksWhichReceivedNeighbors;sectionsToPropagateFrom", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "chunksWhichReceivedNeighbors;sectionsToPropagateFrom", "a", "b"}, this, $$0);
        }

        public LongSet a() {
            return this.a;
        }

        public BlockingQueue<gia.b> b() {
            return this.b;
        }
    }

    static class e {
        private final d[] a;

        e(int $$0) {
            this.a = new d[$$0];
        }

        public void a(gia.b $$0, d $$1) {
            this.a[$$0.b] = $$1;
        }

        @Nullable
        public d a(gia.b $$0) {
            int $$1 = $$0.b;
            if ($$1 < 0 || $$1 >= this.a.length) {
                return null;
            }
            return this.a[$$1];
        }
    }
}

