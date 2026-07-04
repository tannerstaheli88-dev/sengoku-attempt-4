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

public final class daz
extends Record
implements dau {
    private final daj c;
    public static final MapCodec<daz> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)daj.b.fieldOf("chance").forGetter(daz::b)).apply((Applicative)$$0, daz::new));

    public daz(daj $$0) {
        this.c = $$0;
    }

    @Override
    public float a(int $$0, ayw $$1, float $$2) {
        float $$3 = this.c.a($$0);
        int $$4 = 0;
        int $$5 = 0;
        while ((float)$$5 < $$2) {
            if ($$1.i() < $$3) {
                ++$$4;
            }
            ++$$5;
        }
        return $$2 - (float)$$4;
    }

    public MapCodec<daz> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{daz.class, "chance", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{daz.class, "chance", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{daz.class, "chance", "c"}, this, $$0);
    }

    public daj b() {
        return this.c;
    }
}

