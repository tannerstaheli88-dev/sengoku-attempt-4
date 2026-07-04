/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;

public class bzo
implements bzl {
    protected final btp a;
    protected float b;
    protected float c;
    protected int d;
    protected double e;
    protected double f;
    protected double g;

    public bzo(btp $$0) {
        this.a = $$0;
    }

    public void a(exc $$0) {
        this.a($$0.c, $$0.d, $$0.e);
    }

    public void a(bsr $$0) {
        this.a($$0.dt(), bzo.b($$0), $$0.dz());
    }

    public void a(bsr $$0, float $$1, float $$2) {
        this.a($$0.dt(), bzo.b($$0), $$0.dz(), $$1, $$2);
    }

    public void a(double $$0, double $$1, double $$2) {
        this.a($$0, $$1, $$2, this.a.fM(), this.a.ac());
    }

    public void a(double $$0, double $$1, double $$2, float $$3, float $$4) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
        this.b = $$3;
        this.c = $$4;
        this.d = 2;
    }

    public void a() {
        if (this.c()) {
            this.a.u(0.0f);
        }
        if (this.d > 0) {
            --this.d;
            this.i().ifPresent($$0 -> {
                this.a.ba = this.a(this.a.ba, $$0.floatValue(), this.b);
            });
            this.h().ifPresent($$0 -> this.a.u(this.a(this.a.dG(), $$0.floatValue(), this.c)));
        } else {
            this.a.ba = this.a(this.a.ba, this.a.aY, 10.0f);
        }
        this.b();
    }

    protected void b() {
        if (!this.a.N().l()) {
            this.a.ba = ayo.c(this.a.ba, this.a.aY, (float)this.a.ae());
        }
    }

    protected boolean c() {
        return true;
    }

    public boolean d() {
        return this.d > 0;
    }

    public double e() {
        return this.e;
    }

    public double f() {
        return this.f;
    }

    public double g() {
        return this.g;
    }

    protected Optional<Float> h() {
        double $$0 = this.e - this.a.dt();
        double $$1 = this.f - this.a.dx();
        double $$2 = this.g - this.a.dz();
        double $$3 = Math.sqrt($$0 * $$0 + $$2 * $$2);
        return Math.abs($$1) > (double)1.0E-5f || Math.abs($$3) > (double)1.0E-5f ? Optional.of(Float.valueOf((float)(-(ayo.d($$1, $$3) * 57.2957763671875)))) : Optional.empty();
    }

    protected Optional<Float> i() {
        double $$0 = this.e - this.a.dt();
        double $$1 = this.g - this.a.dz();
        return Math.abs($$1) > (double)1.0E-5f || Math.abs($$0) > (double)1.0E-5f ? Optional.of(Float.valueOf((float)(ayo.d($$1, $$0) * 57.2957763671875) - 90.0f)) : Optional.empty();
    }

    protected float a(float $$0, float $$1, float $$2) {
        float $$3 = ayo.c($$0, $$1);
        float $$4 = ayo.a($$3, -$$2, $$2);
        return $$0 + $$4;
    }

    private static double b(bsr $$0) {
        if ($$0 instanceof btn) {
            return $$0.dx();
        }
        return ($$0.cK().b + $$0.cK().e) / 2.0;
    }
}

