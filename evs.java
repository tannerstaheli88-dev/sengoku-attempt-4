/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Set;
import javax.annotation.Nullable;

public record evs(akr b) implements evq
{
    private final akr b;
    public static final MapCodec<evs> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akr.a.fieldOf("source").forGetter(evs::c)).apply((Applicative)$$0, evs::new));

    @Override
    public evp a() {
        return evr.b;
    }

    @Override
    @Nullable
    public uy a(err $$0) {
        return $$0.d().o().aL().a(this.b);
    }

    @Override
    public Set<euk<?>> b() {
        return ImmutableSet.of();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evs.class, "id", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evs.class, "id", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evs.class, "id", "b"}, this, $$0);
    }

    public akr c() {
        return this.b;
    }
}

