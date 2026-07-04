/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.stream.Stream;
import org.slf4j.Logger;

public final class ert<T>
extends Record {
    private final akq<jz<T>> d;
    private final Codec<T> e;
    private final a<T> f;
    private static final Logger g = LogUtils.getLogger();
    public static final ert<evc> a = new ert<evc>(lu.be, evc.e, ert.e());
    public static final ert<etf> b = new ert<etf>(lu.bd, eth.c, ert.e());
    public static final ert<erw> c = new ert<erw>(lu.bc, erw.d, ert.f());

    public ert(akq<jz<T>> $$0, Codec<T> $$1, a<T> $$2) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
    }

    public void a(erx $$0, akq<T> $$1, T $$2) {
        this.f.run($$0, $$1, $$2);
    }

    public <V> Optional<T> a(akr $$0, DynamicOps<V> $$12, V $$2) {
        DataResult $$3 = this.e.parse($$12, $$2);
        $$3.error().ifPresent($$1 -> g.error("Couldn't parse element {}/{} - {}", new Object[]{this.d.a(), $$0, $$1.message()}));
        return $$3.result();
    }

    public static Stream<ert<?>> a() {
        return Stream.of(a, b, c);
    }

    private static <T extends ers> a<T> e() {
        return ($$0, $$1, $$2) -> $$2.a($$0.a("{" + String.valueOf($$1.b()) + "/" + String.valueOf($$1.a()) + "}", $$1));
    }

    private static a<erw> f() {
        return ($$0, $$1, $$2) -> $$2.a($$0.a($$2.a()).a("{" + String.valueOf($$1.b()) + "/" + String.valueOf($$1.a()) + "}", $$1));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ert.class, "registryKey;codec;validator", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ert.class, "registryKey;codec;validator", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ert.class, "registryKey;codec;validator", "d", "e", "f"}, this, $$0);
    }

    public akq<jz<T>> b() {
        return this.d;
    }

    public Codec<T> c() {
        return this.e;
    }

    public a<T> d() {
        return this.f;
    }

    @FunctionalInterface
    public static interface a<T> {
        public void run(erx var1, akq<T> var2, T var3);
    }
}

