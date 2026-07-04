/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record agr(xq.a b) implements zg<agi>
{
    public static final yx<vw, agr> a = zg.a(agr::a, agr::new);

    private agr(vw $$0) {
        this(xq.a.a($$0));
    }

    @Override
    private void a(vw $$0) {
        xq.a.a($$0, this.b);
    }

    @Override
    public zi<agr> a() {
        return agg.bm;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{agr.class, "chatSession", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{agr.class, "chatSession", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{agr.class, "chatSession", "b"}, this, $$0);
    }
}

