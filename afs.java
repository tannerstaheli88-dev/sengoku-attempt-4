/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record afs(wz b, boolean c) implements zg<abu>
{
    private final boolean c;
    public static final yx<wk, afs> a = yx.a(xb.d, afs::b, yv.b, afs::e, afs::new);

    @Override
    public zi<afs> a() {
        return agg.aV;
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
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{afs.class, "content;overlay", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{afs.class, "content;overlay", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{afs.class, "content;overlay", "b", "c"}, this, $$0);
    }

    public boolean e() {
        return this.c;
    }
}

