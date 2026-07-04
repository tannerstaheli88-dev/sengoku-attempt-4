/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  com.google.common.collect.Sets
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ByteMap
 *  it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2LongMap
 *  it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.slf4j.Logger;

public class aqb
extends dwj
implements apz.b,
aqm {
    private static final aqc<List<duy>> f = aqc.a("Unloaded chunks found in range");
    private static final CompletableFuture<aqc<List<duy>>> g = CompletableFuture.completedFuture(f);
    private static final byte h = -1;
    private static final byte i = 0;
    private static final byte j = 1;
    private static final Logger k = LogUtils.getLogger();
    private static final int l = 200;
    private static final int m = 20;
    private static final int n = 10000;
    public static final int a = 2;
    public static final int b = 32;
    public static final int c = aqa.a(aql.d);
    private final Long2ObjectLinkedOpenHashMap<apz> o = new Long2ObjectLinkedOpenHashMap();
    private volatile Long2ObjectLinkedOpenHashMap<apz> p = this.o.clone();
    private final Long2ObjectLinkedOpenHashMap<apz> q = new Long2ObjectLinkedOpenHashMap();
    private final List<apy> r = new ArrayList<apy>();
    final aqu s;
    private final aqx t;
    private final bph<Runnable> u;
    private final dzm v;
    private final dva w;
    private final Supplier<eqz> x;
    private final ces y;
    final LongSet z = new LongOpenHashSet();
    private boolean A;
    private final aqe B;
    private final bpj<aqe.a<Runnable>> C;
    private final bpj<aqe.a<Runnable>> D;
    private final ard E;
    private final dxf F;
    private final a G;
    private final AtomicInteger H = new AtomicInteger();
    private final String I;
    private final aqo J = new aqo();
    private final Int2ObjectMap<b> K = new Int2ObjectOpenHashMap();
    private final Long2ByteMap L = new Long2ByteOpenHashMap();
    private final Long2LongMap M = new Long2LongOpenHashMap();
    private final Queue<Runnable> N = Queues.newConcurrentLinkedQueue();
    private int O;
    private final dwe P;

    public aqb(aqu $$0, erf.c $$1, DataFixer $$2, enu $$3, Executor $$4, bph<Runnable> $$5, dvl $$6, duz $$7, ard $$8, dxf $$9, Supplier<eqz> $$10, int $$11, boolean $$12) {
        super(new dws($$1.f(), $$0.af(), "chunk"), $$1.a($$0.af()).resolve("region"), $$2, $$12);
        Path $$13 = $$1.a($$0.af());
        this.I = $$13.getFileName().toString();
        this.s = $$0;
        ka $$14 = $$0.H_();
        long $$15 = $$0.C();
        if ($$7 instanceof dzb) {
            dzb $$16 = (dzb)$$7;
            this.v = dzm.a($$16.h().a(), $$14.b(lu.aP), $$15);
        } else {
            this.v = dzm.a(dzd.e(), $$14.b(lu.aP), $$15);
        }
        this.w = $$7.a($$14.b(lu.aT), this.v, $$15);
        this.u = $$5;
        bpk<Runnable> $$17 = bpk.a($$4, "worldgen");
        bpj<Runnable> $$18 = bpj.a("main", $$5::i);
        this.E = $$8;
        this.F = $$9;
        bpk<Runnable> $$19 = bpk.a($$4, "light");
        this.B = new aqe((List<bpj<?>>)ImmutableList.of($$17, $$18, $$19), $$4, Integer.MAX_VALUE);
        this.C = this.B.a($$17, false);
        this.D = this.B.a($$18, false);
        this.t = new aqx($$6, this, this.s.D_().g(), $$19, this.B.a($$19, false));
        this.G = new a($$4, $$5);
        this.x = $$10;
        this.y = new ces(new dws($$1.f(), $$0.af(), "poi"), $$13.resolve("poi"), $$2, $$12, $$14, $$0.o(), $$0);
        this.a($$11);
        this.P = new dwe($$0, $$7, $$3, this.t, this.D);
    }

    protected duz a() {
        return this.P.b();
    }

    protected dva b() {
        return this.w;
    }

    protected dzm c() {
        return this.v;
    }

    private static double a(dcd $$0, bsr $$1) {
        double $$2 = kf.a($$0.e, 8);
        double $$3 = kf.a($$0.f, 8);
        double $$4 = $$2 - $$1.dt();
        double $$5 = $$3 - $$1.dz();
        return $$4 * $$4 + $$5 * $$5;
    }

    boolean a(aqv $$0, int $$1, int $$2) {
        return $$0.X().a($$1, $$2) && !$$0.c.g.a(dcd.c($$1, $$2));
    }

    private boolean b(aqv $$0, int $$1, int $$2) {
        if (!this.a($$0, $$1, $$2)) {
            return false;
        }
        for (int $$3 = -1; $$3 <= 1; ++$$3) {
            for (int $$4 = -1; $$4 <= 1; ++$$4) {
                if ($$3 == 0 && $$4 == 0 || this.a($$0, $$1 + $$3, $$2 + $$4)) continue;
                return true;
            }
        }
        return false;
    }

    protected aqx d() {
        return this.t;
    }

    @Nullable
    protected apz a(long $$0) {
        return (apz)this.o.get($$0);
    }

    @Nullable
    protected apz b(long $$0) {
        return (apz)this.p.get($$0);
    }

    protected IntSupplier c(long $$0) {
        return () -> {
            apz $$1 = this.b($$0);
            if ($$1 == null) {
                return aqd.a - 1;
            }
            return Math.min($$1.j(), aqd.a - 1);
        };
    }

    public String a(dcd $$0) {
        apz $$1 = this.b($$0.a());
        if ($$1 == null) {
            return "null";
        }
        String $$2 = $$1.i() + "\n";
        dvz $$3 = $$1.u();
        duy $$4 = $$1.p();
        if ($$3 != null) {
            $$2 = $$2 + "St: \u00a7" + $$3.b() + String.valueOf($$3) + "\u00a7r\n";
        }
        if ($$4 != null) {
            $$2 = $$2 + "Ch: \u00a7" + $$4.j().b() + String.valueOf($$4.j()) + "\u00a7r\n";
        }
        aql $$5 = $$1.s();
        $$2 = $$2 + String.valueOf('\u00a7') + $$5.ordinal() + String.valueOf((Object)$$5);
        return $$2 + "\u00a7r";
    }

    private CompletableFuture<aqc<List<duy>>> a(apz $$02, int $$1, IntFunction<dvz> $$2) {
        if ($$1 == 0) {
            dvz $$3 = $$2.apply(0);
            return $$02.a($$3, this).thenApply($$0 -> $$0.a(List::of));
        }
        ArrayList<CompletableFuture<aqc<duy>>> $$4 = new ArrayList<CompletableFuture<aqc<duy>>>();
        dcd $$5 = $$02.r();
        for (int $$6 = -$$1; $$6 <= $$1; ++$$6) {
            for (int $$7 = -$$1; $$7 <= $$1; ++$$7) {
                int $$8 = Math.max(Math.abs($$7), Math.abs($$6));
                long $$9 = dcd.c($$5.e + $$7, $$5.f + $$6);
                apz $$10 = this.a($$9);
                if ($$10 == null) {
                    return g;
                }
                dvz $$11 = $$2.apply($$8);
                $$4.add($$10.a($$11, this));
            }
        }
        return ad.d($$4).thenApply($$0 -> {
            ArrayList $$1 = Lists.newArrayList();
            for (aqc $$2 : $$0) {
                if ($$2 == null) {
                    throw this.a(new IllegalStateException("At least one of the chunk futures were null"), "n/a");
                }
                duy $$3 = $$2.b(null);
                if ($$3 == null) {
                    return f;
                }
                $$1.add($$3);
            }
            return aqc.a($$1);
        });
    }

    public z a(IllegalStateException $$0, String $$12) {
        StringBuilder $$2 = new StringBuilder();
        Consumer<apz> $$3 = $$1 -> $$1.t().forEach($$2 -> {
            dvz $$3 = (dvz)$$2.getFirst();
            CompletableFuture $$4 = (CompletableFuture)$$2.getSecond();
            if ($$4 != null && $$4.isDone() && $$4.join() == null) {
                $$2.append($$1.r()).append(" - status: ").append($$3).append(" future: ").append($$4).append(System.lineSeparator());
            }
        });
        $$2.append("Updating:").append(System.lineSeparator());
        this.o.values().forEach($$3);
        $$2.append("Visible:").append(System.lineSeparator());
        this.p.values().forEach($$3);
        o $$4 = o.a($$0, "Chunk loading");
        p $$5 = $$4.a("Chunk loading");
        $$5.a("Details", $$12);
        $$5.a("Futures", $$2);
        return new z($$4);
    }

    public CompletableFuture<aqc<dvi>> a(apz $$03) {
        return this.a($$03, 2, (int $$0) -> dvz.n).thenApplyAsync($$02 -> $$02.a((T $$0) -> (dvi)$$0.get($$0.size() / 2)), (Executor)this.u);
    }

    @Nullable
    apz a(long $$0, int $$1, @Nullable apz $$2, int $$3) {
        if (!aqa.f($$3) && !aqa.f($$1)) {
            return $$2;
        }
        if ($$2 != null) {
            $$2.a($$1);
        }
        if ($$2 != null) {
            if (!aqa.f($$1)) {
                this.z.add($$0);
            } else {
                this.z.remove($$0);
            }
        }
        if (aqa.f($$1) && $$2 == null) {
            $$2 = (apz)this.q.remove($$0);
            if ($$2 != null) {
                $$2.a($$1);
            } else {
                $$2 = new apz(new dcd($$0), $$1, this.s, this.t, this.B, this);
            }
            this.o.put($$0, (Object)$$2);
            this.A = true;
        }
        return $$2;
    }

    @Override
    public void close() throws IOException {
        try {
            this.B.close();
            this.y.close();
        }
        finally {
            super.close();
        }
    }

    protected void a(boolean $$02) {
        if ($$02) {
            List<apz> $$12 = this.p.values().stream().filter(apz::k).peek(apz::l).toList();
            MutableBoolean $$2 = new MutableBoolean();
            do {
                $$2.setFalse();
                $$12.stream().map($$0 -> {
                    this.u.b($$0::h);
                    return $$0.p();
                }).filter($$0 -> $$0 instanceof dvh || $$0 instanceof dvi).filter(this::a).forEach($$1 -> $$2.setTrue());
            } while ($$2.isTrue());
            this.b(() -> true);
            this.o();
        } else {
            this.p.values().forEach(this::d);
        }
    }

    protected void a(BooleanSupplier $$0) {
        bnf $$1 = this.s.ag();
        $$1.a("poi");
        this.y.a($$0);
        $$1.b("chunk_unload");
        if (!this.s.t()) {
            this.b($$0);
        }
        $$1.c();
    }

    public boolean e() {
        return this.t.K_() || !this.q.isEmpty() || !this.o.isEmpty() || this.y.a() || !this.z.isEmpty() || !this.N.isEmpty() || this.B.a() || this.G.f();
    }

    private void b(BooleanSupplier $$0) {
        Runnable $$6;
        LongIterator $$1 = this.z.iterator();
        int $$2 = 0;
        while ($$1.hasNext() && ($$0.getAsBoolean() || $$2 < 200 || this.z.size() > 2000)) {
            long $$3 = $$1.nextLong();
            apz $$4 = (apz)this.o.get($$3);
            if ($$4 != null) {
                if ($$4.o() != 0) continue;
                this.o.remove($$3);
                this.q.put($$3, (Object)$$4);
                this.A = true;
                ++$$2;
                this.a($$3, $$4);
            }
            $$1.remove();
        }
        for (int $$5 = Math.max(0, this.N.size() - 2000); ($$0.getAsBoolean() || $$5 > 0) && ($$6 = this.N.poll()) != null; --$$5) {
            $$6.run();
        }
        int $$7 = 0;
        ObjectIterator $$8 = this.p.values().iterator();
        while ($$7 < 20 && $$0.getAsBoolean() && $$8.hasNext()) {
            if (!this.d((apz)$$8.next())) continue;
            ++$$7;
        }
    }

    private void a(long $$0, apz $$12) {
        ((CompletableFuture)$$12.g().thenRunAsync(() -> {
            if (!$$12.h()) {
                this.a($$0, $$12);
                return;
            }
            duy $$2 = $$12.p();
            if (this.q.remove($$0, (Object)$$12) && $$2 != null) {
                if ($$2 instanceof dvi) {
                    dvi $$3 = (dvi)$$2;
                    $$3.c(false);
                }
                this.a($$2);
                if ($$2 instanceof dvi) {
                    dvi $$4 = (dvi)$$2;
                    this.s.a($$4);
                }
                this.t.a($$2.f());
                this.t.b();
                this.E.a($$2.f(), null);
                this.M.remove($$2.f().a());
            }
        }, this.N::add)).whenComplete(($$1, $$2) -> {
            if ($$2 != null) {
                k.error("Failed to save chunk {}", (Object)$$12.r(), $$2);
            }
        });
    }

    protected boolean f() {
        if (!this.A) {
            return false;
        }
        this.p = this.o.clone();
        this.A = false;
        return true;
    }

    private CompletableFuture<duy> f(dcd $$0) {
        return ((CompletableFuture)((CompletableFuture)this.j($$0).thenApply($$12 -> $$12.filter($$1 -> {
            boolean $$2 = aqb.b($$1);
            if (!$$2) {
                k.error("Chunk file at {} is missing level data, skipping", (Object)$$0);
            }
            return $$2;
        }))).thenApplyAsync($$1 -> {
            this.s.ag().d("chunkLoad");
            if ($$1.isPresent()) {
                dvs $$2 = dwi.a(this.s, this.y, this.q(), $$0, (ub)$$1.get());
                this.a($$0, ((duy)$$2).j().d());
                return $$2;
            }
            return this.g($$0);
        }, (Executor)this.u)).exceptionallyAsync($$1 -> this.a((Throwable)$$1, $$0), (Executor)this.u);
    }

    private static boolean b(ub $$0) {
        return $$0.b("Status", 8);
    }

    private duy a(Throwable $$0, dcd $$1) {
        boolean $$7;
        Throwable throwable;
        Throwable $$3;
        if ($$0 instanceof CompletionException) {
            CompletionException $$2 = (CompletionException)$$0;
            v0 = $$2.getCause();
        } else {
            v0 = $$3 = $$0;
        }
        if ($$3 instanceof z) {
            z $$4 = (z)$$3;
            throwable = $$4.getCause();
        } else {
            throwable = $$3;
        }
        Throwable $$5 = throwable;
        boolean $$6 = $$5 instanceof Error;
        boolean bl2 = $$7 = $$5 instanceof IOException || $$5 instanceof um;
        if (!$$6) {
            if (!$$7) {
                // empty if block
            }
        } else {
            o $$8 = o.a($$0, "Exception loading chunk");
            p $$9 = $$8.a("Chunk being loaded");
            $$9.a("pos", $$1);
            this.h($$1);
            throw new z($$8);
        }
        this.s.o().a($$5, this.q(), $$1);
        return this.g($$1);
    }

    private duy g(dcd $$0) {
        this.h($$0);
        return new dvs($$0, dvv.a, this.s, this.s.H_().d(lu.aF), null);
    }

    private void h(dcd $$0) {
        this.L.put($$0.a(), (byte)-1);
    }

    private byte a(dcd $$0, dwd $$1) {
        return this.L.put($$0.a(), $$1 == dwd.a ? (byte)-1 : 1);
    }

    @Override
    public aqn d(long $$0) {
        apz $$1 = (apz)this.o.get($$0);
        $$1.m();
        return $$1;
    }

    @Override
    public void a(aqn $$0) {
        $$0.n();
    }

    @Override
    public CompletableFuture<duy> a(aqn $$0, dwc $$1, azi<aqn> $$2) {
        dcd $$3 = $$0.r();
        if ($$1.a() == dvz.c) {
            return this.f($$3);
        }
        try {
            aqn $$4 = $$2.a($$3.e, $$3.f);
            duy $$5 = $$4.a($$1.a().c());
            if ($$5 == null) {
                throw new IllegalStateException("Parent chunk missing");
            }
            CompletableFuture<duy> $$6 = $$1.a(this.P, $$2, $$5);
            this.E.a($$3, $$1.a());
            return $$6;
        }
        catch (Exception $$7) {
            $$7.getStackTrace();
            o $$8 = o.a($$7, "Exception generating new chunk");
            p $$9 = $$8.a("Chunk to be generated");
            $$9.a("Status being generated", () -> $$1.a().f());
            $$9.a("Location", String.format(Locale.ROOT, "%d,%d", $$3.e, $$3.f));
            $$9.a("Position hash", dcd.c($$3.e, $$3.f));
            $$9.a("Generator", this.a());
            this.u.execute(() -> {
                throw new z($$8);
            });
            throw new z($$8);
        }
    }

    @Override
    public apy a(dvz $$0, dcd $$1) {
        apy $$2 = apy.a((aqm)this, $$0, $$1);
        this.r.add($$2);
        return $$2;
    }

    private void a(apy $$0) {
        this.C.a(aqe.a($$0.c(), () -> {
            CompletableFuture<?> $$1 = $$0.a();
            if ($$1 == null) {
                return;
            }
            $$1.thenRun(() -> this.a($$0));
        }));
    }

    @Override
    public void g() {
        this.r.forEach(this::a);
        this.r.clear();
    }

    public CompletableFuture<aqc<dvi>> b(apz $$03) {
        CompletableFuture<aqc<List<duy>>> $$12 = this.a($$03, 1, (int $$0) -> dvz.n);
        CompletionStage $$2 = ((CompletableFuture)$$12.thenApplyAsync($$02 -> $$02.a((T $$0) -> (dvi)$$0.get($$0.size() / 2)), $$1 -> this.D.a(aqe.a((aqn)$$03, $$1)))).thenApplyAsync($$1 -> $$1.a((T $$12) -> {
            $$12.H();
            this.s.b((dvi)$$12);
            CompletableFuture<?> $$2 = $$03.f();
            if ($$2.isDone()) {
                this.a((dvi)$$12);
            } else {
                $$2.thenAcceptAsync($$1 -> this.a((dvi)$$12), (Executor)this.u);
            }
        }), (Executor)this.u);
        ((CompletableFuture)$$2).handle(($$0, $$1) -> {
            this.H.getAndIncrement();
            return null;
        });
        return $$2;
    }

    private void a(dvi $$0) {
        dcd $$1 = $$0.f();
        for (aqv $$2 : this.J.a()) {
            if (!$$2.X().a($$1)) continue;
            aqb.a($$2, $$0);
        }
    }

    public CompletableFuture<aqc<dvi>> c(apz $$0) {
        return this.a($$0, 1, aqa::b).thenApplyAsync($$02 -> $$02.a((T $$0) -> (dvi)$$0.get($$0.size() / 2)), $$1 -> this.D.a(aqe.a((aqn)$$0, $$1)));
    }

    public int h() {
        return this.H.get();
    }

    private boolean d(apz $$0) {
        if (!$$0.k() || !$$0.h()) {
            return false;
        }
        duy $$1 = $$0.p();
        if ($$1 instanceof dvh || $$1 instanceof dvi) {
            long $$2 = $$1.f().a();
            long $$3 = this.M.getOrDefault($$2, -1L);
            long $$4 = System.currentTimeMillis();
            if ($$4 < $$3) {
                return false;
            }
            boolean $$5 = this.a($$1);
            $$0.l();
            if ($$5) {
                this.M.put($$2, $$4 + 10000L);
            }
            return $$5;
        }
        return false;
    }

    private boolean a(duy $$0) {
        this.y.a($$0.f());
        if (!$$0.i()) {
            return false;
        }
        $$0.a(false);
        dcd $$12 = $$0.f();
        try {
            dvz $$2 = $$0.j();
            if ($$2.d() != dwd.b) {
                if (this.i($$12)) {
                    return false;
                }
                if ($$2 == dvz.c && $$0.g().values().stream().noneMatch(ejz::b)) {
                    return false;
                }
            }
            this.s.ag().d("chunkSave");
            ub $$3 = dwi.a(this.s, $$0);
            this.a($$12, $$3).exceptionally($$1 -> {
                this.s.o().b((Throwable)$$1, this.q(), $$12);
                return null;
            });
            this.a($$12, $$2.d());
            return true;
        }
        catch (Exception $$4) {
            this.s.o().b($$4, this.q(), $$12);
            return false;
        }
    }

    /*
     * WARNING - void declaration
     */
    private boolean i(dcd $$0) {
        void $$4;
        byte $$1 = this.L.get($$0.a());
        if ($$1 != 0) {
            return $$1 == 1;
        }
        try {
            ub $$2 = this.j($$0).join().orElse(null);
            if ($$2 == null) {
                this.h($$0);
                return false;
            }
        }
        catch (Exception $$3) {
            k.error("Failed to read chunk {}", (Object)$$0, (Object)$$3);
            this.h($$0);
            return false;
        }
        dwd $$5 = dwi.a((ub)$$4);
        return this.a($$0, $$5) == 1;
    }

    protected void a(int $$0) {
        int $$1 = ayo.a($$0, 2, 32);
        if ($$1 != this.O) {
            this.O = $$1;
            this.G.a(this.O);
            for (aqv $$2 : this.J.a()) {
                this.e($$2);
            }
        }
    }

    int b(aqv $$0) {
        return ayo.a($$0.F(), 2, this.O);
    }

    private void a(aqv $$0, dcd $$1) {
        dvi $$2 = this.e($$1.a());
        if ($$2 != null) {
            aqb.a($$0, $$2);
        }
    }

    private static void a(aqv $$0, dvi $$1) {
        $$0.c.g.a($$1);
    }

    private static void b(aqv $$0, dcd $$1) {
        $$0.c.g.a($$0, $$1);
    }

    @Nullable
    public dvi e(long $$0) {
        apz $$1 = this.b($$0);
        if ($$1 == null) {
            return null;
        }
        return $$1.e();
    }

    public int i() {
        return this.p.size();
    }

    public aqk j() {
        return this.G;
    }

    protected Iterable<apz> k() {
        return Iterables.unmodifiableIterable((Iterable)this.p.values());
    }

    void a(Writer $$02) throws IOException {
        axn $$1 = axn.a().a("x").a("z").a("level").a("in_memory").a("status").a("full_status").a("accessible_ready").a("ticking_ready").a("entity_ticking_ready").a("ticket").a("spawning").a("block_entity_count").a("ticking_ticket").a("ticking_level").a("block_ticks").a("fluid_ticks").a($$02);
        ara $$2 = this.G.d();
        for (Long2ObjectMap.Entry $$3 : this.p.long2ObjectEntrySet()) {
            long $$4 = $$3.getLongKey();
            dcd $$5 = new dcd($$4);
            apz $$6 = (apz)$$3.getValue();
            Optional<duy> $$7 = Optional.ofNullable($$6.p());
            Optional<Object> $$8 = $$7.flatMap($$0 -> $$0 instanceof dvi ? Optional.of((dvi)$$0) : Optional.empty());
            $$1.a($$5.e, $$5.f, $$6.i(), $$7.isPresent(), $$7.map(duy::j).orElse(null), $$8.map(dvi::D).orElse(null), aqb.a($$6.c()), aqb.a($$6.a()), aqb.a($$6.b()), this.G.e($$4), this.b($$5), $$8.map($$0 -> $$0.G().size()).orElse(0), $$2.d($$4), $$2.c($$4), $$8.map($$0 -> $$0.o().a()).orElse(0), $$8.map($$0 -> $$0.p().a()).orElse(0));
        }
    }

    private static String a(CompletableFuture<aqc<dvi>> $$0) {
        try {
            aqc $$1 = $$0.getNow(null);
            if ($$1 != null) {
                return $$1.a() ? "done" : "unloaded";
            }
            return "not completed";
        }
        catch (CompletionException $$2) {
            return "failed " + $$2.getCause().getMessage();
        }
        catch (CancellationException $$3) {
            return "cancelled";
        }
    }

    private CompletableFuture<Optional<ub>> j(dcd $$02) {
        return this.d($$02).thenApplyAsync($$0 -> $$0.map(this::c), (Executor)ad.g());
    }

    private ub c(ub $$0) {
        return this.a(this.s.af(), this.x, $$0, this.a().c());
    }

    boolean b(dcd $$0) {
        if (!this.G.f($$0.a())) {
            return false;
        }
        for (aqv $$1 : this.J.a()) {
            if (!this.c($$1, $$0)) continue;
            return true;
        }
        return false;
    }

    public List<aqv> c(dcd $$0) {
        long $$1 = $$0.a();
        if (!this.G.f($$1)) {
            return List.of();
        }
        ImmutableList.Builder $$2 = ImmutableList.builder();
        for (aqv $$3 : this.J.a()) {
            if (!this.c($$3, $$0)) continue;
            $$2.add((Object)$$3);
        }
        return $$2.build();
    }

    private boolean c(aqv $$0, dcd $$1) {
        if ($$0.R_()) {
            return false;
        }
        double $$2 = aqb.a($$1, $$0);
        return $$2 < 16384.0;
    }

    private boolean c(aqv $$0) {
        return $$0.R_() && !this.s.ab().b(dcs.r);
    }

    void a(aqv $$0, boolean $$1) {
        boolean $$2 = this.c($$0);
        boolean $$3 = this.J.d($$0);
        if ($$1) {
            this.J.a($$0, $$2);
            this.d($$0);
            if (!$$2) {
                this.G.a(kf.a($$0), $$0);
            }
            $$0.a(aqg.a);
            this.e($$0);
        } else {
            kf $$4 = $$0.W();
            this.J.a($$0);
            if (!$$3) {
                this.G.b($$4, $$0);
            }
            this.a($$0, aqg.a);
        }
    }

    private void d(aqv $$0) {
        kf $$1 = kf.a($$0);
        $$0.a($$1);
    }

    public void a(aqv $$0) {
        boolean $$6;
        for (b $$1 : this.K.values()) {
            if ($$1.c == $$0) {
                $$1.a(this.s.x());
                continue;
            }
            $$1.b($$0);
        }
        kf $$2 = $$0.W();
        kf $$3 = kf.a($$0);
        boolean $$4 = this.J.e($$0);
        boolean $$5 = this.c($$0);
        boolean bl2 = $$6 = $$2.s() != $$3.s();
        if ($$6 || $$4 != $$5) {
            this.d($$0);
            if (!$$4) {
                this.G.b($$2, $$0);
            }
            if (!$$5) {
                this.G.a($$3, $$0);
            }
            if (!$$4 && $$5) {
                this.J.b($$0);
            }
            if ($$4 && !$$5) {
                this.J.c($$0);
            }
            this.e($$0);
        }
    }

    private void e(aqv $$0) {
        aqg.a $$3;
        dcd $$1 = $$0.dq();
        int $$2 = this.b($$0);
        aqg aqg2 = $$0.X();
        if (aqg2 instanceof aqg.a && ($$3 = (aqg.a)aqg2).a().equals($$1) && $$3.b() == $$2) {
            return;
        }
        this.a($$0, aqg.a($$1, $$2));
    }

    private void a(aqv $$0, aqg $$12) {
        if ($$0.dO() != this.s) {
            return;
        }
        aqg $$2 = $$0.X();
        if ($$12 instanceof aqg.a) {
            aqg.a $$4;
            aqg.a $$3 = (aqg.a)$$12;
            if (!($$2 instanceof aqg.a) || !($$4 = (aqg.a)$$2).a().equals($$3.a())) {
                $$0.c.b(new aev($$3.a().e, $$3.a().f));
            }
        }
        aqg.a($$2, $$12, $$1 -> this.a($$0, (dcd)$$1), $$1 -> aqb.b($$0, $$1));
        $$0.a($$12);
    }

    @Override
    public List<aqv> a(dcd $$0, boolean $$1) {
        Set<aqv> $$2 = this.J.a();
        ImmutableList.Builder $$3 = ImmutableList.builder();
        for (aqv $$4 : $$2) {
            if ((!$$1 || !this.b($$4, $$0.e, $$0.f)) && ($$1 || !this.a($$4, $$0.e, $$0.f))) continue;
            $$3.add((Object)$$4);
        }
        return $$3.build();
    }

    protected void a(bsr $$0) {
        if ($$0 instanceof chy) {
            return;
        }
        bsx<?> $$1 = $$0.am();
        int $$2 = $$1.o() * 16;
        if ($$2 == 0) {
            return;
        }
        int $$3 = $$1.p();
        if (this.K.containsKey($$0.an())) {
            throw ad.b(new IllegalStateException("Entity is already tracked!"));
        }
        b $$4 = new b($$0, $$2, $$3, $$1.q());
        this.K.put($$0.an(), (Object)$$4);
        $$4.a(this.s.x());
        if ($$0 instanceof aqv) {
            aqv $$5 = (aqv)$$0;
            this.a($$5, true);
            for (b $$6 : this.K.values()) {
                if ($$6.c == $$5) continue;
                $$6.b($$5);
            }
        }
    }

    protected void b(bsr $$0) {
        b $$3;
        if ($$0 instanceof aqv) {
            aqv $$1 = (aqv)$$0;
            this.a($$1, false);
            for (b $$2 : this.K.values()) {
                $$2.a($$1);
            }
        }
        if (($$3 = (b)this.K.remove($$0.an())) != null) {
            $$3.a();
        }
    }

    protected void l() {
        for (aqv $$0 : this.J.a()) {
            this.e($$0);
        }
        ArrayList $$1 = Lists.newArrayList();
        List<aqv> $$2 = this.s.x();
        for (b $$3 : this.K.values()) {
            boolean $$6;
            kf $$4 = $$3.e;
            kf $$5 = kf.a($$3.c);
            boolean bl2 = $$6 = !Objects.equals($$4, $$5);
            if ($$6) {
                $$3.a($$2);
                bsr $$7 = $$3.c;
                if ($$7 instanceof aqv) {
                    $$1.add((aqv)$$7);
                }
                $$3.e = $$5;
            }
            if (!$$6 && !this.G.c($$5.r().a())) continue;
            $$3.b.a();
        }
        if (!$$1.isEmpty()) {
            for (b $$8 : this.K.values()) {
                $$8.a($$1);
            }
        }
    }

    public void a(bsr $$0, zg<?> $$1) {
        b $$2 = (b)this.K.get($$0.an());
        if ($$2 != null) {
            $$2.a($$1);
        }
    }

    protected void b(bsr $$0, zg<?> $$1) {
        b $$2 = (b)this.K.get($$0.an());
        if ($$2 != null) {
            $$2.b($$1);
        }
    }

    public void a(List<duy> $$02) {
        HashMap<aqv, List> $$12 = new HashMap<aqv, List>();
        for (duy $$2 : $$02) {
            dvi $$6;
            dcd $$3 = $$2.f();
            if ($$2 instanceof dvi) {
                dvi $$4;
                dvi $$5 = $$4 = (dvi)$$2;
            } else {
                $$6 = this.s.d($$3.e, $$3.f);
            }
            for (aqv $$7 : this.a($$3, false)) {
                $$12.computeIfAbsent($$7, $$0 -> new ArrayList()).add($$6);
            }
        }
        $$12.forEach(($$0, $$1) -> $$0.c.b(ack.a($$1)));
    }

    protected ces m() {
        return this.y;
    }

    public String n() {
        return this.I;
    }

    void a(dcd $$0, aql $$1) {
        this.F.onChunkStatusChange($$0, $$1);
    }

    public void a(dcd $$02, int $$1) {
        int $$2 = $$1 + 1;
        dcd.a($$02, $$2).forEach($$0 -> {
            apz $$1 = this.b($$0.a());
            if ($$1 != null) {
                $$1.a(this.t.a($$0.e, $$0.f));
            }
        });
    }

    class a
    extends aqk {
        protected a(Executor $$0, Executor $$1) {
            super($$0, $$1);
        }

        @Override
        protected boolean a(long $$0) {
            return aqb.this.z.contains($$0);
        }

        @Override
        @Nullable
        protected apz b(long $$0) {
            return aqb.this.a($$0);
        }

        @Override
        @Nullable
        protected apz a(long $$0, int $$1, @Nullable apz $$2, int $$3) {
            return aqb.this.a($$0, $$1, $$2, $$3);
        }
    }

    class b {
        final aqt b;
        final bsr c;
        private final int d;
        kf e;
        private final Set<arx> f = Sets.newIdentityHashSet();

        public b(bsr $$0, int $$1, int $$2, boolean $$3) {
            this.b = new aqt(aqb.this.s, $$0, $$2, $$3, this::a);
            this.c = $$0;
            this.d = $$1;
            this.e = kf.a($$0);
        }

        public boolean equals(Object $$0) {
            if ($$0 instanceof b) {
                return ((b)$$0).c.an() == this.c.an();
            }
            return false;
        }

        public int hashCode() {
            return this.c.an();
        }

        public void a(zg<?> $$0) {
            for (arx $$1 : this.f) {
                $$1.b($$0);
            }
        }

        public void b(zg<?> $$0) {
            this.a($$0);
            if (this.c instanceof aqv) {
                ((aqv)this.c).c.b($$0);
            }
        }

        public void a() {
            for (arx $$0 : this.f) {
                this.b.a($$0.o());
            }
        }

        public void a(aqv $$0) {
            if (this.f.remove($$0.c)) {
                this.b.a($$0);
            }
        }

        public void b(aqv $$0) {
            boolean $$6;
            if ($$0 == this.c) {
                return;
            }
            exc $$1 = $$0.dm().d(this.c.dm());
            int $$2 = aqb.this.b($$0);
            double $$4 = $$1.c * $$1.c + $$1.e * $$1.e;
            double $$3 = Math.min(this.b(), $$2 * 16);
            double $$5 = $$3 * $$3;
            boolean bl2 = $$6 = $$4 <= $$5 && this.c.a($$0) && aqb.this.a($$0, this.c.dq().e, this.c.dq().f);
            if ($$6) {
                if (this.f.add($$0.c)) {
                    this.b.b($$0);
                }
            } else if (this.f.remove($$0.c)) {
                this.b.a($$0);
            }
        }

        private int a(int $$0) {
            return aqb.this.s.o().b($$0);
        }

        private int b() {
            int $$0 = this.d;
            for (bsr $$1 : this.c.cW()) {
                int $$2 = $$1.am().o() * 16;
                if ($$2 <= $$0) continue;
                $$0 = $$2;
            }
            return this.a($$0);
        }

        public void a(List<aqv> $$0) {
            for (aqv $$1 : $$0) {
                this.b($$1);
            }
        }
    }
}

