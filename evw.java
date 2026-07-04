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

public record evw(daj b) implements evy
{
    private final daj b;
    public static final MapCodec<evw> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)daj.b.fieldOf("amount").forGetter(evw::c)).apply((Applicative)$$0, evw::new));

    @Override
    public float b(err $$0) {
        int $$1 = $$0.b(eun.k);
        return this.b.a($$1);
    }

    @Override
    public evx b() {
        return evz.g;
    }

    public static evw a(daj $$0) {
        return new evw($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evw.class, "amount", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evw.class, "amount", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evw.class, "amount", "b"}, this, $$0);
    }

    public daj c() {
        return this.b;
    }
}

