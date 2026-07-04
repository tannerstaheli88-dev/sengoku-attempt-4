/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Streams
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.Typed
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.serialization.Dynamic
 */
import com.google.common.collect.Streams;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class bbb
extends bfn {
    public static final String a = "_filtered_correct";
    private static final String b = "black";

    public bbb(Schema $$0, String $$1, String $$2) {
        super($$0, false, $$1, bgr.s, $$2);
    }

    private static <T> Dynamic<T> a(Dynamic<T> $$0) {
        return $$0.set("front_text", bbb.b($$0)).set("back_text", bbb.c($$0)).set("is_waxed", $$0.createBoolean(false));
    }

    private static <T> Dynamic<T> b(Dynamic<T> $$0) {
        Dynamic $$12 = azv.a($$0.getOps());
        List<Dynamic> $$22 = bbb.a($$0, "Text").map($$1 -> $$1.orElse($$12)).toList();
        Dynamic $$3 = $$0.emptyMap().set("messages", $$0.createList($$22.stream())).set("color", $$0.get("Color").result().orElse($$0.createString(b))).set("has_glowing_text", $$0.get("GlowingText").result().orElse($$0.createBoolean(false))).set(a, $$0.createBoolean(true));
        List<Optional<Dynamic<T>>> $$4 = bbb.a($$0, "FilteredText").toList();
        if ($$4.stream().anyMatch(Optional::isPresent)) {
            $$3 = $$3.set("filtered_messages", $$0.createList(Streams.mapWithIndex($$4.stream(), ($$1, $$2) -> {
                Dynamic $$3 = (Dynamic)$$22.get((int)$$2);
                return $$1.orElse($$3);
            })));
        }
        return $$3;
    }

    private static <T> Stream<Optional<Dynamic<T>>> a(Dynamic<T> $$0, String $$1) {
        return Stream.of($$0.get($$1 + "1").result(), $$0.get($$1 + "2").result(), $$0.get($$1 + "3").result(), $$0.get($$1 + "4").result());
    }

    private static <T> Dynamic<T> c(Dynamic<T> $$0) {
        return $$0.emptyMap().set("messages", bbb.d($$0)).set("color", $$0.createString(b)).set("has_glowing_text", $$0.createBoolean(false));
    }

    private static <T> Dynamic<T> d(Dynamic<T> $$0) {
        Dynamic $$1 = azv.a($$0.getOps());
        return $$0.createList(Stream.of($$1, $$1, $$1, $$1));
    }

    @Override
    protected Typed<?> a(Typed<?> $$0) {
        return $$0.update(DSL.remainderFinder(), bbb::a);
    }
}

