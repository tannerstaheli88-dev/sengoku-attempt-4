/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record acx(wz b, wv.a c) implements zg<abu>
{
    private final wv.a c;
    public static final yx<wk, acx> a = yx.a(xb.d, acx::b, wv.a.a, acx::e, acx::new);

    @Override
    public zi<acx> a() {
        return agg.C;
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
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{acx.class, "message;chatType", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{acx.class, "message;chatType", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{acx.class, "message;chatType", "b", "c"}, this, $$0);
    }

    public wv.a e() {
        return this.c;
    }
}

