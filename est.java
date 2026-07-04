/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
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
import java.util.Set;

public class est
extends ete {
    public static final MapCodec<est> a = RecordCodecBuilder.mapCodec($$02 -> est.a($$02).and((App)est$a.e.fieldOf("source").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, est::new));
    private final a b;

    private est(List<evc> $$0, a $$1) {
        super($$0);
        this.b = $$1;
    }

    public etg<est> b() {
        return eth.s;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(this.b.g);
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        Object $$2 = $$1.c(this.b.g);
        if ($$2 instanceof bqw) {
            bqw $$3 = (bqw)$$2;
            $$0.b(kq.g, $$3.aj());
        }
        return $$0;
    }

    public static ete.a<?> a(a $$0) {
        return est.a((List<evc> $$1) -> new est((List<evc>)$$1, $$0));
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("this", eun.a);
        public static final /* enum */ a b = new a("attacking_entity", eun.d);
        public static final /* enum */ a c = new a("last_damage_player", eun.b);
        public static final /* enum */ a d = new a("block_entity", eun.h);
        public static final Codec<a> e;
        private final String f;
        final euk<?> g;
        private static final /* synthetic */ a[] h;

        public static a[] values() {
            return (a[])h.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0, euk<?> $$1) {
            this.f = $$0;
            this.g = $$1;
        }

        @Override
        public String c() {
            return this.f;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            h = est$a.a();
            e = azk.a(a::values);
        }
    }
}

