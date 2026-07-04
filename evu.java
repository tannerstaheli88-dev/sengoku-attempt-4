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

public record evu(evy b, evy c) implements evy
{
    private final evy b;
    private final evy c;
    public static final MapCodec<evu> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)evz.a.fieldOf("n").forGetter(evu::c), (App)evz.a.fieldOf("p").forGetter(evu::d)).apply((Applicative)$$0, evu::new));

    @Override
    public evx b() {
        return evz.d;
    }

    @Override
    public int a(err $$0) {
        int $$1 = this.b.a($$0);
        float $$2 = this.c.b($$0);
        ayw $$3 = $$0.b();
        int $$4 = 0;
        for (int $$5 = 0; $$5 < $$1; ++$$5) {
            if (!($$3.i() < $$2)) continue;
            ++$$4;
        }
        return $$4;
    }

    @Override
    public float b(err $$0) {
        return this.a($$0);
    }

    public static evu a(int $$0, float $$1) {
        return new evu(evv.a($$0), evv.a($$1));
    }

    @Override
    public Set<euk<?>> a() {
        return Sets.union(this.b.a(), this.c.a());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evu.class, "n;p", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evu.class, "n;p", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evu.class, "n;p", "b", "c"}, this, $$0);
    }

    public evy c() {
        return this.b;
    }

    public evy d() {
        return this.c;
    }
}

