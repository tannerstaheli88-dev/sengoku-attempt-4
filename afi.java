/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public final class afi
extends Record
implements zg<abu> {
    private final String b;
    private final String c;
    private final int d;
    private final Optional<wz> e;
    private final Optional<yp> f;
    public static final yx<wk, afi> a = yx.a(yv.l, afi::b, yv.l, afi::e, yv.g, afi::f, xb.e, afi::g, yr.d, afi::h, afi::new);

    public afi(String $$0, String $$1, int $$2, Optional<wz> $$3, Optional<yp> $$4) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
    }

    @Override
    public zi<afi> a() {
        return agg.aL;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{afi.class, "owner;objectiveName;score;display;numberFormat", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{afi.class, "owner;objectiveName;score;display;numberFormat", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{afi.class, "owner;objectiveName;score;display;numberFormat", "b", "c", "d", "e", "f"}, this, $$0);
    }

    public String b() {
        return this.b;
    }

    public String e() {
        return this.c;
    }

    public int f() {
        return this.d;
    }

    public Optional<wz> g() {
        return this.e;
    }

    public Optional<yp> h() {
        return this.f;
    }
}

