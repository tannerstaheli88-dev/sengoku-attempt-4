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

public record euv(Optional<bk> b) implements evc
{
    private final Optional<bk> b;
    public static final MapCodec<euv> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)bk.a.optionalFieldOf("predicate").forGetter(euv::c)).apply((Applicative)$$0, euv::new));

    @Override
    public evd b() {
        return eve.m;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(eun.f, eun.c);
    }

    public boolean a(err $$0) {
        brk $$1 = $$0.c(eun.c);
        exc $$2 = $$0.c(eun.f);
        if ($$2 == null || $$1 == null) {
            return false;
        }
        return this.b.isEmpty() || this.b.get().a($$0.d(), $$2, $$1);
    }

    public static evc.a a(bk.a $$0) {
        return () -> new euv(Optional.of($$0.b()));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{euv.class, "predicate", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{euv.class, "predicate", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{euv.class, "predicate", "b"}, this, $$0);
    }

    public Optional<bk> c() {
        return this.b;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

