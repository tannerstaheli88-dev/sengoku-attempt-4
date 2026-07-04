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

public record evj(Optional<cs> b) implements evc
{
    private final Optional<cs> b;
    public static final MapCodec<evj> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)cs.a.optionalFieldOf("predicate").forGetter(evj::c)).apply((Applicative)$$0, evj::new));

    @Override
    public evd b() {
        return eve.j;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(eun.i);
    }

    public boolean a(err $$0) {
        cuq $$1 = $$0.c(eun.i);
        return $$1 != null && (this.b.isEmpty() || this.b.get().a($$1));
    }

    public static evc.a a(cs.a $$0) {
        return () -> new evj(Optional.of($$0.b()));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evj.class, "predicate", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evj.class, "predicate", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evj.class, "predicate", "b"}, this, $$0);
    }

    public Optional<cs> c() {
        return this.b;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

