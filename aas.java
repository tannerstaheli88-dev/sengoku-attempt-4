/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aas
extends Record
implements aaj {
    private final int c;
    private final eps d;
    private final float e;
    public static final yx<vw, aas> a = aaj.a(aas::a, aas::new);
    public static final aaj.b<aas> b = aaj.a("debug/path");

    private aas(vw $$0) {
        this($$0.readInt(), eps.b($$0), $$0.readFloat());
    }

    public aas(int $$0, eps $$1, float $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    private void a(vw $$0) {
        $$0.p(this.c);
        this.d.a($$0);
        $$0.a(this.e);
    }

    public aaj.b<aas> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aas.class, "entityId;path;maxNodeDistance", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aas.class, "entityId;path;maxNodeDistance", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aas.class, "entityId;path;maxNodeDistance", "c", "d", "e"}, this, $$0);
    }

    public int b() {
        return this.c;
    }

    public eps c() {
        return this.d;
    }

    public float d() {
        return this.e;
    }
}

