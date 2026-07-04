/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public final class aeh
extends Record
implements zg<abu> {
    private final String b;
    @Nullable
    private final String c;
    public static final yx<vw, aeh> a = zg.a(aeh::a, aeh::new);

    private aeh(vw $$0) {
        this($$0.p(), $$0.c(vw::p));
    }

    public aeh(String $$0, @Nullable String $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
        $$0.a(this.c, vw::a);
    }

    @Override
    public zi<aeh> a() {
        return agg.ce;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aeh.class, "owner;objectiveName", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aeh.class, "owner;objectiveName", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aeh.class, "owner;objectiveName", "b", "c"}, this, $$0);
    }

    public String b() {
        return this.b;
    }

    @Nullable
    public String e() {
        return this.c;
    }
}

