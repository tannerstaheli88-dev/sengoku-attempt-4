/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.MapLike
 *  com.mojang.serialization.RecordBuilder
 *  com.mojang.serialization.RecordBuilder$AbstractUniversalBuilder
 */
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class ayq
implements DynamicOps<azs> {
    public static final ayq a = new ayq();

    private ayq() {
    }

    public <U> U a(DynamicOps<U> $$0, azs $$1) {
        return (U)$$0.empty();
    }

    public azs a() {
        return azs.a;
    }

    public azs b() {
        return azs.a;
    }

    public azs c() {
        return azs.a;
    }

    public azs a(Number $$0) {
        return azs.a;
    }

    public azs a(byte $$0) {
        return azs.a;
    }

    public azs a(short $$0) {
        return azs.a;
    }

    public azs a(int $$0) {
        return azs.a;
    }

    public azs a(long $$0) {
        return azs.a;
    }

    public azs a(float $$0) {
        return azs.a;
    }

    public azs a(double $$0) {
        return azs.a;
    }

    public azs a(boolean $$0) {
        return azs.a;
    }

    public azs a(String $$0) {
        return azs.a;
    }

    public DataResult<Number> a(azs $$0) {
        return DataResult.error(() -> "Not a number");
    }

    public DataResult<Boolean> b(azs $$0) {
        return DataResult.error(() -> "Not a boolean");
    }

    public DataResult<String> c(azs $$0) {
        return DataResult.error(() -> "Not a string");
    }

    public DataResult<azs> a(azs $$0, azs $$1) {
        return DataResult.success((Object)((Object)azs.a));
    }

    public DataResult<azs> a(azs $$0, List<azs> $$1) {
        return DataResult.success((Object)((Object)azs.a));
    }

    public DataResult<azs> a(azs $$0, azs $$1, azs $$2) {
        return DataResult.success((Object)((Object)azs.a));
    }

    public DataResult<azs> a(azs $$0, Map<azs, azs> $$1) {
        return DataResult.success((Object)((Object)azs.a));
    }

    public DataResult<azs> a(azs $$0, MapLike<azs> $$1) {
        return DataResult.success((Object)((Object)azs.a));
    }

    public DataResult<Stream<Pair<azs, azs>>> d(azs $$0) {
        return DataResult.error(() -> "Not a map");
    }

    public DataResult<Consumer<BiConsumer<azs, azs>>> e(azs $$0) {
        return DataResult.error(() -> "Not a map");
    }

    public DataResult<MapLike<azs>> f(azs $$0) {
        return DataResult.error(() -> "Not a map");
    }

    public DataResult<Stream<azs>> g(azs $$0) {
        return DataResult.error(() -> "Not a list");
    }

    public DataResult<Consumer<Consumer<azs>>> h(azs $$0) {
        return DataResult.error(() -> "Not a list");
    }

    public DataResult<ByteBuffer> i(azs $$0) {
        return DataResult.error(() -> "Not a byte list");
    }

    public DataResult<IntStream> j(azs $$0) {
        return DataResult.error(() -> "Not an int list");
    }

    public DataResult<LongStream> k(azs $$0) {
        return DataResult.error(() -> "Not a long list");
    }

    public azs a(Stream<Pair<azs, azs>> $$0) {
        return azs.a;
    }

    public azs a(Map<azs, azs> $$0) {
        return azs.a;
    }

    public azs b(Stream<azs> $$0) {
        return azs.a;
    }

    public azs a(ByteBuffer $$0) {
        return azs.a;
    }

    public azs a(IntStream $$0) {
        return azs.a;
    }

    public azs a(LongStream $$0) {
        return azs.a;
    }

    public azs a(azs $$0, String $$1) {
        return $$0;
    }

    public RecordBuilder<azs> mapBuilder() {
        return new a(this);
    }

    public String toString() {
        return "Null";
    }

    public /* synthetic */ Object remove(Object object, String string) {
        return this.a((azs)((Object)object), string);
    }

    public /* synthetic */ Object createLongList(LongStream longStream) {
        return this.a(longStream);
    }

    public /* synthetic */ DataResult getLongStream(Object object) {
        return this.k((azs)((Object)object));
    }

    public /* synthetic */ Object createIntList(IntStream intStream) {
        return this.a(intStream);
    }

    public /* synthetic */ DataResult getIntStream(Object object) {
        return this.j((azs)((Object)object));
    }

    public /* synthetic */ Object createByteList(ByteBuffer byteBuffer) {
        return this.a(byteBuffer);
    }

    public /* synthetic */ DataResult getByteBuffer(Object object) {
        return this.i((azs)((Object)object));
    }

    public /* synthetic */ Object createList(Stream stream) {
        return this.b(stream);
    }

    public /* synthetic */ DataResult getList(Object object) {
        return this.h((azs)((Object)object));
    }

    public /* synthetic */ DataResult getStream(Object object) {
        return this.g((azs)((Object)object));
    }

    public /* synthetic */ Object createMap(Map map) {
        return this.a(map);
    }

    public /* synthetic */ DataResult getMap(Object object) {
        return this.f((azs)((Object)object));
    }

    public /* synthetic */ Object createMap(Stream stream) {
        return this.a(stream);
    }

    public /* synthetic */ DataResult getMapEntries(Object object) {
        return this.e((azs)((Object)object));
    }

    public /* synthetic */ DataResult getMapValues(Object object) {
        return this.d((azs)((Object)object));
    }

    public /* synthetic */ DataResult mergeToMap(Object object, MapLike mapLike) {
        return this.a((azs)((Object)object), (MapLike<azs>)mapLike);
    }

    public /* synthetic */ DataResult mergeToMap(Object object, Map map) {
        return this.a((azs)((Object)object), map);
    }

    public /* synthetic */ DataResult mergeToMap(Object object, Object object2, Object object3) {
        return this.a((azs)((Object)object), (azs)((Object)object2), (azs)((Object)object3));
    }

    public /* synthetic */ DataResult mergeToList(Object object, List list) {
        return this.a((azs)((Object)object), list);
    }

    public /* synthetic */ DataResult mergeToList(Object object, Object object2) {
        return this.a((azs)((Object)object), (azs)((Object)object2));
    }

    public /* synthetic */ Object createString(String string) {
        return this.a(string);
    }

    public /* synthetic */ DataResult getStringValue(Object object) {
        return this.c((azs)((Object)object));
    }

    public /* synthetic */ Object createBoolean(boolean bl2) {
        return this.a(bl2);
    }

    public /* synthetic */ DataResult getBooleanValue(Object object) {
        return this.b((azs)((Object)object));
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
        return this.a((azs)((Object)object));
    }

    public /* synthetic */ Object convertTo(DynamicOps dynamicOps, Object object) {
        return this.a(dynamicOps, (azs)((Object)object));
    }

    public /* synthetic */ Object emptyList() {
        return this.c();
    }

    public /* synthetic */ Object emptyMap() {
        return this.b();
    }

    public /* synthetic */ Object empty() {
        return this.a();
    }

    static final class a
    extends RecordBuilder.AbstractUniversalBuilder<azs, azs> {
        public a(DynamicOps<azs> $$0) {
            super($$0);
        }

        protected azs a() {
            return azs.a;
        }

        protected azs a(azs $$0, azs $$1, azs $$2) {
            return $$2;
        }

        protected DataResult<azs> a(azs $$0, azs $$1) {
            return DataResult.success((Object)((Object)$$1));
        }

        protected /* synthetic */ Object append(Object object, Object object2, Object object3) {
            return this.a((azs)((Object)object), (azs)((Object)object2), (azs)((Object)object3));
        }

        protected /* synthetic */ DataResult build(Object object, Object object2) {
            return this.a((azs)((Object)object), (azs)((Object)object2));
        }

        protected /* synthetic */ Object initBuilder() {
            return this.a();
        }
    }
}

