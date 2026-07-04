/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public class esr
extends ete {
    public static final MapCodec<esr> a = RecordCodecBuilder.mapCodec($$02 -> esr.a($$02).and($$02.group((App)esr$b.b.fieldOf("source").forGetter($$0 -> $$0.b), (App)kp.a.listOf().optionalFieldOf("include").forGetter($$0 -> $$0.c), (App)kp.a.listOf().optionalFieldOf("exclude").forGetter($$0 -> $$0.d))).apply((Applicative)$$02, esr::new));
    private final b b;
    private final Optional<List<kp<?>>> c;
    private final Optional<List<kp<?>>> d;
    private final Predicate<kp<?>> e;

    esr(List<evc> $$0, b $$13, Optional<List<kp<?>>> $$2, Optional<List<kp<?>>> $$3) {
        super($$0);
        this.b = $$13;
        this.c = $$2.map(List::copyOf);
        this.d = $$3.map(List::copyOf);
        ArrayList $$4 = new ArrayList(2);
        $$3.ifPresent($$12 -> $$4.add($$1 -> !$$12.contains($$1)));
        $$2.ifPresent($$1 -> $$4.add($$1::contains));
        this.e = ad.a($$4);
    }

    public etg<esr> b() {
        return eth.J;
    }

    @Override
    public Set<euk<?>> a() {
        return this.b.a();
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        km $$2 = this.b.a($$1);
        $$0.b($$2.a(this.e));
        return $$0;
    }

    public static a a(b $$0) {
        return new a($$0);
    }

    public static final class b
    extends Enum<b>
    implements azk {
        public static final /* enum */ b a = new b("block_entity");
        public static final Codec<b> b;
        private final String c;
        private static final /* synthetic */ b[] d;

        public static b[] values() {
            return (b[])d.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(String $$0) {
            this.c = $$0;
        }

        public km a(err $$0) {
            switch (this.ordinal()) {
                default: {
                    throw new MatchException(null, null);
                }
                case 0: 
            }
            dqh $$1 = $$0.c(eun.h);
            return $$1 != null ? $$1.s() : km.a;
        }

        public Set<euk<?>> a() {
            switch (this.ordinal()) {
                default: {
                    throw new MatchException(null, null);
                }
                case 0: 
            }
            return Set.of(eun.h);
        }

        @Override
        public String c() {
            return this.c;
        }

        private static /* synthetic */ b[] b() {
            return new b[]{a};
        }

        static {
            d = esr$b.b();
            b = azk.b(b::values);
        }
    }

    public static class a
    extends ete.a<a> {
        private final b a;
        private Optional<ImmutableList.Builder<kp<?>>> b = Optional.empty();
        private Optional<ImmutableList.Builder<kp<?>>> c = Optional.empty();

        a(b $$0) {
            this.a = $$0;
        }

        public a a(kp<?> $$0) {
            if (this.b.isEmpty()) {
                this.b = Optional.of(ImmutableList.builder());
            }
            this.b.get().add($$0);
            return this;
        }

        public a b(kp<?> $$0) {
            if (this.c.isEmpty()) {
                this.c = Optional.of(ImmutableList.builder());
            }
            this.c.get().add($$0);
            return this;
        }

        protected a a() {
            return this;
        }

        @Override
        public etf b() {
            return new esr(this.g(), this.a, this.b.map(ImmutableList.Builder::build), this.c.map(ImmutableList.Builder::build));
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }
}

