/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

public record xk(UUID a, cmz b) {
    private final UUID a;
    private final cmz b;

    public static xk a(cmz $$0) {
        return new xk(UUID.randomUUID(), $$0);
    }

    public xt.c a(UUID $$0) {
        return new xt($$0, this.a).a(azc.a(this.b.b(), "SHA256withRSA"));
    }

    public xq a() {
        return new xq(this.a, this.b.c());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{xk.class, "sessionId;keyPair", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{xk.class, "sessionId;keyPair", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{xk.class, "sessionId;keyPair", "a", "b"}, this, $$0);
    }

    public UUID b() {
        return this.a;
    }

    public cmz c() {
        return this.b;
    }
}

