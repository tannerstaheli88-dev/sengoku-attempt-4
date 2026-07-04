/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.Typed
 *  com.mojang.datafixers.types.Type
 *  com.mojang.serialization.Dynamic
 */
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.IntStream;

public class azy {
    public static Dynamic<?> a(Dynamic<?> $$0) {
        Optional $$1 = $$0.get("X").asNumber().result();
        Optional $$2 = $$0.get("Y").asNumber().result();
        Optional $$3 = $$0.get("Z").asNumber().result();
        if ($$1.isEmpty() || $$2.isEmpty() || $$3.isEmpty()) {
            return $$0;
        }
        return $$0.createIntList(IntStream.of(((Number)$$1.get()).intValue(), ((Number)$$2.get()).intValue(), ((Number)$$3.get()).intValue()));
    }

    public static <T, R> Typed<R> a(Type<R> $$0, Typed<T> $$1) {
        return new Typed($$0, $$1.getOps(), $$1.getValue());
    }

    @SafeVarargs
    public static <T> Function<Typed<?>, Typed<?>> a(Function<Typed<?>, Typed<?>> ... $$0) {
        return $$1 -> {
            for (Function $$2 : $$0) {
                $$1 = (Typed)$$2.apply($$1);
            }
            return $$1;
        };
    }
}

