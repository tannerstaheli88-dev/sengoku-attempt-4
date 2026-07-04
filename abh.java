/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashSet;
import java.util.Set;

public record abh(Set<akr> b) implements zg<abc>
{
    public static final yx<vw, abh> a = zg.a(abh::a, abh::new);

    private abh(vw $$0) {
        this((Set)((Object)$$0.a(HashSet::new, vw::q)));
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b, vw::a);
    }

    @Override
    public zi<abh> a() {
        return abi.c;
    }

    @Override
    public void a(abc $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{abh.class, "features", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{abh.class, "features", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{abh.class, "features", "b"}, this, $$0);
    }
}

