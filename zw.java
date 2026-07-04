/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class zw
extends Record
implements zg<zm> {
    private final String b;
    private final int c;
    public static final yx<vw, zw> a = zg.a(zw::a, zw::new);

    private zw(vw $$0) {
        this($$0.p(), $$0.l());
    }

    public zw(String $$0, int $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
        $$0.c(this.c);
    }

    @Override
    public zi<zw> a() {
        return zy.j;
    }

    @Override
    public void a(zm $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{zw.class, "host;port", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{zw.class, "host;port", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{zw.class, "host;port", "b", "c"}, this, $$0);
    }

    public String b() {
        return this.b;
    }

    public int e() {
        return this.c;
    }
}

