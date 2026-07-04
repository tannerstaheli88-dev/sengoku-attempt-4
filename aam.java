/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aam
extends Record
implements aaj {
    private final dyd c;
    private final int d;
    public static final yx<wk, aam> a = yx.a(dyd.d, aam::b, yv.g, aam::c, aam::new);
    public static final aaj.b<aam> b = aaj.a("debug/game_event_listeners");

    public aam(dyd $$0, int $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    public aaj.b<aam> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aam.class, "listenerPos;listenerRange", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aam.class, "listenerPos;listenerRange", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aam.class, "listenerPos;listenerRange", "c", "d"}, this, $$0);
    }

    public dyd b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }
}

