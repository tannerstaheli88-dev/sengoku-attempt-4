/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.function.Function;

public interface dam {
    public static <T, A extends T> MapCodec<A> a(Codec<T> $$0, Function<List<T>, A> $$1, Function<A, List<T>> $$2) {
        return RecordCodecBuilder.mapCodec($$3 -> $$3.group((App)$$0.listOf().fieldOf("effects").forGetter($$2)).apply((Applicative)$$3, $$1));
    }

    public static a a(das ... $$0) {
        return new a(List.of($$0));
    }

    public static b a(dat ... $$0) {
        return new b(List.of($$0));
    }

    public static c a(dau ... $$0) {
        return new c(List.of($$0));
    }

    public static final class a
    extends Record
    implements das {
        private final List<das> d;
        public static final MapCodec<a> a = dam.a(das.b, a::new, a::b);

        public a(List<das> $$0) {
            this.d = $$0;
        }

        @Override
        public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4) {
            for (das $$5 : this.d) {
                $$5.a($$0, $$1, $$2, $$3, $$4);
            }
        }

        public MapCodec<a> a() {
            return a;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "effects", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "effects", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "effects", "d"}, this, $$0);
        }

        public List<das> b() {
            return this.d;
        }
    }

    public record b(List<dat> b) implements dat
    {
        public static final MapCodec<b> a = dam.a(dat.c, b::new, b::b);

        @Override
        public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4, boolean $$5) {
            for (dat $$6 : this.b) {
                $$6.a($$0, $$1, $$2, $$3, $$4, $$5);
            }
        }

        @Override
        public void a(dab $$0, bsr $$1, exc $$2, int $$3) {
            for (dat $$4 : this.b) {
                $$4.a($$0, $$1, $$2, $$3);
            }
        }

        public MapCodec<b> a() {
            return a;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "effects", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "effects", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "effects", "b"}, this, $$0);
        }
    }

    public static final class c
    extends Record
    implements dau {
        private final List<dau> c;
        public static final MapCodec<c> a = dam.a(dau.b, c::new, c::b);

        public c(List<dau> $$0) {
            this.c = $$0;
        }

        @Override
        public float a(int $$0, ayw $$1, float $$2) {
            for (dau $$3 : this.c) {
                $$2 = $$3.a($$0, $$1, $$2);
            }
            return $$2;
        }

        public MapCodec<c> a() {
            return a;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "effects", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "effects", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "effects", "c"}, this, $$0);
        }

        public List<dau> b() {
            return this.c;
        }
    }
}

