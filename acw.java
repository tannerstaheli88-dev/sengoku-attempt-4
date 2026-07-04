/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record acw(xl.a b) implements zg<abu>
{
    public static final yx<vw, acw> a = zg.a(acw::a, acw::new);

    private acw(vw $$0) {
        this(xl.a.a($$0));
    }

    @Override
    private void a(vw $$0) {
        xl.a.a($$0, this.b);
    }

    @Override
    public zi<acw> a() {
        return agg.B;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{acw.class, "messageSignature", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{acw.class, "messageSignature", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{acw.class, "messageSignature", "b"}, this, $$0);
    }
}

