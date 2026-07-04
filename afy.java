/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record afy(int b) implements zg<abu>
{
    public static final yx<vw, afy> a = zg.a(afy::a, afy::new);

    private afy(vw $$0) {
        this($$0.l());
    }

    public static afy a(brc $$0) {
        return new afy($$0.k());
    }

    @Override
    private void a(vw $$0) {
        $$0.c(this.b);
    }

    @Override
    public zi<afy> a() {
        return agg.cg;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{afy.class, "tickSteps", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{afy.class, "tickSteps", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{afy.class, "tickSteps", "b"}, this, $$0);
    }
}

