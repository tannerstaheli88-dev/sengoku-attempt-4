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
import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

record elh(bpb<List<eld>> c) implements eld
{
    static MapCodec<elh> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)bpb.b(Codec.list(eld.b)).fieldOf("groups").forGetter(elh::c)).apply((Applicative)$$0, elh::new));

    @Override
    public void a(ayw $$0, BiConsumer<akq<elb>, akq<elb>> $$1) {
        this.c.b($$0).ifPresent($$22 -> ((List)$$22.b()).forEach($$2 -> $$2.a($$0, $$1)));
    }

    @Override
    public Stream<akq<elb>> a() {
        return this.c.e().stream().flatMap($$0 -> ((List)$$0.b()).stream()).flatMap(eld::a);
    }

    public MapCodec<elh> b() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{elh.class, "groups", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{elh.class, "groups", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{elh.class, "groups", "c"}, this, $$0);
    }
}

