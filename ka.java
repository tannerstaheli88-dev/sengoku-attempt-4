/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Lifecycle
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Lifecycle;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.slf4j.Logger;

public interface ka
extends jo.a {
    public static final Logger a = LogUtils.getLogger();
    public static final b b = new c(Map.of()).d();

    public <E> Optional<jz<E>> c(akq<? extends jz<? extends E>> var1);

    @Override
    default public <T> Optional<jo.b<T>> a(akq<? extends jz<? extends T>> $$0) {
        return this.c($$0).map(jz::q);
    }

    default public <E> jz<E> d(akq<? extends jz<? extends E>> $$0) {
        return this.c($$0).orElseThrow(() -> new IllegalStateException("Missing registry: " + String.valueOf($$0)));
    }

    public Stream<d<?>> c();

    @Override
    default public Stream<akq<? extends jz<?>>> a() {
        return this.c().map(d::a);
    }

    public static b a(final jz<? extends jz<?>> $$0) {
        return new b(){

            public <T> Optional<jz<T>> c(akq<? extends jz<? extends T>> $$02) {
                jz $$1 = $$0;
                return $$1.e($$02);
            }

            @Override
            public Stream<d<?>> c() {
                return $$0.h().stream().map(d::a);
            }

            @Override
            public b d() {
                return this;
            }
        };
    }

    default public b d() {
        class A
        extends c
        implements b {
            protected A(ka $$0, Stream<d<?>> $$1) {
                super($$1);
            }
        }
        return new A(this, this.c().map(d::c));
    }

    default public Lifecycle e() {
        return this.c().map($$0 -> $$0.b.e()).reduce(Lifecycle.stable(), Lifecycle::add);
    }

    public static final class d<T>
    extends Record {
        private final akq<? extends jz<T>> a;
        final jz<T> b;

        public d(akq<? extends jz<T>> $$0, jz<T> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        private static <T, R extends jz<? extends T>> d<T> a(Map.Entry<? extends akq<? extends jz<?>>, R> $$0) {
            return d.a($$0.getKey(), (jz)$$0.getValue());
        }

        private static <T> d<T> a(akq<? extends jz<?>> $$0, jz<?> $$1) {
            return new d($$0, $$1);
        }

        private d<T> c() {
            return new d<T>(this.a, this.b.m());
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "key;value", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "key;value", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "key;value", "a", "b"}, this, $$0);
        }

        public akq<? extends jz<T>> a() {
            return this.a;
        }

        public jz<T> b() {
            return this.b;
        }
    }

    public static class c
    implements ka {
        private final Map<? extends akq<? extends jz<?>>, ? extends jz<?>> c;

        public c(List<? extends jz<?>> $$02) {
            this.c = $$02.stream().collect(Collectors.toUnmodifiableMap(jz::d, $$0 -> $$0));
        }

        public c(Map<? extends akq<? extends jz<?>>, ? extends jz<?>> $$0) {
            this.c = Map.copyOf($$0);
        }

        public c(Stream<d<?>> $$0) {
            this.c = (Map)$$0.collect(ImmutableMap.toImmutableMap(d::a, d::b));
        }

        @Override
        public <E> Optional<jz<E>> c(akq<? extends jz<? extends E>> $$02) {
            return Optional.ofNullable(this.c.get($$02)).map($$0 -> $$0);
        }

        @Override
        public Stream<d<?>> c() {
            return this.c.entrySet().stream().map(d::a);
        }
    }

    public static interface b
    extends ka {
    }
}

