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

public record evk(Optional<Long> b, erq c) implements evc
{
    private final Optional<Long> b;
    private final erq c;
    public static final MapCodec<evk> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.LONG.optionalFieldOf("period").forGetter(evk::c), (App)erq.a.fieldOf("value").forGetter(evk::d)).apply((Applicative)$$0, evk::new));

    @Override
    public evd b() {
        return eve.q;
    }

    @Override
    public Set<euk<?>> a() {
        return this.c.a();
    }

    public boolean a(err $$0) {
        aqu $$1 = $$0.d();
        long $$2 = $$1.aa();
        if (this.b.isPresent()) {
            $$2 %= this.b.get().longValue();
        }
        return this.c.b($$0, (int)$$2);
    }

    public static a a(erq $$0) {
        return new a($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{evk.class, "period;value", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{evk.class, "period;value", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{evk.class, "period;value", "b", "c"}, this, $$0);
    }

    public Optional<Long> c() {
        return this.b;
    }

    public erq d() {
        return this.c;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }

    public static class a
    implements evc.a {
        private Optional<Long> a = Optional.empty();
        private final erq b;

        public a(erq $$0) {
            this.b = $$0;
        }

        public a a(long $$0) {
            this.a = Optional.of($$0);
            return this;
        }

        public evk a() {
            return new evk(this.a, this.b);
        }

        @Override
        public /* synthetic */ evc build() {
            return this.a();
        }
    }
}

