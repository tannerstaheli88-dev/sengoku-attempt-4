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
import java.util.function.BiConsumer;
import java.util.stream.Stream;

record elg(akq<elb> c, bpb<akq<elb>> d) implements eld
{
    static MapCodec<elg> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akq.a(lu.aU).fieldOf("alias").forGetter(elg::c), (App)bpb.b(akq.a(lu.aU)).fieldOf("targets").forGetter(elg::d)).apply((Applicative)$$0, elg::new));

    @Override
    public void a(ayw $$0, BiConsumer<akq<elb>, akq<elb>> $$12) {
        this.d.b($$0).ifPresent($$1 -> $$12.accept(this.c, (akq)$$1.b()));
    }

    @Override
    public Stream<akq<elb>> a() {
        return this.d.e().stream().map(bpd.b::b);
    }

    public MapCodec<elg> b() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{elg.class, "alias;targets", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{elg.class, "alias;targets", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{elg.class, "alias;targets", "c", "d"}, this, $$0);
    }
}

