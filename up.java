/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.MapLike
 *  com.mojang.serialization.RecordBuilder
 *  com.mojang.serialization.RecordBuilder$AbstractStringBuilder
 *  it.unimi.dsi.fastutil.bytes.ByteArrayList
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.longs.LongArrayList
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public class up
implements DynamicOps<uy> {
    public static final up a = new up();
    private static final String b = "";

    protected up() {
    }

    public uy a() {
        return ud.b;
    }

    public <U> U a(DynamicOps<U> $$0, uy $$1) {
        return (U)(switch ($$1.b()) {
            case 0 -> $$0.empty();
            case 1 -> $$0.createByte(((ur)$$1).i());
            case 2 -> $$0.createShort(((ur)$$1).h());
            case 3 -> $$0.createInt(((ur)$$1).g());
            case 4 -> $$0.createLong(((ur)$$1).f());
            case 5 -> $$0.createFloat(((ur)$$1).k());
            case 6 -> $$0.createDouble(((ur)$$1).j());
            case 7 -> $$0.createByteList(ByteBuffer.wrap(((ty)$$1).e()));
            case 8 -> $$0.createString($$1.s_());
            case 9 -> this.convertList($$0, $$1);
            case 10 -> this.convertMap($$0, $$1);
            case 11 -> $$0.createIntList(Arrays.stream(((uf)$$1).g()));
            case 12 -> $$0.createLongList(Arrays.stream(((ui)$$1).g()));
            default -> throw new IllegalStateException("Unknown tag type: " + String.valueOf($$1));
        });
    }

    public DataResult<Number> a(uy $$0) {
        if ($$0 instanceof ur) {
            ur $$1 = (ur)$$0;
            return DataResult.success((Object)$$1.l());
        }
        return DataResult.error(() -> "Not a number");
    }

    public uy a(Number $$0) {
        return uc.a($$0.doubleValue());
    }

    public uy a(byte $$0) {
        return tz.a($$0);
    }

    public uy a(short $$0) {
        return ut.a($$0);
    }

    public uy a(int $$0) {
        return ug.a($$0);
    }

    public uy a(long $$0) {
        return uj.a($$0);
    }

    public uy a(float $$0) {
        return ue.a($$0);
    }

    public uy a(double $$0) {
        return uc.a($$0);
    }

    public uy a(boolean $$0) {
        return tz.a($$0);
    }

    public DataResult<String> b(uy $$0) {
        if ($$0 instanceof uw) {
            uw $$1 = (uw)$$0;
            return DataResult.success((Object)$$1.s_());
        }
        return DataResult.error(() -> "Not a string");
    }

    public uy a(String $$0) {
        return uw.a($$0);
    }

    public DataResult<uy> a(uy $$0, uy $$12) {
        return up.k($$0).map($$1 -> DataResult.success((Object)$$1.a($$12).a())).orElseGet(() -> DataResult.error(() -> "mergeToList called with not a list: " + String.valueOf($$0), (Object)$$0));
    }

    public DataResult<uy> a(uy $$0, List<uy> $$12) {
        return up.k($$0).map($$1 -> DataResult.success((Object)$$1.a($$12).a())).orElseGet(() -> DataResult.error(() -> "mergeToList called with not a list: " + String.valueOf($$0), (Object)$$0));
    }

    public DataResult<uy> a(uy $$0, uy $$1, uy $$2) {
        ub ub2;
        if (!($$0 instanceof ub) && !($$0 instanceof ud)) {
            return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf($$0), (Object)$$0);
        }
        if (!($$1 instanceof uw)) {
            return DataResult.error(() -> "key is not a string: " + String.valueOf($$1), (Object)$$0);
        }
        if ($$0 instanceof ub) {
            ub $$3 = (ub)$$0;
            ub2 = $$3.h();
        } else {
            ub2 = new ub();
        }
        ub $$4 = ub2;
        $$4.a($$1.s_(), $$2);
        return DataResult.success((Object)$$4);
    }

    public DataResult<uy> a(uy $$0, MapLike<uy> $$1) {
        ub ub2;
        if (!($$0 instanceof ub) && !($$0 instanceof ud)) {
            return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf($$0), (Object)$$0);
        }
        if ($$0 instanceof ub) {
            ub $$22 = (ub)$$0;
            ub2 = $$22.h();
        } else {
            ub2 = new ub();
        }
        ub $$3 = ub2;
        ArrayList $$4 = new ArrayList();
        $$1.entries().forEach($$2 -> {
            uy $$3 = (uy)$$2.getFirst();
            if (!($$3 instanceof uw)) {
                $$4.add($$3);
                return;
            }
            $$3.a($$3.s_(), (uy)$$2.getSecond());
        });
        if (!$$4.isEmpty()) {
            return DataResult.error(() -> "some keys are not strings: " + String.valueOf($$4), (Object)$$3);
        }
        return DataResult.success((Object)$$3);
    }

    public DataResult<uy> a(uy $$0, Map<uy, uy> $$1) {
        ub ub2;
        if (!($$0 instanceof ub) && !($$0 instanceof ud)) {
            return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf($$0), (Object)$$0);
        }
        if ($$0 instanceof ub) {
            ub $$2 = (ub)$$0;
            ub2 = $$2.h();
        } else {
            ub2 = new ub();
        }
        ub $$3 = ub2;
        ArrayList<uy> $$4 = new ArrayList<uy>();
        for (Map.Entry<uy, uy> $$5 : $$1.entrySet()) {
            uy $$6 = $$5.getKey();
            if ($$6 instanceof uw) {
                $$3.a($$6.s_(), $$5.getValue());
                continue;
            }
            $$4.add($$6);
        }
        if (!$$4.isEmpty()) {
            return DataResult.error(() -> "some keys are not strings: " + String.valueOf($$4), (Object)$$3);
        }
        return DataResult.success((Object)$$3);
    }

    public DataResult<Stream<Pair<uy, uy>>> c(uy $$02) {
        if ($$02 instanceof ub) {
            ub $$1 = (ub)$$02;
            return DataResult.success($$1.j().stream().map($$0 -> Pair.of((Object)this.a((String)$$0.getKey()), (Object)((uy)$$0.getValue()))));
        }
        return DataResult.error(() -> "Not a map: " + String.valueOf($$02));
    }

    public DataResult<Consumer<BiConsumer<uy, uy>>> d(uy $$0) {
        if ($$0 instanceof ub) {
            ub $$12 = (ub)$$0;
            return DataResult.success($$1 -> {
                for (Map.Entry<String, uy> $$2 : $$12.j()) {
                    $$1.accept(this.a($$2.getKey()), $$2.getValue());
                }
            });
        }
        return DataResult.error(() -> "Not a map: " + String.valueOf($$0));
    }

    public DataResult<MapLike<uy>> e(uy $$0) {
        if ($$0 instanceof ub) {
            final ub $$1 = (ub)$$0;
            return DataResult.success((Object)new MapLike<uy>(){

                @Nullable
                public uy a(uy $$0) {
                    return $$1.c($$0.s_());
                }

                @Nullable
                public uy a(String $$0) {
                    return $$1.c($$0);
                }

                public Stream<Pair<uy, uy>> entries() {
                    return $$1.j().stream().map($$0 -> Pair.of((Object)up.this.a((String)$$0.getKey()), (Object)((uy)$$0.getValue())));
                }

                public String toString() {
                    return "MapLike[" + String.valueOf($$1) + "]";
                }

                @Nullable
                public /* synthetic */ Object get(String string) {
                    return this.a(string);
                }

                @Nullable
                public /* synthetic */ Object get(Object object) {
                    return this.a((uy)object);
                }
            });
        }
        return DataResult.error(() -> "Not a map: " + String.valueOf($$0));
    }

    public uy a(Stream<Pair<uy, uy>> $$0) {
        ub $$12 = new ub();
        $$0.forEach($$1 -> $$12.a(((uy)$$1.getFirst()).s_(), (uy)$$1.getSecond()));
        return $$12;
    }

    private static uy a(ub $$0) {
        uy $$1;
        if ($$0.f() == 1 && ($$1 = $$0.c(b)) != null) {
            return $$1;
        }
        return $$0;
    }

    public DataResult<Stream<uy>> f(uy $$02) {
        if ($$02 instanceof uh) {
            uh $$1 = (uh)$$02;
            if ($$1.f() == 10) {
                return DataResult.success($$1.stream().map($$0 -> up.a((ub)$$0)));
            }
            return DataResult.success($$1.stream());
        }
        if ($$02 instanceof ua) {
            ua $$2 = (ua)$$02;
            return DataResult.success($$2.stream().map($$0 -> $$0));
        }
        return DataResult.error(() -> "Not a list");
    }

    public DataResult<Consumer<Consumer<uy>>> g(uy $$0) {
        if ($$0 instanceof uh) {
            uh $$12 = (uh)$$0;
            if ($$12.f() == 10) {
                return DataResult.success($$1 -> {
                    for (uy $$2 : $$12) {
                        $$1.accept(up.a((ub)$$2));
                    }
                });
            }
            return DataResult.success($$12::forEach);
        }
        if ($$0 instanceof ua) {
            ua $$2 = (ua)$$0;
            return DataResult.success($$2::forEach);
        }
        return DataResult.error(() -> "Not a list: " + String.valueOf($$0));
    }

    public DataResult<ByteBuffer> h(uy $$0) {
        if ($$0 instanceof ty) {
            ty $$1 = (ty)$$0;
            return DataResult.success((Object)ByteBuffer.wrap($$1.e()));
        }
        return super.getByteBuffer((Object)$$0);
    }

    public uy a(ByteBuffer $$0) {
        ByteBuffer $$1 = $$0.duplicate().clear();
        byte[] $$2 = new byte[$$0.capacity()];
        $$1.get(0, $$2, 0, $$2.length);
        return new ty($$2);
    }

    public DataResult<IntStream> i(uy $$0) {
        if ($$0 instanceof uf) {
            uf $$1 = (uf)$$0;
            return DataResult.success((Object)Arrays.stream($$1.g()));
        }
        return super.getIntStream((Object)$$0);
    }

    public uy a(IntStream $$0) {
        return new uf($$0.toArray());
    }

    public DataResult<LongStream> j(uy $$0) {
        if ($$0 instanceof ui) {
            ui $$1 = (ui)$$0;
            return DataResult.success((Object)Arrays.stream($$1.g()));
        }
        return super.getLongStream((Object)$$0);
    }

    public uy a(LongStream $$0) {
        return new ui($$0.toArray());
    }

    public uy b(Stream<uy> $$0) {
        return d.a.a($$0).a();
    }

    public uy a(uy $$0, String $$1) {
        if ($$0 instanceof ub) {
            ub $$2 = (ub)$$0;
            ub $$3 = $$2.h();
            $$3.r($$1);
            return $$3;
        }
        return $$0;
    }

    public String toString() {
        return "NBT";
    }

    public RecordBuilder<uy> mapBuilder() {
        return new h(this);
    }

    private static Optional<f> k(uy $$0) {
        if ($$0 instanceof ud) {
            return Optional.of(d.a);
        }
        if ($$0 instanceof ua) {
            ua $$1 = (ua)$$0;
            if ($$1.isEmpty()) {
                return Optional.of(d.a);
            }
            if ($$1 instanceof uh) {
                uh $$2 = (uh)$$1;
                return switch ($$2.f()) {
                    case 0 -> Optional.of(d.a);
                    case 10 -> Optional.of(new b($$2));
                    default -> Optional.of(new c($$2));
                };
            }
            if ($$1 instanceof ty) {
                ty $$3 = (ty)$$1;
                return Optional.of(new a($$3.e()));
            }
            if ($$1 instanceof uf) {
                uf $$4 = (uf)$$1;
                return Optional.of(new e($$4.g()));
            }
            if ($$1 instanceof ui) {
                ui $$5 = (ui)$$1;
                return Optional.of(new g($$5.g()));
            }
        }
        return Optional.empty();
    }

    public /* synthetic */ Object remove(Object object, String string) {
        return this.a((uy)object, string);
    }

    public /* synthetic */ Object createLongList(LongStream longStream) {
        return this.a(longStream);
    }

    public /* synthetic */ DataResult getLongStream(Object object) {
        return this.j((uy)object);
    }

    public /* synthetic */ Object createIntList(IntStream intStream) {
        return this.a(intStream);
    }

    public /* synthetic */ DataResult getIntStream(Object object) {
        return this.i((uy)object);
    }

    public /* synthetic */ Object createByteList(ByteBuffer byteBuffer) {
        return this.a(byteBuffer);
    }

    public /* synthetic */ DataResult getByteBuffer(Object object) {
        return this.h((uy)object);
    }

    public /* synthetic */ Object createList(Stream stream) {
        return this.b(stream);
    }

    public /* synthetic */ DataResult getList(Object object) {
        return this.g((uy)object);
    }

    public /* synthetic */ DataResult getStream(Object object) {
        return this.f((uy)object);
    }

    public /* synthetic */ DataResult getMap(Object object) {
        return this.e((uy)object);
    }

    public /* synthetic */ Object createMap(Stream stream) {
        return this.a(stream);
    }

    public /* synthetic */ DataResult getMapEntries(Object object) {
        return this.d((uy)object);
    }

    public /* synthetic */ DataResult getMapValues(Object object) {
        return this.c((uy)object);
    }

    public /* synthetic */ DataResult mergeToMap(Object object, MapLike mapLike) {
        return this.a((uy)object, (MapLike<uy>)mapLike);
    }

    public /* synthetic */ DataResult mergeToMap(Object object, Map map) {
        return this.a((uy)object, map);
    }

    public /* synthetic */ DataResult mergeToMap(Object object, Object object2, Object object3) {
        return this.a((uy)object, (uy)object2, (uy)object3);
    }

    public /* synthetic */ DataResult mergeToList(Object object, List list) {
        return this.a((uy)object, list);
    }

    public /* synthetic */ DataResult mergeToList(Object object, Object object2) {
        return this.a((uy)object, (uy)object2);
    }

    public /* synthetic */ Object createString(String string) {
        return this.a(string);
    }

    public /* synthetic */ DataResult getStringValue(Object object) {
        return this.b((uy)object);
    }

    public /* synthetic */ Object createBoolean(boolean bl2) {
        return this.a(bl2);
    }

    public /* synthetic */ Object createDouble(double d2) {
        return this.a(d2);
    }

    public /* synthetic */ Object createFloat(float f2) {
        return this.a(f2);
    }

    public /* synthetic */ Object createLong(long l2) {
        return this.a(l2);
    }

    public /* synthetic */ Object createInt(int n2) {
        return this.a(n2);
    }

    public /* synthetic */ Object createShort(short s2) {
        return this.a(s2);
    }

    public /* synthetic */ Object createByte(byte by2) {
        return this.a(by2);
    }

    public /* synthetic */ Object createNumeric(Number number) {
        return this.a(number);
    }

    public /* synthetic */ DataResult getNumberValue(Object object) {
        return this.a((uy)object);
    }

    public /* synthetic */ Object convertTo(DynamicOps dynamicOps, Object object) {
        return this.a(dynamicOps, (uy)object);
    }

    public /* synthetic */ Object empty() {
        return this.a();
    }

    static class d
    implements f {
        public static final d a = new d();

        private d() {
        }

        @Override
        public f a(uy $$0) {
            if ($$0 instanceof ub) {
                ub $$1 = (ub)$$0;
                return new b().a($$1);
            }
            if ($$0 instanceof tz) {
                tz $$2 = (tz)$$0;
                return new a($$2.i());
            }
            if ($$0 instanceof ug) {
                ug $$3 = (ug)$$0;
                return new e($$3.g());
            }
            if ($$0 instanceof uj) {
                uj $$4 = (uj)$$0;
                return new g($$4.f());
            }
            return new c($$0);
        }

        @Override
        public uy a() {
            return new uh();
        }
    }

    static interface f {
        public f a(uy var1);

        default public f a(Iterable<uy> $$0) {
            f $$1 = this;
            for (uy $$2 : $$0) {
                $$1 = $$1.a($$2);
            }
            return $$1;
        }

        default public f a(Stream<uy> $$0) {
            return this.a($$0::iterator);
        }

        public uy a();
    }

    class h
    extends RecordBuilder.AbstractStringBuilder<uy, ub> {
        protected h(up up2) {
            super((DynamicOps)up2);
        }

        protected ub a() {
            return new ub();
        }

        protected ub a(String $$0, uy $$1, ub $$2) {
            $$2.a($$0, $$1);
            return $$2;
        }

        protected DataResult<uy> a(ub $$0, uy $$1) {
            if ($$1 == null || $$1 == ud.b) {
                return DataResult.success((Object)$$0);
            }
            if ($$1 instanceof ub) {
                ub $$2 = (ub)$$1;
                ub $$3 = $$2.h();
                for (Map.Entry<String, uy> $$4 : $$0.j()) {
                    $$3.a($$4.getKey(), $$4.getValue());
                }
                return DataResult.success((Object)$$3);
            }
            return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf($$1), (Object)$$1);
        }

        protected /* synthetic */ Object append(String string, Object object, Object object2) {
            return this.a(string, (uy)object, (ub)object2);
        }

        protected /* synthetic */ DataResult build(Object object, Object object2) {
            return this.a((ub)object, (uy)object2);
        }

        protected /* synthetic */ Object initBuilder() {
            return this.a();
        }
    }

    static class b
    implements f {
        private final uh a = new uh();

        public b() {
        }

        public b(Collection<uy> $$0) {
            this.a.addAll($$0);
        }

        public b(IntArrayList $$02) {
            $$02.forEach($$0 -> this.a.add(up$b.c(ug.a($$0))));
        }

        public b(ByteArrayList $$02) {
            $$02.forEach($$0 -> this.a.add(up$b.c(tz.a($$0))));
        }

        public b(LongArrayList $$02) {
            $$02.forEach($$0 -> this.a.add(up$b.c(uj.a($$0))));
        }

        private static boolean a(ub $$0) {
            return $$0.f() == 1 && $$0.e(up.b);
        }

        private static uy b(uy $$0) {
            ub $$1;
            if ($$0 instanceof ub && !up$b.a($$1 = (ub)$$0)) {
                return $$1;
            }
            return up$b.c($$0);
        }

        private static ub c(uy $$0) {
            ub $$1 = new ub();
            $$1.a(up.b, $$0);
            return $$1;
        }

        @Override
        public f a(uy $$0) {
            this.a.add(up$b.b($$0));
            return this;
        }

        @Override
        public uy a() {
            return this.a;
        }
    }

    static class c
    implements f {
        private final uh a = new uh();

        c(uy $$0) {
            this.a.add($$0);
        }

        c(uh $$0) {
            this.a.addAll($$0);
        }

        @Override
        public f a(uy $$0) {
            if ($$0.b() != this.a.f()) {
                return new b().a(this.a).a($$0);
            }
            this.a.add($$0);
            return this;
        }

        @Override
        public uy a() {
            return this.a;
        }
    }

    static class a
    implements f {
        private final ByteArrayList a = new ByteArrayList();

        public a(byte $$0) {
            this.a.add($$0);
        }

        public a(byte[] $$0) {
            this.a.addElements(0, $$0);
        }

        @Override
        public f a(uy $$0) {
            if ($$0 instanceof tz) {
                tz $$1 = (tz)$$0;
                this.a.add($$1.i());
                return this;
            }
            return new b(this.a).a($$0);
        }

        @Override
        public uy a() {
            return new ty(this.a.toByteArray());
        }
    }

    static class e
    implements f {
        private final IntArrayList a = new IntArrayList();

        public e(int $$0) {
            this.a.add($$0);
        }

        public e(int[] $$0) {
            this.a.addElements(0, $$0);
        }

        @Override
        public f a(uy $$0) {
            if ($$0 instanceof ug) {
                ug $$1 = (ug)$$0;
                this.a.add($$1.g());
                return this;
            }
            return new b(this.a).a($$0);
        }

        @Override
        public uy a() {
            return new uf(this.a.toIntArray());
        }
    }

    static class g
    implements f {
        private final LongArrayList a = new LongArrayList();

        public g(long $$0) {
            this.a.add($$0);
        }

        public g(long[] $$0) {
            this.a.addElements(0, $$0);
        }

        @Override
        public f a(uy $$0) {
            if ($$0 instanceof uj) {
                uj $$1 = (uj)$$0;
                this.a.add($$1.f());
                return this;
            }
            return new b(this.a).a($$0);
        }

        @Override
        public uy a() {
            return new ui(this.a.toLongArray());
        }
    }
}

