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
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public record eur(jm<dac> b, List<Float> c) implements evc
{
    private final jm<dac> b;
    private final List<Float> c;
    public static final MapCodec<eur> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dac.c.fieldOf("enchantment").forGetter(eur::c), (App)axw.a(Codec.FLOAT.listOf()).fieldOf("chances").forGetter(eur::d)).apply((Applicative)$$0, eur::new));

    @Override
    public evd b() {
        return eve.k;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(eun.i);
    }

    public boolean a(err $$0) {
        cuq $$1 = $$0.c(eun.i);
        int $$2 = $$1 != null ? dae.a(this.b, $$1) : 0;
        float $$3 = this.c.get(Math.min($$2, this.c.size() - 1)).floatValue();
        return $$0.b().i() < $$3;
    }

    public static evc.a a(jm<dac> $$0, float ... $$1) {
        ArrayList<Float> $$2 = new ArrayList<Float>($$1.length);
        for (float $$3 : $$1) {
            $$2.add(Float.valueOf($$3));
        }
        return () -> new eur($$0, $$2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eur.class, "enchantment;values", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eur.class, "enchantment;values", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eur.class, "enchantment;values", "b", "c"}, this, $$0);
    }

    public jm<dac> c() {
        return this.b;
    }

    public List<Float> d() {
        return this.c;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

