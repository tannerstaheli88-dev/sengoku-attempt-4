/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record aci(int b) implements zg<abu>
{
    public static final yx<vw, aci> a = zg.a(aci::a, aci::new);

    private aci(vw $$0) {
        this($$0.l());
    }

    @Override
    private void a(vw $$0) {
        $$0.c(this.b);
    }

    @Override
    public zi<aci> a() {
        return agg.n;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aci.class, "batchSize", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aci.class, "batchSize", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aci.class, "batchSize", "b"}, this, $$0);
    }
}

