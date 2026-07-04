/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class acs
extends Record
implements zg<abu> {
    private final cul b;
    private final int c;
    public static final yx<wk, acs> a = yx.a(yv.a(lu.K), acs::b, yv.g, acs::e, acs::new);

    public acs(cul $$0, int $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<acs> a() {
        return agg.x;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{acs.class, "item;duration", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{acs.class, "item;duration", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{acs.class, "item;duration", "b", "c"}, this, $$0);
    }

    public cul b() {
        return this.b;
    }

    public int e() {
        return this.c;
    }
}

