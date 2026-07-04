/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record ago(String b) implements zg<agi>
{
    public static final yx<vw, ago> a = zg.a(ago::a, ago::new);

    private ago(vw $$0) {
        this($$0.p());
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
    }

    @Override
    public zi<ago> a() {
        return agg.bj;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ago.class, "command", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ago.class, "command", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ago.class, "command", "b"}, this, $$0);
    }
}

