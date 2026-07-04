/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.MapDecoder
 *  com.mojang.serialization.MapEncoder
 *  com.mojang.serialization.MapLike
 *  com.mojang.serialization.RecordBuilder
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 */
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapDecoder;
import com.mojang.serialization.MapEncoder;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;

public class xb {
    public static final Codec<wz> a = Codec.recursive((String)"Component", xb::a);
    public static final yx<wk, wz> b = yv.d(a);
    public static final yx<wk, Optional<wz>> c = b.a(yv::a);
    public static final yx<wk, wz> d = yv.c(a);
    public static final yx<wk, Optional<wz>> e = d.a(yv::a);
    public static final yx<ByteBuf, wz> f = yv.a(a);
    public static final Codec<wz> g = xb.a(Integer.MAX_VALUE);

    public static Codec<wz> a(int $$0) {
        final Codec $$1 = Codec.string((int)0, (int)$$0);
        return new Codec<wz>(){

            public <T> DataResult<Pair<wz, T>> decode(DynamicOps<T> $$0, T $$12) {
                DynamicOps<JsonElement> $$2 = 1.a($$0);
                return $$1.decode($$0, $$12).flatMap($$12 -> {
                    try {
                        JsonElement $$2 = JsonParser.parseString((String)((String)$$12.getFirst()));
                        return a.parse($$2, (Object)$$2).map($$1 -> Pair.of((Object)$$1, (Object)$$12.getSecond()));
                    }
                    catch (JsonParseException $$3) {
                        return DataResult.error($$3::getMessage);
                    }
                });
            }

            public <T> DataResult<T> a(wz $$0, DynamicOps<T> $$12, T $$22) {
                DynamicOps<JsonElement> $$3 = 1.a($$12);
                return a.encodeStart($$3, (Object)$$0).flatMap($$2 -> {
                    try {
                        return $$1.encodeStart($$12, (Object)aye.e($$2));
                    }
                    catch (IllegalArgumentException $$3) {
                        return DataResult.error($$3::getMessage);
                    }
                });
            }

            private static <T> DynamicOps<JsonElement> a(DynamicOps<T> $$0) {
                if ($$0 instanceof akp) {
                    akp $$12 = (akp)$$0;
                    return $$12.a(JsonOps.INSTANCE);
                }
                return JsonOps.INSTANCE;
            }

            public /* synthetic */ DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
                return this.a((wz)object, dynamicOps, object2);
            }
        };
    }

    private static xn a(List<wz> $$0) {
        xn $$1 = $$0.get(0).f();
        for (int $$2 = 1; $$2 < $$0.size(); ++$$2) {
            $$1.b($$0.get($$2));
        }
        return $$1;
    }

    public static <T extends azk, E> MapCodec<E> a(T[] $$0, Function<T, MapCodec<? extends E>> $$1, Function<E, T> $$22, String $$3) {
        a<Object> $$4 = new a<Object>(Stream.of($$0).map($$1).toList(), $$2 -> (MapEncoder)$$1.apply((azk)$$22.apply($$2)));
        Codec $$5 = azk.b(() -> $$0);
        MapCodec $$6 = $$5.dispatchMap($$3, $$22, $$1);
        b<Object> $$7 = new b<Object>($$3, $$6, $$4);
        return axw.a($$7, $$6);
    }

    private static Codec<wz> a(Codec<wz> $$03) {
        azk[] $$1 = new xa.a[]{yg.b, yk.c, yd.b, yh.c, yi.b, yf.b};
        MapCodec $$22 = xb.a((azk[])$$1, xa.a::a, xa::a, (String)"type");
        Codec $$3 = RecordCodecBuilder.create($$2 -> $$2.group((App)$$22.forGetter(wz::b), (App)axw.a($$03.listOf()).optionalFieldOf("extra", List.of()).forGetter(wz::c), (App)xw.b.a.forGetter(wz::a)).apply((Applicative)$$2, xn::new));
        return Codec.either((Codec)Codec.either((Codec)Codec.STRING, axw.a($$03.listOf())), (Codec)$$3).xmap($$02 -> (wz)$$02.map($$0 -> (wz)$$0.map(wz::b, xb::a), $$0 -> $$0), $$0 -> {
            String $$1 = $$0.d();
            return $$1 != null ? Either.left((Object)Either.left((Object)$$1)) : Either.right((Object)$$0);
        });
    }

    static class a<T>
    extends MapCodec<T> {
        private final List<MapCodec<? extends T>> a;
        private final Function<T, MapEncoder<? extends T>> b;

        public a(List<MapCodec<? extends T>> $$0, Function<T, MapEncoder<? extends T>> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        public <S> DataResult<T> decode(DynamicOps<S> $$0, MapLike<S> $$1) {
            for (MapDecoder mapDecoder : this.a) {
                DataResult $$3 = mapDecoder.decode($$0, $$1);
                if (!$$3.result().isPresent()) continue;
                return $$3;
            }
            return DataResult.error(() -> "No matching codec found");
        }

        public <S> RecordBuilder<S> encode(T $$0, DynamicOps<S> $$1, RecordBuilder<S> $$2) {
            MapEncoder<? extends T> $$3 = this.b.apply($$0);
            return $$3.encode($$0, $$1, $$2);
        }

        public <S> Stream<S> keys(DynamicOps<S> $$0) {
            return this.a.stream().flatMap($$1 -> $$1.keys($$0)).distinct();
        }

        public String toString() {
            return "FuzzyCodec[" + String.valueOf(this.a) + "]";
        }
    }

    static class b<T>
    extends MapCodec<T> {
        private final String a;
        private final MapCodec<T> b;
        private final MapCodec<T> c;

        public b(String $$0, MapCodec<T> $$1, MapCodec<T> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public <O> DataResult<T> decode(DynamicOps<O> $$0, MapLike<O> $$1) {
            if ($$1.get(this.a) != null) {
                return this.b.decode($$0, $$1);
            }
            return this.c.decode($$0, $$1);
        }

        public <O> RecordBuilder<O> encode(T $$0, DynamicOps<O> $$1, RecordBuilder<O> $$2) {
            return this.c.encode($$0, $$1, $$2);
        }

        public <T1> Stream<T1> keys(DynamicOps<T1> $$0) {
            return Stream.concat(this.b.keys($$0), this.c.keys($$0)).distinct();
        }
    }
}

