/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;

public final class cxj
extends Record {
    private final Map<jm<dfy>, duf<?>> c;
    public static final cxj a = new cxj(Map.of());
    public static final Codec<cxj> b = Codec.dispatchedMap(lt.e.s(), $$0 -> Codec.STRING.comapFlatMap($$1 -> {
        duf<?> $$2 = ((dfy)$$0.a()).l().a((String)$$1);
        return $$2 != null ? DataResult.success($$2) : DataResult.error(() -> "No property on " + $$0.g() + " with name: " + $$1);
    }, duf::f)).xmap(cxj::new, cxj::a);

    public cxj(Map<jm<dfy>, duf<?>> $$0) {
        this.c = $$0;
    }

    public cxj a(jm<dfy> $$0, duf<?> $$1) {
        return new cxj(ad.a(this.c, $$0, $$1));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxj.class, "properties", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxj.class, "properties", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxj.class, "properties", "c"}, this, $$0);
    }

    public Map<jm<dfy>, duf<?>> a() {
        return this.c;
    }
}

