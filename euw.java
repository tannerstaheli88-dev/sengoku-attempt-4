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
import java.util.Set;

public record euw(boolean b) implements evc
{
    private final boolean b;
    public static final MapCodec<euw> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.BOOL.fieldOf("active").forGetter(euw::e)).apply((Applicative)$$0, euw::new));

    public boolean a(err $$0) {
        return $$0.b(eun.l) == this.b;
    }

    @Override
    public evd b() {
        return eve.s;
    }

    @Override
    public Set<euk<?>> a() {
        return Set.of(eun.l);
    }

    public static evc.a c() {
        return () -> new euw(true);
    }

    public static evc.a d() {
        return () -> new euw(false);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{euw.class, "active", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{euw.class, "active", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{euw.class, "active", "b"}, this, $$0);
    }

    public boolean e() {
        return this.b;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

