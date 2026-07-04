/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 */
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.Optional;
import java.util.function.Consumer;

public class eum {
    private static final BiMap<akr, eul> y = HashBiMap.create();
    public static final Codec<eul> a = akr.a.comapFlatMap($$0 -> Optional.ofNullable((eul)y.get($$0)).map(DataResult::success).orElseGet(() -> DataResult.error(() -> "No parameter set exists with id: '" + String.valueOf($$0) + "'")), arg_0 -> y.inverse().get(arg_0));
    public static final eul b = eum.a("empty", $$0 -> {});
    public static final eul c = eum.a("chest", $$0 -> $$0.a(eun.f).b(eun.a));
    public static final eul d = eum.a("command", $$0 -> $$0.a(eun.f).b(eun.a));
    public static final eul e = eum.a("selector", $$0 -> $$0.a(eun.f).a(eun.a));
    public static final eul f = eum.a("fishing", $$0 -> $$0.a(eun.f).a(eun.i).b(eun.a));
    public static final eul g = eum.a("entity", $$0 -> $$0.a(eun.a).a(eun.f).a(eun.c).b(eun.d).b(eun.e).b(eun.b));
    public static final eul h = eum.a("equipment", $$0 -> $$0.a(eun.f).a(eun.a));
    public static final eul i = eum.a("archaeology", $$0 -> $$0.a(eun.f).b(eun.a));
    public static final eul j = eum.a("gift", $$0 -> $$0.a(eun.f).a(eun.a));
    public static final eul k = eum.a("barter", $$0 -> $$0.a(eun.a));
    public static final eul l = eum.a("vault", $$0 -> $$0.a(eun.f).b(eun.a));
    public static final eul m = eum.a("advancement_reward", $$0 -> $$0.a(eun.a).a(eun.f));
    public static final eul n = eum.a("advancement_entity", $$0 -> $$0.a(eun.a).a(eun.f));
    public static final eul o = eum.a("advancement_location", $$0 -> $$0.a(eun.a).a(eun.f).a(eun.i).a(eun.g));
    public static final eul p = eum.a("block_use", $$0 -> $$0.a(eun.a).a(eun.f).a(eun.g));
    public static final eul q = eum.a("generic", $$0 -> $$0.a(eun.a).a(eun.b).a(eun.c).a(eun.d).a(eun.e).a(eun.f).a(eun.g).a(eun.h).a(eun.i).a(eun.j));
    public static final eul r = eum.a("block", $$0 -> $$0.a(eun.g).a(eun.f).a(eun.i).b(eun.a).b(eun.h).b(eun.j));
    public static final eul s = eum.a("shearing", $$0 -> $$0.a(eun.f).b(eun.a));
    public static final eul t = eum.a("enchanted_damage", $$0 -> $$0.a(eun.a).a(eun.k).a(eun.f).a(eun.c).b(eun.e).b(eun.d));
    public static final eul u = eum.a("enchanted_item", $$0 -> $$0.a(eun.i).a(eun.k));
    public static final eul v = eum.a("enchanted_location", $$0 -> $$0.a(eun.a).a(eun.k).a(eun.f).a(eun.l));
    public static final eul w = eum.a("enchanted_entity", $$0 -> $$0.a(eun.a).a(eun.k).a(eun.f));
    public static final eul x = eum.a("hit_block", $$0 -> $$0.a(eun.a).a(eun.k).a(eun.f).a(eun.g));

    private static eul a(String $$0, Consumer<eul.a> $$1) {
        eul.a $$2 = new eul.a();
        $$1.accept($$2);
        eul $$3 = $$2.a();
        akr $$4 = akr.b($$0);
        eul $$5 = (eul)y.put((Object)$$4, (Object)$$3);
        if ($$5 != null) {
            throw new IllegalStateException("Loot table parameter set " + String.valueOf($$4) + " is already registered");
        }
        return $$3;
    }
}

