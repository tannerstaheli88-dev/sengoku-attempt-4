/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 */
import io.netty.util.internal.ThreadLocalRandom;

public interface ayw {
    @Deprecated
    public static final double a = 2.297;

    public static ayw a() {
        return ayw.a(dzn.a());
    }

    @Deprecated
    public static ayw b() {
        return new dzr(dzn.a());
    }

    public static ayw a(long $$0) {
        return new dyz($$0);
    }

    public static ayw c() {
        return new dzo(ThreadLocalRandom.current().nextLong());
    }

    public ayw d();

    public dzl e();

    public void b(long var1);

    public int f();

    public int a(int var1);

    default public int a(int $$0, int $$1) {
        return this.a($$1 - $$0 + 1) + $$0;
    }

    public long g();

    public boolean h();

    public float i();

    public double j();

    public double k();

    default public double a(double $$0, double $$1) {
        return $$0 + $$1 * (this.j() - this.j());
    }

    default public void b(int $$0) {
        for (int $$1 = 0; $$1 < $$0; ++$$1) {
            this.f();
        }
    }

    default public int b(int $$0, int $$1) {
        if ($$0 >= $$1) {
            throw new IllegalArgumentException("bound - origin is non positive");
        }
        return $$0 + this.a($$1 - $$0);
    }
}

