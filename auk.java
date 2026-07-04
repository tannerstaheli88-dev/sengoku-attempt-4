/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

public class auk<S>
implements aua {
    private static final int c = 2;
    private static final int d = 2;
    private static final int e = 1;
    protected final CompletableFuture<azs> a = new CompletableFuture();
    protected CompletableFuture<List<S>> b;
    final Set<aty> f;
    private final int g;
    private int h;
    private int i;
    private final AtomicInteger j = new AtomicInteger();
    private final AtomicInteger k = new AtomicInteger();

    public static auk<Void> a(aue $$0, List<aty> $$12, Executor $$22, Executor $$32, CompletableFuture<azs> $$42) {
        return new auk<Void>($$22, $$32, $$0, $$12, ($$1, $$2, $$3, $$4, $$5) -> $$3.a($$1, $$2, bnc.a, bnc.a, $$22, $$5), $$42);
    }

    protected auk(Executor $$0, final Executor $$12, aue $$2, List<aty> $$3, a<S> $$4, CompletableFuture<azs> $$5) {
        this.g = $$3.size();
        this.j.incrementAndGet();
        $$5.thenRun(this.k::incrementAndGet);
        ArrayList $$6 = Lists.newArrayList();
        CompletableFuture<azs> $$7 = $$5;
        this.f = Sets.newHashSet($$3);
        for (final aty $$8 : $$3) {
            final CompletableFuture<azs> $$9 = $$7;
            CompletableFuture<S> $$10 = $$4.create(new aty.a(){

                @Override
                public <T> CompletableFuture<T> a(T $$0) {
                    $$12.execute(() -> {
                        auk.this.f.remove($$8);
                        if (auk.this.f.isEmpty()) {
                            auk.this.a.complete(azs.a);
                        }
                    });
                    return auk.this.a.thenCombine((CompletionStage)$$9, ($$1, $$2) -> $$0);
                }
            }, $$2, $$8, $$1 -> {
                this.j.incrementAndGet();
                $$0.execute(() -> {
                    $$1.run();
                    this.k.incrementAndGet();
                });
            }, $$1 -> {
                ++this.h;
                $$12.execute(() -> {
                    $$1.run();
                    ++this.i;
                });
            });
            $$6.add($$10);
            $$7 = $$10;
        }
        this.b = ad.e($$6);
    }

    @Override
    public CompletableFuture<?> a() {
        return this.b;
    }

    @Override
    public float b() {
        int $$0 = this.g - this.f.size();
        float $$1 = this.k.get() * 2 + this.i * 2 + $$0 * 1;
        float $$2 = this.j.get() * 2 + this.h * 2 + this.g * 1;
        return $$1 / $$2;
    }

    public static aua a(aue $$0, List<aty> $$1, Executor $$2, Executor $$3, CompletableFuture<azs> $$4, boolean $$5) {
        if ($$5) {
            return new atz($$0, $$1, $$2, $$3, $$4);
        }
        return auk.a($$0, $$1, $$2, $$3, $$4);
    }

    protected static interface a<S> {
        public CompletableFuture<S> create(aty.a var1, aue var2, aty var3, Executor var4, Executor var5);
    }
}

