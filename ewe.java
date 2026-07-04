/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Set;
import javax.annotation.Nullable;

public record ewe(err.b c) implements ewh
{
    public static final MapCodec<ewe> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)err.b.e.fieldOf("target").forGetter(ewe::c)).apply((Applicative)$$0, ewe::new));
    public static final Codec<ewe> b = err.b.e.xmap(ewe::new, ewe::c);

    public static ewh a(err.b $$0) {
        return new ewe($$0);
    }

    @Override
    public ewg a() {
        return ewi.c;
    }

    @Override
    @Nullable
    public eyf a(err $$0) {
        return $$0.c(this.c.a());
    }

    @Override
    public Set<euk<?>> b() {
        return ImmutableSet.of(this.c.a());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ewe.class, "target", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ewe.class, "target", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ewe.class, "target", "c"}, this, $$0);
    }
}

