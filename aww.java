/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

public class aww
implements aty {
    private final ka a;
    private List<a<?>> b = List.of();

    public aww(ka $$0) {
        this.a = $$0;
    }

    public List<a<?>> a() {
        return this.b;
    }

    @Override
    public CompletableFuture<Void> a(aty.a $$0, aue $$12, bnf $$22, bnf $$3, Executor $$4, Executor $$5) {
        List<CompletableFuture> $$6 = this.a.c().map($$2 -> this.a($$12, $$4, (ka.d)$$2)).toList();
        return ((CompletableFuture)CompletableFuture.allOf((CompletableFuture[])$$6.toArray(CompletableFuture[]::new)).thenCompose($$0::a)).thenAcceptAsync($$1 -> {
            this.b = $$6.stream().map(CompletableFuture::join).collect(Collectors.toUnmodifiableList());
        }, $$5);
    }

    private <T> CompletableFuture<a<T>> a(aue $$0, Executor $$1, ka.d<T> $$2) {
        akq $$3 = $$2.a();
        jz<T> $$4 = $$2.b();
        awv $$5 = new awv($$4::c, lu.d($$3));
        return CompletableFuture.supplyAsync(() -> new a($$3, $$5.b($$0)), $$1);
    }

    public record a<T>(akq<? extends jz<T>> a, Map<akr, Collection<jm<T>>> b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "key;tags", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "key;tags", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "key;tags", "a", "b"}, this, $$0);
        }
    }
}

