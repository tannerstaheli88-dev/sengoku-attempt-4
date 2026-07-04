/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record fmr(int a, int b) {
    public static fmr a(fmp $$0, int $$1, int $$2) {
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case fmp.a -> new fmr($$1, $$2);
            case fmp.b -> new fmr($$2, $$1);
        };
    }

    public fmr a(fmq $$0) {
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case fmq.b -> new fmr(this.a, this.b + 1);
            case fmq.a -> new fmr(this.a, this.b - 1);
            case fmq.c -> new fmr(this.a - 1, this.b);
            case fmq.d -> new fmr(this.a + 1, this.b);
        };
    }

    public int a(fmp $$0) {
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case fmp.a -> this.a;
            case fmp.b -> this.b;
        };
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{fmr.class, "x;y", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{fmr.class, "x;y", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{fmr.class, "x;y", "a", "b"}, this, $$0);
    }
}

