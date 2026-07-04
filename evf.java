/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.Set;

public record evf(Optional<bv> b, err.b c) implements evc
{
    private final Optional<bv> b;
    private final err.b c;
    public static final MapCodec<evf> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)bv.a.optionalFieldOf("predicate").forGetter(evf::c), (App)err.b.e.fieldOf("entity").forGetter(evf::d)).apply((Applicative)$$0, evf::new));

    @Override
    public evd b() {
        return eve.f;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(eun.f, this.c.a());
    }

    public boolean a(err $$0) {
        bsr $$1 = $$0.c(this.c.a());
        exc $$2 = $$0.c(eun.f);
        return this.b.isEmpty() || this.b.get().a($$0.d(), $$2, $$1);
    }

    public static evc.a a(err.b $$0) {
        return evf.a($$0, bv.a.a());
    }

    public static evc.a a(err.b $$0, bv.a $$1) {
        return () -> new evf(Optional.of($$1.b()), $$0);
    }

    public static evc.a a(err.b $$0, bv $$1) {
        return () -> new evf(Optional.of($$1), $$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evf.class, "predicate;entityTarget", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evf.class, "predicate;entityTarget", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evf.class, "predicate;entityTarget", "b", "c"}, this, $$0);
    }

    public Optional<bv> c() {
        return this.b;
    }

    public err.b d() {
        return this.c;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

