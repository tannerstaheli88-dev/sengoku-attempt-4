/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record evv(float c) implements evy
{
    public static final MapCodec<evv> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.FLOAT.fieldOf("value").forGetter(evv::c)).apply((Applicative)$$0, evv::new));
    public static final Codec<evv> b = Codec.FLOAT.xmap(evv::new, evv::c);

    @Override
    public evx b() {
        return evz.b;
    }

    @Override
    public float b(err $$0) {
        return this.c;
    }

    public static evv a(float $$0) {
        return new evv($$0);
    }

    @Override
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 == null || this.getClass() != $$0.getClass()) {
            return false;
        }
        return Float.compare(((evv)$$0).c, this.c) == 0;
    }

    @Override
    public int hashCode() {
        return this.c != 0.0f ? Float.floatToIntBits(this.c) : 0;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evv.class, "value", "c"}, this);
    }
}

