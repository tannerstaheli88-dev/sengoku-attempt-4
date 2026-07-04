/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.MapCodec
 */
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import java.util.List;

public class gqs {
    private static final BiMap<akr, gqr> i = HashBiMap.create();
    public static final gqr a = gqs.a("single", gqx.b);
    public static final gqr b = gqs.a("directory", gqu.b);
    public static final gqr c = gqs.a("filter", gqy.b);
    public static final gqr d = gqs.a("unstitch", gqz.b);
    public static final gqr e = gqs.a("paletted_permutations", gqw.b);
    public static Codec<gqr> f = akr.a.flatXmap($$0 -> {
        gqr $$1 = (gqr)i.get($$0);
        return $$1 != null ? DataResult.success((Object)$$1) : DataResult.error(() -> "Unknown type " + String.valueOf($$0));
    }, $$0 -> {
        akr $$1 = (akr)i.inverse().get($$0);
        return $$0 != null ? DataResult.success((Object)$$1) : DataResult.error(() -> "Unknown type " + String.valueOf($$1));
    });
    public static Codec<gqp> g = f.dispatch(gqp::a, gqr::a);
    public static Codec<List<gqp>> h = g.listOf().fieldOf("sources").codec();

    private static gqr a(String $$0, MapCodec<? extends gqp> $$1) {
        gqr $$2 = new gqr($$1);
        akr $$3 = akr.b($$0);
        gqr $$4 = (gqr)i.putIfAbsent((Object)$$3, (Object)$$2);
        if ($$4 != null) {
            throw new IllegalStateException("Duplicate registration " + String.valueOf($$3));
        }
        return $$2;
    }
}

