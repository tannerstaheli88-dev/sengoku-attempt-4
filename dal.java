/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class dal
extends Record
implements dau {
    private final daj c;
    public static final MapCodec<dal> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)daj.b.fieldOf("value").forGetter(dal::b)).apply((Applicative)$$0, dal::new));

    public dal(daj $$0) {
        this.c = $$0;
    }

    @Override
    public float a(int $$0, ayw $$1, float $$2) {
        return $$2 + this.c.a($$0);
    }

    public MapCodec<dal> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dal.class, "value", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dal.class, "value", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dal.class, "value", "c"}, this, $$0);
    }

    public daj b() {
        return this.c;
    }
}

