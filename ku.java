/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record ku(aqu a, jd b, dtc c, dra d) {
    private final aqu a;
    private final jd b;
    private final dtc c;
    private final dra d;

    public exc a() {
        return this.b.b();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ku.class, "level;pos;state;blockEntity", "a", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ku.class, "level;pos;state;blockEntity", "a", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ku.class, "level;pos;state;blockEntity", "a", "b", "c", "d"}, this, $$0);
    }

    public aqu b() {
        return this.a;
    }

    public jd c() {
        return this.b;
    }

    public dtc d() {
        return this.c;
    }

    public dra e() {
        return this.d;
    }
}

