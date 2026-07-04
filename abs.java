/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public final class abs
extends Record
implements zg<abr> {
    private final akr b;
    @Nullable
    private final byte[] c;
    public static final yx<vw, abs> a = zg.a(abs::a, abs::new);

    private abs(vw $$0) {
        this($$0.q(), $$0.c(zv.b));
    }

    public abs(akr $$0, @Nullable byte[] $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
        $$0.a(this.c, zv.b);
    }

    @Override
    public zi<abs> a() {
        return abq.b;
    }

    @Override
    public void a(abr $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{abs.class, "key;payload", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{abs.class, "key;payload", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{abs.class, "key;payload", "b", "c"}, this, $$0);
    }

    public akr b() {
        return this.b;
    }

    @Nullable
    public byte[] e() {
        return this.c;
    }
}

