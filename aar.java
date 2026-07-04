/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aar
extends Record
implements aaj {
    private final long c;
    private final jd d;
    public static final yx<vw, aar> a = aaj.a(aar::a, aar::new);
    public static final aaj.b<aar> b = aaj.a("debug/neighbors_update");

    private aar(vw $$0) {
        this($$0.m(), $$0.e());
    }

    public aar(long $$0, jd $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    private void a(vw $$0) {
        $$0.a(this.c);
        $$0.a(this.d);
    }

    public aaj.b<aar> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aar.class, "time;pos", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aar.class, "time;pos", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aar.class, "time;pos", "c", "d"}, this, $$0);
    }

    public long b() {
        return this.c;
    }

    public jd c() {
        return this.d;
    }
}

