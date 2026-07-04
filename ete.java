/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.Products$P1
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.serialization.codecs.RecordCodecBuilder$Instance
 *  com.mojang.serialization.codecs.RecordCodecBuilder$Mu
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.Products;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class ete
implements etf {
    protected final List<evc> g;
    private final Predicate<err> a;

    protected ete(List<evc> $$0) {
        this.g = $$0;
        this.a = ad.a($$0);
    }

    public abstract etg<? extends ete> b();

    protected static <T extends ete> Products.P1<RecordCodecBuilder.Mu<T>, List<evc>> a(RecordCodecBuilder.Instance<T> $$02) {
        return $$02.group((App)evc.e.listOf().optionalFieldOf("conditions", List.of()).forGetter($$0 -> $$0.g));
    }

    public final cuq b(cuq $$0, err $$1) {
        return this.a.test($$1) ? this.a($$0, $$1) : $$0;
    }

    protected abstract cuq a(cuq var1, err var2);

    @Override
    public void a(erx $$0) {
        etf.super.a($$0);
        for (int $$1 = 0; $$1 < this.g.size(); ++$$1) {
            this.g.get($$1).a($$0.a(".conditions[" + $$1 + "]"));
        }
    }

    protected static a<?> a(Function<List<evc>, etf> $$0) {
        return new b($$0);
    }

    @Override
    public /* synthetic */ Object apply(Object object, Object object2) {
        return this.b((cuq)object, (err)object2);
    }

    static final class b
    extends a<b> {
        private final Function<List<evc>, etf> a;

        public b(Function<List<evc>, etf> $$0) {
            this.a = $$0;
        }

        protected b a() {
            return this;
        }

        @Override
        public etf b() {
            return this.a.apply(this.g());
        }

        @Override
        protected /* synthetic */ a c() {
            return this.a();
        }
    }

    public static abstract class a<T extends a<T>>
    implements etf.a,
    euu<T> {
        private final ImmutableList.Builder<evc> a = ImmutableList.builder();

        public T a(evc.a $$0) {
            this.a.add((Object)$$0.build());
            return this.c();
        }

        public final T f() {
            return this.c();
        }

        protected abstract T c();

        protected List<evc> g() {
            return this.a.build();
        }

        @Override
        public /* synthetic */ euu d() {
            return this.f();
        }

        @Override
        public /* synthetic */ euu b(evc.a a2) {
            return this.a(a2);
        }
    }
}

