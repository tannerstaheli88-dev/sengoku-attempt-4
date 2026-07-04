/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.Set;

public record eva(Optional<df> b, jd c) implements evc
{
    private final Optional<df> b;
    private final jd c;
    private static final MapCodec<jd> g = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.INT.optionalFieldOf("offsetX", (Object)0).forGetter(kh::u), (App)Codec.INT.optionalFieldOf("offsetY", (Object)0).forGetter(kh::v), (App)Codec.INT.optionalFieldOf("offsetZ", (Object)0).forGetter(kh::w)).apply((Applicative)$$0, jd::new));
    public static final MapCodec<eva> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)df.a.optionalFieldOf("predicate").forGetter(eva::c), (App)g.forGetter(eva::d)).apply((Applicative)$$0, eva::new));

    @Override
    public evd b() {
        return eve.n;
    }

    public boolean a(err $$0) {
        exc $$1 = $$0.c(eun.f);
        return $$1 != null && (this.b.isEmpty() || this.b.get().a($$0.d(), $$1.a() + (double)this.c.u(), $$1.b() + (double)this.c.v(), $$1.c() + (double)this.c.w()));
    }

    @Override
    public Set<euk<?>> a() {
        return Set.of(eun.f);
    }

    public static evc.a a(df.a $$0) {
        return () -> new eva(Optional.of($$0.b()), jd.c);
    }

    public static evc.a a(df.a $$0, jd $$1) {
        return () -> new eva(Optional.of($$0.b()), $$1);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eva.class, "predicate;offset", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eva.class, "predicate;offset", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eva.class, "predicate;offset", "b", "c"}, this, $$0);
    }

    public Optional<df> c() {
        return this.b;
    }

    public jd d() {
        return this.c;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

