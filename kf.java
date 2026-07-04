/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.LongConsumer
 */
import it.unimi.dsi.fastutil.longs.LongConsumer;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class kf
extends kh {
    public static final int a = 4;
    public static final int b = 16;
    public static final int c = 15;
    public static final int d = 8;
    public static final int e = 15;
    private static final int h = 22;
    private static final int i = 20;
    private static final int j = 22;
    private static final long k = 0x3FFFFFL;
    private static final long l = 1048575L;
    private static final long m = 0x3FFFFFL;
    private static final int n = 0;
    private static final int o = 20;
    private static final int p = 42;
    private static final int q = 8;
    private static final int r = 0;
    private static final int s = 4;

    kf(int $$0, int $$1, int $$2) {
        super($$0, $$1, $$2);
    }

    public static kf a(int $$0, int $$1, int $$2) {
        return new kf($$0, $$1, $$2);
    }

    public static kf a(jd $$0) {
        return new kf(kf.a($$0.u()), kf.a($$0.v()), kf.a($$0.w()));
    }

    public static kf a(dcd $$0, int $$1) {
        return new kf($$0.e, $$1, $$0.f);
    }

    public static kf a(dxg $$0) {
        return kf.a($$0.do());
    }

    public static kf a(jw $$0) {
        return new kf(kf.b($$0.a()), kf.b($$0.b()), kf.b($$0.c()));
    }

    public static kf a(long $$0) {
        return new kf(kf.b($$0), kf.c($$0), kf.d($$0));
    }

    public static kf a(duy $$0) {
        return kf.a($$0.f(), $$0.ao());
    }

    public static long a(long $$0, ji $$1) {
        return kf.a($$0, $$1.j(), $$1.k(), $$1.l());
    }

    public static long a(long $$0, int $$1, int $$2, int $$3) {
        return kf.b(kf.b($$0) + $$1, kf.c($$0) + $$2, kf.d($$0) + $$3);
    }

    public static int a(double $$0) {
        return kf.a(ayo.a($$0));
    }

    public static int a(int $$0) {
        return $$0 >> 4;
    }

    public static int b(double $$0) {
        return ayo.a($$0) >> 4;
    }

    public static int b(int $$0) {
        return $$0 & 0xF;
    }

    public static short b(jd $$0) {
        int $$1 = kf.b($$0.u());
        int $$2 = kf.b($$0.v());
        int $$3 = kf.b($$0.w());
        return (short)($$1 << 8 | $$3 << 4 | $$2 << 0);
    }

    public static int a(short $$0) {
        return $$0 >>> 8 & 0xF;
    }

    public static int b(short $$0) {
        return $$0 >>> 0 & 0xF;
    }

    public static int c(short $$0) {
        return $$0 >>> 4 & 0xF;
    }

    public int d(short $$0) {
        return this.d() + kf.a($$0);
    }

    public int e(short $$0) {
        return this.e() + kf.b($$0);
    }

    public int f(short $$0) {
        return this.f() + kf.c($$0);
    }

    public jd g(short $$0) {
        return new jd(this.d($$0), this.e($$0), this.f($$0));
    }

    public static int c(int $$0) {
        return $$0 << 4;
    }

    public static int a(int $$0, int $$1) {
        return kf.c($$0) + $$1;
    }

    public static int b(long $$0) {
        return (int)($$0 << 0 >> 42);
    }

    public static int c(long $$0) {
        return (int)($$0 << 44 >> 44);
    }

    public static int d(long $$0) {
        return (int)($$0 << 22 >> 42);
    }

    public int a() {
        return this.u();
    }

    public int b() {
        return this.v();
    }

    public int c() {
        return this.w();
    }

    public int d() {
        return kf.c(this.a());
    }

    public int e() {
        return kf.c(this.b());
    }

    public int f() {
        return kf.c(this.c());
    }

    public int g() {
        return kf.a(this.a(), 15);
    }

    public int h() {
        return kf.a(this.b(), 15);
    }

    public int i() {
        return kf.a(this.c(), 15);
    }

    public static long e(long $$0) {
        return kf.b(kf.a(jd.a($$0)), kf.a(jd.b($$0)), kf.a(jd.c($$0)));
    }

    public static long b(int $$0, int $$1) {
        return kf.f(kf.b($$0, 0, $$1));
    }

    public static long f(long $$0) {
        return $$0 & 0xFFFFFFFFFFF00000L;
    }

    public jd j() {
        return new jd(kf.c(this.a()), kf.c(this.b()), kf.c(this.c()));
    }

    public jd k() {
        int $$0 = 8;
        return this.j().b(8, 8, 8);
    }

    public dcd r() {
        return new dcd(this.a(), this.c());
    }

    public static long c(jd $$0) {
        return kf.b(kf.a($$0.u()), kf.a($$0.v()), kf.a($$0.w()));
    }

    public static long b(int $$0, int $$1, int $$2) {
        long $$3 = 0L;
        $$3 |= ((long)$$0 & 0x3FFFFFL) << 42;
        $$3 |= ((long)$$1 & 0xFFFFFL) << 0;
        return $$3 |= ((long)$$2 & 0x3FFFFFL) << 20;
    }

    public long s() {
        return kf.b(this.a(), this.b(), this.c());
    }

    public kf d(int $$0, int $$1, int $$2) {
        if ($$0 == 0 && $$1 == 0 && $$2 == 0) {
            return this;
        }
        return new kf(this.a() + $$0, this.b() + $$1, this.c() + $$2);
    }

    public Stream<jd> t() {
        return jd.a(this.d(), this.e(), this.f(), this.g(), this.h(), this.i());
    }

    public static Stream<kf> a(kf $$0, int $$1) {
        int $$2 = $$0.a();
        int $$3 = $$0.b();
        int $$4 = $$0.c();
        return kf.a($$2 - $$1, $$3 - $$1, $$4 - $$1, $$2 + $$1, $$3 + $$1, $$4 + $$1);
    }

    public static Stream<kf> a(dcd $$0, int $$1, int $$2, int $$3) {
        int $$4 = $$0.e;
        int $$5 = $$0.f;
        return kf.a($$4 - $$1, $$2, $$5 - $$1, $$4 + $$1, $$3 - 1, $$5 + $$1);
    }

    public static Stream<kf> a(final int $$0, final int $$1, final int $$2, final int $$3, final int $$4, final int $$5) {
        return StreamSupport.stream(new Spliterators.AbstractSpliterator<kf>((long)(($$3 - $$0 + 1) * ($$4 - $$1 + 1) * ($$5 - $$2 + 1)), 64){
            final jf a;
            {
                super($$02, $$12);
                this.a = new jf($$0, $$1, $$2, $$3, $$4, $$5);
            }

            @Override
            public boolean tryAdvance(Consumer<? super kf> $$02) {
                if (this.a.a()) {
                    $$02.accept(new kf(this.a.b(), this.a.c(), this.a.d()));
                    return true;
                }
                return false;
            }
        }, false);
    }

    public static void a(jd $$0, LongConsumer $$1) {
        kf.a($$0.u(), $$0.v(), $$0.w(), $$1);
    }

    public static void a(long $$0, LongConsumer $$1) {
        kf.a(jd.a($$0), jd.b($$0), jd.c($$0), $$1);
    }

    public static void a(int $$0, int $$1, int $$2, LongConsumer $$3) {
        int $$4 = kf.a($$0 - 1);
        int $$5 = kf.a($$0 + 1);
        int $$6 = kf.a($$1 - 1);
        int $$7 = kf.a($$1 + 1);
        int $$8 = kf.a($$2 - 1);
        int $$9 = kf.a($$2 + 1);
        if ($$4 == $$5 && $$6 == $$7 && $$8 == $$9) {
            $$3.accept(kf.b($$4, $$6, $$8));
        } else {
            for (int $$10 = $$4; $$10 <= $$5; ++$$10) {
                for (int $$11 = $$6; $$11 <= $$7; ++$$11) {
                    for (int $$12 = $$8; $$12 <= $$9; ++$$12) {
                        $$3.accept(kf.b($$10, $$11, $$12));
                    }
                }
            }
        }
    }

    @Override
    public /* synthetic */ kh c(int n2, int n3, int n4) {
        return this.d(n2, n3, n4);
    }
}

