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

public record evl(evy b, erq c) implements evc
{
    private final evy b;
    private final erq c;
    public static final MapCodec<evl> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)evz.a.fieldOf("value").forGetter(evl::c), (App)erq.a.fieldOf("range").forGetter(evl::d)).apply((Applicative)$$0, evl::new));

    @Override
    public evd b() {
        return eve.r;
    }

    @Override
    public Set<euk<?>> a() {
        return Sets.union(this.b.a(), this.c.a());
    }

    public boolean a(err $$0) {
        return this.c.b($$0, this.b.a($$0));
    }

    public static evc.a a(evy $$0, erq $$1) {
        return () -> new evl($$0, $$1);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evl.class, "provider;range", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evl.class, "provider;range", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evl.class, "provider;range", "b", "c"}, this, $$0);
    }

    public evy c() {
        return this.b;
    }

    public erq d() {
        return this.c;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

