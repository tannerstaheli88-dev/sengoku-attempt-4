/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record abp(akr b) implements zg<abo>
{
    public static final yx<vw, abp> a = zg.a(abp::a, abp::new);

    private abp(vw $$0) {
        this($$0.q());
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
    }

    @Override
    public zi<abp> a() {
        return abq.a;
    }

    @Override
    public void a(abo $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{abp.class, "key", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{abp.class, "key", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{abp.class, "key", "b"}, this, $$0);
    }
}

