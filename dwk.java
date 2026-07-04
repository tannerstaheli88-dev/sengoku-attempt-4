/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableList;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.slf4j.Logger;

public class dwk
implements dxj<bsr> {
    private static final Logger a = LogUtils.getLogger();
    private static final String b = "Entities";
    private static final String c = "Position";
    private final aqu d;
    private final dwu e;
    private final LongSet f = new LongOpenHashSet();
    private final bpk<Runnable> g;

    public dwk(dwu $$0, aqu $$1, Executor $$2) {
        this.e = $$0;
        this.d = $$1;
        this.g = bpk.a($$2, "entity-deserializer");
    }

    @Override
    public CompletableFuture<dxe<bsr>> a(dcd $$0) {
        if (this.f.contains($$0.a())) {
            return CompletableFuture.completedFuture(dwk.b($$0));
        }
        CompletableFuture<Optional<ub>> $$12 = this.e.a($$0);
        this.b($$12, $$0);
        return $$12.thenApplyAsync($$1 -> {
            if ($$1.isEmpty()) {
                this.f.add($$0.a());
                return dwk.b($$0);
            }
            try {
                dcd $$2 = dwk.a((ub)$$1.get());
                if (!Objects.equals($$0, $$2)) {
                    a.error("Chunk file at {} is in the wrong location. (Expected {}, got {})", new Object[]{$$0, $$0, $$2});
                    this.d.o().a($$2, $$0, this.e.a());
                }
            }
            catch (Exception $$3) {
                a.warn("Failed to parse chunk {} position info", (Object)$$0, (Object)$$3);
                this.d.o().a($$3, this.e.a(), $$0);
            }
            ub $$4 = this.e.a((ub)$$1.get(), -1);
            uh $$5 = $$4.c(b, 10);
            List $$6 = (List)bsx.a($$5, (dcw)this.d).collect(ImmutableList.toImmutableList());
            return new dxe($$0, $$6);
        }, this.g::a);
    }

    private static dcd a(ub $$0) {
        int[] $$1 = $$0.n(c);
        return new dcd($$1[0], $$1[1]);
    }

    private static void a(ub $$0, dcd $$1) {
        $$0.a(c, new uf(new int[]{$$1.e, $$1.f}));
    }

    private static dxe<bsr> b(dcd $$0) {
        return new dxe<bsr>($$0, (List<bsr>)ImmutableList.of());
    }

    @Override
    public void a(dxe<bsr> $$0) {
        dcd $$12 = $$0.a();
        if ($$0.c()) {
            if (this.f.add($$12.a())) {
                this.a(this.e.a($$12, null), $$12);
            }
            return;
        }
        uh $$2 = new uh();
        $$0.b().forEach($$1 -> {
            ub $$2 = new ub();
            if ($$1.e($$2)) {
                $$2.add($$2);
            }
        });
        ub $$3 = uq.e(new ub());
        $$3.a(b, $$2);
        dwk.a($$3, $$12);
        this.a(this.e.a($$12, $$3), $$12);
        this.f.remove($$12.a());
    }

    private void a(CompletableFuture<?> $$0, dcd $$12) {
        $$0.exceptionally($$1 -> {
            a.error("Failed to store entity chunk {}", (Object)$$12, $$1);
            this.d.o().b((Throwable)$$1, this.e.a(), $$12);
            return null;
        });
    }

    private void b(CompletableFuture<?> $$0, dcd $$12) {
        $$0.exceptionally($$1 -> {
            a.error("Failed to load entity chunk {}", (Object)$$12, $$1);
            this.d.o().a((Throwable)$$1, this.e.a(), $$12);
            return null;
        });
    }

    @Override
    public void a(boolean $$0) {
        this.e.a($$0).join();
        this.g.a();
    }

    @Override
    public void close() throws IOException {
        this.e.close();
    }
}

