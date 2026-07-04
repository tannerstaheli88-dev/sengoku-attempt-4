/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aij
extends Record
implements zg<aim> {
    private final int b;
    private final String c;
    private final int d;
    private final aii e;
    public static final yx<vw, aij> a = zg.a(aij::a, aij::new);
    private static final int f = 255;

    @Deprecated
    public aij(int $$0, String $$1, int $$2, aii $$3) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    private aij(vw $$0) {
        this($$0.l(), $$0.d(255), $$0.readUnsignedShort(), aii.a($$0.l()));
    }

    @Override
    private void a(vw $$0) {
        $$0.c(this.b);
        $$0.a(this.c);
        $$0.l(this.d);
        $$0.c(this.e.a());
    }

    @Override
    public zi<aij> a() {
        return aik.a;
    }

    @Override
    public void a(aim $$0) {
        $$0.a(this);
    }

    @Override
    public boolean d() {
        return true;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aij.class, "protocolVersion;hostName;port;intention", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aij.class, "protocolVersion;hostName;port;intention", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aij.class, "protocolVersion;hostName;port;intention", "b", "c", "d", "e"}, this, $$0);
    }

    public int b() {
        return this.b;
    }

    public String e() {
        return this.c;
    }

    public int f() {
        return this.d;
    }

    public aii g() {
        return this.e;
    }
}

