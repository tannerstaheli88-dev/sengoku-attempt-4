/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record xj(xl a, boolean b) {
    private final xl a;
    private final boolean b;

    public xj a() {
        return this.b ? new xj(this.a, false) : this;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{xj.class, "signature;pending", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{xj.class, "signature;pending", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{xj.class, "signature;pending", "a", "b"}, this, $$0);
    }

    public xl b() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }
}

