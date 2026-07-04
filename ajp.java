/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record ajp(ajq b) implements zg<ajo>
{
    public static final yx<vw, ajp> a = zg.a(ajp::a, ajp::new);

    private ajp(vw $$0) {
        this($$0.a(ajq.a));
    }

    @Override
    private void a(vw $$0) {
        $$0.a(ajq.a, this.b);
    }

    @Override
    public zi<ajp> a() {
        return ajt.a;
    }

    @Override
    public void a(ajo $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ajp.class, "status", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ajp.class, "status", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ajp.class, "status", "b"}, this, $$0);
    }
}

