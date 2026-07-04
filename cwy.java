/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;

public final class cwy
extends Record {
    private final String e;
    private final jm<cul> f;
    private final float g;
    private final Map<jm<csg>, String> h;
    private final wz i;
    public static final Codec<cwy> a = RecordCodecBuilder.create($$0 -> $$0.group((App)axw.A.fieldOf("asset_name").forGetter(cwy::a), (App)ako.a(lu.K).fieldOf("ingredient").forGetter(cwy::b), (App)Codec.FLOAT.fieldOf("item_model_index").forGetter(cwy::c), (App)Codec.unboundedMap(csg.a, (Codec)Codec.STRING).optionalFieldOf("override_armor_materials", Map.of()).forGetter(cwy::d), (App)xb.a.fieldOf("description").forGetter(cwy::e)).apply((Applicative)$$0, cwy::new));
    public static final yx<wk, cwy> b = yx.a(yv.l, cwy::a, yv.b(lu.K), cwy::b, yv.i, cwy::c, yv.a(Object2ObjectOpenHashMap::new, yv.b(lu.az), yv.l), cwy::d, xb.b, cwy::e, cwy::new);
    public static final Codec<jm<cwy>> c = akn.a(lu.aW, a);
    public static final yx<wk, jm<cwy>> d = yv.a(lu.aW, b);

    public cwy(String $$0, jm<cul> $$1, float $$2, Map<jm<csg>, String> $$3, wz $$4) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
        this.h = $$3;
        this.i = $$4;
    }

    public static cwy a(String $$0, cul $$1, float $$2, wz $$3, Map<jm<csg>, String> $$4) {
        return new cwy($$0, lt.g.e($$1), $$2, $$4, $$3);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cwy.class, "assetName;ingredient;itemModelIndex;overrideArmorMaterials;description", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cwy.class, "assetName;ingredient;itemModelIndex;overrideArmorMaterials;description", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cwy.class, "assetName;ingredient;itemModelIndex;overrideArmorMaterials;description", "e", "f", "g", "h", "i"}, this, $$0);
    }

    public String a() {
        return this.e;
    }

    public jm<cul> b() {
        return this.f;
    }

    public float c() {
        return this.g;
    }

    public Map<jm<csg>, String> d() {
        return this.h;
    }

    public wz e() {
        return this.i;
    }
}

