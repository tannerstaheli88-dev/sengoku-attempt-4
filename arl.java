/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.function.Function;

public record arl<T>(T a, Optional<T> b) {
    public static <T> Codec<arl<T>> a(Codec<T> $$0) {
        Codec $$12 = RecordCodecBuilder.create($$1 -> $$1.group((App)$$0.fieldOf("raw").forGetter(arl::a), (App)$$0.optionalFieldOf("filtered").forGetter(arl::b)).apply((Applicative)$$1, arl::new));
        Codec $$2 = $$0.xmap(arl::a, arl::a);
        return Codec.withAlternative((Codec)$$12, (Codec)$$2);
    }

    public static <B extends ByteBuf, T> yx<B, arl<T>> a(yx<B, T> $$0) {
        return yx.a($$0, arl::a, $$0.a(yv::a), arl::b, arl::new);
    }

    public static <T> arl<T> a(T $$0) {
        return new arl<T>($$0, Optional.empty());
    }

    public static arl<String> a(arm $$0) {
        return new arl<String>($$0.d(), $$0.c() ? Optional.of($$0.b()) : Optional.empty());
    }

    public T a(boolean $$0) {
        if ($$0) {
            return this.b.orElse(this.a);
        }
        return this.a;
    }

    public <U> arl<U> a(Function<T, U> $$0) {
        return new arl<U>($$0.apply(this.a), this.b.map($$0));
    }

    public <U> Optional<arl<U>> b(Function<T, Optional<U>> $$0) {
        Optional<U> $$1 = $$0.apply(this.a);
        if ($$1.isEmpty()) {
            return Optional.empty();
        }
        if (this.b.isPresent()) {
            Optional<U> $$2 = $$0.apply(this.b.get());
            if ($$2.isEmpty()) {
                return Optional.empty();
            }
            return Optional.of(new arl<U>($$1.get(), $$2));
        }
        return Optional.of(new arl<U>($$1.get(), Optional.empty()));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{arl.class, "raw;filtered", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{arl.class, "raw;filtered", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{arl.class, "raw;filtered", "a", "b"}, this, $$0);
    }
}

