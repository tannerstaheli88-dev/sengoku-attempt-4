/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record flq(akr c) implements flo
{
    public static final MapCodec<flq> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akr.a.fieldOf("id").forGetter(flq::c)).apply((Applicative)$$0, flq::new));

    @Override
    public flp a() {
        return flp.e;
    }

    @Override
    public Either<flo.b, flo.c> b() {
        return Either.right((Object)new flo.c(this.c));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{flq.class, "id", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{flq.class, "id", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{flq.class, "id", "c"}, this, $$0);
    }
}

