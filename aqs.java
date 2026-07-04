/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.DataFixer
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.mojang.datafixers.DataFixer;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;

public class aqs
extends dvc {
    private static final List<dvz> b = dvz.a();
    private final aqk c;
    final aqu d;
    final Thread e;
    final aqx f;
    private final b g;
    public final aqb a;
    private final eqz h;
    private long i;
    private boolean j = true;
    private boolean k = true;
    private static final int l = 4;
    private final long[] m = new long[4];
    private final dvz[] n = new dvz[4];
    private final duy[] o = new duy[4];
    @Nullable
    @azt
    private ddh.d p;

    public aqs(aqu $$0, erf.c $$1, DataFixer $$2, enu $$3, Executor $$4, duz $$5, int $$6, int $$7, boolean $$8, ard $$9, dxf $$10, Supplier<eqz> $$11) {
        this.d = $$0;
        this.g = new b($$0);
        this.e = Thread.currentThread();
        File $$12 = $$1.a($$0.af()).resolve("data").toFile();
        $$12.mkdirs();
        this.h = new eqz($$12, $$2, $$0.H_());
        this.a = new aqb($$0, $$1, $$2, $$3, $$4, this.g, this, $$5, $$9, $$10, $$11, $$6, $$8);
        this.f = this.a.d();
        this.c = this.a.j();
        this.c.b($$7);
        this.r();
    }

    public aqx a() {
        return this.f;
    }

    @Nullable
    private apz b(long $$0) {
        return this.a.b($$0);
    }

    public int b() {
        return this.a.h();
    }

    private void a(long $$0, @Nullable duy $$1, dvz $$2) {
        for (int $$3 = 3; $$3 > 0; --$$3) {
            this.m[$$3] = this.m[$$3 - 1];
            this.n[$$3] = this.n[$$3 - 1];
            this.o[$$3] = this.o[$$3 - 1];
        }
        this.m[0] = $$0;
        this.n[0] = $$2;
        this.o[0] = $$1;
    }

    @Override
    @Nullable
    public duy a(int $$0, int $$1, dvz $$2, boolean $$3) {
        if (Thread.currentThread() != this.e) {
            return CompletableFuture.supplyAsync(() -> this.a($$0, $$1, $$2, $$3), this.g).join();
        }
        bnf $$4 = this.d.ag();
        $$4.d("getChunk");
        long $$5 = dcd.c($$0, $$1);
        for (int $$6 = 0; $$6 < 4; ++$$6) {
            duy $$7;
            if ($$5 != this.m[$$6] || $$2 != this.n[$$6] || ($$7 = this.o[$$6]) == null && $$3) continue;
            return $$7;
        }
        $$4.d("getChunkCacheMiss");
        CompletableFuture<aqc<duy>> $$8 = this.c($$0, $$1, $$2, $$3);
        this.g.b($$8::isDone);
        aqc<duy> $$9 = $$8.join();
        duy $$10 = $$9.b((duy)null);
        if ($$10 == null && $$3) {
            throw ad.b(new IllegalStateException("Chunk not there when requested: " + $$9.b()));
        }
        this.a($$5, $$10, $$2);
        return $$10;
    }

    @Override
    @Nullable
    public dvi a(int $$0, int $$1) {
        if (Thread.currentThread() != this.e) {
            return null;
        }
        this.d.ag().d("getChunkNow");
        long $$2 = dcd.c($$0, $$1);
        for (int $$3 = 0; $$3 < 4; ++$$3) {
            if ($$2 != this.m[$$3] || this.n[$$3] != dvz.n) continue;
            duy $$4 = this.o[$$3];
            return $$4 instanceof dvi ? (dvi)$$4 : null;
        }
        apz $$5 = this.b($$2);
        if ($$5 == null) {
            return null;
        }
        duy $$6 = $$5.b(dvz.n);
        if ($$6 != null) {
            this.a($$2, $$6, dvz.n);
            if ($$6 instanceof dvi) {
                return (dvi)$$6;
            }
        }
        return null;
    }

    private void r() {
        Arrays.fill(this.m, dcd.a);
        Arrays.fill(this.n, null);
        Arrays.fill(this.o, null);
    }

    public CompletableFuture<aqc<duy>> b(int $$02, int $$1, dvz $$2, boolean $$3) {
        CompletionStage $$6;
        boolean $$4;
        boolean bl2 = $$4 = Thread.currentThread() == this.e;
        if ($$4) {
            CompletableFuture<aqc<duy>> $$5 = this.c($$02, $$1, $$2, $$3);
            this.g.b($$5::isDone);
        } else {
            $$6 = CompletableFuture.supplyAsync(() -> this.c($$02, $$1, $$2, $$3), this.g).thenCompose($$0 -> $$0);
        }
        return $$6;
    }

    private CompletableFuture<aqc<duy>> c(int $$0, int $$1, dvz $$2, boolean $$3) {
        dcd $$4 = new dcd($$0, $$1);
        long $$5 = $$4.a();
        int $$6 = aqa.a($$2);
        apz $$7 = this.b($$5);
        if ($$3) {
            this.c.a(aqz.g, $$4, $$6, $$4);
            if (this.a($$7, $$6)) {
                bnf $$8 = this.d.ag();
                $$8.a("chunkLoad");
                this.s();
                $$7 = this.b($$5);
                $$8.c();
                if (this.a($$7, $$6)) {
                    throw ad.b(new IllegalStateException("No chunk holder after ticket has been added"));
                }
            }
        }
        if (this.a($$7, $$6)) {
            return aqn.c;
        }
        return $$7.a($$2, this.a);
    }

    private boolean a(@Nullable apz $$0, int $$1) {
        return $$0 == null || $$0.i() > $$1;
    }

    @Override
    public boolean b(int $$0, int $$1) {
        int $$3;
        apz $$2 = this.b(new dcd($$0, $$1).a());
        return !this.a($$2, $$3 = aqa.a(dvz.n));
    }

    @Override
    @Nullable
    public dvk c(int $$0, int $$1) {
        long $$2 = dcd.c($$0, $$1);
        apz $$3 = this.b($$2);
        if ($$3 == null) {
            return null;
        }
        return $$3.a(dvz.k.c());
    }

    public dcw c() {
        return this.d;
    }

    public boolean d() {
        return this.g.B();
    }

    boolean s() {
        boolean $$0 = this.c.a(this.a);
        boolean $$1 = this.a.f();
        this.a.g();
        if ($$0 || $$1) {
            this.r();
            return true;
        }
        return false;
    }

    public boolean a(long $$0) {
        apz $$1 = this.b($$0);
        if ($$1 == null) {
            return false;
        }
        if (!this.d.a($$0)) {
            return false;
        }
        return $$1.a().getNow(apz.a).a();
    }

    public void a(boolean $$0) {
        this.s();
        this.a.a($$0);
    }

    @Override
    public void close() throws IOException {
        this.a(true);
        this.f.close();
        this.a.close();
    }

    @Override
    public void a(BooleanSupplier $$0, boolean $$1) {
        this.d.ag().a("purge");
        if (this.d.s().i() || !$$1) {
            this.c.a();
        }
        this.s();
        this.d.ag().b("chunks");
        if ($$1) {
            this.t();
            this.a.l();
        }
        this.d.ag().b("unload");
        this.a.a($$0);
        this.d.ag().c();
        this.r();
    }

    private void t() {
        long $$02 = this.d.Z();
        long $$1 = $$02 - this.i;
        this.i = $$02;
        if (this.d.ai()) {
            return;
        }
        bnf $$2 = this.d.ag();
        $$2.a("pollingChunks");
        $$2.a("filteringLoadedChunks");
        ArrayList $$3 = Lists.newArrayListWithCapacity((int)this.a.i());
        for (apz $$4 : this.a.k()) {
            dvi $$5 = $$4.d();
            if ($$5 == null) continue;
            $$3.add(new a($$5, $$4));
        }
        if (this.d.s().i()) {
            ddh.d $$7;
            $$2.b("naturalSpawnCount");
            int $$6 = this.c.b();
            this.p = $$7 = ddh.a($$6, this.d.A(), this::a, new ddg(this.a));
            $$2.b("spawnAndTick");
            boolean $$8 = this.d.ab().b(dcs.e);
            ad.c($$3, this.d.z);
            int $$9 = this.d.ab().c(dcs.o);
            boolean $$10 = this.d.A_().c() % 400L == 0L;
            for (a $$11 : $$3) {
                dvi $$12 = $$11.a;
                dcd $$13 = $$12.f();
                if (!this.d.a($$13) || !this.a.b($$13)) continue;
                $$12.a($$1);
                if ($$8 && (this.j || this.k) && this.d.C_().a($$13)) {
                    ddh.a(this.d, $$12, $$7, this.k, this.j, $$10);
                }
                if (!this.d.a($$13.a())) continue;
                this.d.a($$12, $$9);
            }
            $$2.b("customSpawners");
            if ($$8) {
                this.d.a(this.j, this.k);
            }
        }
        $$2.b("broadcast");
        $$3.forEach($$0 -> $$0.b.a($$0.a));
        $$2.c();
        $$2.c();
    }

    private void a(long $$0, Consumer<dvi> $$1) {
        apz $$2 = this.b($$0);
        if ($$2 != null) {
            $$2.c().getNow(apz.a).a($$1);
        }
    }

    @Override
    public String e() {
        return Integer.toString(this.j());
    }

    @VisibleForTesting
    public int f() {
        return this.g.by();
    }

    public duz g() {
        return this.a.a();
    }

    public dva h() {
        return this.a.b();
    }

    public dzm i() {
        return this.a.c();
    }

    @Override
    public int j() {
        return this.a.i();
    }

    public void a(jd $$0) {
        int $$2;
        int $$1 = kf.a($$0.u());
        apz $$3 = this.b(dcd.c($$1, $$2 = kf.a($$0.w())));
        if ($$3 != null) {
            $$3.a($$0);
        }
    }

    @Override
    public void a(ddf $$0, kf $$1) {
        this.g.execute(() -> {
            apz $$2 = this.b($$1.r().a());
            if ($$2 != null) {
                $$2.a($$0, $$1.b());
            }
        });
    }

    public <T> void a(aqz<T> $$0, dcd $$1, int $$2, T $$3) {
        this.c.c($$0, $$1, $$2, $$3);
    }

    public <T> void b(aqz<T> $$0, dcd $$1, int $$2, T $$3) {
        this.c.d($$0, $$1, $$2, $$3);
    }

    @Override
    public void a(dcd $$0, boolean $$1) {
        this.c.a($$0, $$1);
    }

    public void a(aqv $$0) {
        if (!$$0.dJ()) {
            this.a.a($$0);
        }
    }

    public void a(bsr $$0) {
        this.a.b($$0);
    }

    public void b(bsr $$0) {
        this.a.a($$0);
    }

    public void a(bsr $$0, zg<?> $$1) {
        this.a.b($$0, $$1);
    }

    public void b(bsr $$0, zg<?> $$1) {
        this.a.a($$0, $$1);
    }

    public void a(int $$0) {
        this.a.a($$0);
    }

    public void b(int $$0) {
        this.c.b($$0);
    }

    @Override
    public void a(boolean $$0, boolean $$1) {
        this.j = $$0;
        this.k = $$1;
    }

    public String a(dcd $$0) {
        return this.a.a($$0);
    }

    public eqz k() {
        return this.h;
    }

    public ces l() {
        return this.a.m();
    }

    public dwh m() {
        return this.a.p();
    }

    @Nullable
    @azt
    public ddh.d n() {
        return this.p;
    }

    public void o() {
        this.c.e();
    }

    @Override
    public /* synthetic */ eot p() {
        return this.a();
    }

    @Override
    public /* synthetic */ dcc q() {
        return this.c();
    }

    final class b
    extends bph<Runnable> {
        b(dcw $$0) {
            super("Chunk source main thread executor for " + String.valueOf($$0.af().a()));
        }

        @Override
        public void b(BooleanSupplier $$0) {
            super.b(() -> MinecraftServer.z() && $$0.getAsBoolean());
        }

        @Override
        protected Runnable f(Runnable $$0) {
            return $$0;
        }

        @Override
        protected boolean e(Runnable $$0) {
            return true;
        }

        @Override
        protected boolean ay() {
            return true;
        }

        @Override
        protected Thread az() {
            return aqs.this.e;
        }

        @Override
        protected void d(Runnable $$0) {
            aqs.this.d.ag().d("runTask");
            super.d($$0);
        }

        @Override
        protected boolean B() {
            if (aqs.this.s()) {
                return true;
            }
            aqs.this.f.b();
            return super.B();
        }
    }

    static final class a
    extends Record {
        final dvi a;
        final apz b;

        a(dvi $$0, apz $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "chunk;holder", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "chunk;holder", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "chunk;holder", "a", "b"}, this, $$0);
        }

        public dvi a() {
            return this.a;
        }

        public apz b() {
            return this.b;
        }
    }
}

