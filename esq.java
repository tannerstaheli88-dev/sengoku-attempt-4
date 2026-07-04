/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.ImmutableSet$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class esq
extends ete {
    public static final MapCodec<esq> a = RecordCodecBuilder.mapCodec($$02 -> esq.a($$02).and($$02.group((App)lt.e.s().fieldOf("block").forGetter($$0 -> $$0.b), (App)Codec.STRING.listOf().fieldOf("properties").forGetter($$0 -> $$0.c.stream().map(duf::f).toList()))).apply((Applicative)$$02, esq::new));
    private final jm<dfy> b;
    private final Set<duf<?>> c;

    esq(List<evc> $$0, jm<dfy> $$1, Set<duf<?>> $$2) {
        super($$0);
        this.b = $$1;
        this.c = $$2;
    }

    private esq(List<evc> $$0, jm<dfy> $$1, List<String> $$2) {
        this($$0, $$1, $$2.stream().map($$1.a().l()::a).filter(Objects::nonNull).collect(Collectors.toSet()));
    }

    public etg<esq> b() {
        return eth.D;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(eun.g);
    }

    @Override
    protected cuq a(cuq $$0, err $$12) {
        dtc $$2 = $$12.c(eun.g);
        if ($$2 != null) {
            $$0.a(kq.ac, cxd.a, $$1 -> {
                for (duf<?> $$2 : this.c) {
                    if (!$$2.b($$2)) continue;
                    $$1 = $$1.a($$2, $$2);
                }
                return $$1;
            });
        }
        return $$0;
    }

    public static a a(dfy $$0) {
        return new a($$0);
    }

    public static class a
    extends ete.a<a> {
        private final jm<dfy> a;
        private final ImmutableSet.Builder<duf<?>> b = ImmutableSet.builder();

        a(dfy $$0) {
            this.a = $$0.s();
        }

        public a a(duf<?> $$0) {
            if (!this.a.a().l().d().contains($$0)) {
                throw new IllegalStateException("Property " + String.valueOf($$0) + " is not present on block " + String.valueOf(this.a));
            }
            this.b.add($$0);
            return this;
        }

        protected a a() {
            return this;
        }

        @Override
        public etf b() {
            return new esq(this.g(), this.a, (Set<duf<?>>)this.b.build());
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }
}

