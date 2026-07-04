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
import java.util.function.Predicate;

public abstract class esh
implements erz {
    protected final List<evc> e;
    private final Predicate<err> a;

    protected esh(List<evc> $$0) {
        this.e = $$0;
        this.a = ad.a($$0);
    }

    protected static <T extends esh> Products.P1<RecordCodecBuilder.Mu<T>, List<evc>> a(RecordCodecBuilder.Instance<T> $$02) {
        return $$02.group((App)evc.e.listOf().optionalFieldOf("conditions", List.of()).forGetter($$0 -> $$0.e));
    }

    public void a(erx $$0) {
        for (int $$1 = 0; $$1 < this.e.size(); ++$$1) {
            this.e.get($$1).a($$0.a(".condition[" + $$1 + "]"));
        }
    }

    protected final boolean a(err $$0) {
        return this.a.test($$0);
    }

    public abstract esi a();

    public static abstract class a<T extends a<T>>
    implements euu<T> {
        private final ImmutableList.Builder<evc> a = ImmutableList.builder();

        protected abstract T aH_();

        public T a(evc.a $$0) {
            this.a.add((Object)$$0.build());
            return this.aH_();
        }

        public final T e() {
            return this.aH_();
        }

        protected List<evc> f() {
            return this.a.build();
        }

        public ery.a a(a<?> $$0) {
            return new ery.a(this, $$0);
        }

        public esd.a b(a<?> $$0) {
            return new esd.a(this, $$0);
        }

        public esl.a c(a<?> $$0) {
            return new esl.a(this, $$0);
        }

        public abstract esh b();

        @Override
        public /* synthetic */ euu d() {
            return this.e();
        }

        @Override
        public /* synthetic */ euu b(evc.a a2) {
            return this.a(a2);
        }
    }
}

