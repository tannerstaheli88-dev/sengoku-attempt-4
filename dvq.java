/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap
 *  it.unimi.dsi.fastutil.ints.IntArraySet
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.stream.LongStream;
import javax.annotation.Nullable;

public class dvq<T>
implements dvp<T>,
dvr<T> {
    private static final int a = 0;
    private final dvp<T> b = ($$0, $$1) -> 0;
    private final jr<T> c;
    private volatile c<T> d;
    private final d e;
    private final azn f = new azn("PalettedContainer");

    public void a() {
        this.f.a();
    }

    public void b() {
        this.f.b();
    }

    public static <T> Codec<dvq<T>> a(jr<T> $$0, Codec<T> $$1, d $$2, T $$3) {
        dvr.b $$4 = dvq::a;
        return dvq.a($$0, $$1, $$2, $$3, $$4);
    }

    public static <T> Codec<dvr<T>> b(jr<T> $$0, Codec<T> $$12, d $$22, T $$3) {
        dvr.b $$4 = ($$02, $$1, $$2) -> dvq.a($$02, $$1, $$2).map($$0 -> $$0);
        return dvq.a($$0, $$12, $$22, $$3, $$4);
    }

    private static <T, C extends dvr<T>> Codec<C> a(jr<T> $$0, Codec<T> $$1, d $$22, T $$32, dvr.b<T, C> $$4) {
        return RecordCodecBuilder.create($$2 -> $$2.group((App)$$1.mapResult(axw.a($$32)).listOf().fieldOf("palette").forGetter(dvr.a::a), (App)Codec.LONG_STREAM.lenientOptionalFieldOf("data").forGetter(dvr.a::b)).apply((Applicative)$$2, dvr.a::new)).comapFlatMap($$3 -> $$4.read($$0, $$22, (dvr.a)$$3), $$2 -> $$2.a($$0, $$22));
    }

    public dvq(jr<T> $$02, d $$12, a<T> $$2, axc $$3, List<T> $$4) {
        this.c = $$02;
        this.e = $$12;
        this.d = new c<T>($$2, $$3, $$2.a().create($$2.b(), $$02, this, $$4));
    }

    private dvq(jr<T> $$02, d $$12, c<T> $$2) {
        this.c = $$02;
        this.e = $$12;
        this.d = $$2;
    }

    public dvq(jr<T> $$02, T $$12, d $$2) {
        this.e = $$2;
        this.c = $$02;
        this.d = this.a((c<T>)null, 0);
        this.d.c.a($$12);
    }

    private c<T> a(@Nullable c<T> $$0, int $$1) {
        a<T> $$2 = this.e.a(this.c, $$1);
        if ($$0 != null && $$2.equals($$0.c())) {
            return $$0;
        }
        return $$2.a(this.c, this, this.e.a());
    }

    @Override
    public int onResize(int $$0, T $$1) {
        c<T> $$2 = this.d;
        c $$3 = this.a($$2, $$0);
        $$3.a($$2.c, $$2.b);
        this.d = $$3;
        return $$3.c.a($$1);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public T a(int $$0, int $$1, int $$2, T $$3) {
        this.a();
        try {
            T t2 = this.a(this.e.a($$0, $$1, $$2), $$3);
            return t2;
        }
        finally {
            this.b();
        }
    }

    public T b(int $$0, int $$1, int $$2, T $$3) {
        return this.a(this.e.a($$0, $$1, $$2), $$3);
    }

    private T a(int $$0, T $$1) {
        int $$2 = this.d.c.a($$1);
        int $$3 = this.d.b.a($$0, $$2);
        return this.d.c.a($$3);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void c(int $$0, int $$1, int $$2, T $$3) {
        this.a();
        try {
            this.b(this.e.a($$0, $$1, $$2), $$3);
        }
        finally {
            this.b();
        }
    }

    private void b(int $$0, T $$1) {
        int $$2 = this.d.c.a($$1);
        this.d.b.b($$0, $$2);
    }

    @Override
    public T a(int $$0, int $$1, int $$2) {
        return this.a(this.e.a($$0, $$1, $$2));
    }

    protected T a(int $$0) {
        c<T> $$1 = this.d;
        return $$1.c.a($$1.b.a($$0));
    }

    @Override
    public void a(Consumer<T> $$0) {
        dvo $$1 = this.d.e();
        IntArraySet $$22 = new IntArraySet();
        this.d.b.a(arg_0 -> ((IntSet)$$22).add(arg_0));
        $$22.forEach($$2 -> $$0.accept($$1.a($$2)));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(vw $$0) {
        this.a();
        try {
            byte $$1 = $$0.readByte();
            c<T> $$2 = this.a(this.d, (int)$$1);
            $$2.c.a($$0);
            $$0.b($$2.b.a());
            this.d = $$2;
        }
        finally {
            this.b();
        }
    }

    @Override
    public void b(vw $$0) {
        this.a();
        try {
            this.d.a($$0);
        }
        finally {
            this.b();
        }
    }

    /*
     * WARNING - void declaration
     */
    private static <T> DataResult<dvq<T>> a(jr<T> $$02, d $$12, dvr.a<T> $$22) {
        void $$16;
        List<T> $$3 = $$22.a();
        int $$4 = $$12.a();
        int $$5 = $$12.b($$02, $$3.size());
        a<T> $$6 = $$12.a($$02, $$5);
        if ($$5 == 0) {
            azu $$7 = new azu($$4);
        } else {
            Optional<LongStream> $$8 = $$22.b();
            if ($$8.isEmpty()) {
                return DataResult.error(() -> "Missing values for non-zero storage");
            }
            long[] $$9 = $$8.get().toArray();
            try {
                if ($$6.a() == dvq$d.f) {
                    dvg<Object> $$10 = new dvg<Object>($$02, $$5, ($$0, $$1) -> 0, $$3);
                    azd $$11 = new azd($$5, $$4, $$9);
                    int[] $$122 = new int[$$4];
                    $$11.a($$122);
                    dvq.a($$122, $$2 -> $$02.a($$10.a($$2)));
                    azd $$13 = new azd($$6.b(), $$4, $$122);
                } else {
                    azd $$14 = new azd($$6.b(), $$4, $$9);
                }
            }
            catch (azd.a $$15) {
                return DataResult.error(() -> "Failed to read PalettedContainer: " + $$15.getMessage());
            }
        }
        return DataResult.success(new dvq<T>($$02, $$12, $$6, (axc)$$16, $$3));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public dvr.a<T> a(jr<T> $$0, d $$12) {
        this.a();
        try {
            Optional<LongStream> $$8;
            dvg<T> $$2 = new dvg<T>($$0, this.d.b.c(), this.b);
            int $$3 = $$12.a();
            int[] $$4 = new int[$$3];
            this.d.b.a($$4);
            dvq.a($$4, $$1 -> $$2.a(this.d.c.a($$1)));
            int $$5 = $$12.b($$0, $$2.b());
            if ($$5 != 0) {
                azd $$6 = new azd($$5, $$3, $$4);
                Optional<LongStream> $$7 = Optional.of(Arrays.stream($$6.a()));
            } else {
                $$8 = Optional.empty();
            }
            dvr.a<T> a2 = new dvr.a<T>($$2.d(), $$8);
            return a2;
        }
        finally {
            this.b();
        }
    }

    private static <T> void a(int[] $$0, IntUnaryOperator $$1) {
        int $$2 = -1;
        int $$3 = -1;
        for (int $$4 = 0; $$4 < $$0.length; ++$$4) {
            int $$5 = $$0[$$4];
            if ($$5 != $$2) {
                $$2 = $$5;
                $$3 = $$1.applyAsInt($$5);
            }
            $$0[$$4] = $$3;
        }
    }

    @Override
    public int c() {
        return this.d.a();
    }

    @Override
    public boolean a(Predicate<T> $$0) {
        return this.d.c.a($$0);
    }

    public dvq<T> d() {
        return new dvq<T>(this.c, this.e, this.d.b());
    }

    @Override
    public dvq<T> e() {
        return new dvq<T>(this.c, this.d.c.a(0), this.e);
    }

    @Override
    public void a(b<T> $$0) {
        if (this.d.c.b() == 1) {
            $$0.accept(this.d.c.a(0), this.d.b.b());
            return;
        }
        Int2IntOpenHashMap $$12 = new Int2IntOpenHashMap();
        this.d.b.a((int $$1) -> $$12.addTo($$1, 1));
        $$12.int2IntEntrySet().forEach($$1 -> $$0.accept(this.d.c.a($$1.getIntKey()), $$1.getIntValue()));
    }

    public static abstract class d {
        public static final dvo.a a = dvt::a;
        public static final dvo.a b = dvm::a;
        public static final dvo.a c = dvg::a;
        static final dvo.a f = dvf::a;
        public static final d d = new d(4){

            @Override
            public <A> a<A> a(jr<A> $$0, int $$1) {
                return switch ($$1) {
                    case 0 -> new a(a, $$1);
                    case 1, 2, 3, 4 -> new a(b, 4);
                    case 5, 6, 7, 8 -> new a(c, $$1);
                    default -> new a(f, ayo.e($$0.c()));
                };
            }
        };
        public static final d e = new d(2){

            @Override
            public <A> a<A> a(jr<A> $$0, int $$1) {
                return switch ($$1) {
                    case 0 -> new a(a, $$1);
                    case 1, 2, 3 -> new a(b, $$1);
                    default -> new a(f, ayo.e($$0.c()));
                };
            }
        };
        private final int g;

        d(int $$0) {
            this.g = $$0;
        }

        public int a() {
            return 1 << this.g * 3;
        }

        public int a(int $$0, int $$1, int $$2) {
            return ($$1 << this.g | $$2) << this.g | $$0;
        }

        public abstract <A> a<A> a(jr<A> var1, int var2);

        <A> int b(jr<A> $$0, int $$1) {
            int $$2 = ayo.e($$1);
            a<A> $$3 = this.a($$0, $$2);
            return $$3.a() == f ? $$2 : $$3.b();
        }
    }

    static final class c<T>
    extends Record {
        private final a<T> a;
        final axc b;
        final dvo<T> c;

        c(a<T> $$0, axc $$1, dvo<T> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public void a(dvo<T> $$0, axc $$1) {
            for (int $$2 = 0; $$2 < $$1.b(); ++$$2) {
                T $$3 = $$0.a($$1.a($$2));
                this.b.b($$2, this.c.a($$3));
            }
        }

        public int a() {
            return 1 + this.c.a() + wq.a(this.b.a().length) + this.b.a().length * 8;
        }

        public void a(vw $$0) {
            $$0.k(this.b.c());
            this.c.b($$0);
            $$0.a(this.b.a());
        }

        public c<T> b() {
            return new c<T>(this.a, this.b.d(), this.c.c());
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "configuration;storage;palette", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "configuration;storage;palette", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "configuration;storage;palette", "a", "b", "c"}, this, $$0);
        }

        public a<T> c() {
            return this.a;
        }

        public axc d() {
            return this.b;
        }

        public dvo<T> e() {
            return this.c;
        }
    }

    record a<T>(dvo.a a, int b) {
        public c<T> a(jr<T> $$0, dvp<T> $$1, int $$2) {
            axc $$3 = this.b == 0 ? new azu($$2) : new azd(this.b, $$2);
            dvo<T> $$4 = this.a.create(this.b, $$0, $$1, List.of());
            return new c<T>(this, $$3, $$4);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "factory;bits", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "factory;bits", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "factory;bits", "a", "b"}, this, $$0);
        }
    }

    @FunctionalInterface
    public static interface b<T> {
        public void accept(T var1, int var2);
    }
}

