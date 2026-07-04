/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record dwe(aqu a, duz b, enu c, aqx d, bpj<aqe.a<Runnable>> e) {
    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dwe.class, "level;generator;structureManager;lightEngine;mainThreadMailBox", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dwe.class, "level;generator;structureManager;lightEngine;mainThreadMailBox", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dwe.class, "level;generator;structureManager;lightEngine;mainThreadMailBox", "a", "b", "c", "d", "e"}, this, $$0);
    }
}

