/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public class gsl
implements AutoCloseable {
    private final Map<akr, a> a;

    public gsl(Map<akr, akr> $$0, gqm $$12) {
        this.a = $$0.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, $$1 -> {
            gqk $$2 = new gqk((akr)$$1.getKey());
            $$12.a((akr)$$1.getKey(), $$2);
            return new a($$2, (akr)$$1.getValue());
        }));
    }

    public gqk a(akr $$0) {
        return this.a.get($$0).a();
    }

    @Override
    public void close() {
        this.a.values().forEach(a::close);
        this.a.clear();
    }

    public Map<akr, CompletableFuture<b>> a(aue $$0, int $$1, Executor $$2) {
        return this.a.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, $$3 -> {
            a $$4 = (a)$$3.getValue();
            return gqg.a($$4.a).a($$0, $$4.b, $$1, $$2).thenApply($$1 -> new b($$0.a, (gqg.a)$$1));
        }));
    }

    static final class a
    extends Record
    implements AutoCloseable {
        final gqk a;
        final akr b;

        a(gqk $$0, akr $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public void close() {
            this.a.f();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "atlas;atlasInfoLocation", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "atlas;atlasInfoLocation", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "atlas;atlasInfoLocation", "a", "b"}, this, $$0);
        }

        public gqk a() {
            return this.a;
        }

        public akr b() {
            return this.b;
        }
    }

    public static class b {
        private final gqk a;
        private final gqg.a b;

        public b(gqk $$0, gqg.a $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Nullable
        public gql a(akr $$0) {
            return this.b.f().get($$0);
        }

        public gql a() {
            return this.b.e();
        }

        public CompletableFuture<Void> b() {
            return this.b.g();
        }

        public void c() {
            this.a.a(this.b);
        }
    }
}

