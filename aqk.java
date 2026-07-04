/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Sets
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.longs.Long2ByteMap
 *  it.unimi.dsi.fastutil.longs.Long2ByteMap$Entry
 *  it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2IntMap
 *  it.unimi.dsi.fastutil.longs.Long2IntMaps
 *  it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  it.unimi.dsi.fastutil.objects.ObjectOpenHashSet
 *  it.unimi.dsi.fastutil.objects.ObjectSet
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntMap;
import it.unimi.dsi.fastutil.longs.Long2IntMaps;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public abstract class aqk {
    static final Logger a = LogUtils.getLogger();
    static final int b = aqa.a(aql.d);
    private static final int c = 4;
    final Long2ObjectMap<ObjectSet<aqv>> d = new Long2ObjectOpenHashMap();
    final Long2ObjectOpenHashMap<azg<aqy<?>>> e = new Long2ObjectOpenHashMap();
    private final a f = new a();
    private final b g = new b(8);
    private final ara h = new ara();
    private final c i = new c(32);
    final Set<apz> j = Sets.newHashSet();
    final aqe k;
    final bpj<aqe.a<Runnable>> l;
    final bpj<aqe.b> m;
    final LongSet n = new LongOpenHashSet();
    final Executor o;
    private long p;
    private int q = 10;

    protected aqk(Executor $$0, Executor $$1) {
        aqe $$3;
        bpj<Runnable> $$2 = bpj.a("player ticket throttler", $$1::execute);
        this.k = $$3 = new aqe((List<bpj<?>>)ImmutableList.of($$2), $$0, 4);
        this.l = $$3.a($$2, true);
        this.m = $$3.a($$2);
        this.o = $$1;
    }

    protected void a() {
        ++this.p;
        ObjectIterator $$0 = this.e.long2ObjectEntrySet().fastIterator();
        while ($$0.hasNext()) {
            Long2ObjectMap.Entry $$1 = (Long2ObjectMap.Entry)$$0.next();
            Iterator $$2 = ((azg)$$1.getValue()).iterator();
            boolean $$3 = false;
            while ($$2.hasNext()) {
                aqy $$4 = (aqy)$$2.next();
                if (!$$4.b(this.p)) continue;
                $$2.remove();
                $$3 = true;
                this.h.b($$1.getLongKey(), $$4);
            }
            if ($$3) {
                this.f.b($$1.getLongKey(), aqk.a((azg)$$1.getValue()), false);
            }
            if (!((azg)$$1.getValue()).isEmpty()) continue;
            $$0.remove();
        }
    }

    private static int a(azg<aqy<?>> $$0) {
        return !$$0.isEmpty() ? $$0.b().b() : aqa.b + 1;
    }

    protected abstract boolean a(long var1);

    @Nullable
    protected abstract apz b(long var1);

    @Nullable
    protected abstract apz a(long var1, int var3, @Nullable apz var4, int var5);

    public boolean a(aqb $$02) {
        boolean $$2;
        this.g.a();
        this.h.a();
        this.i.a();
        int $$12 = Integer.MAX_VALUE - this.f.a(Integer.MAX_VALUE);
        boolean bl2 = $$2 = $$12 != 0;
        if ($$2) {
            // empty if block
        }
        if (!this.j.isEmpty()) {
            this.j.forEach($$1 -> $$1.a($$02));
            this.j.forEach($$1 -> $$1.a($$02, this.o));
            this.j.clear();
            return true;
        }
        if (!this.n.isEmpty()) {
            LongIterator $$3 = this.n.iterator();
            while ($$3.hasNext()) {
                long $$4 = $$3.nextLong();
                if (!this.g($$4).stream().anyMatch($$0 -> $$0.a() == aqz.c)) continue;
                apz $$5 = $$02.a($$4);
                if ($$5 == null) {
                    throw new IllegalStateException();
                }
                CompletableFuture<aqc<dvi>> $$6 = $$5.b();
                $$6.thenAccept($$1 -> this.o.execute(() -> this.m.a(aqe.a(() -> {}, $$4, false))));
            }
            this.n.clear();
        }
        return $$2;
    }

    void a(long $$0, aqy<?> $$1) {
        azg<aqy<?>> $$2 = this.g($$0);
        int $$3 = aqk.a($$2);
        aqy<?> $$4 = $$2.a($$1);
        $$4.a(this.p);
        if ($$1.b() < $$3) {
            this.f.b($$0, $$1.b(), true);
        }
    }

    void b(long $$0, aqy<?> $$1) {
        azg<aqy<?>> $$2 = this.g($$0);
        if ($$2.remove($$1)) {
            // empty if block
        }
        if ($$2.isEmpty()) {
            this.e.remove($$0);
        }
        this.f.b($$0, aqk.a($$2), false);
    }

    public <T> void a(aqz<T> $$0, dcd $$1, int $$2, T $$3) {
        this.a($$1.a(), new aqy<T>($$0, $$2, $$3));
    }

    public <T> void b(aqz<T> $$0, dcd $$1, int $$2, T $$3) {
        aqy<T> $$4 = new aqy<T>($$0, $$2, $$3);
        this.b($$1.a(), $$4);
    }

    public <T> void c(aqz<T> $$0, dcd $$1, int $$2, T $$3) {
        aqy<T> $$4 = new aqy<T>($$0, aqa.a(aql.b) - $$2, $$3);
        long $$5 = $$1.a();
        this.a($$5, $$4);
        this.h.a($$5, $$4);
    }

    public <T> void d(aqz<T> $$0, dcd $$1, int $$2, T $$3) {
        aqy<T> $$4 = new aqy<T>($$0, aqa.a(aql.b) - $$2, $$3);
        long $$5 = $$1.a();
        this.b($$5, $$4);
        this.h.b($$5, $$4);
    }

    private azg<aqy<?>> g(long $$02) {
        return (azg)this.e.computeIfAbsent($$02, $$0 -> azg.a(4));
    }

    protected void a(dcd $$0, boolean $$1) {
        aqy<dcd> $$2 = new aqy<dcd>(aqz.d, aqb.c, $$0);
        long $$3 = $$0.a();
        if ($$1) {
            this.a($$3, $$2);
            this.h.a($$3, $$2);
        } else {
            this.b($$3, $$2);
            this.h.b($$3, $$2);
        }
    }

    public void a(kf $$02, aqv $$1) {
        dcd $$2 = $$02.r();
        long $$3 = $$2.a();
        ((ObjectSet)this.d.computeIfAbsent($$3, $$0 -> new ObjectOpenHashSet())).add((Object)$$1);
        this.g.b($$3, 0, true);
        this.i.b($$3, 0, true);
        this.h.a(aqz.c, $$2, this.g(), $$2);
    }

    public void b(kf $$0, aqv $$1) {
        dcd $$2 = $$0.r();
        long $$3 = $$2.a();
        ObjectSet $$4 = (ObjectSet)this.d.get($$3);
        $$4.remove((Object)$$1);
        if ($$4.isEmpty()) {
            this.d.remove($$3);
            this.g.b($$3, Integer.MAX_VALUE, false);
            this.i.b($$3, Integer.MAX_VALUE, false);
            this.h.b(aqz.c, $$2, this.g(), $$2);
        }
    }

    private int g() {
        return Math.max(0, aqa.a(aql.d) - this.q);
    }

    public boolean c(long $$0) {
        return aqa.d(this.h.c($$0));
    }

    public boolean d(long $$0) {
        return aqa.e(this.h.c($$0));
    }

    protected String e(long $$0) {
        azg $$1 = (azg)this.e.get($$0);
        if ($$1 == null || $$1.isEmpty()) {
            return "no_ticket";
        }
        return ((aqy)$$1.b()).toString();
    }

    protected void a(int $$0) {
        this.i.a($$0);
    }

    public void b(int $$0) {
        if ($$0 != this.q) {
            this.q = $$0;
            this.h.a(this.g());
        }
    }

    public int b() {
        this.g.a();
        return this.g.a.size();
    }

    public boolean f(long $$0) {
        this.g.a();
        return this.g.a.containsKey($$0);
    }

    public String c() {
        return this.k.b();
    }

    private void a(String $$0) {
        try (FileOutputStream $$1 = new FileOutputStream(new File($$0));){
            for (Long2ObjectMap.Entry $$2 : this.e.long2ObjectEntrySet()) {
                dcd $$3 = new dcd($$2.getLongKey());
                for (aqy $$4 : (azg)$$2.getValue()) {
                    $$1.write(($$3.e + "\t" + $$3.f + "\t" + String.valueOf($$4.a()) + "\t" + $$4.b() + "\t\n").getBytes(StandardCharsets.UTF_8));
                }
            }
        }
        catch (IOException $$5) {
            a.error("Failed to dump tickets to {}", (Object)$$0, (Object)$$5);
        }
    }

    @VisibleForTesting
    ara d() {
        return this.h;
    }

    public void e() {
        ImmutableSet $$0 = ImmutableSet.of(aqz.g, aqz.f);
        ObjectIterator $$1 = this.e.long2ObjectEntrySet().fastIterator();
        while ($$1.hasNext()) {
            Long2ObjectMap.Entry $$2 = (Long2ObjectMap.Entry)$$1.next();
            Iterator $$3 = ((azg)$$2.getValue()).iterator();
            boolean $$4 = false;
            while ($$3.hasNext()) {
                aqy $$5 = (aqy)$$3.next();
                if ($$0.contains($$5.a())) continue;
                $$3.remove();
                $$4 = true;
                this.h.b($$2.getLongKey(), $$5);
            }
            if ($$4) {
                this.f.b($$2.getLongKey(), aqk.a((azg)$$2.getValue()), false);
            }
            if (!((azg)$$2.getValue()).isEmpty()) continue;
            $$1.remove();
        }
    }

    public boolean f() {
        return !this.e.isEmpty();
    }

    class a
    extends aqf {
        private static final int b = aqa.b + 1;

        public a() {
            super(b + 1, 16, 256);
        }

        @Override
        protected int b(long $$0) {
            azg $$1 = (azg)aqk.this.e.get($$0);
            if ($$1 == null) {
                return Integer.MAX_VALUE;
            }
            if ($$1.isEmpty()) {
                return Integer.MAX_VALUE;
            }
            return ((aqy)$$1.b()).b();
        }

        @Override
        protected int c(long $$0) {
            apz $$1;
            if (!aqk.this.a($$0) && ($$1 = aqk.this.b($$0)) != null) {
                return $$1.i();
            }
            return b;
        }

        @Override
        protected void a(long $$0, int $$1) {
            int $$3;
            apz $$2 = aqk.this.b($$0);
            int n2 = $$3 = $$2 == null ? b : $$2.i();
            if ($$3 == $$1) {
                return;
            }
            if (($$2 = aqk.this.a($$0, $$1, $$2, $$3)) != null) {
                aqk.this.j.add($$2);
            }
        }

        public int a(int $$0) {
            return this.b($$0);
        }
    }

    class b
    extends aqf {
        protected final Long2ByteMap a;
        protected final int b;

        protected b(int $$0) {
            super($$0 + 2, 16, 256);
            this.a = new Long2ByteOpenHashMap();
            this.b = $$0;
            this.a.defaultReturnValue((byte)($$0 + 2));
        }

        @Override
        protected int c(long $$0) {
            return this.a.get($$0);
        }

        @Override
        protected void a(long $$0, int $$1) {
            byte $$3;
            if ($$1 > this.b) {
                byte $$2 = this.a.remove($$0);
            } else {
                $$3 = this.a.put($$0, (byte)$$1);
            }
            this.a($$0, (int)$$3, $$1);
        }

        protected void a(long $$0, int $$1, int $$2) {
        }

        @Override
        protected int b(long $$0) {
            return this.d($$0) ? 0 : Integer.MAX_VALUE;
        }

        private boolean d(long $$0) {
            ObjectSet $$1 = (ObjectSet)aqk.this.d.get($$0);
            return $$1 != null && !$$1.isEmpty();
        }

        public void a() {
            this.b(Integer.MAX_VALUE);
        }

        private void a(String $$0) {
            try (FileOutputStream $$1 = new FileOutputStream(new File($$0));){
                for (Long2ByteMap.Entry $$2 : this.a.long2ByteEntrySet()) {
                    dcd $$3 = new dcd($$2.getLongKey());
                    String $$4 = Byte.toString($$2.getByteValue());
                    $$1.write(($$3.e + "\t" + $$3.f + "\t" + $$4 + "\n").getBytes(StandardCharsets.UTF_8));
                }
            }
            catch (IOException $$5) {
                a.error("Failed to dump chunks to {}", (Object)$$0, (Object)$$5);
            }
        }
    }

    class c
    extends b {
        private int g;
        private final Long2IntMap h;
        private final LongSet i;

        protected c(int $$0) {
            super($$0);
            this.h = Long2IntMaps.synchronize((Long2IntMap)new Long2IntOpenHashMap());
            this.i = new LongOpenHashSet();
            this.g = 0;
            this.h.defaultReturnValue($$0 + 2);
        }

        @Override
        protected void a(long $$0, int $$1, int $$2) {
            this.i.add($$0);
        }

        public void a(int $$0) {
            for (Long2ByteMap.Entry $$1 : this.a.long2ByteEntrySet()) {
                byte $$2 = $$1.getByteValue();
                long $$3 = $$1.getLongKey();
                this.a($$3, $$2, this.c($$2), $$2 <= $$0);
            }
            this.g = $$0;
        }

        private void a(long $$0, int $$1, boolean $$2, boolean $$3) {
            if ($$2 != $$3) {
                aqy<dcd> $$4 = new aqy<dcd>(aqz.c, b, new dcd($$0));
                if ($$3) {
                    aqk.this.l.a(aqe.a(() -> aqk.this.o.execute(() -> {
                        if (this.c(this.c($$0))) {
                            aqk.this.a($$0, $$4);
                            aqk.this.n.add($$0);
                        } else {
                            aqk.this.m.a(aqe.a(() -> {}, $$0, false));
                        }
                    }), $$0, () -> $$1));
                } else {
                    aqk.this.m.a(aqe.a(() -> aqk.this.o.execute(() -> aqk.this.b($$0, $$4)), $$0, true));
                }
            }
        }

        @Override
        public void a() {
            super.a();
            if (!this.i.isEmpty()) {
                LongIterator $$0 = this.i.iterator();
                while ($$0.hasNext()) {
                    int $$3;
                    long $$12 = $$0.nextLong();
                    int $$2 = this.h.get($$12);
                    if ($$2 == ($$3 = this.c($$12))) continue;
                    aqk.this.k.onLevelChange(new dcd($$12), () -> this.h.get($$12), $$3, $$1 -> {
                        if ($$1 >= this.h.defaultReturnValue()) {
                            this.h.remove($$12);
                        } else {
                            this.h.put($$12, $$1);
                        }
                    });
                    this.a($$12, $$3, this.c($$2), this.c($$3));
                }
                this.i.clear();
            }
        }

        private boolean c(int $$0) {
            return $$0 <= this.g;
        }
    }
}

