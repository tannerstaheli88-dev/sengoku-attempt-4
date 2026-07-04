/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record ajj(long b) implements zg<aji>
{
    public static final yx<vw, ajj> a = zg.a(ajj::a, ajj::new);

    private ajj(vw $$0) {
        this($$0.readLong());
    }

    @Override
    private void a(vw $$0) {
        $$0.b(this.b);
    }

    @Override
    public zi<ajj> a() {
        return ajk.a;
    }

    @Override
    public void a(aji $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ajj.class, "time", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ajj.class, "time", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ajj.class, "time", "b"}, this, $$0);
    }
}

