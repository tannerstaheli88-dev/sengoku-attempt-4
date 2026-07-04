/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record flf(gfh a, gfh b, gfh c) {
    public static flf a(akr $$0) {
        return new flf(gfh.u($$0), gfh.y($$0), gfh.w($$0));
    }

    public static flf b(akr $$0) {
        return new flf(gfh.t($$0), gfh.x($$0), gfh.v($$0));
    }

    public gfh a(fhx.a $$0) {
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case fhx.a.a -> this.a;
            case fhx.a.b -> this.b;
            case fhx.a.c -> this.c;
        };
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{flf.class, "normal;seeThrough;polygonOffset", "a", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{flf.class, "normal;seeThrough;polygonOffset", "a", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{flf.class, "normal;seeThrough;polygonOffset", "a", "b", "c"}, this, $$0);
    }
}

