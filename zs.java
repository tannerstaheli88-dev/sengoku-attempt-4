/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.UUID;

public record zs(Optional<UUID> b) implements zg<zm>
{
    public static final yx<vw, zs> a = zg.a(zs::a, zs::new);

    private zs(vw $$0) {
        this($$0.b(kg.g));
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b, kg.g);
    }

    @Override
    public zi<zs> a() {
        return zy.f;
    }

    @Override
    public void a(zm $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{zs.class, "id", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{zs.class, "id", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{zs.class, "id", "b"}, this, $$0);
    }
}

