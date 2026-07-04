/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.Sets;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Set;

public record ewc(evy b, evy c) implements evy
{
    private final evy b;
    private final evy c;
    public static final MapCodec<ewc> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)evz.a.fieldOf("min").forGetter(ewc::c), (App)evz.a.fieldOf("max").forGetter(ewc::d)).apply((Applicative)$$0, ewc::new));

    @Override
    public evx b() {
        return evz.c;
    }

    public static ewc a(float $$0, float $$1) {
        return new ewc(evv.a($$0), evv.a($$1));
    }

    @Override
    public int a(err $$0) {
        return ayo.a($$0.b(), this.b.a($$0), this.c.a($$0));
    }

    @Override
    public float b(err $$0) {
        return ayo.a($$0.b(), this.b.b($$0), this.c.b($$0));
    }

    @Override
    public Set<euk<?>> a() {
        return Sets.union(this.b.a(), this.c.a());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ewc.class, "min;max", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ewc.class, "min;max", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ewc.class, "min;max", "b", "c"}, this, $$0);
    }

    public evy c() {
        return this.b;
    }

    public evy d() {
        return this.c;
    }
}

