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
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ets
extends ete {
    public static final MapCodec<ets> a = RecordCodecBuilder.mapCodec($$02 -> ets.a($$02).and($$02.group((App)Codec.unboundedMap(dac.c, evz.a).optionalFieldOf("enchantments", Map.of()).forGetter($$0 -> $$0.b), (App)Codec.BOOL.fieldOf("add").orElse((Object)false).forGetter($$0 -> $$0.c))).apply((Applicative)$$02, ets::new));
    private final Map<jm<dac>, evy> b;
    private final boolean c;

    ets(List<evc> $$0, Map<jm<dac>, evy> $$1, boolean $$2) {
        super($$0);
        this.b = Map.copyOf($$1);
        this.c = $$2;
    }

    public etg<ets> b() {
        return eth.i;
    }

    @Override
    public Set<euk<?>> a() {
        return (Set)this.b.values().stream().flatMap($$0 -> $$0.a().stream()).collect(ImmutableSet.toImmutableSet());
    }

    @Override
    public cuq a(cuq $$0, err $$12) {
        if ($$0.a(cut.qP)) {
            $$0 = $$0.a((dcv)cut.uw);
            $$0.b(kq.y, $$0.c(kq.k));
        }
        dae.a($$0, $$1 -> {
            if (this.c) {
                this.b.forEach(($$2, $$3) -> $$1.a((jm<dac>)$$2, ayo.a($$1.a((jm<dac>)$$2) + $$3.a($$12), 0, 255)));
            } else {
                this.b.forEach(($$2, $$3) -> $$1.a((jm<dac>)$$2, ayo.a($$3.a($$12), 0, 255)));
            }
        });
        return $$0;
    }

    public static class a
    extends ete.a<a> {
        private final ImmutableMap.Builder<jm<dac>, evy> a = ImmutableMap.builder();
        private final boolean b;

        public a() {
            this(false);
        }

        public a(boolean $$0) {
            this.b = $$0;
        }

        protected a a() {
            return this;
        }

        public a a(jm<dac> $$0, evy $$1) {
            this.a.put($$0, (Object)$$1);
            return this;
        }

        @Override
        public etf b() {
            return new ets(this.g(), (Map<jm<dac>, evy>)this.a.build(), this.b);
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }
}

