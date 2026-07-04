/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 */
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Function;

public interface dzs {
    public static final Codec<dzs> a = Codec.xor(dzs$b.d, (Codec)Codec.xor(dzs$a.d, dzs$c.d)).xmap(dzs::a, dzs::a);
    public static final dzs b = dzs.b(0);
    public static final dzs c = dzs.c(0);

    public static dzs a(int $$0) {
        return new b($$0);
    }

    public static dzs b(int $$0) {
        return new a($$0);
    }

    public static dzs c(int $$0) {
        return new c($$0);
    }

    public static dzs a() {
        return b;
    }

    public static dzs b() {
        return c;
    }

    private static dzs a(Either<b, Either<a, c>> $$0) {
        return (dzs)$$0.map(Function.identity(), Either::unwrap);
    }

    private static Either<b, Either<a, c>> a(dzs $$0) {
        if ($$0 instanceof b) {
            return Either.left((Object)((b)$$0));
        }
        return Either.right((Object)($$0 instanceof a ? Either.left((Object)((a)$$0)) : Either.right((Object)((c)$$0))));
    }

    public int a(dzv var1);

    public static final class b
    extends Record
    implements dzs {
        private final int e;
        public static final Codec<b> d = Codec.intRange((int)dwy.e, (int)dwy.d).fieldOf("absolute").xmap(b::new, b::c).codec();

        public b(int $$0) {
            this.e = $$0;
        }

        @Override
        public int a(dzv $$0) {
            return this.e;
        }

        @Override
        public String toString() {
            return this.e + " absolute";
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "y", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "y", "e"}, this, $$0);
        }

        public int c() {
            return this.e;
        }
    }

    public static final class a
    extends Record
    implements dzs {
        private final int e;
        public static final Codec<a> d = Codec.intRange((int)dwy.e, (int)dwy.d).fieldOf("above_bottom").xmap(a::new, a::c).codec();

        public a(int $$0) {
            this.e = $$0;
        }

        @Override
        public int a(dzv $$0) {
            return $$0.a() + this.e;
        }

        @Override
        public String toString() {
            return this.e + " above bottom";
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "offset", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "offset", "e"}, this, $$0);
        }

        public int c() {
            return this.e;
        }
    }

    public static final class c
    extends Record
    implements dzs {
        private final int e;
        public static final Codec<c> d = Codec.intRange((int)dwy.e, (int)dwy.d).fieldOf("below_top").xmap(c::new, c::c).codec();

        public c(int $$0) {
            this.e = $$0;
        }

        @Override
        public int a(dzv $$0) {
            return $$0.b() - 1 + $$0.a() - this.e;
        }

        @Override
        public String toString() {
            return this.e + " below top";
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "offset", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "offset", "e"}, this, $$0);
        }

        public int c() {
            return this.e;
        }
    }
}

