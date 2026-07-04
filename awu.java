/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Interner
 *  com.google.common.collect.Interners
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 */
import com.google.common.collect.Interner;
import com.google.common.collect.Interners;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public record awu<T>(akq<? extends jz<T>> a, akr b) {
    private static final Interner<awu<?>> c = Interners.newWeakInterner();

    public static <T> Codec<awu<T>> a(akq<? extends jz<T>> $$0) {
        return akr.a.xmap($$1 -> awu.a($$0, $$1), awu::b);
    }

    public static <T> Codec<awu<T>> b(akq<? extends jz<T>> $$02) {
        return Codec.STRING.comapFlatMap($$12 -> $$12.startsWith("#") ? akr.d($$12.substring(1)).map($$1 -> awu.a($$02, $$1)) : DataResult.error(() -> "Not a tag id"), $$0 -> "#" + String.valueOf($$0.b));
    }

    public static <T> awu<T> a(akq<? extends jz<T>> $$0, akr $$1) {
        return (awu)c.intern(new awu<T>($$0, $$1));
    }

    public boolean c(akq<? extends jz<?>> $$0) {
        return this.a == $$0;
    }

    public <E> Optional<awu<E>> d(akq<? extends jz<E>> $$0) {
        return this.c($$0) ? Optional.of(this) : Optional.empty();
    }

    @Override
    public String toString() {
        return "TagKey[" + String.valueOf(this.a.a()) + " / " + String.valueOf(this.b) + "]";
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{awu.class, "registry;location", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{awu.class, "registry;location", "a", "b"}, this, $$0);
    }
}

