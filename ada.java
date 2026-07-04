/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record ada(dcd b) implements zg<abu>
{
    public static final yx<vw, ada> a = zg.a(ada::a, ada::new);

    private ada(vw $$0) {
        this($$0.f());
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
    }

    @Override
    public zi<ada> a() {
        return agg.F;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ada.class, "pos", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ada.class, "pos", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ada.class, "pos", "b"}, this, $$0);
    }
}

