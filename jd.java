/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.AbstractIterator
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  io.netty.buffer.ByteBuf
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  javax.annotation.concurrent.Immutable
 *  org.apache.commons.lang3.Validate
 *  org.apache.commons.lang3.tuple.Pair
 *  org.slf4j.Logger
 */
import com.google.common.collect.AbstractIterator;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayDeque;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import javax.annotation.concurrent.Immutable;
import org.apache.commons.lang3.Validate;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;

@Immutable
public class jd
extends kh {
    public static final Codec<jd> a = Codec.INT_STREAM.comapFlatMap($$02 -> ad.a($$02, 3).map($$0 -> new jd($$0[0], $$0[1], $$0[2])), $$0 -> IntStream.of($$0.u(), $$0.v(), $$0.w())).stable();
    public static final yx<ByteBuf, jd> b = new yx<ByteBuf, jd>(){

        public jd a(ByteBuf $$0) {
            return vw.b($$0);
        }

        public void a(ByteBuf $$0, jd $$1) {
            vw.a($$0, $$1);
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (jd)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    private static final Logger e = LogUtils.getLogger();
    public static final jd c = new jd(0, 0, 0);
    private static final int h;
    private static final int i;
    public static final int d;
    private static final long j;
    private static final long k;
    private static final long l;
    private static final int m = 0;
    private static final int n;
    private static final int o;

    public jd(int $$0, int $$1, int $$2) {
        super($$0, $$1, $$2);
    }

    public jd(kh $$0) {
        this($$0.u(), $$0.v(), $$0.w());
    }

    public static long a(long $$0, ji $$1) {
        return jd.a($$0, $$1.j(), $$1.k(), $$1.l());
    }

    public static long a(long $$0, int $$1, int $$2, int $$3) {
        return jd.a(jd.a($$0) + $$1, jd.b($$0) + $$2, jd.c($$0) + $$3);
    }

    public static int a(long $$0) {
        return (int)($$0 << 64 - o - h >> 64 - h);
    }

    public static int b(long $$0) {
        return (int)($$0 << 64 - d >> 64 - d);
    }

    public static int c(long $$0) {
        return (int)($$0 << 64 - n - i >> 64 - i);
    }

    public static jd d(long $$0) {
        return new jd(jd.a($$0), jd.b($$0), jd.c($$0));
    }

    public static jd a(double $$0, double $$1, double $$2) {
        return new jd(ayo.a($$0), ayo.a($$1), ayo.a($$2));
    }

    public static jd a(jw $$0) {
        return jd.a($$0.a(), $$0.b(), $$0.c());
    }

    public static jd a(jd $$0, jd $$1) {
        return new jd(Math.min($$0.u(), $$1.u()), Math.min($$0.v(), $$1.v()), Math.min($$0.w(), $$1.w()));
    }

    public static jd b(jd $$0, jd $$1) {
        return new jd(Math.max($$0.u(), $$1.u()), Math.max($$0.v(), $$1.v()), Math.max($$0.w(), $$1.w()));
    }

    public long a() {
        return jd.a(this.u(), this.v(), this.w());
    }

    public static long a(int $$0, int $$1, int $$2) {
        long $$3 = 0L;
        $$3 |= ((long)$$0 & j) << o;
        $$3 |= ((long)$$1 & k) << 0;
        return $$3 |= ((long)$$2 & l) << n;
    }

    public static long e(long $$0) {
        return $$0 & 0xFFFFFFFFFFFFFFF0L;
    }

    public jd b(int $$0, int $$1, int $$2) {
        if ($$0 == 0 && $$1 == 0 && $$2 == 0) {
            return this;
        }
        return new jd(this.u() + $$0, this.v() + $$1, this.w() + $$2);
    }

    public exc b() {
        return exc.b(this);
    }

    public exc c() {
        return exc.c(this);
    }

    public jd a(kh $$0) {
        return this.b($$0.u(), $$0.v(), $$0.w());
    }

    public jd b(kh $$0) {
        return this.b(-$$0.u(), -$$0.v(), -$$0.w());
    }

    public jd a(int $$0) {
        if ($$0 == 1) {
            return this;
        }
        if ($$0 == 0) {
            return c;
        }
        return new jd(this.u() * $$0, this.v() * $$0, this.w() * $$0);
    }

    public jd d() {
        return this.a(ji.b);
    }

    public jd b(int $$0) {
        return this.a(ji.b, $$0);
    }

    public jd e() {
        return this.a(ji.a);
    }

    public jd c(int $$0) {
        return this.a(ji.a, $$0);
    }

    public jd f() {
        return this.a(ji.c);
    }

    public jd d(int $$0) {
        return this.a(ji.c, $$0);
    }

    public jd g() {
        return this.a(ji.d);
    }

    public jd e(int $$0) {
        return this.a(ji.d, $$0);
    }

    public jd h() {
        return this.a(ji.e);
    }

    public jd f(int $$0) {
        return this.a(ji.e, $$0);
    }

    public jd i() {
        return this.a(ji.f);
    }

    public jd g(int $$0) {
        return this.a(ji.f, $$0);
    }

    public jd a(ji $$0) {
        return new jd(this.u() + $$0.j(), this.v() + $$0.k(), this.w() + $$0.l());
    }

    public jd a(ji $$0, int $$1) {
        if ($$1 == 0) {
            return this;
        }
        return new jd(this.u() + $$0.j() * $$1, this.v() + $$0.k() * $$1, this.w() + $$0.l() * $$1);
    }

    public jd a(ji.a $$0, int $$1) {
        if ($$1 == 0) {
            return this;
        }
        int $$2 = $$0 == ji.a.a ? $$1 : 0;
        int $$3 = $$0 == ji.a.b ? $$1 : 0;
        int $$4 = $$0 == ji.a.c ? $$1 : 0;
        return new jd(this.u() + $$2, this.v() + $$3, this.w() + $$4);
    }

    public jd a(dmm $$0) {
        switch ($$0) {
            default: {
                return this;
            }
            case b: {
                return new jd(-this.w(), this.v(), this.u());
            }
            case c: {
                return new jd(-this.u(), this.v(), -this.w());
            }
            case d: 
        }
        return new jd(this.w(), this.v(), -this.u());
    }

    public jd c(kh $$0) {
        return new jd(this.v() * $$0.w() - this.w() * $$0.v(), this.w() * $$0.u() - this.u() * $$0.w(), this.u() * $$0.v() - this.v() * $$0.u());
    }

    public jd h(int $$0) {
        return new jd(this.u(), $$0, this.w());
    }

    public jd j() {
        return this;
    }

    public a k() {
        return new a(this.u(), this.v(), this.w());
    }

    public exc a(exc $$0) {
        return new exc(ayo.a($$0.c, (double)((float)this.u() + 1.0E-5f), (double)this.u() + 1.0 - (double)1.0E-5f), ayo.a($$0.d, (double)((float)this.v() + 1.0E-5f), (double)this.v() + 1.0 - (double)1.0E-5f), ayo.a($$0.e, (double)((float)this.w() + 1.0E-5f), (double)this.w() + 1.0 - (double)1.0E-5f));
    }

    public static Iterable<jd> a(ayw $$0, int $$1, jd $$2, int $$3) {
        return jd.a($$0, $$1, $$2.u() - $$3, $$2.v() - $$3, $$2.w() - $$3, $$2.u() + $$3, $$2.v() + $$3, $$2.w() + $$3);
    }

    @Deprecated
    public static Stream<jd> a(jd $$0) {
        return Stream.of($$0, $$0.g(), $$0.i(), $$0.g().i());
    }

    public static Iterable<jd> a(final ayw $$0, final int $$1, final int $$2, final int $$3, final int $$4, int $$5, int $$6, int $$7) {
        final int $$8 = $$5 - $$2 + 1;
        final int $$9 = $$6 - $$3 + 1;
        final int $$10 = $$7 - $$4 + 1;
        return () -> new AbstractIterator<jd>(){
            final a a = new a();
            int b = $$1;

            protected jd a() {
                if (this.b <= 0) {
                    return (jd)this.endOfData();
                }
                a $$02 = this.a.d($$2 + $$0.a($$8), $$3 + $$0.a($$9), $$4 + $$0.a($$10));
                --this.b;
                return $$02;
            }

            protected /* synthetic */ Object computeNext() {
                return this.a();
            }
        };
    }

    public static Iterable<jd> a(jd $$0, final int $$1, final int $$2, final int $$3) {
        final int $$4 = $$1 + $$2 + $$3;
        final int $$5 = $$0.u();
        final int $$6 = $$0.v();
        final int $$7 = $$0.w();
        return () -> new AbstractIterator<jd>(){
            private final a h = new a();
            private int i;
            private int j;
            private int k;
            private int l;
            private int m;
            private boolean n;

            protected jd a() {
                if (this.n) {
                    this.n = false;
                    this.h.r($$7 - (this.h.w() - $$7));
                    return this.h;
                }
                a $$0 = null;
                while ($$0 == null) {
                    if (this.m > this.k) {
                        ++this.l;
                        if (this.l > this.j) {
                            ++this.i;
                            if (this.i > $$4) {
                                return (jd)this.endOfData();
                            }
                            this.j = Math.min($$1, this.i);
                            this.l = -this.j;
                        }
                        this.k = Math.min($$2, this.i - Math.abs(this.l));
                        this.m = -this.k;
                    }
                    int $$12 = this.l;
                    int $$22 = this.m;
                    int $$32 = this.i - Math.abs($$12) - Math.abs($$22);
                    if ($$32 <= $$3) {
                        this.n = $$32 != 0;
                        $$0 = this.h.d($$5 + $$12, $$6 + $$22, $$7 + $$32);
                    }
                    ++this.m;
                }
                return $$0;
            }

            protected /* synthetic */ Object computeNext() {
                return this.a();
            }
        };
    }

    public static Optional<jd> a(jd $$0, int $$1, int $$2, Predicate<jd> $$3) {
        for (jd $$4 : jd.a($$0, $$1, $$2, $$1)) {
            if (!$$3.test($$4)) continue;
            return Optional.of($$4);
        }
        return Optional.empty();
    }

    public static Stream<jd> b(jd $$0, int $$1, int $$2, int $$3) {
        return StreamSupport.stream(jd.a($$0, $$1, $$2, $$3).spliterator(), false);
    }

    public static Iterable<jd> c(jd $$0, jd $$1) {
        return jd.b(Math.min($$0.u(), $$1.u()), Math.min($$0.v(), $$1.v()), Math.min($$0.w(), $$1.w()), Math.max($$0.u(), $$1.u()), Math.max($$0.v(), $$1.v()), Math.max($$0.w(), $$1.w()));
    }

    public static Stream<jd> d(jd $$0, jd $$1) {
        return StreamSupport.stream(jd.c($$0, $$1).spliterator(), false);
    }

    public static Stream<jd> a(ejj $$0) {
        return jd.a(Math.min($$0.h(), $$0.k()), Math.min($$0.i(), $$0.l()), Math.min($$0.j(), $$0.m()), Math.max($$0.h(), $$0.k()), Math.max($$0.i(), $$0.l()), Math.max($$0.j(), $$0.m()));
    }

    public static Stream<jd> a(ewx $$0) {
        return jd.a(ayo.a($$0.a), ayo.a($$0.b), ayo.a($$0.c), ayo.a($$0.d), ayo.a($$0.e), ayo.a($$0.f));
    }

    public static Stream<jd> a(int $$0, int $$1, int $$2, int $$3, int $$4, int $$5) {
        return StreamSupport.stream(jd.b($$0, $$1, $$2, $$3, $$4, $$5).spliterator(), false);
    }

    public static Iterable<jd> b(final int $$0, final int $$1, final int $$2, int $$3, int $$4, int $$5) {
        final int $$6 = $$3 - $$0 + 1;
        final int $$7 = $$4 - $$1 + 1;
        int $$8 = $$5 - $$2 + 1;
        final int $$9 = $$6 * $$7 * $$8;
        return () -> new AbstractIterator<jd>(){
            private final a g = new a();
            private int h;

            protected jd a() {
                if (this.h == $$9) {
                    return (jd)this.endOfData();
                }
                int $$02 = this.h % $$6;
                int $$12 = this.h / $$6;
                int $$22 = $$12 % $$7;
                int $$3 = $$12 / $$7;
                ++this.h;
                return this.g.d($$0 + $$02, $$1 + $$22, $$2 + $$3);
            }

            protected /* synthetic */ Object computeNext() {
                return this.a();
            }
        };
    }

    public static Iterable<a> a(final jd $$0, final int $$1, final ji $$2, final ji $$3) {
        Validate.validState(($$2.o() != $$3.o() ? 1 : 0) != 0, (String)"The two directions cannot be on the same axis", (Object[])new Object[0]);
        return () -> new AbstractIterator<a>(){
            private final ji[] e;
            private final a f;
            private final int g;
            private int h;
            private int i;
            private int j;
            private int k;
            private int l;
            private int m;
            {
                this.e = new ji[]{$$2, $$3, $$2.g(), $$3.g()};
                this.f = $$0.k().c($$3);
                this.g = 4 * $$1;
                this.h = -1;
                this.k = this.f.u();
                this.l = this.f.v();
                this.m = this.f.w();
            }

            protected a a() {
                this.f.d(this.k, this.l, this.m).c(this.e[(this.h + 4) % 4]);
                this.k = this.f.u();
                this.l = this.f.v();
                this.m = this.f.w();
                if (this.j >= this.i) {
                    if (this.h >= this.g) {
                        return (a)this.endOfData();
                    }
                    ++this.h;
                    this.j = 0;
                    this.i = this.h / 2 + 1;
                }
                ++this.j;
                return this.f;
            }

            protected /* synthetic */ Object computeNext() {
                return this.a();
            }
        };
    }

    public static int a(jd $$0, int $$1, int $$22, BiConsumer<jd, Consumer<jd>> $$3, Predicate<jd> $$4) {
        ArrayDeque<Pair> $$5 = new ArrayDeque<Pair>();
        LongOpenHashSet $$6 = new LongOpenHashSet();
        $$5.add(Pair.of((Object)$$0, (Object)0));
        int $$7 = 0;
        while (!$$5.isEmpty()) {
            Pair $$8 = (Pair)$$5.poll();
            jd $$9 = (jd)$$8.getLeft();
            int $$10 = (Integer)$$8.getRight();
            long $$11 = $$9.a();
            if (!$$6.add($$11) || !$$4.test($$9)) continue;
            if (++$$7 >= $$22) {
                return $$7;
            }
            if ($$10 >= $$1) continue;
            $$3.accept($$9, $$2 -> $$5.add(Pair.of((Object)$$2, (Object)($$10 + 1))));
        }
        return $$7;
    }

    @Override
    public /* synthetic */ kh d(kh kh2) {
        return this.c(kh2);
    }

    @Override
    public /* synthetic */ kh b(ji.a a2, int n2) {
        return this.a(a2, n2);
    }

    @Override
    public /* synthetic */ kh b(ji ji2, int n2) {
        return this.a(ji2, n2);
    }

    @Override
    public /* synthetic */ kh b(ji ji2) {
        return this.a(ji2);
    }

    @Override
    public /* synthetic */ kh i(int n2) {
        return this.g(n2);
    }

    @Override
    public /* synthetic */ kh l() {
        return this.i();
    }

    @Override
    public /* synthetic */ kh j(int n2) {
        return this.f(n2);
    }

    @Override
    public /* synthetic */ kh m() {
        return this.h();
    }

    @Override
    public /* synthetic */ kh k(int n2) {
        return this.e(n2);
    }

    @Override
    public /* synthetic */ kh n() {
        return this.g();
    }

    @Override
    public /* synthetic */ kh l(int n2) {
        return this.d(n2);
    }

    @Override
    public /* synthetic */ kh o() {
        return this.f();
    }

    @Override
    public /* synthetic */ kh m(int n2) {
        return this.c(n2);
    }

    @Override
    public /* synthetic */ kh p() {
        return this.e();
    }

    @Override
    public /* synthetic */ kh n(int n2) {
        return this.b(n2);
    }

    @Override
    public /* synthetic */ kh q() {
        return this.d();
    }

    @Override
    public /* synthetic */ kh o(int n2) {
        return this.a(n2);
    }

    @Override
    public /* synthetic */ kh e(kh kh2) {
        return this.b(kh2);
    }

    @Override
    public /* synthetic */ kh f(kh kh2) {
        return this.a(kh2);
    }

    @Override
    public /* synthetic */ kh c(int n2, int n3, int n4) {
        return this.b(n2, n3, n4);
    }

    static {
        i = h = 1 + ayo.f(ayo.c(30000000));
        d = 64 - h - i;
        j = (1L << h) - 1L;
        k = (1L << d) - 1L;
        l = (1L << i) - 1L;
        n = d;
        o = d + i;
    }

    public static class a
    extends jd {
        public a() {
            this(0, 0, 0);
        }

        public a(int $$0, int $$1, int $$2) {
            super($$0, $$1, $$2);
        }

        public a(double $$0, double $$1, double $$2) {
            this(ayo.a($$0), ayo.a($$1), ayo.a($$2));
        }

        @Override
        public jd b(int $$0, int $$1, int $$2) {
            return super.b($$0, $$1, $$2).j();
        }

        @Override
        public jd a(int $$0) {
            return super.a($$0).j();
        }

        @Override
        public jd a(ji $$0, int $$1) {
            return super.a($$0, $$1).j();
        }

        @Override
        public jd a(ji.a $$0, int $$1) {
            return super.a($$0, $$1).j();
        }

        @Override
        public jd a(dmm $$0) {
            return super.a($$0).j();
        }

        public a d(int $$0, int $$1, int $$2) {
            this.p($$0);
            this.q($$1);
            this.r($$2);
            return this;
        }

        public a b(double $$0, double $$1, double $$2) {
            return this.d(ayo.a($$0), ayo.a($$1), ayo.a($$2));
        }

        public a g(kh $$0) {
            return this.d($$0.u(), $$0.v(), $$0.w());
        }

        public a f(long $$0) {
            return this.d(jd$a.a($$0), jd$a.b($$0), jd$a.c($$0));
        }

        public a a(ja $$0, int $$1, int $$2, int $$3) {
            return this.d($$0.a($$1, $$2, $$3, ji.a.a), $$0.a($$1, $$2, $$3, ji.a.b), $$0.a($$1, $$2, $$3, ji.a.c));
        }

        public a a(kh $$0, ji $$1) {
            return this.d($$0.u() + $$1.j(), $$0.v() + $$1.k(), $$0.w() + $$1.l());
        }

        public a a(kh $$0, int $$1, int $$2, int $$3) {
            return this.d($$0.u() + $$1, $$0.v() + $$2, $$0.w() + $$3);
        }

        public a a(kh $$0, kh $$1) {
            return this.d($$0.u() + $$1.u(), $$0.v() + $$1.v(), $$0.w() + $$1.w());
        }

        public a c(ji $$0) {
            return this.c($$0, 1);
        }

        public a c(ji $$0, int $$1) {
            return this.d(this.u() + $$0.j() * $$1, this.v() + $$0.k() * $$1, this.w() + $$0.l() * $$1);
        }

        public a e(int $$0, int $$1, int $$2) {
            return this.d(this.u() + $$0, this.v() + $$1, this.w() + $$2);
        }

        public a h(kh $$0) {
            return this.d(this.u() + $$0.u(), this.v() + $$0.v(), this.w() + $$0.w());
        }

        public a a(ji.a $$0, int $$1, int $$2) {
            switch ($$0) {
                case a: {
                    return this.d(ayo.a(this.u(), $$1, $$2), this.v(), this.w());
                }
                case b: {
                    return this.d(this.u(), ayo.a(this.v(), $$1, $$2), this.w());
                }
                case c: {
                    return this.d(this.u(), this.v(), ayo.a(this.w(), $$1, $$2));
                }
            }
            throw new IllegalStateException("Unable to clamp axis " + String.valueOf($$0));
        }

        public a p(int $$0) {
            super.u($$0);
            return this;
        }

        public a q(int $$0) {
            super.t($$0);
            return this;
        }

        public a r(int $$0) {
            super.s($$0);
            return this;
        }

        @Override
        public jd j() {
            return new jd(this);
        }

        @Override
        public /* synthetic */ kh d(kh kh2) {
            return super.c(kh2);
        }

        @Override
        public /* synthetic */ kh b(ji.a a2, int n2) {
            return this.a(a2, n2);
        }

        @Override
        public /* synthetic */ kh b(ji ji2, int n2) {
            return this.a(ji2, n2);
        }

        @Override
        public /* synthetic */ kh b(ji ji2) {
            return super.a(ji2);
        }

        @Override
        public /* synthetic */ kh i(int n2) {
            return super.g(n2);
        }

        @Override
        public /* synthetic */ kh l() {
            return super.i();
        }

        @Override
        public /* synthetic */ kh j(int n2) {
            return super.f(n2);
        }

        @Override
        public /* synthetic */ kh m() {
            return super.h();
        }

        @Override
        public /* synthetic */ kh k(int n2) {
            return super.e(n2);
        }

        @Override
        public /* synthetic */ kh n() {
            return super.g();
        }

        @Override
        public /* synthetic */ kh l(int n2) {
            return super.d(n2);
        }

        @Override
        public /* synthetic */ kh o() {
            return super.f();
        }

        @Override
        public /* synthetic */ kh m(int n2) {
            return super.c(n2);
        }

        @Override
        public /* synthetic */ kh p() {
            return super.e();
        }

        @Override
        public /* synthetic */ kh n(int n2) {
            return super.b(n2);
        }

        @Override
        public /* synthetic */ kh q() {
            return super.d();
        }

        @Override
        public /* synthetic */ kh o(int n2) {
            return this.a(n2);
        }

        @Override
        public /* synthetic */ kh e(kh kh2) {
            return super.b(kh2);
        }

        @Override
        public /* synthetic */ kh f(kh kh2) {
            return super.a(kh2);
        }

        @Override
        public /* synthetic */ kh c(int n2, int n3, int n4) {
            return this.b(n2, n3, n4);
        }

        @Override
        public /* synthetic */ kh s(int n2) {
            return this.r(n2);
        }

        @Override
        public /* synthetic */ kh t(int n2) {
            return this.q(n2);
        }

        @Override
        public /* synthetic */ kh u(int n2) {
            return this.p(n2);
        }
    }
}

