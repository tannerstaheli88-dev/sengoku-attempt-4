/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record aaa(aqh b) implements zg<zz>
{
    public static final yx<vw, aaa> a = zg.a(aaa::a, aaa::new);

    private aaa(vw $$0) {
        this(new aqh($$0));
    }

    @Override
    private void a(vw $$0) {
        this.b.a($$0);
    }

    @Override
    public zi<aaa> a() {
        return zy.l;
    }

    @Override
    public void a(zz $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aaa.class, "information", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aaa.class, "information", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aaa.class, "information", "b"}, this, $$0);
    }
}

