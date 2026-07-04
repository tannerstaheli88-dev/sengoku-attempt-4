/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;
import javax.annotation.Nullable;

public class etz
extends ete {
    public static final MapCodec<etz> a = RecordCodecBuilder.mapCodec($$02 -> etz.a($$02).and($$02.group((App)xb.a.sizeLimitedListOf(256).fieldOf("lore").forGetter($$0 -> $$0.b), (App)etd.a(256).forGetter($$0 -> $$0.c), (App)err.b.e.optionalFieldOf("entity").forGetter($$0 -> $$0.d))).apply((Applicative)$$02, etz::new));
    private final List<wz> b;
    private final etd c;
    private final Optional<err.b> d;

    public etz(List<evc> $$0, List<wz> $$1, etd $$2, Optional<err.b> $$3) {
        super($$0);
        this.b = List.copyOf($$1);
        this.c = $$2;
        this.d = $$3;
    }

    public etg<etz> b() {
        return eth.A;
    }

    @Override
    public Set<euk<?>> a() {
        return this.d.map($$0 -> Set.of($$0.a())).orElseGet(Set::of);
    }

    @Override
    public cuq a(cuq $$0, err $$12) {
        $$0.a(kq.i, cxp.a, $$1 -> new cxp(this.a((cxp)$$1, $$12)));
        return $$0;
    }

    private List<wz> a(@Nullable cxp $$0, err $$1) {
        if ($$0 == null && this.b.isEmpty()) {
            return List.of();
        }
        UnaryOperator<wz> $$2 = eua.a($$1, this.d.orElse(null));
        List $$3 = this.b.stream().map($$2).toList();
        List<wz> $$4 = this.c.a($$0.a(), $$3, 256);
        return $$4;
    }

    public static a c() {
        return new a();
    }

    public static class a
    extends ete.a<a> {
        private Optional<err.b> a = Optional.empty();
        private final ImmutableList.Builder<wz> b = ImmutableList.builder();
        private etd c = etd.a.b;

        public a a(etd $$0) {
            this.c = $$0;
            return this;
        }

        public a a(err.b $$0) {
            this.a = Optional.of($$0);
            return this;
        }

        public a a(wz $$0) {
            this.b.add((Object)$$0);
            return this;
        }

        protected a a() {
            return this;
        }

        @Override
        public etf b() {
            return new etz(this.g(), (List<wz>)this.b.build(), this.c, this.a);
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }
}

