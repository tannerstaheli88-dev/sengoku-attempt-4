/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class aaw
extends Record
implements aaj {
    private final List<jd> c;
    public static final yx<vw, aaw> a = aaj.a(aaw::a, aaw::new);
    public static final aaj.b<aaw> b = aaj.a("debug/raids");

    private aaw(vw $$0) {
        this($$0.a(jd.b));
    }

    public aaw(List<jd> $$0) {
        this.c = $$0;
    }

    private void a(vw $$0) {
        $$0.a(this.c, jd.b);
    }

    public aaj.b<aaw> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aaw.class, "raidCenters", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aaw.class, "raidCenters", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aaw.class, "raidCenters", "c"}, this, $$0);
    }

    public List<jd> b() {
        return this.c;
    }
}

