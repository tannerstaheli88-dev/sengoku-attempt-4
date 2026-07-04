/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aah
extends Record
implements aaj {
    private final String c;
    public static final yx<vw, aah> a = aaj.a(aah::a, aah::new);
    public static final aaj.b<aah> b = aaj.a("brand");

    private aah(vw $$0) {
        this($$0.p());
    }

    public aah(String $$0) {
        this.c = $$0;
    }

    private void a(vw $$0) {
        $$0.a(this.c);
    }

    public aaj.b<aah> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aah.class, "brand", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aah.class, "brand", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aah.class, "brand", "c"}, this, $$0);
    }

    public String b() {
        return this.c;
    }
}

