/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Arrays;
import javax.annotation.Nullable;

public abstract class eov<M extends eop<M>, S extends eos<M>>
implements eor {
    public static final int a = 15;
    protected static final int b = 1;
    protected static final long c = eov$a.a(1);
    private static final int g = 512;
    protected static final ji[] d = ji.values();
    protected final dvl e;
    protected final S f;
    private final LongOpenHashSet h = new LongOpenHashSet(512, 0.5f);
    private final LongArrayFIFOQueue i = new LongArrayFIFOQueue();
    private final LongArrayFIFOQueue j = new LongArrayFIFOQueue();
    private final jd.a k = new jd.a();
    private static final int l = 2;
    private final long[] m = new long[2];
    private final dvk[] n = new dvk[2];

    protected eov(dvl $$0, S $$1) {
        this.e = $$0;
        this.f = $$1;
        this.c();
    }

    public static boolean a(dcc $$0, jd $$1, dtc $$2, dtc $$3) {
        if ($$3 == $$2) {
            return false;
        }
        return $$3.b($$0, $$1) != $$2.b($$0, $$1) || $$3.h() != $$2.h() || $$3.g() || $$2.g();
    }

    public static int a(dcc $$0, dtc $$1, jd $$2, dtc $$3, jd $$4, ji $$5, int $$6) {
        exv $$10;
        boolean $$7 = eov.a($$1);
        boolean $$8 = eov.a($$3);
        if ($$7 && $$8) {
            return $$6;
        }
        exv $$9 = $$7 ? exs.a() : $$1.c($$0, $$2);
        exv exv2 = $$10 = $$8 ? exs.a() : $$3.c($$0, $$4);
        if (exs.b($$9, $$10, $$5)) {
            return 16;
        }
        return $$6;
    }

    public static exv a(dcc $$0, jd $$1, dtc $$2, ji $$3) {
        return eov.a($$2) ? exs.a() : $$2.a($$0, $$1, $$3);
    }

    protected static boolean a(dtc $$0) {
        return !$$0.p() || !$$0.g();
    }

    protected dtc c(jd $$0) {
        int $$2;
        int $$1 = kf.a($$0.u());
        dvk $$3 = this.a($$1, $$2 = kf.a($$0.w()));
        if ($$3 == null) {
            return dga.F.o();
        }
        return $$3.a_($$0);
    }

    protected int a(dtc $$0, jd $$1) {
        return Math.max(1, $$0.b(this.e.q(), $$1));
    }

    protected boolean a(long $$0, dtc $$1, long $$2, dtc $$3, ji $$4) {
        exv $$5 = this.a($$1, $$0, $$4);
        exv $$6 = this.a($$3, $$2, $$4.g());
        return exs.b($$5, $$6);
    }

    protected exv a(dtc $$0, long $$1, ji $$2) {
        return eov.a(this.e.q(), (jd)this.k.f($$1), $$0, $$2);
    }

    @Nullable
    protected dvk a(int $$0, int $$1) {
        long $$2 = dcd.c($$0, $$1);
        for (int $$3 = 0; $$3 < 2; ++$$3) {
            if ($$2 != this.m[$$3]) continue;
            return this.n[$$3];
        }
        dvk $$4 = this.e.c($$0, $$1);
        for (int $$5 = 1; $$5 > 0; --$$5) {
            this.m[$$5] = this.m[$$5 - 1];
            this.n[$$5] = this.n[$$5 - 1];
        }
        this.m[0] = $$2;
        this.n[0] = $$4;
        return $$4;
    }

    private void c() {
        Arrays.fill(this.m, dcd.a);
        Arrays.fill(this.n, null);
    }

    @Override
    public void a(jd $$0) {
        this.h.add($$0.a());
    }

    public void a(long $$0, @Nullable dvd $$1) {
        ((eos)this.f).a($$0, $$1);
    }

    public void b(dcd $$0, boolean $$1) {
        ((eos)this.f).c(kf.b($$0.e, $$0.f), $$1);
    }

    @Override
    public void a(kf $$0, boolean $$1) {
        ((eos)this.f).d($$0.s(), $$1);
    }

    @Override
    public void a(dcd $$0, boolean $$1) {
        ((eos)this.f).b(kf.b($$0.e, $$0.f), $$1);
    }

    @Override
    public int a() {
        LongIterator $$0 = this.h.iterator();
        while ($$0.hasNext()) {
            this.a($$0.nextLong());
        }
        this.h.clear();
        this.h.trim(512);
        int $$1 = 0;
        $$1 += this.e();
        this.c();
        ((eos)this.f).a(this);
        ((eos)this.f).b();
        return $$1 += this.d();
    }

    private int d() {
        int $$0 = 0;
        while (!this.j.isEmpty()) {
            long $$1 = this.j.dequeueLong();
            long $$2 = this.j.dequeueLong();
            int $$3 = ((eos)this.f).e($$1);
            int $$4 = eov$a.a($$2);
            if (eov$a.c($$2) && $$3 < $$4) {
                ((eos)this.f).a($$1, $$4);
                $$3 = $$4;
            }
            if ($$3 == $$4) {
                this.a($$1, $$2, $$3);
            }
            ++$$0;
        }
        return $$0;
    }

    private int e() {
        int $$0 = 0;
        while (!this.i.isEmpty()) {
            long $$1 = this.i.dequeueLong();
            long $$2 = this.i.dequeueLong();
            this.a($$1, $$2);
            ++$$0;
        }
        return $$0;
    }

    protected void b(long $$0, long $$1) {
        this.i.enqueue($$0);
        this.i.enqueue($$1);
    }

    protected void c(long $$0, long $$1) {
        this.j.enqueue($$0);
        this.j.enqueue($$1);
    }

    @Override
    public boolean K_() {
        return ((eos)this.f).a() || !this.h.isEmpty() || !this.i.isEmpty() || !this.j.isEmpty();
    }

    @Override
    @Nullable
    public dvd a(kf $$0) {
        return ((eos)this.f).d($$0.s());
    }

    @Override
    public int b(jd $$0) {
        return ((eos)this.f).a($$0.a());
    }

    public String b(long $$0) {
        return this.c($$0).a();
    }

    public eos.b c(long $$0) {
        return ((eos)this.f).k($$0);
    }

    protected abstract void a(long var1);

    protected abstract void a(long var1, long var3, int var5);

    protected abstract void a(long var1, long var3);

    public static class a {
        private static final int a = 4;
        private static final int b = 6;
        private static final long c = 15L;
        private static final long d = 1008L;
        private static final long e = 1024L;
        private static final long f = 2048L;

        public static long a(int $$0, ji $$1) {
            long $$2 = eov$a.c(1008L, $$1);
            return eov$a.a($$2, $$0);
        }

        public static long a(int $$0) {
            return eov$a.a(1008L, $$0);
        }

        public static long a(int $$0, boolean $$1) {
            long $$2 = 1008L;
            $$2 |= 0x800L;
            if ($$1) {
                $$2 |= 0x400L;
            }
            return eov$a.a($$2, $$0);
        }

        public static long a(int $$0, boolean $$1, ji $$2) {
            long $$3 = eov$a.c(1008L, $$2);
            if ($$1) {
                $$3 |= 0x400L;
            }
            return eov$a.a($$3, $$0);
        }

        public static long b(int $$0, boolean $$1, ji $$2) {
            long $$3 = 0L;
            if ($$1) {
                $$3 |= 0x400L;
            }
            $$3 = eov$a.b($$3, $$2);
            return eov$a.a($$3, $$0);
        }

        public static long a(boolean $$0, boolean $$1, boolean $$2, boolean $$3, boolean $$4) {
            long $$5 = eov$a.a(0L, 15);
            if ($$0) {
                $$5 = eov$a.b($$5, ji.a);
            }
            if ($$1) {
                $$5 = eov$a.b($$5, ji.c);
            }
            if ($$2) {
                $$5 = eov$a.b($$5, ji.d);
            }
            if ($$3) {
                $$5 = eov$a.b($$5, ji.e);
            }
            if ($$4) {
                $$5 = eov$a.b($$5, ji.f);
            }
            return $$5;
        }

        public static int a(long $$0) {
            return (int)($$0 & 0xFL);
        }

        public static boolean b(long $$0) {
            return ($$0 & 0x400L) != 0L;
        }

        public static boolean c(long $$0) {
            return ($$0 & 0x800L) != 0L;
        }

        public static boolean a(long $$0, ji $$1) {
            return ($$0 & 1L << $$1.ordinal() + 4) != 0L;
        }

        private static long a(long $$0, int $$1) {
            return $$0 & 0xFFFFFFFFFFFFFFF0L | (long)$$1 & 0xFL;
        }

        private static long b(long $$0, ji $$1) {
            return $$0 | 1L << $$1.ordinal() + 4;
        }

        private static long c(long $$0, ji $$1) {
            return $$0 & (1L << $$1.ordinal() + 4 ^ 0xFFFFFFFFFFFFFFFFL);
        }
    }
}

