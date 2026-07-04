/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record ady(int b, wz c) implements zg<abu>
{
    private final wz c;
    public static final yx<wk, ady> a = yx.a(yv.g, ady::b, xb.d, ady::e, ady::new);

    @Override
    public zi<ady> a() {
        return agg.ad;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public boolean c() {
        return true;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ady.class, "playerId;message", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ady.class, "playerId;message", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ady.class, "playerId;message", "b", "c"}, this, $$0);
    }

    public wz e() {
        return this.c;
    }
}

