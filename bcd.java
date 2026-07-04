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

public class bcd
extends bfn {
    private static final String[] a = new String[]{"Text1", "Text2", "Text3", "Text4", "FilteredText1", "FilteredText2", "FilteredText3", "FilteredText4", "Color", "GlowingText"};

    public bcd(Schema $$0, String $$1, String $$2) {
        super($$0, false, $$1, bgr.s, $$2);
    }

    private static <T> Dynamic<T> a(Dynamic<T> $$0) {
        $$0 = $$0.update("front_text", bcd::b);
        $$0 = $$0.update("back_text", bcd::b);
        for (String $$1 : a) {
            $$0 = $$0.remove($$1);
        }
        return $$0;
    }

    private static <T> Dynamic<T> b(Dynamic<T> $$0) {
        boolean $$12 = $$0.get("_filtered_correct").asBoolean(false);
        if ($$12) {
            return $$0.remove("_filtered_correct");
        }
        Optional $$22 = $$0.get("filtered_messages").asStreamOpt().result();
        if ($$22.isEmpty()) {
            return $$0;
        }
        Dynamic $$32 = azv.a($$0.getOps());
        List<Dynamic> $$4 = $$0.get("messages").asStreamOpt().result().orElse(Stream.of(new Dynamic[0])).toList();
        List $$5 = Streams.mapWithIndex((Stream)((Stream)$$22.get()), ($$2, $$3) -> {
            Dynamic $$4 = $$3 < (long)$$4.size() ? (Dynamic)$$4.get((int)$$3) : $$32;
            return $$2.equals((Object)$$32) ? $$4 : $$2;
        }).toList();
        if ($$5.stream().allMatch($$1 -> $$1.equals((Object)$$32))) {
            return $$0.remove("filtered_messages");
        }
        return $$0.set("filtered_messages", $$0.createList($$5.stream()));
    }

    @Override
    protected Typed<?> a(Typed<?> $$0) {
        return $$0.update(DSL.remainderFinder(), bcd::a);
    }
}

