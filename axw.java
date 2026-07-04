/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.common.primitives.UnsignedBytes
 *  com.google.gson.JsonElement
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.Property
 *  com.mojang.authlib.properties.PropertyMap
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.Codec$ResultFunction
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DataResult$Error
 *  com.mojang.serialization.Decoder
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JavaOps
 *  com.mojang.serialization.JsonOps
 *  com.mojang.serialization.Lifecycle
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.MapLike
 *  com.mojang.serialization.RecordBuilder
 *  com.mojang.serialization.codecs.BaseMapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.floats.FloatArrayList
 *  it.unimi.dsi.fastutil.objects.Object2BooleanMap
 *  it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  org.apache.commons.lang3.StringEscapeUtils
 *  org.apache.commons.lang3.mutable.MutableObject
 *  org.joml.AxisAngle4f
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.primitives.UnsignedBytes;
import com.google.gson.JsonElement;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JavaOps;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import com.mojang.serialization.codecs.BaseMapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Arrays;
import java.util.Base64;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Stream;
import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.mutable.MutableObject;
import org.joml.AxisAngle4f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class axw {
    public static final Codec<JsonElement> a = axw.a(JsonOps.INSTANCE);
    public static final Codec<Object> b = axw.a(JavaOps.INSTANCE);
    public static final Codec<Vector3f> c = Codec.FLOAT.listOf().comapFlatMap($$02 -> ad.a($$02, 3).map($$0 -> new Vector3f(((Float)$$0.get(0)).floatValue(), ((Float)$$0.get(1)).floatValue(), ((Float)$$0.get(2)).floatValue())), $$0 -> List.of(Float.valueOf($$0.x()), Float.valueOf($$0.y()), Float.valueOf($$0.z())));
    public static final Codec<Vector4f> d = Codec.FLOAT.listOf().comapFlatMap($$02 -> ad.a($$02, 4).map($$0 -> new Vector4f(((Float)$$0.get(0)).floatValue(), ((Float)$$0.get(1)).floatValue(), ((Float)$$0.get(2)).floatValue(), ((Float)$$0.get(3)).floatValue())), $$0 -> List.of(Float.valueOf($$0.x()), Float.valueOf($$0.y()), Float.valueOf($$0.z()), Float.valueOf($$0.w())));
    public static final Codec<Quaternionf> e = Codec.FLOAT.listOf().comapFlatMap($$02 -> ad.a($$02, 4).map($$0 -> new Quaternionf(((Float)$$0.get(0)).floatValue(), ((Float)$$0.get(1)).floatValue(), ((Float)$$0.get(2)).floatValue(), ((Float)$$0.get(3)).floatValue()).normalize()), $$0 -> List.of(Float.valueOf($$0.x), Float.valueOf($$0.y), Float.valueOf($$0.z), Float.valueOf($$0.w)));
    public static final Codec<AxisAngle4f> f = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.FLOAT.fieldOf("angle").forGetter($$0 -> Float.valueOf($$0.angle)), (App)c.fieldOf("axis").forGetter($$0 -> new Vector3f($$0.x, $$0.y, $$0.z))).apply((Applicative)$$02, AxisAngle4f::new));
    public static final Codec<Quaternionf> g = Codec.withAlternative(e, (Codec)f.xmap(Quaternionf::new, AxisAngle4f::new));
    public static Codec<Matrix4f> h = Codec.FLOAT.listOf().comapFlatMap($$02 -> ad.a($$02, 16).map($$0 -> {
        Matrix4f $$1 = new Matrix4f();
        for (int $$2 = 0; $$2 < $$0.size(); ++$$2) {
            $$1.setRowColumn($$2 >> 2, $$2 & 3, ((Float)$$0.get($$2)).floatValue());
        }
        return $$1.determineProperties();
    }), $$0 -> {
        FloatArrayList $$1 = new FloatArrayList(16);
        for (int $$2 = 0; $$2 < 16; ++$$2) {
            $$1.add($$0.getRowColumn($$2 >> 2, $$2 & 3));
        }
        return $$1;
    });
    public static final Codec<Integer> i = Codec.withAlternative((Codec)Codec.INT, d, $$0 -> axy.b.a($$0.w(), $$0.x(), $$0.y(), $$0.z()));
    public static final Codec<Integer> j = Codec.BYTE.flatComapMap(UnsignedBytes::toInt, $$0 -> {
        if ($$0 > 255) {
            return DataResult.error(() -> "Unsigned byte was too large: " + $$0 + " > 255");
        }
        return DataResult.success((Object)$$0.byteValue());
    });
    public static final Codec<Integer> k = axw.a(0, Integer.MAX_VALUE, (Integer $$0) -> "Value must be non-negative: " + $$0);
    public static final Codec<Integer> l = axw.a(1, Integer.MAX_VALUE, (Integer $$0) -> "Value must be positive: " + $$0);
    public static final Codec<Float> m = axw.a(0.0f, Float.MAX_VALUE, (Float $$0) -> "Value must be positive: " + $$0);
    public static final Codec<Pattern> n = Codec.STRING.comapFlatMap($$0 -> {
        try {
            return DataResult.success((Object)Pattern.compile($$0));
        }
        catch (PatternSyntaxException $$1) {
            return DataResult.error(() -> "Invalid regex pattern '" + $$0 + "': " + $$1.getMessage());
        }
    }, Pattern::pattern);
    public static final Codec<Instant> o = axw.a(DateTimeFormatter.ISO_INSTANT).xmap(Instant::from, Function.identity());
    public static final Codec<byte[]> p = Codec.STRING.comapFlatMap($$0 -> {
        try {
            return DataResult.success((Object)Base64.getDecoder().decode((String)$$0));
        }
        catch (IllegalArgumentException $$1) {
            return DataResult.error(() -> "Malformed base64 string");
        }
    }, $$0 -> Base64.getEncoder().encodeToString((byte[])$$0));
    public static final Codec<String> q = Codec.STRING.comapFlatMap($$0 -> DataResult.success((Object)StringEscapeUtils.unescapeJava((String)$$0)), StringEscapeUtils::escapeJava);
    public static final Codec<c> r = Codec.STRING.comapFlatMap($$02 -> $$02.startsWith("#") ? akr.d($$02.substring(1)).map($$0 -> new c((akr)$$0, true)) : akr.d($$02).map($$0 -> new c((akr)$$0, false)), c::c);
    public static final Function<Optional<Long>, OptionalLong> s = $$0 -> $$0.map(OptionalLong::of).orElseGet(OptionalLong::empty);
    public static final Function<OptionalLong, Optional<Long>> t = $$0 -> $$0.isPresent() ? Optional.of($$0.getAsLong()) : Optional.empty();
    public static final Codec<BitSet> u = Codec.LONG_STREAM.xmap($$0 -> BitSet.valueOf($$0.toArray()), $$0 -> Arrays.stream($$0.toLongArray()));
    private static final Codec<Property> B = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.STRING.fieldOf("name").forGetter(Property::name), (App)Codec.STRING.fieldOf("value").forGetter(Property::value), (App)Codec.STRING.lenientOptionalFieldOf("signature").forGetter($$0 -> Optional.ofNullable($$0.signature()))).apply((Applicative)$$02, ($$0, $$1, $$2) -> new Property($$0, $$1, (String)$$2.orElse(null))));
    public static final Codec<PropertyMap> v = Codec.either((Codec)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING.listOf()), (Codec)B.listOf()).xmap($$0 -> {
        PropertyMap $$13 = new PropertyMap();
        $$0.ifLeft($$12 -> $$12.forEach(($$1, $$2) -> {
            for (String $$3 : $$2) {
                $$13.put($$1, (Object)new Property($$1, $$3));
            }
        })).ifRight($$1 -> {
            for (Property $$2 : $$1) {
                $$13.put((Object)$$2.name(), (Object)$$2);
            }
        });
        return $$13;
    }, $$0 -> Either.right($$0.values().stream().toList()));
    public static final Codec<String> w = Codec.string((int)0, (int)16).validate($$0 -> {
        if (azl.f($$0)) {
            return DataResult.success((Object)$$0);
        }
        return DataResult.error(() -> "Player name contained disallowed characters: '" + $$0 + "'");
    });
    private static final MapCodec<GameProfile> C = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)kg.e.fieldOf("id").forGetter(GameProfile::getId), (App)w.fieldOf("name").forGetter(GameProfile::getName)).apply((Applicative)$$0, GameProfile::new));
    public static final Codec<GameProfile> x = RecordCodecBuilder.create($$02 -> $$02.group((App)C.forGetter(Function.identity()), (App)v.lenientOptionalFieldOf("properties", (Object)new PropertyMap()).forGetter(GameProfile::getProperties)).apply((Applicative)$$02, ($$0, $$12) -> {
        $$12.forEach(($$1, $$2) -> $$0.getProperties().put($$1, $$2));
        return $$0;
    }));
    public static final Codec<String> y = Codec.STRING.validate($$0 -> $$0.isEmpty() ? DataResult.error(() -> "Expected non-empty string") : DataResult.success((Object)$$0));
    public static final Codec<Integer> z = Codec.STRING.comapFlatMap($$0 -> {
        int[] $$1 = $$0.codePoints().toArray();
        if ($$1.length != 1) {
            return DataResult.error(() -> "Expected one codepoint, got: " + $$0);
        }
        return DataResult.success((Object)$$1[0]);
    }, Character::toString);
    public static Codec<String> A = Codec.STRING.validate($$0 -> {
        if (!akr.i($$0)) {
            return DataResult.error(() -> "Invalid string to use as a resource path element: " + $$0);
        }
        return DataResult.success((Object)$$0);
    });

    public static <T> Codec<T> a(DynamicOps<T> $$0) {
        return Codec.PASSTHROUGH.xmap($$1 -> $$1.convert($$0).getValue(), $$1 -> new Dynamic($$0, $$1));
    }

    public static <P, I> Codec<I> a(Codec<P> $$0, String $$13, String $$22, BiFunction<P, P, DataResult<I>> $$32, Function<I, P> $$4, Function<I, P> $$5) {
        Codec $$6 = Codec.list($$0).comapFlatMap($$12 -> ad.a($$12, 2).flatMap($$1 -> {
            Object $$2 = $$1.get(0);
            Object $$3 = $$1.get(1);
            return (DataResult)$$32.apply($$2, $$3);
        }), $$2 -> ImmutableList.of($$4.apply($$2), $$5.apply($$2)));
        Codec $$7 = RecordCodecBuilder.create($$3 -> $$3.group((App)$$0.fieldOf($$13).forGetter(Pair::getFirst), (App)$$0.fieldOf($$22).forGetter(Pair::getSecond)).apply((Applicative)$$3, Pair::of)).comapFlatMap($$1 -> (DataResult)$$32.apply($$1.getFirst(), $$1.getSecond()), $$2 -> Pair.of($$4.apply($$2), $$5.apply($$2)));
        Codec $$8 = Codec.withAlternative((Codec)$$6, (Codec)$$7);
        return Codec.either($$0, (Codec)$$8).comapFlatMap($$12 -> (DataResult)$$12.map($$1 -> (DataResult)$$32.apply($$1, $$1), DataResult::success), $$2 -> {
            Object $$4;
            Object $$3 = $$4.apply($$2);
            if (Objects.equals($$3, $$4 = $$5.apply($$2))) {
                return Either.left($$3);
            }
            return Either.right((Object)$$2);
        });
    }

    public static <A> Codec.ResultFunction<A> a(final A $$0) {
        return new Codec.ResultFunction<A>(){

            public <T> DataResult<Pair<A, T>> apply(DynamicOps<T> $$02, T $$1, DataResult<Pair<A, T>> $$2) {
                MutableObject $$3 = new MutableObject();
                Optional $$4 = $$2.resultOrPartial(arg_0 -> ((MutableObject)$$3).setValue(arg_0));
                if ($$4.isPresent()) {
                    return $$2;
                }
                return DataResult.error(() -> "(" + (String)$$3.getValue() + " -> using default)", (Object)Pair.of((Object)$$0, $$1));
            }

            public <T> DataResult<T> coApply(DynamicOps<T> $$02, A $$1, DataResult<T> $$2) {
                return $$2;
            }

            public String toString() {
                return "OrElsePartial[" + String.valueOf($$0) + "]";
            }
        };
    }

    public static <E> Codec<E> a(ToIntFunction<E> $$0, IntFunction<E> $$12, int $$22) {
        return Codec.INT.flatXmap($$1 -> Optional.ofNullable($$12.apply((int)$$1)).map(DataResult::success).orElseGet(() -> DataResult.error(() -> "Unknown element id: " + $$1)), $$2 -> {
            int $$3 = $$0.applyAsInt($$2);
            return $$3 == $$22 ? DataResult.error(() -> "Element with unknown id: " + String.valueOf($$2)) : DataResult.success((Object)$$3);
        });
    }

    public static <E> Codec<E> a(final Codec<E> $$0, final Codec<E> $$1) {
        return new Codec<E>(){

            public <T> DataResult<T> encode(E $$02, DynamicOps<T> $$12, T $$2) {
                if ($$12.compressMaps()) {
                    return $$1.encode($$02, $$12, $$2);
                }
                return $$0.encode($$02, $$12, $$2);
            }

            public <T> DataResult<Pair<E, T>> decode(DynamicOps<T> $$02, T $$12) {
                if ($$02.compressMaps()) {
                    return $$1.decode($$02, $$12);
                }
                return $$0.decode($$02, $$12);
            }

            public String toString() {
                return String.valueOf($$0) + " orCompressed " + String.valueOf($$1);
            }
        };
    }

    public static <E> MapCodec<E> a(final MapCodec<E> $$0, final MapCodec<E> $$1) {
        return new MapCodec<E>(){

            public <T> RecordBuilder<T> encode(E $$02, DynamicOps<T> $$12, RecordBuilder<T> $$2) {
                if ($$12.compressMaps()) {
                    return $$1.encode($$02, $$12, $$2);
                }
                return $$0.encode($$02, $$12, $$2);
            }

            public <T> DataResult<E> decode(DynamicOps<T> $$02, MapLike<T> $$12) {
                if ($$02.compressMaps()) {
                    return $$1.decode($$02, $$12);
                }
                return $$0.decode($$02, $$12);
            }

            public <T> Stream<T> keys(DynamicOps<T> $$02) {
                return $$1.keys($$02);
            }

            public String toString() {
                return String.valueOf($$0) + " orCompressed " + String.valueOf($$1);
            }
        };
    }

    public static <E> Codec<E> a(Codec<E> $$0, final Function<E, Lifecycle> $$1, final Function<E, Lifecycle> $$2) {
        return $$0.mapResult(new Codec.ResultFunction<E>(){

            public <T> DataResult<Pair<E, T>> apply(DynamicOps<T> $$0, T $$12, DataResult<Pair<E, T>> $$22) {
                return $$22.result().map($$2 -> $$22.setLifecycle((Lifecycle)$$1.apply($$2.getFirst()))).orElse($$22);
            }

            public <T> DataResult<T> coApply(DynamicOps<T> $$0, E $$12, DataResult<T> $$22) {
                return $$22.setLifecycle((Lifecycle)$$2.apply($$12));
            }

            public String toString() {
                return "WithLifecycle[" + String.valueOf($$1) + " " + String.valueOf($$2) + "]";
            }
        });
    }

    public static <E> Codec<E> a(Codec<E> $$0, Function<E, Lifecycle> $$1) {
        return axw.a($$0, $$1, $$1);
    }

    public static <K, V> b<K, V> b(Codec<K> $$0, Codec<V> $$1) {
        return new b<K, V>($$0, $$1);
    }

    private static Codec<Integer> a(int $$0, int $$1, Function<Integer, String> $$2) {
        return Codec.INT.validate($$3 -> {
            if ($$3.compareTo($$0) >= 0 && $$3.compareTo($$1) <= 0) {
                return DataResult.success((Object)$$3);
            }
            return DataResult.error(() -> (String)$$2.apply((Integer)$$3));
        });
    }

    public static Codec<Integer> a(int $$0, int $$1) {
        return axw.a($$0, $$1, (Integer $$2) -> "Value must be within range [" + $$0 + ";" + $$1 + "]: " + $$2);
    }

    private static Codec<Float> a(float $$0, float $$1, Function<Float, String> $$2) {
        return Codec.FLOAT.validate($$3 -> {
            if ($$3.compareTo(Float.valueOf($$0)) > 0 && $$3.compareTo(Float.valueOf($$1)) <= 0) {
                return DataResult.success((Object)$$3);
            }
            return DataResult.error(() -> (String)$$2.apply((Float)$$3));
        });
    }

    public static <T> Codec<List<T>> a(Codec<List<T>> $$02) {
        return $$02.validate($$0 -> $$0.isEmpty() ? DataResult.error(() -> "List must have contents") : DataResult.success((Object)$$0));
    }

    public static <T> Codec<jq<T>> b(Codec<jq<T>> $$02) {
        return $$02.validate($$0 -> {
            if ($$0.c().right().filter(List::isEmpty).isPresent()) {
                return DataResult.error(() -> "List must have contents");
            }
            return DataResult.success((Object)$$0);
        });
    }

    public static <E> MapCodec<E> a(Function<DynamicOps<?>, DataResult<E>> $$0) {
        class A
        extends MapCodec<E> {
            final /* synthetic */ Function a;

            A(Function function) {
                this.a = function;
            }

            public <T> RecordBuilder<T> encode(E $$0, DynamicOps<T> $$1, RecordBuilder<T> $$2) {
                return $$2;
            }

            public <T> DataResult<E> decode(DynamicOps<T> $$0, MapLike<T> $$1) {
                return (DataResult)this.a.apply($$0);
            }

            public String toString() {
                return "ContextRetrievalCodec[" + String.valueOf(this.a) + "]";
            }

            public <T> Stream<T> keys(DynamicOps<T> $$0) {
                return Stream.empty();
            }
        }
        return new A($$0);
    }

    public static <E, L extends Collection<E>, T> Function<L, DataResult<L>> b(Function<E, T> $$0) {
        return $$1 -> {
            Iterator $$2 = $$1.iterator();
            if ($$2.hasNext()) {
                Object $$3 = $$0.apply($$2.next());
                while ($$2.hasNext()) {
                    Object $$4 = $$2.next();
                    Object $$5 = $$0.apply($$4);
                    if ($$5 == $$3) continue;
                    return DataResult.error(() -> "Mixed type list: element " + String.valueOf($$4) + " had type " + String.valueOf($$5) + ", but list is of type " + String.valueOf($$3));
                }
            }
            return DataResult.success((Object)$$1, (Lifecycle)Lifecycle.stable());
        };
    }

    public static <A> Codec<A> c(final Codec<A> $$0) {
        return Codec.of($$0, (Decoder)new Decoder<A>(){

            public <T> DataResult<Pair<A, T>> decode(DynamicOps<T> $$02, T $$1) {
                try {
                    return $$0.decode($$02, $$1);
                }
                catch (Exception $$2) {
                    return DataResult.error(() -> "Caught exception decoding " + String.valueOf($$1) + ": " + $$2.getMessage());
                }
            }
        });
    }

    public static Codec<TemporalAccessor> a(DateTimeFormatter $$0) {
        return Codec.STRING.comapFlatMap($$1 -> {
            try {
                return DataResult.success((Object)$$0.parse((CharSequence)$$1));
            }
            catch (Exception $$2) {
                return DataResult.error($$2::getMessage);
            }
        }, $$0::format);
    }

    public static MapCodec<OptionalLong> a(MapCodec<Optional<Long>> $$0) {
        return $$0.xmap(s, t);
    }

    public static <K, V> Codec<Map<K, V>> a(Codec<Map<K, V>> $$0, int $$12) {
        return $$0.validate($$1 -> {
            if ($$1.size() > $$12) {
                return DataResult.error(() -> "Map is too long: " + $$1.size() + ", expected range [0-" + $$12 + "]");
            }
            return DataResult.success((Object)$$1);
        });
    }

    public static <T> Codec<Object2BooleanMap<T>> d(Codec<T> $$0) {
        return Codec.unboundedMap($$0, (Codec)Codec.BOOL).xmap(Object2BooleanOpenHashMap::new, Object2ObjectOpenHashMap::new);
    }

    @Deprecated
    public static <K, V> MapCodec<V> a(final String $$0, final String $$1, final Codec<K> $$2, final Function<? super V, ? extends K> $$3, final Function<? super K, ? extends Codec<? extends V>> $$4) {
        return new MapCodec<V>(){

            public <T> Stream<T> keys(DynamicOps<T> $$02) {
                return Stream.of($$02.createString($$0), $$02.createString($$1));
            }

            public <T> DataResult<V> decode(DynamicOps<T> $$02, MapLike<T> $$12) {
                Object $$22 = $$12.get($$0);
                if ($$22 == null) {
                    return DataResult.error(() -> "Missing \"" + $$0 + "\" in: " + String.valueOf($$12));
                }
                return $$2.decode($$02, $$22).flatMap($$4 -> {
                    Object $$5 = Objects.requireNonNullElseGet($$12.get($$1), () -> ((DynamicOps)$$02).emptyMap());
                    return ((Codec)$$4.apply($$4.getFirst())).decode($$02, $$5).map(Pair::getFirst);
                });
            }

            public <T> RecordBuilder<T> encode(V $$02, DynamicOps<T> $$12, RecordBuilder<T> $$22) {
                Object $$32 = $$3.apply($$02);
                $$22.add($$0, $$2.encodeStart($$12, $$32));
                DataResult<T> $$42 = this.a((Codec)$$4.apply($$32), $$02, $$12);
                if ($$42.result().isEmpty() || !Objects.equals($$42.result().get(), $$12.emptyMap())) {
                    $$22.add($$1, $$42);
                }
                return $$22;
            }

            private <T, V2 extends V> DataResult<T> a(Codec<V2> $$02, V $$12, DynamicOps<T> $$22) {
                return $$02.encodeStart($$22, $$12);
            }
        };
    }

    public static <A> Codec<Optional<A>> e(final Codec<A> $$0) {
        return new Codec<Optional<A>>(){

            public <T> DataResult<Pair<Optional<A>, T>> decode(DynamicOps<T> $$02, T $$1) {
                if (7.a($$02, $$1)) {
                    return DataResult.success((Object)Pair.of(Optional.empty(), $$1));
                }
                return $$0.decode($$02, $$1).map($$0 -> $$0.mapFirst(Optional::of));
            }

            private static <T> boolean a(DynamicOps<T> $$02, T $$1) {
                Optional $$2 = $$02.getMap($$1).result();
                return $$2.isPresent() && ((MapLike)$$2.get()).entries().findAny().isEmpty();
            }

            public <T> DataResult<T> a(Optional<A> $$02, DynamicOps<T> $$1, T $$2) {
                if ($$02.isEmpty()) {
                    return DataResult.success((Object)$$1.emptyMap());
                }
                return $$0.encode($$02.get(), $$1, $$2);
            }

            public /* synthetic */ DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
                return this.a((Optional)object, dynamicOps, object2);
            }
        };
    }

    public static final class b<K, V>
    extends Record
    implements Codec<Map<K, V>>,
    BaseMapCodec<K, V> {
        private final Codec<K> a;
        private final Codec<V> b;

        public b(Codec<K> $$0, Codec<V> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        public <T> DataResult<Map<K, V>> decode(DynamicOps<T> $$0, MapLike<T> $$1) {
            ImmutableMap.Builder $$2 = ImmutableMap.builder();
            for (Pair $$3 : $$1.entries().toList()) {
                DataResult $$5;
                DataResult $$4 = this.keyCodec().parse($$0, $$3.getFirst());
                DataResult $$6 = $$4.apply2stable(Pair::of, $$5 = this.elementCodec().parse($$0, $$3.getSecond()));
                Optional $$7 = $$6.error();
                if ($$7.isPresent()) {
                    String $$8 = ((DataResult.Error)$$7.get()).message();
                    return DataResult.error(() -> {
                        if ($$4.result().isPresent()) {
                            return "Map entry '" + String.valueOf($$4.result().get()) + "' : " + $$8;
                        }
                        return $$8;
                    });
                }
                if ($$6.result().isPresent()) {
                    Pair $$9 = (Pair)$$6.result().get();
                    $$2.put($$9.getFirst(), $$9.getSecond());
                    continue;
                }
                return DataResult.error(() -> "Empty or invalid map contents are not allowed");
            }
            ImmutableMap $$10 = $$2.build();
            return DataResult.success((Object)$$10);
        }

        public <T> DataResult<Pair<Map<K, V>, T>> decode(DynamicOps<T> $$0, T $$12) {
            return $$0.getMap($$12).setLifecycle(Lifecycle.stable()).flatMap($$1 -> this.decode($$0, (Object)$$1)).map($$1 -> Pair.of((Object)$$1, (Object)$$12));
        }

        public <T> DataResult<T> a(Map<K, V> $$0, DynamicOps<T> $$1, T $$2) {
            return this.encode($$0, $$1, $$1.mapBuilder()).build($$2);
        }

        @Override
        public String toString() {
            return "StrictUnboundedMapCodec[" + String.valueOf(this.a) + " -> " + String.valueOf(this.b) + "]";
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "keyCodec;elementCodec", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "keyCodec;elementCodec", "a", "b"}, this, $$0);
        }

        public Codec<K> keyCodec() {
            return this.a;
        }

        public Codec<V> elementCodec() {
            return this.b;
        }

        public /* synthetic */ DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
            return this.a((Map)object, dynamicOps, object2);
        }
    }

    public record c(akr a, boolean b) {
        @Override
        public String toString() {
            return this.c();
        }

        private String c() {
            return this.b ? "#" + String.valueOf(this.a) : this.a.toString();
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "id;tag", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "id;tag", "a", "b"}, this, $$0);
        }
    }
}

