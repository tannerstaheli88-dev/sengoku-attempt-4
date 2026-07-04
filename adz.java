/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.UUID;

public record adz(List<UUID> b) implements zg<abu>
{
    public static final yx<vw, adz> a = zg.a(adz::a, adz::new);

    private adz(vw $$0) {
        this($$0.a(kg.g));
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b, kg.g);
    }

    @Override
    public zi<adz> a() {
        return agg.ae;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{adz.class, "profileIds", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{adz.class, "profileIds", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{adz.class, "profileIds", "b"}, this, $$0);
    }
}

