/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record agn(int b) implements zg<agi>
{
    public static final yx<vw, agn> a = zg.a(agn::a, agn::new);

    private agn(vw $$0) {
        this($$0.l());
    }

    @Override
    private void a(vw $$0) {
        $$0.c(this.b);
    }

    @Override
    public zi<agn> a() {
        return agg.bi;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{agn.class, "offset", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{agn.class, "offset", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{agn.class, "offset", "b"}, this, $$0);
    }
}

