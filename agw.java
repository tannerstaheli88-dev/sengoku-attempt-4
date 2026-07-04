/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class agw
extends Record
implements zg<agi> {
    private final int b;
    private final int c;
    public static final yx<vw, agw> a = yx.a(yv.g, agw::b, yv.g, agw::e, agw::new);

    public agw(int $$0, int $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<agw> a() {
        return agg.br;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{agw.class, "containerId;buttonId", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{agw.class, "containerId;buttonId", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{agw.class, "containerId;buttonId", "b", "c"}, this, $$0);
    }

    public int b() {
        return this.b;
    }

    public int e() {
        return this.c;
    }
}

