/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class agz
extends Record
implements zg<agi> {
    private final int b;
    private final int c;
    private final boolean d;
    public static final yx<vw, agz> a = zg.a(agz::a, agz::new);

    private agz(vw $$0) {
        this($$0.l(), $$0.l(), $$0.readBoolean());
    }

    public agz(int $$0, int $$1, boolean $$2) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
    }

    @Override
    private void a(vw $$0) {
        $$0.c(this.b);
        $$0.c(this.c);
        $$0.a(this.d);
    }

    @Override
    public zi<agz> a() {
        return agg.bu;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{agz.class, "slotId;containerId;newState", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{agz.class, "slotId;containerId;newState", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{agz.class, "slotId;containerId;newState", "b", "c", "d"}, this, $$0);
    }

    public int b() {
        return this.b;
    }

    public int e() {
        return this.c;
    }

    public boolean f() {
        return this.d;
    }
}

