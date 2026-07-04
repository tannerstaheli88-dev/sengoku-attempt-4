/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.MapCodec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import javax.annotation.Nullable;

public interface xa {
    default public <T> Optional<T> a(xe.b<T> $$0, xw $$1) {
        return Optional.empty();
    }

    default public <T> Optional<T> a(xe.a<T> $$0) {
        return Optional.empty();
    }

    default public xn a(@Nullable et $$0, @Nullable bsr $$1, int $$2) throws CommandSyntaxException {
        return xn.a(this);
    }

    public a<?> a();

    public record a<T extends xa>(MapCodec<T> a, String b) implements azk
    {
        @Override
        public String c() {
            return this.b;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "codec;id", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "codec;id", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "codec;id", "a", "b"}, this, $$0);
        }
    }
}

