/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public final class ahu
extends Record
implements zg<agi> {
    private final Optional<jm<brx>> b;
    private final Optional<jm<brx>> c;
    public static final yx<wk, ahu> a = yx.a(brx.b.a(yv::a), ahu::b, brx.b.a(yv::a), ahu::e, ahu::new);

    public ahu(Optional<jm<brx>> $$0, Optional<jm<brx>> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<ahu> a() {
        return agg.bS;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ahu.class, "primary;secondary", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ahu.class, "primary;secondary", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ahu.class, "primary;secondary", "b", "c"}, this, $$0);
    }

    public Optional<jm<brx>> b() {
        return this.b;
    }

    public Optional<jm<brx>> e() {
        return this.c;
    }
}

