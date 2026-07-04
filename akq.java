/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.MapMaker
 *  com.mojang.serialization.Codec
 *  io.netty.buffer.ByteBuf
 */
import com.google.common.collect.MapMaker;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;

public class akq<T> {
    private static final ConcurrentMap<a, akq<?>> a = new MapMaker().weakValues().makeMap();
    private final akr b;
    private final akr c;

    public static <T> Codec<akq<T>> a(akq<? extends jz<T>> $$0) {
        return akr.a.xmap($$1 -> akq.a($$0, $$1), akq::a);
    }

    public static <T> yx<ByteBuf, akq<T>> b(akq<? extends jz<T>> $$0) {
        return akr.b.a($$1 -> akq.a($$0, $$1), akq::a);
    }

    public static <T> akq<T> a(akq<? extends jz<T>> $$0, akr $$1) {
        return akq.a($$0.c, $$1);
    }

    public static <T> akq<jz<T>> a(akr $$0) {
        return akq.a(lu.a, $$0);
    }

    private static <T> akq<T> a(akr $$02, akr $$1) {
        return a.computeIfAbsent(new a($$02, $$1), $$0 -> new akq($$0.a, $$0.b));
    }

    private akq(akr $$0, akr $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public String toString() {
        return "ResourceKey[" + String.valueOf(this.b) + " / " + String.valueOf(this.c) + "]";
    }

    public boolean c(akq<? extends jz<?>> $$0) {
        return this.b.equals($$0.a());
    }

    public <E> Optional<akq<E>> d(akq<? extends jz<E>> $$0) {
        return this.c($$0) ? Optional.of(this) : Optional.empty();
    }

    public akr a() {
        return this.c;
    }

    public akr b() {
        return this.b;
    }

    public akq<jz<T>> c() {
        return akq.a(this.b);
    }

    static final class a
    extends Record {
        final akr a;
        final akr b;

        a(akr $$0, akr $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "registry;location", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "registry;location", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "registry;location", "a", "b"}, this, $$0);
        }

        public akr a() {
            return this.a;
        }

        public akr b() {
            return this.b;
        }
    }
}

