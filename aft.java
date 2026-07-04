/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aft
extends Record
implements zg<abu> {
    private final wz b;
    private final wz c;
    public static final yx<wk, aft> a = yx.a(xb.d, aft::b, xb.d, aft::e, aft::new);

    public aft(wz $$0, wz $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<aft> a() {
        return agg.aW;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aft.class, "header;footer", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aft.class, "header;footer", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aft.class, "header;footer", "b", "c"}, this, $$0);
    }

    public wz b() {
        return this.b;
    }

    public wz e() {
        return this.c;
    }
}

