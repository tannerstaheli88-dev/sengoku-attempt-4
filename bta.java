/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public final class bta
extends Record {
    private final akq<erw> c;
    private final Map<bsy, Float> d;
    public static final Codec<Map<bsy, Float>> a = Codec.either((Codec)Codec.FLOAT, (Codec)Codec.unboundedMap(bsy.i, (Codec)Codec.FLOAT)).xmap($$0 -> (Map)$$0.map(bta::a, Function.identity()), $$0 -> {
        boolean $$1 = $$0.values().stream().distinct().count() == 1L;
        boolean $$2 = $$0.keySet().containsAll(Arrays.asList(bsy.values()));
        if ($$1 && $$2) {
            return Either.left((Object)$$0.values().stream().findFirst().orElse(Float.valueOf(0.0f)));
        }
        return Either.right((Object)$$0);
    });
    public static final Codec<bta> b = RecordCodecBuilder.create($$0 -> $$0.group((App)akq.a(lu.bc).fieldOf("loot_table").forGetter(bta::a), (App)a.optionalFieldOf("slot_drop_chances", Map.of()).forGetter(bta::b)).apply((Applicative)$$0, bta::new));

    public bta(akq<erw> $$0, Map<bsy, Float> $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    private static Map<bsy, Float> a(float $$0) {
        return bta.a(List.of(bsy.values()), $$0);
    }

    private static Map<bsy, Float> a(List<bsy> $$0, float $$1) {
        HashMap $$2 = Maps.newHashMap();
        for (bsy $$3 : $$0) {
            $$2.put($$3, Float.valueOf($$1));
        }
        return $$2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bta.class, "lootTable;slotDropChances", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bta.class, "lootTable;slotDropChances", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bta.class, "lootTable;slotDropChances", "c", "d"}, this, $$0);
    }

    public akq<erw> a() {
        return this.c;
    }

    public Map<bsy, Float> b() {
        return this.d;
    }
}

