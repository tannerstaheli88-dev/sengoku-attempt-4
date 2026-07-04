/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class dzu
extends Record {
    private final dzw b;
    private final dzt c;
    public static final Codec<dzu> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dzw.a.forGetter(dzu::a), (App)dzt.a.forGetter(dzu::b)).apply((Applicative)$$0, $$0.stable(dzu::new)));

    public dzu(dzw $$0, dzt $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public static <T> DataResult<T> a(DynamicOps<T> $$0, dzw $$1, dzt $$2) {
        return a.encodeStart($$0, (Object)new dzu($$1, $$2));
    }

    public static <T> DataResult<T> a(DynamicOps<T> $$0, dzw $$1, ka $$2) {
        return dzu.a($$0, $$1, new dzt($$2.d(lu.bb)));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dzu.class, "options;dimensions", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dzu.class, "options;dimensions", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dzu.class, "options;dimensions", "b", "c"}, this, $$0);
    }

    public dzw a() {
        return this.b;
    }

    public dzt b() {
        return this.c;
    }
}

