/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.MapCodec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.stream.Stream;

public interface yb {
    public static final MapCodec<yb> c = xb.a((azk[])new a[]{yc.b, ya.b, yj.b}, a::a, yb::a, (String)"source");

    public Stream<ub> a(et var1) throws CommandSyntaxException;

    public a<?> a();

    public record a<T extends yb>(MapCodec<T> a, String b) implements azk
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

