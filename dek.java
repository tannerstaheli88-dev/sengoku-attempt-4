/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class dek {
    public static final Codec<dek> a = RecordCodecBuilder.create($$02 -> $$02.group((App)dek$a.c.fieldOf("preset").forGetter($$0 -> $$0.c), akp.c(lu.aF)).apply((Applicative)$$02, dek::new));
    public static final Codec<jm<dek>> b = akn.a(lu.aZ, a);
    private final a c;
    private final def.c<jm<ddw>> d;

    public dek(a $$0, jn<ddw> $$1) {
        this.c = $$0;
        this.d = $$0.e.apply($$1::b);
    }

    public def.c<jm<ddw>> a() {
        return this.d;
    }

    public static Map<a, def.c<akq<ddw>>> b() {
        return dek$a.f.values().stream().collect(Collectors.toMap($$0 -> $$0, $$02 -> $$02.c().apply($$0 -> $$0)));
    }

    public static final class dek$a
    extends Record {
        private final akr d;
        final a e;
        public static final dek$a a = new dek$a(akr.b("nether"), new a(){

            @Override
            public <T> def.c<T> apply(Function<akq<ddw>, T> $$0) {
                return new def.c(List.of(Pair.of((Object)def.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f), $$0.apply(ded.ac)), Pair.of((Object)def.a(0.0f, -0.5f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f), $$0.apply(ded.af)), Pair.of((Object)def.a(0.4f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f), $$0.apply(ded.ae)), Pair.of((Object)def.a(0.0f, 0.5f, 0.0f, 0.0f, 0.0f, 0.0f, 0.375f), $$0.apply(ded.ad)), Pair.of((Object)def.a(-0.5f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.175f), $$0.apply(ded.ag))));
            }
        });
        public static final dek$a b = new dek$a(akr.b("overworld"), new a(){

            @Override
            public <T> def.c<T> apply(Function<akq<ddw>, T> $$0) {
                return dek$a.a($$0);
            }
        });
        static final Map<akr, dek$a> f = Stream.of(a, b).collect(Collectors.toMap(dek$a::b, $$0 -> $$0));
        public static final Codec<dek$a> c = akr.a.flatXmap($$0 -> Optional.ofNullable(f.get($$0)).map(DataResult::success).orElseGet(() -> DataResult.error(() -> "Unknown preset: " + String.valueOf($$0))), $$0 -> DataResult.success((Object)$$0.d));

        public dek$a(akr $$0, a $$1) {
            this.d = $$0;
            this.e = $$1;
        }

        static <T> def.c<T> a(Function<akq<ddw>, T> $$0) {
            ImmutableList.Builder $$1 = ImmutableList.builder();
            new dem().a($$2 -> $$1.add((Object)$$2.mapSecond($$0)));
            return new def.c($$1.build());
        }

        public Stream<akq<ddw>> a() {
            return this.e.apply($$0 -> $$0).a().stream().map(Pair::getSecond).distinct();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{dek$a.class, "id;provider", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dek$a.class, "id;provider", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dek$a.class, "id;provider", "d", "e"}, this, $$0);
        }

        public akr b() {
            return this.d;
        }

        public a c() {
            return this.e;
        }

        @FunctionalInterface
        static interface a {
            public <T> def.c<T> apply(Function<akq<ddw>, T> var1);
        }
    }
}

