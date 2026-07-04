/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

public record eux(Map<String, erq> b, err.b c) implements evc
{
    private final Map<String, erq> b;
    private final err.b c;
    public static final MapCodec<eux> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.unboundedMap((Codec)Codec.STRING, erq.a).fieldOf("scores").forGetter(eux::c), (App)err.b.e.fieldOf("entity").forGetter(eux::d)).apply((Applicative)$$0, eux::new));

    @Override
    public evd b() {
        return eve.h;
    }

    @Override
    public Set<euk<?>> a() {
        return (Set)Stream.concat(Stream.of(this.c.a()), this.b.values().stream().flatMap($$0 -> $$0.a().stream())).collect(ImmutableSet.toImmutableSet());
    }

    public boolean a(err $$0) {
        bsr $$1 = $$0.c(this.c.a());
        if ($$1 == null) {
            return false;
        }
        alk $$2 = $$0.d().f();
        for (Map.Entry<String, erq> $$3 : this.b.entrySet()) {
            if (this.a($$0, $$1, $$2, $$3.getKey(), $$3.getValue())) continue;
            return false;
        }
        return true;
    }

    protected boolean a(err $$0, bsr $$1, eyg $$2, String $$3, erq $$4) {
        exy $$5 = $$2.a($$3);
        if ($$5 == null) {
            return false;
        }
        eyc $$6 = $$2.d($$1, $$5);
        if ($$6 == null) {
            return false;
        }
        return $$4.b($$0, $$6.a());
    }

    public static a a(err.b $$0) {
        return new a($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eux.class, "scores;entityTarget", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eux.class, "scores;entityTarget", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eux.class, "scores;entityTarget", "b", "c"}, this, $$0);
    }

    public Map<String, erq> c() {
        return this.b;
    }

    public err.b d() {
        return this.c;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }

    public static class a
    implements evc.a {
        private final ImmutableMap.Builder<String, erq> a = ImmutableMap.builder();
        private final err.b b;

        public a(err.b $$0) {
            this.b = $$0;
        }

        public a a(String $$0, erq $$1) {
            this.a.put((Object)$$0, (Object)$$1);
            return this;
        }

        @Override
        public evc build() {
            return new eux((Map<String, erq>)this.a.build(), this.b);
        }
    }
}

