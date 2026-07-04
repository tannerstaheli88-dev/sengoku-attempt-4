/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aau
extends Record
implements aaj {
    private final jd c;
    public static final yx<vw, aau> a = aaj.a(aau::a, aau::new);
    public static final aaj.b<aau> b = aaj.a("debug/poi_removed");

    private aau(vw $$0) {
        this($$0.e());
    }

    public aau(jd $$0) {
        this.c = $$0;
    }

    private void a(vw $$0) {
        $$0.a(this.c);
    }

    public aaj.b<aau> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aau.class, "pos", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aau.class, "pos", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aau.class, "pos", "c"}, this, $$0);
    }

    public jd b() {
        return this.c;
    }
}

