/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.Products$P4
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder$Instance
 *  com.mojang.serialization.codecs.RecordCodecBuilder$Mu
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.Products;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;

public abstract class esj
extends esh {
    public static final int d = 1;
    public static final int f = 0;
    protected final int g;
    protected final int h;
    protected final List<etf> i;
    final BiFunction<cuq, err, cuq> a;
    private final esg j = new c(){

        @Override
        public void a(Consumer<cuq> $$0, err $$1) {
            esj.this.a(etf.a(esj.this.a, $$0, $$1), $$1);
        }
    };

    protected esj(int $$0, int $$1, List<evc> $$2, List<etf> $$3) {
        super($$2);
        this.g = $$0;
        this.h = $$1;
        this.i = $$3;
        this.a = eth.a($$3);
    }

    protected static <T extends esj> Products.P4<RecordCodecBuilder.Mu<T>, Integer, Integer, List<evc>, List<etf>> b(RecordCodecBuilder.Instance<T> $$02) {
        return $$02.group((App)Codec.INT.optionalFieldOf("weight", (Object)1).forGetter($$0 -> $$0.g), (App)Codec.INT.optionalFieldOf("quality", (Object)0).forGetter($$0 -> $$0.h)).and(esj.a($$02).t1()).and((App)eth.c.listOf().optionalFieldOf("functions", List.of()).forGetter($$0 -> $$0.i));
    }

    @Override
    public void a(erx $$0) {
        super.a($$0);
        for (int $$1 = 0; $$1 < this.i.size(); ++$$1) {
            this.i.get($$1).a($$0.a(".functions[" + $$1 + "]"));
        }
    }

    protected abstract void a(Consumer<cuq> var1, err var2);

    @Override
    public boolean expand(err $$0, Consumer<esg> $$1) {
        if (this.a($$0)) {
            $$1.accept(this.j);
            return true;
        }
        return false;
    }

    public static a<?> a(d $$0) {
        return new b($$0);
    }

    static class b
    extends a<b> {
        private final d c;

        public b(d $$0) {
            this.c = $$0;
        }

        protected b g() {
            return this;
        }

        @Override
        public esh b() {
            return this.c.build(this.a, this.b, this.f(), this.a());
        }

        @Override
        protected /* synthetic */ esh.a aH_() {
            return this.g();
        }
    }

    @FunctionalInterface
    protected static interface d {
        public esj build(int var1, int var2, List<evc> var3, List<etf> var4);
    }

    public static abstract class a<T extends a<T>>
    extends esh.a<T>
    implements etb<T> {
        protected int a = 1;
        protected int b = 0;
        private final ImmutableList.Builder<etf> c = ImmutableList.builder();

        public T a(etf.a $$0) {
            this.c.add((Object)$$0.b());
            return (T)((a)this.aH_());
        }

        protected List<etf> a() {
            return this.c.build();
        }

        public T a(int $$0) {
            this.a = $$0;
            return (T)((a)this.aH_());
        }

        public T b(int $$0) {
            this.b = $$0;
            return (T)((a)this.aH_());
        }

        @Override
        public /* synthetic */ etb c() {
            return (etb)super.e();
        }

        @Override
        public /* synthetic */ etb b(etf.a a2) {
            return this.a(a2);
        }
    }

    protected abstract class c
    implements esg {
        protected c() {
        }

        @Override
        public int a(float $$0) {
            return Math.max(ayo.d((float)esj.this.g + (float)esj.this.h * $$0), 0);
        }
    }
}

