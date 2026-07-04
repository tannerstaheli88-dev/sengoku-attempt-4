/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class acv
extends Record
implements zg<abu> {
    private final long[] b;
    private final bls c;
    public static final yx<vw, acv> a = zg.a(acv::a, acv::new);

    private acv(vw $$0) {
        this($$0.d(), $$0.b(bls.class));
    }

    public acv(long[] $$0, bls $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
        $$0.a(this.c);
    }

    @Override
    public zi<acv> a() {
        return agg.A;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{acv.class, "sample;debugSampleType", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{acv.class, "sample;debugSampleType", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{acv.class, "sample;debugSampleType", "b", "c"}, this, $$0);
    }

    public long[] b() {
        return this.b;
    }

    public bls e() {
        return this.c;
    }
}

