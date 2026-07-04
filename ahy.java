/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class ahy
extends Record
implements zg<agi> {
    private final short b;
    private final cuq c;
    public static final yx<wk, ahy> a = yx.a(yv.d, ahy::b, cuq.a(cuq.h), ahy::e, ahy::new);

    public ahy(int $$0, cuq $$1) {
        this((short)$$0, $$1);
    }

    public ahy(short $$0, cuq $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<ahy> a() {
        return agg.bW;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ahy.class, "slotNum;itemStack", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ahy.class, "slotNum;itemStack", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ahy.class, "slotNum;itemStack", "b", "c"}, this, $$0);
    }

    public short b() {
        return this.b;
    }

    public cuq e() {
        return this.c;
    }
}

