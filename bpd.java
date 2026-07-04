/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public interface bpd {
    public bpc a();

    public static <T> b<T> a(T $$0, int $$1) {
        return new b<T>($$0, bpc.a($$1));
    }

    public record b<T>(T a, bpc b) implements bpd
    {
        private final T a;
        private final bpc b;

        @Override
        public bpc a() {
            return this.b;
        }

        public static <E> Codec<b<E>> a(Codec<E> $$0) {
            return RecordCodecBuilder.create($$1 -> $$1.group((App)$$0.fieldOf("data").forGetter(b::b), (App)bpc.a.fieldOf("weight").forGetter(b::c)).apply((Applicative)$$1, b::new));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "data;weight", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "data;weight", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "data;weight", "a", "b"}, this, $$0);
        }

        public T b() {
            return this.a;
        }

        public bpc c() {
            return this.b;
        }
    }

    public static class a
    implements bpd {
        private final bpc a;

        public a(int $$0) {
            this.a = bpc.a($$0);
        }

        public a(bpc $$0) {
            this.a = $$0;
        }

        @Override
        public bpc a() {
            return this.a;
        }
    }
}

