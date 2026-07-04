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
import java.util.Set;

public final class evi
extends Record
implements evc {
    private final float b;
    private final daj c;
    private final jm<dac> g;
    public static final MapCodec<evi> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("unenchanted_chance").forGetter(evi::c), (App)daj.b.fieldOf("enchanted_chance").forGetter(evi::d), (App)dac.c.fieldOf("enchantment").forGetter(evi::e)).apply((Applicative)$$0, evi::new));

    public evi(float $$0, daj $$1, jm<dac> $$2) {
        this.b = $$0;
        this.c = $$1;
        this.g = $$2;
    }

    @Override
    public evd b() {
        return eve.e;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(eun.d);
    }

    public boolean a(err $$0) {
        int n2;
        bsr $$1 = $$0.c(eun.d);
        if ($$1 instanceof btn) {
            btn $$2 = (btn)$$1;
            n2 = dae.a(this.g, $$2);
        } else {
            n2 = 0;
        }
        int $$3 = n2;
        float $$4 = $$3 > 0 ? this.c.a($$3) : this.b;
        return $$0.b().i() < $$4;
    }

    public static evc.a a(jo.a $$0, float $$1, float $$2) {
        jo.b<dac> $$3 = $$0.b(lu.aL);
        return () -> new evi($$1, new daj.e($$1 + $$2, $$2), $$3.b(dah.s));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evi.class, "unenchantedChance;enchantedChance;enchantment", "b", "c", "g"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evi.class, "unenchantedChance;enchantedChance;enchantment", "b", "c", "g"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evi.class, "unenchantedChance;enchantedChance;enchantment", "b", "c", "g"}, this, $$0);
    }

    public float c() {
        return this.b;
    }

    public daj d() {
        return this.c;
    }

    public jm<dac> e() {
        return this.g;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

