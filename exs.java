/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.math.DoubleMath
 *  com.google.common.math.IntMath
 *  it.unimi.dsi.fastutil.doubles.DoubleArrayList
 *  it.unimi.dsi.fastutil.doubles.DoubleList
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.math.DoubleMath;
import com.google.common.math.IntMath;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import java.util.Arrays;
import java.util.Objects;

public final class exs {
    public static final double a = 1.0E-7;
    public static final double b = 1.0E-6;
    private static final exv d = ad.a(() -> {
        exf $$0 = new exf(1, 1, 1);
        ((exl)$$0).c(0, 0, 0);
        return new exj($$0);
    });
    public static final exv c = exs.a(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
    private static final exv e = new exe((exl)new exf(0, 0, 0), (DoubleList)new DoubleArrayList(new double[]{0.0}), (DoubleList)new DoubleArrayList(new double[]{0.0}), (DoubleList)new DoubleArrayList(new double[]{0.0}));

    public static exv a() {
        return e;
    }

    public static exv b() {
        return d;
    }

    public static exv a(double $$0, double $$1, double $$2, double $$3, double $$4, double $$5) {
        if ($$0 > $$3 || $$1 > $$4 || $$2 > $$5) {
            throw new IllegalArgumentException("The min values need to be smaller or equals to the max values");
        }
        return exs.b($$0, $$1, $$2, $$3, $$4, $$5);
    }

    public static exv b(double $$0, double $$1, double $$2, double $$3, double $$4, double $$5) {
        if ($$3 - $$0 < 1.0E-7 || $$4 - $$1 < 1.0E-7 || $$5 - $$2 < 1.0E-7) {
            return exs.a();
        }
        int $$6 = exs.a($$0, $$3);
        int $$7 = exs.a($$1, $$4);
        int $$8 = exs.a($$2, $$5);
        if ($$6 < 0 || $$7 < 0 || $$8 < 0) {
            return new exe(exs.d.a, (DoubleList)DoubleArrayList.wrap((double[])new double[]{$$0, $$3}), (DoubleList)DoubleArrayList.wrap((double[])new double[]{$$1, $$4}), (DoubleList)DoubleArrayList.wrap((double[])new double[]{$$2, $$5}));
        }
        if ($$6 == 0 && $$7 == 0 && $$8 == 0) {
            return exs.b();
        }
        int $$9 = 1 << $$6;
        int $$10 = 1 << $$7;
        int $$11 = 1 << $$8;
        exf $$12 = exf.a($$9, $$10, $$11, (int)Math.round($$0 * (double)$$9), (int)Math.round($$1 * (double)$$10), (int)Math.round($$2 * (double)$$11), (int)Math.round($$3 * (double)$$9), (int)Math.round($$4 * (double)$$10), (int)Math.round($$5 * (double)$$11));
        return new exj($$12);
    }

    public static exv a(ewx $$0) {
        return exs.b($$0.a, $$0.b, $$0.c, $$0.d, $$0.e, $$0.f);
    }

    @VisibleForTesting
    protected static int a(double $$0, double $$1) {
        if ($$0 < -1.0E-7 || $$1 > 1.0000001) {
            return -1;
        }
        for (int $$2 = 0; $$2 <= 3; ++$$2) {
            boolean $$7;
            int $$3 = 1 << $$2;
            double $$4 = $$0 * (double)$$3;
            double $$5 = $$1 * (double)$$3;
            boolean $$6 = Math.abs($$4 - (double)Math.round($$4)) < 1.0E-7 * (double)$$3;
            boolean bl2 = $$7 = Math.abs($$5 - (double)Math.round($$5)) < 1.0E-7 * (double)$$3;
            if (!$$6 || !$$7) continue;
            return $$2;
        }
        return -1;
    }

    protected static long a(int $$0, int $$1) {
        return (long)$$0 * (long)($$1 / IntMath.gcd((int)$$0, (int)$$1));
    }

    public static exv a(exv $$0, exv $$1) {
        return exs.a($$0, $$1, exg.o);
    }

    public static exv a(exv $$0, exv ... $$1) {
        return Arrays.stream($$1).reduce($$0, exs::a);
    }

    public static exv a(exv $$0, exv $$1, exg $$2) {
        return exs.b($$0, $$1, $$2).d();
    }

    public static exv b(exv $$0, exv $$1, exg $$2) {
        if ($$2.apply(false, false)) {
            throw ad.b(new IllegalArgumentException());
        }
        if ($$0 == $$1) {
            return $$2.apply(true, true) ? $$0 : exs.a();
        }
        boolean $$3 = $$2.apply(true, false);
        boolean $$4 = $$2.apply(false, true);
        if ($$0.c()) {
            return $$4 ? $$1 : exs.a();
        }
        if ($$1.c()) {
            return $$3 ? $$0 : exs.a();
        }
        exo $$5 = exs.a(1, $$0.a(ji.a.a), $$1.a(ji.a.a), $$3, $$4);
        exo $$6 = exs.a($$5.size() - 1, $$0.a(ji.a.b), $$1.a(ji.a.b), $$3, $$4);
        exo $$7 = exs.a(($$5.size() - 1) * ($$6.size() - 1), $$0.a(ji.a.c), $$1.a(ji.a.c), $$3, $$4);
        exf $$8 = exf.a($$0.a, $$1.a, $$5, $$6, $$7, $$2);
        if ($$5 instanceof exk && $$6 instanceof exk && $$7 instanceof exk) {
            return new exj($$8);
        }
        return new exe((exl)$$8, $$5.a(), $$6.a(), $$7.a());
    }

    public static boolean c(exv $$0, exv $$1, exg $$2) {
        if ($$2.apply(false, false)) {
            throw ad.b(new IllegalArgumentException());
        }
        boolean $$3 = $$0.c();
        boolean $$4 = $$1.c();
        if ($$3 || $$4) {
            return $$2.apply(!$$3, !$$4);
        }
        if ($$0 == $$1) {
            return $$2.apply(true, true);
        }
        boolean $$5 = $$2.apply(true, false);
        boolean $$6 = $$2.apply(false, true);
        for (ji.a $$7 : ja.d) {
            if ($$0.c($$7) < $$1.b($$7) - 1.0E-7) {
                return $$5 || $$6;
            }
            if (!($$1.c($$7) < $$0.b($$7) - 1.0E-7)) continue;
            return $$5 || $$6;
        }
        exo $$8 = exs.a(1, $$0.a(ji.a.a), $$1.a(ji.a.a), $$5, $$6);
        exo $$9 = exs.a($$8.size() - 1, $$0.a(ji.a.b), $$1.a(ji.a.b), $$5, $$6);
        exo $$10 = exs.a(($$8.size() - 1) * ($$9.size() - 1), $$0.a(ji.a.c), $$1.a(ji.a.c), $$5, $$6);
        return exs.a($$8, $$9, $$10, $$0.a, $$1.a, $$2);
    }

    private static boolean a(exo $$0, exo $$1, exo $$2, exl $$3, exl $$4, exg $$52) {
        return !$$0.a(($$5, $$62, $$7) -> $$1.a(($$6, $$72, $$82) -> $$2.a(($$7, $$8, $$9) -> !$$52.apply($$3.e($$5, $$6, $$7), $$4.e($$62, $$72, $$8)))));
    }

    public static double a(ji.a $$0, ewx $$1, Iterable<exv> $$2, double $$3) {
        for (exv $$4 : $$2) {
            if (Math.abs($$3) < 1.0E-7) {
                return 0.0;
            }
            $$3 = $$4.a($$0, $$1, $$3);
        }
        return $$3;
    }

    public static boolean a(exv $$0, exv $$1, ji $$2) {
        if ($$0 == exs.b() && $$1 == exs.b()) {
            return true;
        }
        if ($$1.c()) {
            return false;
        }
        ji.a $$3 = $$2.o();
        ji.b $$4 = $$2.f();
        exv $$5 = $$4 == ji.b.a ? $$0 : $$1;
        exv $$6 = $$4 == ji.b.a ? $$1 : $$0;
        exg $$7 = $$4 == ji.b.a ? exg.e : exg.c;
        return DoubleMath.fuzzyEquals((double)$$5.c($$3), (double)1.0, (double)1.0E-7) && DoubleMath.fuzzyEquals((double)$$6.b($$3), (double)0.0, (double)1.0E-7) && !exs.c(new ext($$5, $$3, $$5.a.c($$3) - 1), new ext($$6, $$3, 0), $$7);
    }

    public static exv a(exv $$0, ji $$1) {
        int $$6;
        boolean $$5;
        if ($$0 == exs.b()) {
            return exs.b();
        }
        ji.a $$2 = $$1.o();
        if ($$1.f() == ji.b.a) {
            boolean $$3 = DoubleMath.fuzzyEquals((double)$$0.c($$2), (double)1.0, (double)1.0E-7);
            int $$4 = $$0.a.c($$2) - 1;
        } else {
            $$5 = DoubleMath.fuzzyEquals((double)$$0.b($$2), (double)0.0, (double)1.0E-7);
            $$6 = 0;
        }
        if (!$$5) {
            return exs.a();
        }
        return new ext($$0, $$2, $$6);
    }

    public static boolean b(exv $$0, exv $$1, ji $$2) {
        exv $$6;
        if ($$0 == exs.b() || $$1 == exs.b()) {
            return true;
        }
        ji.a $$3 = $$2.o();
        ji.b $$4 = $$2.f();
        exv $$5 = $$4 == ji.b.a ? $$0 : $$1;
        exv exv2 = $$6 = $$4 == ji.b.a ? $$1 : $$0;
        if (!DoubleMath.fuzzyEquals((double)$$5.c($$3), (double)1.0, (double)1.0E-7)) {
            $$5 = exs.a();
        }
        if (!DoubleMath.fuzzyEquals((double)$$6.b($$3), (double)0.0, (double)1.0E-7)) {
            $$6 = exs.a();
        }
        return !exs.c(exs.b(), exs.b((exv)new ext($$5, $$3, $$5.a.c($$3) - 1), (exv)new ext($$6, $$3, 0), exg.o), exg.e);
    }

    public static boolean b(exv $$0, exv $$1) {
        if ($$0 == exs.b() || $$1 == exs.b()) {
            return true;
        }
        if ($$0.c() && $$1.c()) {
            return false;
        }
        return !exs.c(exs.b(), exs.b($$0, $$1, exg.o), exg.e);
    }

    @VisibleForTesting
    protected static exo a(int $$0, DoubleList $$1, DoubleList $$2, boolean $$3, boolean $$4) {
        long $$7;
        int $$5 = $$1.size() - 1;
        int $$6 = $$2.size() - 1;
        if ($$1 instanceof exi && $$2 instanceof exi && (long)$$0 * ($$7 = exs.a($$5, $$6)) <= 256L) {
            return new exk($$5, $$6);
        }
        if ($$1.getDouble($$5) < $$2.getDouble(0) - 1.0E-7) {
            return new exq($$1, $$2, false);
        }
        if ($$2.getDouble($$6) < $$1.getDouble(0) - 1.0E-7) {
            return new exq($$2, $$1, true);
        }
        if ($$5 == $$6 && Objects.equals($$1, $$2)) {
            return new exn($$1);
        }
        return new exp($$1, $$2, $$3, $$4);
    }

    public static interface a {
        public void consume(double var1, double var3, double var5, double var7, double var9, double var11);
    }
}

