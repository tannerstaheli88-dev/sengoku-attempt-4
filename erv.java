/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.apache.commons.lang3.mutable.MutableInt
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.apache.commons.lang3.mutable.MutableInt;

public class erv {
    public static final Codec<erv> a = RecordCodecBuilder.create($$02 -> $$02.group((App)esf.a.listOf().fieldOf("entries").forGetter($$0 -> $$0.b), (App)evc.e.listOf().optionalFieldOf("conditions", List.of()).forGetter($$0 -> $$0.c), (App)eth.c.listOf().optionalFieldOf("functions", List.of()).forGetter($$0 -> $$0.e), (App)evz.a.fieldOf("rolls").forGetter($$0 -> $$0.g), (App)evz.a.fieldOf("bonus_rolls").orElse((Object)evv.a(0.0f)).forGetter($$0 -> $$0.h)).apply((Applicative)$$02, erv::new));
    private final List<esh> b;
    private final List<evc> c;
    private final Predicate<err> d;
    private final List<etf> e;
    private final BiFunction<cuq, err, cuq> f;
    private final evy g;
    private final evy h;

    erv(List<esh> $$0, List<evc> $$1, List<etf> $$2, evy $$3, evy $$4) {
        this.b = $$0;
        this.c = $$1;
        this.d = ad.a($$1);
        this.e = $$2;
        this.f = eth.a($$2);
        this.g = $$3;
        this.h = $$4;
    }

    private void b(Consumer<cuq> $$0, err $$1) {
        ayw $$2 = $$1.b();
        ArrayList $$32 = Lists.newArrayList();
        MutableInt $$4 = new MutableInt();
        for (esh $$5 : this.b) {
            $$5.expand($$1, $$3 -> {
                int $$4 = $$3.a($$1.c());
                if ($$4 > 0) {
                    $$32.add($$3);
                    $$4.add($$4);
                }
            });
        }
        int $$6 = $$32.size();
        if ($$4.intValue() == 0 || $$6 == 0) {
            return;
        }
        if ($$6 == 1) {
            ((esg)$$32.get(0)).a($$0, $$1);
            return;
        }
        int $$7 = $$2.a($$4.intValue());
        for (esg $$8 : $$32) {
            if (($$7 -= $$8.a($$1.c())) >= 0) continue;
            $$8.a($$0, $$1);
            return;
        }
    }

    public void a(Consumer<cuq> $$0, err $$1) {
        if (!this.d.test($$1)) {
            return;
        }
        Consumer<cuq> $$2 = etf.a(this.f, $$0, $$1);
        int $$3 = this.g.a($$1) + ayo.d(this.h.b($$1) * $$1.c());
        for (int $$4 = 0; $$4 < $$3; ++$$4) {
            this.b($$2, $$1);
        }
    }

    public void a(erx $$0) {
        for (int $$1 = 0; $$1 < this.c.size(); ++$$1) {
            this.c.get($$1).a($$0.a(".condition[" + $$1 + "]"));
        }
        for (int $$2 = 0; $$2 < this.e.size(); ++$$2) {
            this.e.get($$2).a($$0.a(".functions[" + $$2 + "]"));
        }
        for (int $$3 = 0; $$3 < this.b.size(); ++$$3) {
            this.b.get($$3).a($$0.a(".entries[" + $$3 + "]"));
        }
        this.g.a($$0.a(".rolls"));
        this.h.a($$0.a(".bonusRolls"));
    }

    public static a a() {
        return new a();
    }

    public static class a
    implements etb<a>,
    euu<a> {
        private final ImmutableList.Builder<esh> a = ImmutableList.builder();
        private final ImmutableList.Builder<evc> b = ImmutableList.builder();
        private final ImmutableList.Builder<etf> c = ImmutableList.builder();
        private evy d = evv.a(1.0f);
        private evy e = evv.a(0.0f);

        public a a(evy $$0) {
            this.d = $$0;
            return this;
        }

        public a a() {
            return this;
        }

        public a b(evy $$0) {
            this.e = $$0;
            return this;
        }

        public a a(esh.a<?> $$0) {
            this.a.add((Object)$$0.b());
            return this;
        }

        public a a(evc.a $$0) {
            this.b.add((Object)$$0.build());
            return this;
        }

        public a a(etf.a $$0) {
            this.c.add((Object)$$0.b());
            return this;
        }

        public erv b() {
            return new erv((List<esh>)this.a.build(), (List<evc>)this.b.build(), (List<etf>)this.c.build(), this.d, this.e);
        }

        @Override
        public /* synthetic */ etb c() {
            return this.a();
        }

        @Override
        public /* synthetic */ etb b(etf.a a2) {
            return this.a(a2);
        }

        @Override
        public /* synthetic */ euu d() {
            return this.a();
        }

        @Override
        public /* synthetic */ euu b(evc.a a2) {
            return this.a(a2);
        }
    }
}

