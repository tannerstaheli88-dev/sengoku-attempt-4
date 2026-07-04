/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class add
extends Record
implements zg<abu> {
    private final int b;
    private final float c;
    public static final yx<vw, add> a = zg.a(add::a, add::new);

    public add(btn $$0) {
        this($$0.an(), $$0.eE());
    }

    private add(vw $$0) {
        this($$0.l(), $$0.readFloat());
    }

    public add(int $$0, float $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    private void a(vw $$0) {
        $$0.c(this.b);
        $$0.a(this.c);
    }

    @Override
    public zi<add> a() {
        return agg.I;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{add.class, "id;yaw", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{add.class, "id;yaw", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{add.class, "id;yaw", "b", "c"}, this, $$0);
    }

    public int b() {
        return this.b;
    }

    public float e() {
        return this.c;
    }
}

