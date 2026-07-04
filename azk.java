/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.Keyable
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Keyable;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public interface azk {
    public static final int W = 16;

    public String c();

    public static <E extends Enum<E>> a<E> a(Supplier<E[]> $$02) {
        return azk.a($$02, (String $$0) -> $$0);
    }

    public static <E extends Enum<E>> a<E> a(Supplier<E[]> $$0, Function<String, String> $$1) {
        Enum[] $$2 = (Enum[])$$0.get();
        Function $$3 = azk.a((azk[])$$2, $$1);
        return new a($$2, $$3);
    }

    public static <T extends azk> Codec<T> b(Supplier<T[]> $$02) {
        azk[] $$1 = (azk[])$$02.get();
        Function $$2 = azk.a((azk[])$$1, (T $$0) -> $$0);
        ToIntFunction<azk> $$3 = ad.g(Arrays.asList($$1));
        return new b($$1, $$2, $$3);
    }

    public static <T extends azk> Function<String, T> a(T[] $$02, Function<String, String> $$12) {
        if ($$02.length > 16) {
            Map<String, azk> $$22 = Arrays.stream($$02).collect(Collectors.toMap($$1 -> (String)$$12.apply($$1.c()), $$0 -> $$0));
            return $$1 -> $$1 == null ? null : (azk)$$22.get($$1);
        }
        return $$2 -> {
            for (azk $$3 : $$02) {
                if (!((String)$$12.apply($$3.c())).equals($$2)) continue;
                return $$3;
            }
            return null;
        };
    }

    public static Keyable a(final azk[] $$0) {
        return new Keyable(){

            public <T> Stream<T> keys(DynamicOps<T> $$02) {
                return Arrays.stream($$0).map(azk::c).map(arg_0 -> $$02.createString(arg_0));
            }
        };
    }

    @Deprecated
    public static class a<E extends Enum<E>>
    extends b<E> {
        private final Function<String, E> a;

        public a(E[] $$02, Function<String, E> $$1) {
            super($$02, $$1, $$0 -> ((Enum)$$0).ordinal());
            this.a = $$1;
        }

        @Nullable
        public E a(@Nullable String $$0) {
            return (E)((Enum)this.a.apply($$0));
        }

        public E a(@Nullable String $$0, E $$1) {
            return (E)((Enum)Objects.requireNonNullElse(this.a($$0), $$1));
        }
    }

    public static class b<S extends azk>
    implements Codec<S> {
        private final Codec<S> a;

        public b(S[] $$0, Function<String, S> $$12, ToIntFunction<S> $$2) {
            this.a = axw.a(Codec.stringResolver(azk::c, $$12), axw.a($$2, $$1 -> $$1 >= 0 && $$1 < $$0.length ? $$0[$$1] : null, -1));
        }

        public <T> DataResult<Pair<S, T>> decode(DynamicOps<T> $$0, T $$1) {
            return this.a.decode($$0, $$1);
        }

        public <T> DataResult<T> a(S $$0, DynamicOps<T> $$1, T $$2) {
            return this.a.encode($$0, $$1, $$2);
        }

        public /* synthetic */ DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
            return this.a((azk)object, dynamicOps, object2);
        }
    }
}

