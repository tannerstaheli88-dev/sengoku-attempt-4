/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public abstract class pz<T>
implements ma {
    protected final mc.a e;
    private final CompletableFuture<jo.a> d;
    private final CompletableFuture<Void> g = new CompletableFuture();
    private final CompletableFuture<c<T>> h;
    protected final akq<? extends jz<T>> f;
    private final Map<akr, awr> i = Maps.newLinkedHashMap();

    protected pz(mc $$0, akq<? extends jz<T>> $$1, CompletableFuture<jo.a> $$2) {
        this($$0, $$1, $$2, CompletableFuture.completedFuture(c.empty()));
    }

    protected pz(mc $$0, akq<? extends jz<T>> $$1, CompletableFuture<jo.a> $$2, CompletableFuture<c<T>> $$3) {
        this.e = $$0.b($$1);
        this.f = $$1;
        this.h = $$3;
        this.d = $$2;
    }

    @Override
    public final String a() {
        return "Tags for " + String.valueOf(this.f.a());
    }

    protected abstract void a(jo.a var1);

    @Override
    public CompletableFuture<?> a(ly $$02) {
        final class A<T>
        extends Record {
            final jo.a a;
            final c<T> b;

            A(jo.a $$0, c<T> $$1) {
                this.a = $$0;
                this.b = $$1;
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{A.class, "contents;parent", "a", "b"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{A.class, "contents;parent", "a", "b"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{A.class, "contents;parent", "a", "b"}, this, $$0);
            }

            public jo.a a() {
                return this.a;
            }

            public c<T> b() {
                return this.b;
            }
        }
        return ((CompletableFuture)((CompletableFuture)this.b().thenApply($$0 -> {
            this.g.complete(null);
            return $$0;
        })).thenCombineAsync(this.h, ($$0, $$1) -> new A((jo.a)$$0, $$1), (Executor)ad.g())).thenCompose($$12 -> {
            jo.b $$2 = $$12.a.b(this.f);
            Predicate<akr> $$3 = $$1 -> $$2.a(akq.a(this.f, $$1)).isPresent();
            Predicate<akr> $$42 = $$1 -> this.i.containsKey($$1) || $$0.b.contains(awu.a(this.f, $$1));
            return CompletableFuture.allOf((CompletableFuture[])this.i.entrySet().stream().map($$4 -> {
                akr $$5 = (akr)$$4.getKey();
                awr $$6 = (awr)$$4.getValue();
                List<aws> $$7 = $$6.b();
                List<aws> $$8 = $$7.stream().filter($$2 -> !$$2.a($$3, $$42)).toList();
                if (!$$8.isEmpty()) {
                    throw new IllegalArgumentException(String.format(Locale.ROOT, "Couldn't define tag %s as it is missing following references: %s", $$5, $$8.stream().map(Objects::toString).collect(Collectors.joining(","))));
                }
                Path $$9 = this.e.a($$5);
                return ma.a($$02, $$3.a, awt.a, new awt($$7, false), $$9);
            }).toArray(CompletableFuture[]::new));
        });
    }

    protected b<T> b(awu<T> $$0) {
        awr $$1 = this.c($$0);
        return new b($$1);
    }

    protected awr c(awu<T> $$02) {
        return this.i.computeIfAbsent($$02.b(), $$0 -> awr.a());
    }

    public CompletableFuture<c<T>> c() {
        return this.g.thenApply($$02 -> $$0 -> Optional.ofNullable(this.i.get($$0.b())));
    }

    protected CompletableFuture<jo.a> b() {
        return this.d.thenApply($$0 -> {
            this.i.clear();
            this.a((jo.a)$$0);
            return $$0;
        });
    }

    @FunctionalInterface
    public static interface c<T>
    extends Function<awu<T>, Optional<awr>> {
        public static <T> c<T> empty() {
            return $$0 -> Optional.empty();
        }

        default public boolean contains(awu<T> $$0) {
            return ((Optional)this.apply($$0)).isPresent();
        }
    }

    protected static class b<T> {
        private final awr a;

        protected b(awr $$0) {
            this.a = $$0;
        }

        public final b<T> a(akq<T> $$0) {
            this.a.a($$0.a());
            return this;
        }

        @SafeVarargs
        public final b<T> a(akq<T> ... $$0) {
            for (akq<T> $$1 : $$0) {
                this.a.a($$1.a());
            }
            return this;
        }

        public final b<T> a(List<akq<T>> $$0) {
            for (akq<T> $$1 : $$0) {
                this.a.a($$1.a());
            }
            return this;
        }

        public b<T> a(akr $$0) {
            this.a.b($$0);
            return this;
        }

        public b<T> b(awu<T> $$0) {
            this.a.c($$0.b());
            return this;
        }

        public b<T> b(akr $$0) {
            this.a.d($$0);
            return this;
        }
    }
}

