/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 */
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.function.Function;

public record ctl<T>(Optional<jm<T>> a, akq<T> b) {
    private final Optional<jm<T>> a;
    private final akq<T> b;

    public ctl(jm<T> $$0) {
        this(Optional.of($$0), $$0.e().orElseThrow());
    }

    public ctl(akq<T> $$0) {
        this(Optional.empty(), $$0);
    }

    public static <T> Codec<ctl<T>> a(akq<jz<T>> $$02, Codec<jm<T>> $$1) {
        return Codec.either($$1, (Codec)akq.a($$02).comapFlatMap($$0 -> DataResult.error(() -> "Cannot parse as key without registry"), Function.identity())).xmap(ctl::a, ctl::a);
    }

    public static <T> yx<wk, ctl<T>> a(akq<jz<T>> $$0, yx<wk, jm<T>> $$1) {
        return yx.a(yv.a($$1, akq.b($$0)), ctl::a, ctl::a);
    }

    public Either<jm<T>, akq<T>> a() {
        return this.a.map(Either::left).orElseGet(() -> Either.right(this.b));
    }

    public static <T> ctl<T> a(Either<jm<T>, akq<T>> $$0) {
        return (ctl)$$0.map(ctl::new, ctl::new);
    }

    public Optional<T> a(jz<T> $$0) {
        return this.a.map(jm::a).or(() -> $$0.e(this.b));
    }

    public Optional<jm<T>> a(jo.a $$0) {
        return this.a.or(() -> $$0.b(this.b.c()).a(this.b));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ctl.class, "holder;key", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ctl.class, "holder;key", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ctl.class, "holder;key", "a", "b"}, this, $$0);
    }

    public Optional<jm<T>> b() {
        return this.a;
    }

    public akq<T> c() {
        return this.b;
    }
}

