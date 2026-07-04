/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record aha(bls b) implements zg<agi>
{
    public static final yx<vw, aha> a = zg.a(aha::a, aha::new);

    private aha(vw $$0) {
        this($$0.b(bls.class));
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
    }

    @Override
    public zi<aha> a() {
        return agg.bv;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aha.class, "sampleType", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aha.class, "sampleType", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aha.class, "sampleType", "b"}, this, $$0);
    }
}

