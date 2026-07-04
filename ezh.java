/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record ezh(exc b, exc c, exc d) {
    public static final ezh a = new ezh(exc.b, new exc(0.0, 0.0, -1.0), new exc(0.0, 1.0, 0.0));

    public exc a() {
        return this.c.c(this.d);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ezh.class, "position;forward;up", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ezh.class, "position;forward;up", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ezh.class, "position;forward;up", "b", "c", "d"}, this, $$0);
    }
}

