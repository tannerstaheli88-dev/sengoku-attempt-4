/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;

public final class aez
extends Record
implements zg<abu> {
    private final int c;
    private final List<aka.c<?>> d;
    public static final yx<wk, aez> a = zg.a(aez::b, aez::new);
    public static final int b = 255;

    private aez(wk $$0) {
        this($$0.l(), aez.a($$0));
    }

    public aez(int $$0, List<aka.c<?>> $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    private static void a(List<aka.c<?>> $$0, wk $$1) {
        for (aka.c<?> $$2 : $$0) {
            $$2.a($$1);
        }
        $$1.k(255);
    }

    private static List<aka.c<?>> a(wk $$0) {
        short $$2;
        ArrayList $$1 = new ArrayList();
        while (($$2 = $$0.readUnsignedByte()) != 255) {
            $$1.add(aka.c.a($$0, $$2));
        }
        return $$1;
    }

    private void b(wk $$0) {
        $$0.c(this.c);
        aez.a(this.d, $$0);
    }

    @Override
    public zi<aez> a() {
        return agg.aC;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aez.class, "id;packedItems", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aez.class, "id;packedItems", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aez.class, "id;packedItems", "c", "d"}, this, $$0);
    }

    public int b() {
        return this.c;
    }

    public List<aka.c<?>> e() {
        return this.d;
    }
}

