/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.Sets
 *  com.mojang.datafixers.util.Either
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.slf4j.Logger;

public class aqe
implements apz.a,
AutoCloseable {
    private static final Logger a = LogUtils.getLogger();
    private final Map<bpj<?>, aqd<? extends Function<bpj<azs>, ?>>> b;
    private final Set<bpj<?>> c;
    private final bpk<bpm.b> d;

    public aqe(List<bpj<?>> $$0, Executor $$12, int $$2) {
        this.b = $$0.stream().collect(Collectors.toMap(Function.identity(), $$1 -> new aqd($$1.bz() + "_queue", $$2)));
        this.c = Sets.newHashSet($$0);
        this.d = new bpk<bpm.b>(new bpm.a(4), $$12, "sorter");
    }

    public boolean a() {
        return this.d.c() || this.b.values().stream().anyMatch(aqd::b);
    }

    public static <T> a<T> a(Function<bpj<azs>, T> $$0, long $$1, IntSupplier $$2) {
        return new a<T>($$0, $$1, $$2);
    }

    public static a<Runnable> a(Runnable $$0, long $$12, IntSupplier $$2) {
        return new a<Runnable>($$1 -> () -> {
            $$0.run();
            $$1.a(azs.a);
        }, $$12, $$2);
    }

    public static a<Runnable> a(aqn $$0, Runnable $$1) {
        return aqe.a($$1, $$0.r().a(), $$0::j);
    }

    public static <T> a<T> a(aqn $$0, Function<bpj<azs>, T> $$1) {
        return aqe.a($$1, $$0.r().a(), $$0::j);
    }

    public static b a(Runnable $$0, long $$1, boolean $$2) {
        return new b($$0, $$1, $$2);
    }

    public <T> bpj<a<T>> a(bpj<T> $$0, boolean $$1) {
        return (bpj)this.d.b((? super bpj<Source> $$2) -> new bpm.b(0, () -> {
            this.b($$0);
            $$2.a(bpj.a("chunk priority sorter around " + $$0.bz(), (Msg $$2) -> this.a($$0, $$2.a, $$2.b, $$2.c, $$1)));
        })).join();
    }

    public bpj<b> a(bpj<Runnable> $$0) {
        return (bpj)this.d.b((? super bpj<Source> $$1) -> new bpm.b(0, () -> $$1.a(bpj.a("chunk priority sorter around " + $$0.bz(), (Msg $$1) -> this.a($$0, $$1.b, $$1.a, $$1.c))))).join();
    }

    @Override
    public void onLevelChange(dcd $$0, IntSupplier $$1, int $$2, IntConsumer $$3) {
        this.d.a(new bpm.b(0, () -> {
            int $$4 = $$1.getAsInt();
            this.b.values().forEach($$3 -> $$3.a($$4, $$0, $$2));
            $$3.accept($$2);
        }));
    }

    private <T> void a(bpj<T> $$0, long $$1, Runnable $$2, boolean $$3) {
        this.d.a(new bpm.b(1, () -> {
            aqd $$4 = this.b($$0);
            $$4.a($$1, $$3);
            if (this.c.remove($$0)) {
                this.a($$4, $$0);
            }
            $$2.run();
        }));
    }

    private <T> void a(bpj<T> $$0, Function<bpj<azs>, T> $$1, long $$2, IntSupplier $$3, boolean $$4) {
        this.d.a(new bpm.b(2, () -> {
            aqd $$5 = this.b($$0);
            int $$6 = $$3.getAsInt();
            $$5.a(Optional.of($$1), $$2, $$6);
            if ($$4) {
                $$5.a(Optional.empty(), $$2, $$6);
            }
            if (this.c.remove($$0)) {
                this.a($$5, $$0);
            }
        }));
    }

    private <T> void a(aqd<Function<bpj<azs>, T>> $$0, bpj<T> $$1) {
        this.d.a(new bpm.b(3, () -> {
            Stream<Either<Either, Runnable>> $$22 = $$0.a();
            if ($$22 == null) {
                this.c.add($$1);
            } else {
                CompletableFuture.allOf((CompletableFuture[])$$22.map($$1 -> (CompletableFuture)$$1.map($$1::b, $$0 -> {
                    $$0.run();
                    return CompletableFuture.completedFuture(azs.a);
                })).toArray(CompletableFuture[]::new)).thenAccept($$2 -> this.a($$0, $$1));
            }
        }));
    }

    private <T> aqd<Function<bpj<azs>, T>> b(bpj<T> $$0) {
        aqd<Function<bpj<azs>, T>> $$1 = this.b.get($$0);
        if ($$1 == null) {
            throw ad.b(new IllegalArgumentException("No queue for: " + String.valueOf($$0)));
        }
        return $$1;
    }

    @VisibleForTesting
    public String b() {
        return this.b.entrySet().stream().map($$02 -> ((bpj)$$02.getKey()).bz() + "=[" + ((aqd)$$02.getValue()).c().stream().map($$0 -> $$0 + ":" + String.valueOf(new dcd((long)$$0))).collect(Collectors.joining(",")) + "]").collect(Collectors.joining(",")) + ", s=" + this.c.size();
    }

    @Override
    public void close() {
        this.b.keySet().forEach(bpj::close);
    }

    public static final class a<T> {
        final Function<bpj<azs>, T> a;
        final long b;
        final IntSupplier c;

        a(Function<bpj<azs>, T> $$0, long $$1, IntSupplier $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }
    }

    public static final class b {
        final Runnable a;
        final long b;
        final boolean c;

        b(Runnable $$0, long $$1, boolean $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }
    }
}

