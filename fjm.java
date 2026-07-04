/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Supplier;
import javax.annotation.Nullable;

public class fjm
extends fik {
    private static final float a = 0.0625f;
    private static final float b = 2.125f;
    private static final float c = 100.0f;
    private static final float d = 2.5f;
    private static final float e = -5.0f;
    private static final float f = 30.0f;
    private static final float m = 50.0f;
    private final a n;
    private final Supplier<grl> o;
    private float p = -5.0f;
    private float q = 30.0f;

    public fjm(int $$0, int $$1, fyg $$2, Supplier<grl> $$3) {
        super(0, 0, $$0, $$1, wy.a);
        this.n = fjm$a.a($$2);
        this.o = $$3;
    }

    @Override
    protected void b(fhz $$0, int $$1, int $$2, float $$3) {
        $$0.c().a();
        $$0.c().a((float)this.D() + (float)this.y() / 2.0f, this.E() + this.w(), 100.0f);
        float $$4 = (float)this.w() / 2.125f;
        $$0.c().b($$4, $$4, $$4);
        $$0.c().a(0.0f, -0.0625f, 0.0f);
        $$0.c().a(a.b.rotationDegrees(this.p), 0.0f, -1.0625f, 0.0f);
        $$0.c().a(a.d.rotationDegrees(this.q));
        $$0.e();
        faf.a(a.b.rotationDegrees(this.p));
        this.n.a($$0, this.o.get());
        $$0.e();
        faf.d();
        $$0.c().b();
    }

    @Override
    protected void b(double $$0, double $$1, double $$2, double $$3) {
        this.p = ayo.a(this.p - (float)$$3 * 2.5f, -50.0f, 50.0f);
        this.q += (float)$$2 * 2.5f;
    }

    @Override
    public void a(gvf $$0) {
    }

    @Override
    protected void a(fmi $$0) {
    }

    @Override
    public boolean C() {
        return false;
    }

    @Override
    @Nullable
    public fhw a(fmo $$0) {
        return null;
    }

    record a(fwp<?> a, fwp<?> b) {
        public static a a(fyg $$0) {
            fwp $$1 = new fwp($$0.a(fyj.aT), false);
            fwp $$2 = new fwp($$0.a(fyj.aX), true);
            $$1.e = false;
            $$2.e = false;
            return new a($$1, $$2);
        }

        public void a(fhz $$0, grl $$1) {
            $$0.c().a();
            $$0.c().b(1.0f, 1.0f, -1.0f);
            $$0.c().a(0.0f, -1.5f, 0.0f);
            fwp<?> $$2 = $$1.e() == grl.a.a ? this.b : this.a;
            gfh $$3 = $$2.a($$1.a());
            $$2.a($$0.c(), $$0.d().getBuffer($$3), 0xF000F0, gqc.d);
            $$0.c().b();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "wideModel;slimModel", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "wideModel;slimModel", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "wideModel;slimModel", "a", "b"}, this, $$0);
        }
    }
}

