/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.Lifecycle
 */
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import java.util.Optional;

public final class ako<E>
implements Codec<jm<E>> {
    private final akq<? extends jz<E>> a;

    public static <E> ako<E> a(akq<? extends jz<E>> $$0) {
        return new ako<E>($$0);
    }

    private ako(akq<? extends jz<E>> $$0) {
        this.a = $$0;
    }

    public <T> DataResult<T> a(jm<E> $$02, DynamicOps<T> $$1, T $$22) {
        akp $$3;
        Optional $$4;
        if ($$1 instanceof akp && ($$4 = ($$3 = (akp)$$1).a(this.a)).isPresent()) {
            if (!$$02.a($$4.get())) {
                return DataResult.error(() -> "Element " + String.valueOf($$02) + " is not valid in current registry set");
            }
            return (DataResult)$$02.d().map($$2 -> akr.a.encode((Object)$$2.a(), $$1, $$22), $$0 -> DataResult.error(() -> "Elements from registry " + String.valueOf(this.a) + " can't be serialized to a value"));
        }
        return DataResult.error(() -> "Can't access registry " + String.valueOf(this.a));
    }

    public <T> DataResult<Pair<jm<E>, T>> decode(DynamicOps<T> $$0, T $$1) {
        akp $$2;
        Optional $$3;
        if ($$0 instanceof akp && ($$3 = ($$2 = (akp)$$0).b(this.a)).isPresent()) {
            return akr.a.decode($$0, $$1).flatMap($$12 -> {
                akr $$2 = (akr)$$12.getFirst();
                return ((jn)$$3.get()).a(akq.a(this.a, $$2)).map(DataResult::success).orElseGet(() -> DataResult.error(() -> "Failed to get element " + String.valueOf($$2))).map($$1 -> Pair.of((Object)$$1, (Object)$$12.getSecond())).setLifecycle(Lifecycle.stable());
            });
        }
        return DataResult.error(() -> "Can't access registry " + String.valueOf(this.a));
    }

    public String toString() {
        return "RegistryFixedCodec[" + String.valueOf(this.a) + "]";
    }

    public /* synthetic */ DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
        return this.a((jm)object, dynamicOps, object2);
    }
}

