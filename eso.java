/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class eso
extends ete {
    private static final Map<akr, c> b = Stream.of(eso$a.a, eso$d.b, eso$e.b).collect(Collectors.toMap(c::a, Function.identity()));
    private static final Codec<c> c = akr.a.comapFlatMap($$0 -> {
        c $$1 = b.get($$0);
        if ($$1 != null) {
            return DataResult.success((Object)$$1);
        }
        return DataResult.error(() -> "No formula type with id: '" + String.valueOf($$0) + "'");
    }, c::a);
    private static final MapCodec<b> d = axw.a("formula", "parameters", c, b::a, c::b);
    public static final MapCodec<eso> a = RecordCodecBuilder.mapCodec($$02 -> eso.a($$02).and($$02.group((App)dac.c.fieldOf("enchantment").forGetter($$0 -> $$0.e), (App)d.forGetter($$0 -> $$0.f))).apply((Applicative)$$02, eso::new));
    private final jm<dac> e;
    private final b f;

    private eso(List<evc> $$0, jm<dac> $$1, b $$2) {
        super($$0);
        this.e = $$1;
        this.f = $$2;
    }

    public etg<eso> b() {
        return eth.x;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(eun.i);
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        cuq $$2 = $$1.c(eun.i);
        if ($$2 != null) {
            int $$3 = dae.a(this.e, $$2);
            int $$4 = this.f.a($$1.b(), $$0.H(), $$3);
            $$0.e($$4);
        }
        return $$0;
    }

    public static ete.a<?> a(jm<dac> $$0, float $$1, int $$2) {
        return eso.a((List<evc> $$3) -> new eso((List<evc>)$$3, $$0, new a($$2, $$1)));
    }

    public static ete.a<?> a(jm<dac> $$0) {
        return eso.a((List<evc> $$1) -> new eso((List<evc>)$$1, $$0, new d()));
    }

    public static ete.a<?> b(jm<dac> $$0) {
        return eso.a((List<evc> $$1) -> new eso((List<evc>)$$1, $$0, new e(1)));
    }

    public static ete.a<?> a(jm<dac> $$0, int $$1) {
        return eso.a((List<evc> $$2) -> new eso((List<evc>)$$2, $$0, new e($$1)));
    }

    static interface b {
        public int a(ayw var1, int var2, int var3);

        public c a();
    }

    static final class e
    extends Record
    implements b {
        private final int c;
        public static final Codec<e> a = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.INT.fieldOf("bonusMultiplier").forGetter(e::b)).apply((Applicative)$$0, e::new));
        public static final c b = new c(akr.b("uniform_bonus_count"), a);

        e(int $$0) {
            this.c = $$0;
        }

        @Override
        public int a(ayw $$0, int $$1, int $$2) {
            return $$1 + $$0.a(this.c * $$2 + 1);
        }

        @Override
        public c a() {
            return b;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "bonusMultiplier", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "bonusMultiplier", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "bonusMultiplier", "c"}, this, $$0);
        }

        public int b() {
            return this.c;
        }
    }

    record d() implements b
    {
        public static final Codec<d> a = Codec.unit(d::new);
        public static final c b = new c(akr.b("ore_drops"), a);

        @Override
        public int a(ayw $$0, int $$1, int $$2) {
            if ($$2 > 0) {
                int $$3 = $$0.a($$2 + 2) - 1;
                if ($$3 < 0) {
                    $$3 = 0;
                }
                return $$1 * ($$3 + 1);
            }
            return $$1;
        }

        @Override
        public c a() {
            return b;
        }
    }

    record a(int b, float c) implements b
    {
        private static final Codec<a> d = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.INT.fieldOf("extra").forGetter(a::b), (App)Codec.FLOAT.fieldOf("probability").forGetter(a::c)).apply((Applicative)$$0, a::new));
        public static final c a = new c(akr.b("binomial_with_bonus_count"), d);

        @Override
        public int a(ayw $$0, int $$1, int $$2) {
            for (int $$3 = 0; $$3 < $$2 + this.b; ++$$3) {
                if (!($$0.i() < this.c)) continue;
                ++$$1;
            }
            return $$1;
        }

        @Override
        public c a() {
            return a;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "extraRounds;probability", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "extraRounds;probability", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "extraRounds;probability", "b", "c"}, this, $$0);
        }
    }

    record c(akr a, Codec<? extends b> b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "id;codec", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "id;codec", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "id;codec", "a", "b"}, this, $$0);
        }
    }
}

