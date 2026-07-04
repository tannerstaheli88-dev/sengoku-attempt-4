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
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.stream.Stream;

public class eto
extends ete {
    public static final MapCodec<eto> a = RecordCodecBuilder.mapCodec($$02 -> eto.a($$02).and($$02.group((App)erp.e.fieldOf("component").forGetter($$0 -> $$0.b), (App)esf.a.listOf().fieldOf("entries").forGetter($$0 -> $$0.c))).apply((Applicative)$$02, eto::new));
    private final ero<?> b;
    private final List<esh> c;

    eto(List<evc> $$0, ero<?> $$1, List<esh> $$2) {
        super($$0);
        this.b = $$1;
        this.c = List.copyOf($$2);
    }

    public etg<eto> b() {
        return eth.t;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        if ($$0.e()) {
            return $$0;
        }
        Stream.Builder $$2 = Stream.builder();
        this.c.forEach($$22 -> $$22.expand($$1, $$2 -> $$2.a(erw.a($$1.d(), $$2::add), $$1)));
        this.b.a($$0, $$2.build());
        return $$0;
    }

    @Override
    public void a(erx $$0) {
        super.a($$0);
        for (int $$1 = 0; $$1 < this.c.size(); ++$$1) {
            this.c.get($$1).a($$0.a(".entry[" + $$1 + "]"));
        }
    }

    public static a a(ero<?> $$0) {
        return new a($$0);
    }

    public static class a
    extends ete.a<a> {
        private final ImmutableList.Builder<esh> a = ImmutableList.builder();
        private final ero<?> b;

        public a(ero<?> $$0) {
            this.b = $$0;
        }

        protected a a() {
            return this;
        }

        public a a(esh.a<?> $$0) {
            this.a.add((Object)$$0.b());
            return this;
        }

        @Override
        public etf b() {
            return new eto(this.g(), this.b, (List<esh>)this.a.build());
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }
}

