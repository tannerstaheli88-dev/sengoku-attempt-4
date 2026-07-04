/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Sets
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMaps
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Spliterators;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import javax.annotation.Nullable;

public interface km
extends Iterable<ks<?>> {
    public static final km a = new km(){

        @Override
        @Nullable
        public <T> T a(kp<? extends T> $$0) {
            return null;
        }

        @Override
        public Set<kp<?>> b() {
            return Set.of();
        }

        @Override
        public Iterator<ks<?>> iterator() {
            return Collections.emptyIterator();
        }
    };
    public static final Codec<km> b = km.b(kp.d);

    public static Codec<km> a(Codec<kp<?>> $$0) {
        return km.b(Codec.dispatchedMap($$0, kp::c));
    }

    public static Codec<km> b(Codec<Map<kp<?>, Object>> $$02) {
        return $$02.flatComapMap(a::a, $$0 -> {
            int $$1 = $$0.d();
            if ($$1 == 0) {
                return DataResult.success((Object)Reference2ObjectMaps.emptyMap());
            }
            Reference2ObjectArrayMap $$2 = new Reference2ObjectArrayMap($$1);
            for (ks<?> $$3 : $$0) {
                if ($$3.a().d()) continue;
                $$2.put($$3.a(), $$3.b());
            }
            return DataResult.success((Object)$$2);
        });
    }

    public static km a(final km $$0, final km $$1) {
        return new km(){

            @Override
            @Nullable
            public <T> T a(kp<? extends T> $$02) {
                T $$12 = $$1.a($$02);
                if ($$12 != null) {
                    return $$12;
                }
                return $$0.a($$02);
            }

            @Override
            public Set<kp<?>> b() {
                return Sets.union($$0.b(), $$1.b());
            }
        };
    }

    public static a a() {
        return new a();
    }

    @Nullable
    public <T> T a(kp<? extends T> var1);

    public Set<kp<?>> b();

    default public boolean b(kp<?> $$0) {
        return this.a($$0) != null;
    }

    default public <T> T a(kp<? extends T> $$0, T $$1) {
        T $$2 = this.a($$0);
        return $$2 != null ? $$2 : $$1;
    }

    @Nullable
    default public <T> ks<T> c(kp<T> $$0) {
        T $$1 = this.a($$0);
        return $$1 != null ? new ks<T>($$0, $$1) : null;
    }

    @Override
    default public Iterator<ks<?>> iterator() {
        return Iterators.transform(this.b().iterator(), $$0 -> Objects.requireNonNull(this.c((kp)$$0)));
    }

    default public Stream<ks<?>> c() {
        return StreamSupport.stream(Spliterators.spliterator(this.iterator(), (long)this.d(), 1345), false);
    }

    default public int d() {
        return this.b().size();
    }

    default public boolean e() {
        return this.d() == 0;
    }

    default public km a(final Predicate<kp<?>> $$0) {
        return new km(){

            @Override
            @Nullable
            public <T> T a(kp<? extends T> $$02) {
                return $$0.test($$02) ? (T)km.this.a($$02) : null;
            }

            @Override
            public Set<kp<?>> b() {
                return Sets.filter(km.this.b(), $$0::test);
            }
        };
    }

    public static class km$a {
        private final Reference2ObjectMap<kp<?>, Object> a = new Reference2ObjectArrayMap();

        km$a() {
        }

        public <T> km$a a(kp<T> $$0, @Nullable T $$1) {
            this.b($$0, $$1);
            return this;
        }

        <T> void b(kp<T> $$0, @Nullable Object $$1) {
            if ($$1 != null) {
                this.a.put($$0, $$1);
            } else {
                this.a.remove($$0);
            }
        }

        public km$a a(km $$0) {
            for (ks<?> $$1 : $$0) {
                this.a.put($$1.a(), $$1.b());
            }
            return this;
        }

        public km a() {
            return km$a.a(this.a);
        }

        private static km a(Map<kp<?>, Object> $$0) {
            if ($$0.isEmpty()) {
                return a;
            }
            if ($$0.size() < 8) {
                return new a((Reference2ObjectMap<kp<?>, Object>)new Reference2ObjectArrayMap($$0));
            }
            return new a((Reference2ObjectMap<kp<?>, Object>)new Reference2ObjectOpenHashMap($$0));
        }

        static final class a
        extends Record
        implements km {
            private final Reference2ObjectMap<kp<?>, Object> c;

            a(Reference2ObjectMap<kp<?>, Object> $$0) {
                this.c = $$0;
            }

            @Override
            @Nullable
            public <T> T a(kp<? extends T> $$0) {
                return (T)this.c.get($$0);
            }

            @Override
            public boolean b(kp<?> $$0) {
                return this.c.containsKey($$0);
            }

            @Override
            public Set<kp<?>> b() {
                return this.c.keySet();
            }

            @Override
            public Iterator<ks<?>> iterator() {
                return Iterators.transform((Iterator)Reference2ObjectMaps.fastIterator(this.c), ks::a);
            }

            @Override
            public int d() {
                return this.c.size();
            }

            @Override
            public String toString() {
                return this.c.toString();
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "map", "c"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "map", "c"}, this, $$0);
            }

            public Reference2ObjectMap<kp<?>, Object> f() {
                return this.c;
            }
        }
    }
}

