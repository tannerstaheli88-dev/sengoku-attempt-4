/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  org.apache.commons.lang3.mutable.MutableObject
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.function.Function;
import org.apache.commons.lang3.mutable.MutableObject;

public class elb {
    private static final int c = Integer.MIN_VALUE;
    private static final MutableObject<Codec<jm<elb>>> d = new MutableObject();
    public static final Codec<elb> a = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.lazyInitialized(() -> d.getValue()).fieldOf("fallback").forGetter(elb::a), (App)Codec.mapPair((MapCodec)ekz.f.fieldOf("element"), (MapCodec)Codec.intRange((int)1, (int)150).fieldOf("weight")).codec().listOf().fieldOf("elements").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, elb::new));
    public static final Codec<jm<elb>> b = ad.a(akn.a(lu.aU, a), arg_0 -> d.setValue(arg_0));
    private final List<Pair<ekz, Integer>> e;
    private final ObjectArrayList<ekz> f;
    private final jm<elb> g;
    private int h = Integer.MIN_VALUE;

    public elb(jm<elb> $$0, List<Pair<ekz, Integer>> $$1) {
        this.e = $$1;
        this.f = new ObjectArrayList();
        for (Pair<ekz, Integer> $$2 : $$1) {
            ekz $$3 = (ekz)$$2.getFirst();
            for (int $$4 = 0; $$4 < (Integer)$$2.getSecond(); ++$$4) {
                this.f.add((Object)$$3);
            }
        }
        this.g = $$0;
    }

    public elb(jm<elb> $$0, List<Pair<Function<a, ? extends ekz>, Integer>> $$1, a $$2) {
        this.e = Lists.newArrayList();
        this.f = new ObjectArrayList();
        for (Pair<Function<a, ? extends ekz>, Integer> $$3 : $$1) {
            ekz $$4 = (ekz)((Function)$$3.getFirst()).apply($$2);
            this.e.add((Pair<ekz, Integer>)Pair.of((Object)$$4, (Object)((Integer)$$3.getSecond())));
            for (int $$5 = 0; $$5 < (Integer)$$3.getSecond(); ++$$5) {
                this.f.add((Object)$$4);
            }
        }
        this.g = $$0;
    }

    public int a(enu $$02) {
        if (this.h == Integer.MIN_VALUE) {
            this.h = this.f.stream().filter($$0 -> $$0 != eks.b).mapToInt($$1 -> $$1.a($$02, jd.c, dmm.a).e()).max().orElse(0);
        }
        return this.h;
    }

    public jm<elb> a() {
        return this.g;
    }

    public ekz a(ayw $$0) {
        if (this.f.isEmpty()) {
            return eks.b;
        }
        return (ekz)this.f.get($$0.a(this.f.size()));
    }

    public List<ekz> b(ayw $$0) {
        return ad.a(this.f, $$0);
    }

    public int b() {
        return this.f.size();
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("terrain_matching", (ImmutableList<enq>)ImmutableList.of((Object)new emz(dyy.a.a, -1)));
        public static final /* enum */ a b = new a("rigid", (ImmutableList<enq>)ImmutableList.of());
        public static final azk.a<a> c;
        private final String d;
        private final ImmutableList<enq> e;
        private static final /* synthetic */ a[] f;

        public static a[] values() {
            return (a[])f.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0, ImmutableList<enq> $$1) {
            this.d = $$0;
            this.e = $$1;
        }

        public String a() {
            return this.d;
        }

        public static a a(String $$0) {
            return c.a($$0);
        }

        public ImmutableList<enq> b() {
            return this.e;
        }

        @Override
        public String c() {
            return this.d;
        }

        private static /* synthetic */ a[] d() {
            return new a[]{a, b};
        }

        static {
            f = elb$a.d();
            c = azk.a(a::values);
        }
    }
}

