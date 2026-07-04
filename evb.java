/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.Set;

public record evb(jm<dfy> b, Optional<eb> c) implements evc
{
    private final jm<dfy> b;
    private final Optional<eb> c;
    public static final MapCodec<evb> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)lt.e.s().fieldOf("block").forGetter(evb::c), (App)eb.a.optionalFieldOf("properties").forGetter(evb::d)).apply((Applicative)$$0, evb::new)).validate(evb::a);

    private static DataResult<evb> a(evb $$0) {
        return $$0.d().flatMap($$1 -> $$1.a($$0.c().a().l())).map($$1 -> DataResult.error(() -> "Block " + String.valueOf($$0.c()) + " has no property" + $$1)).orElse(DataResult.success((Object)$$0));
    }

    @Override
    public evd b() {
        return eve.i;
    }

    @Override
    public Set<euk<?>> a() {
        return Set.of(eun.g);
    }

    public boolean a(err $$0) {
        dtc $$1 = $$0.c(eun.g);
        return $$1 != null && $$1.a(this.b) && (this.c.isEmpty() || this.c.get().a($$1));
    }

    public static a a(dfy $$0) {
        return new a($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evb.class, "block;properties", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evb.class, "block;properties", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evb.class, "block;properties", "b", "c"}, this, $$0);
    }

    public jm<dfy> c() {
        return this.b;
    }

    public Optional<eb> d() {
        return this.c;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }

    public static class a
    implements evc.a {
        private final jm<dfy> a;
        private Optional<eb> b = Optional.empty();

        public a(dfy $$0) {
            this.a = $$0.s();
        }

        public a a(eb.a $$0) {
            this.b = $$0.b();
            return this;
        }

        @Override
        public evc build() {
            return new evb(this.a, this.b);
        }
    }
}

