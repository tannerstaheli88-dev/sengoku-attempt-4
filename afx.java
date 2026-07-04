/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class afx
extends Record
implements zg<abu> {
    private final float b;
    private final boolean c;
    public static final yx<vw, afx> a = zg.a(afx::a, afx::new);

    private afx(vw $$0) {
        this($$0.readFloat(), $$0.readBoolean());
    }

    public afx(float $$0, boolean $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public static afx a(brc $$0) {
        return new afx($$0.f(), $$0.l());
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
        $$0.a(this.c);
    }

    @Override
    public zi<afx> a() {
        return agg.cf;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{afx.class, "tickRate;isFrozen", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{afx.class, "tickRate;isFrozen", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{afx.class, "tickRate;isFrozen", "b", "c"}, this, $$0);
    }

    public float b() {
        return this.b;
    }

    public boolean e() {
        return this.c;
    }
}

