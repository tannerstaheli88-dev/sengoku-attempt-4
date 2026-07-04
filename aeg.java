/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public final class aeg
extends Record
implements zg<abu> {
    private final int b;
    private final jm<brx> c;
    public static final yx<wk, aeg> a = yx.a(yv.g, aeg::b, brx.b, aeg::e, aeg::new);

    public aeg(int $$0, jm<brx> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<aeg> a() {
        return agg.ak;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Nullable
    public bsr a(dcw $$0) {
        return $$0.a(this.b);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aeg.class, "entityId;effect", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aeg.class, "entityId;effect", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aeg.class, "entityId;effect", "b", "c"}, this, $$0);
    }

    public int b() {
        return this.b;
    }

    public jm<brx> e() {
        return this.c;
    }
}

