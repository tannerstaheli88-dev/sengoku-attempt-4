/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.VisibleForTesting
 */
import org.jetbrains.annotations.VisibleForTesting;

public class aig {
    private static final double a = 4096.0;
    private exc b = exc.b;

    @VisibleForTesting
    static long a(double $$0) {
        return Math.round($$0 * 4096.0);
    }

    @VisibleForTesting
    static double a(long $$0) {
        return (double)$$0 / 4096.0;
    }

    public exc a(long $$0, long $$1, long $$2) {
        if ($$0 == 0L && $$1 == 0L && $$2 == 0L) {
            return this.b;
        }
        double $$3 = $$0 == 0L ? this.b.c : aig.a(aig.a(this.b.c) + $$0);
        double $$4 = $$1 == 0L ? this.b.d : aig.a(aig.a(this.b.d) + $$1);
        double $$5 = $$2 == 0L ? this.b.e : aig.a(aig.a(this.b.e) + $$2);
        return new exc($$3, $$4, $$5);
    }

    public long a(exc $$0) {
        return aig.a($$0.c) - aig.a(this.b.c);
    }

    public long b(exc $$0) {
        return aig.a($$0.d) - aig.a(this.b.d);
    }

    public long c(exc $$0) {
        return aig.a($$0.e) - aig.a(this.b.e);
    }

    public exc d(exc $$0) {
        return $$0.d(this.b);
    }

    public void e(exc $$0) {
        this.b = $$0;
    }

    public exc a() {
        return this.b;
    }
}

