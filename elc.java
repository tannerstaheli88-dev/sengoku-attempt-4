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

record elc(akq<elb> c, akq<elb> d) implements eld
{
    static MapCodec<elc> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akq.a(lu.aU).fieldOf("alias").forGetter(elc::c), (App)akq.a(lu.aU).fieldOf("target").forGetter(elc::d)).apply((Applicative)$$0, elc::new));

    @Override
    public void a(ayw $$0, BiConsumer<akq<elb>, akq<elb>> $$1) {
        $$1.accept(this.c, this.d);
    }

    @Override
    public Stream<akq<elb>> a() {
        return Stream.of(this.d);
    }

    public MapCodec<elc> b() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{elc.class, "alias;target", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{elc.class, "alias;target", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{elc.class, "alias;target", "c", "d"}, this, $$0);
    }
}

