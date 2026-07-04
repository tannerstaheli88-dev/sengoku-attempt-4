/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.datafixers.util.Pair
 *  it.unimi.dsi.fastutil.longs.Long2ByteMap
 *  it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 */
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ces
extends dwt<ceu> {
    public static final int a = 6;
    public static final int b = 1;
    private final a d;
    private final LongSet e = new LongOpenHashSet();

    public ces(dws $$0, Path $$1, DataFixer $$2, boolean $$3, ka $$4, dwg $$5, dcy $$6) {
        super(new dwu($$0, $$1, $$2, $$3, azw.q), ceu::a, ceu::new, $$4, $$5, $$6);
        this.d = new a();
    }

    public void a(jd $$0, jm<cev> $$1) {
        ((ceu)this.f(kf.c($$0))).a($$0, $$1);
    }

    public void a(jd $$0) {
        this.d(kf.c($$0)).ifPresent($$1 -> $$1.a($$0));
    }

    public long a(Predicate<jm<cev>> $$0, jd $$1, int $$2, b $$3) {
        return this.c($$0, $$1, $$2, $$3).count();
    }

    public boolean a(akq<cev> $$0, jd $$12) {
        return this.a($$12, (jm<cev> $$1) -> $$1.a($$0));
    }

    public Stream<cet> b(Predicate<jm<cev>> $$0, jd $$1, int $$22, b $$3) {
        int $$4 = Math.floorDiv($$22, 16) + 1;
        return dcd.a(new dcd($$1), $$4).flatMap($$2 -> this.a($$0, (dcd)$$2, $$3)).filter($$2 -> {
            jd $$3 = $$2.f();
            return Math.abs($$3.u() - $$1.u()) <= $$22 && Math.abs($$3.w() - $$1.w()) <= $$22;
        });
    }

    public Stream<cet> c(Predicate<jm<cev>> $$0, jd $$1, int $$22, b $$3) {
        int $$4 = $$22 * $$22;
        return this.b($$0, $$1, $$22, $$3).filter($$2 -> $$2.f().j($$1) <= (double)$$4);
    }

    @azt
    public Stream<cet> a(Predicate<jm<cev>> $$0, dcd $$12, b $$22) {
        return IntStream.range(this.c.ao(), this.c.ap()).boxed().map($$1 -> this.d(kf.a($$12, (int)$$1).s())).filter(Optional::isPresent).flatMap($$2 -> ((ceu)$$2.get()).a($$0, $$22));
    }

    public Stream<jd> a(Predicate<jm<cev>> $$0, Predicate<jd> $$1, jd $$2, int $$3, b $$4) {
        return this.c($$0, $$2, $$3, $$4).map(cet::f).filter($$1);
    }

    public Stream<Pair<jm<cev>, jd>> b(Predicate<jm<cev>> $$02, Predicate<jd> $$12, jd $$2, int $$3, b $$4) {
        return this.c($$02, $$2, $$3, $$4).filter($$1 -> $$12.test($$1.f())).map($$0 -> Pair.of($$0.g(), (Object)$$0.f()));
    }

    public Stream<Pair<jm<cev>, jd>> c(Predicate<jm<cev>> $$0, Predicate<jd> $$12, jd $$2, int $$3, b $$4) {
        return this.b($$0, $$12, $$2, $$3, $$4).sorted(Comparator.comparingDouble($$1 -> ((jd)$$1.getSecond()).j($$2)));
    }

    public Optional<jd> d(Predicate<jm<cev>> $$0, Predicate<jd> $$1, jd $$2, int $$3, b $$4) {
        return this.a($$0, $$1, $$2, $$3, $$4).findFirst();
    }

    public Optional<jd> d(Predicate<jm<cev>> $$0, jd $$12, int $$2, b $$3) {
        return this.c($$0, $$12, $$2, $$3).map(cet::f).min(Comparator.comparingDouble($$1 -> $$1.j($$12)));
    }

    public Optional<Pair<jm<cev>, jd>> e(Predicate<jm<cev>> $$02, jd $$12, int $$2, b $$3) {
        return this.c($$02, $$12, $$2, $$3).min(Comparator.comparingDouble($$1 -> $$1.f().j($$12))).map($$0 -> Pair.of($$0.g(), (Object)$$0.f()));
    }

    public Optional<jd> e(Predicate<jm<cev>> $$0, Predicate<jd> $$12, jd $$2, int $$3, b $$4) {
        return this.c($$0, $$2, $$3, $$4).map(cet::f).filter($$12).min(Comparator.comparingDouble($$1 -> $$1.j($$2)));
    }

    public Optional<jd> a(Predicate<jm<cev>> $$02, BiPredicate<jm<cev>, jd> $$12, jd $$2, int $$3) {
        return this.c($$02, $$2, $$3, ces$b.a).filter($$1 -> $$12.test($$1.g(), $$1.f())).findFirst().map($$0 -> {
            $$0.b();
            return $$0.f();
        });
    }

    public Optional<jd> a(Predicate<jm<cev>> $$0, Predicate<jd> $$12, b $$2, jd $$3, int $$4, ayw $$5) {
        List<cet> $$6 = ad.a(this.c($$0, $$3, $$4, $$2), $$5);
        return $$6.stream().filter($$1 -> $$12.test($$1.f())).findFirst().map(cet::f);
    }

    public boolean b(jd $$0) {
        return this.d(kf.c($$0)).map($$1 -> $$1.c($$0)).orElseThrow(() -> ad.b(new IllegalStateException("POI never registered at " + String.valueOf($$0))));
    }

    public boolean a(jd $$0, Predicate<jm<cev>> $$1) {
        return this.d(kf.c($$0)).map($$2 -> $$2.a($$0, $$1)).orElse(false);
    }

    public Optional<jm<cev>> c(jd $$0) {
        return this.d(kf.c($$0)).flatMap($$1 -> $$1.d($$0));
    }

    @Deprecated
    @azt
    public int d(jd $$0) {
        return this.d(kf.c($$0)).map($$1 -> $$1.b($$0)).orElse(0);
    }

    public int a(kf $$0) {
        this.d.a();
        return this.d.c($$0.s());
    }

    boolean g(long $$0) {
        Optional $$1 = this.c($$0);
        if ($$1 == null) {
            return false;
        }
        return $$1.map($$02 -> $$02.a((jm<cev> $$0) -> $$0.a(awp.b), ces$b.b).findAny().isPresent()).orElse(false);
    }

    @Override
    public void a(BooleanSupplier $$0) {
        super.a($$0);
        this.d.a();
    }

    @Override
    protected void a(long $$0) {
        super.a($$0);
        this.d.b($$0, this.d.b($$0), false);
    }

    @Override
    protected void b(long $$0) {
        this.d.b($$0, this.d.b($$0), false);
    }

    public void a(kf $$0, dvj $$1) {
        ad.a(this.d($$0.s()), (T $$22) -> $$22.a((BiConsumer<jd, jm<cev>> $$2) -> {
            if (ces.a($$1)) {
                this.a($$1, $$0, (BiConsumer<jd, jm<cev>>)$$2);
            }
        }), () -> {
            if (ces.a($$1)) {
                ceu $$2 = (ceu)this.f($$0.s());
                this.a($$1, $$0, $$2::a);
            }
        });
    }

    private static boolean a(dvj $$0) {
        return $$0.a(cew::b);
    }

    private void a(dvj $$0, kf $$1, BiConsumer<jd, jm<cev>> $$2) {
        $$1.t().forEach($$22 -> {
            dtc $$3 = $$0.a(kf.b($$22.u()), kf.b($$22.v()), kf.b($$22.w()));
            cew.a($$3).ifPresent($$2 -> $$2.accept((jd)$$22, (jm<cev>)$$2));
        });
    }

    public void a(dcz $$02, jd $$12, int $$2) {
        kf.a(new dcd($$12), Math.floorDiv($$2, 16), this.c.ao(), this.c.ap()).map($$0 -> Pair.of((Object)$$0, this.d($$0.s()))).filter($$0 -> ((Optional)$$0.getSecond()).map(ceu::a).orElse(false) == false).map($$0 -> ((kf)$$0.getFirst()).r()).filter($$0 -> this.e.add($$0.a())).forEach($$1 -> $$02.a($$1.e, $$1.f, dvz.c));
    }

    final class a
    extends aqq {
        private final Long2ByteMap b;

        protected a() {
            super(7, 16, 256);
            this.b = new Long2ByteOpenHashMap();
            this.b.defaultReturnValue((byte)7);
        }

        @Override
        protected int b(long $$0) {
            return ces.this.g($$0) ? 0 : 7;
        }

        @Override
        protected int c(long $$0) {
            return this.b.get($$0);
        }

        @Override
        protected void a(long $$0, int $$1) {
            if ($$1 > 6) {
                this.b.remove($$0);
            } else {
                this.b.put($$0, (byte)$$1);
            }
        }

        public void a() {
            super.b(Integer.MAX_VALUE);
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b(cet::d);
        public static final /* enum */ b b = new b(cet::e);
        public static final /* enum */ b c = new b($$0 -> true);
        private final Predicate<? super cet> d;
        private static final /* synthetic */ b[] e;

        public static b[] values() {
            return (b[])e.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(Predicate<? super cet> $$0) {
            this.d = $$0;
        }

        public Predicate<? super cet> a() {
            return this.d;
        }

        private static /* synthetic */ b[] b() {
            return new b[]{a, b, c};
        }

        static {
            e = ces$b.b();
        }
    }
}

