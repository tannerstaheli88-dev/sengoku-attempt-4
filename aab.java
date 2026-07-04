/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record aab(aaj b) implements zg<zz>
{
    private static final int c = Short.MAX_VALUE;
    public static final yx<vw, aab> a = aaj.a((akr $$0) -> aak.a($$0, Short.MAX_VALUE), ad.a(Lists.newArrayList((Object[])new aaj.c[]{new aaj.c<vw, aah>(aah.b, aah.a)}), (? super T $$0) -> {})).a(aab::new, aab::b);

    @Override
    public zi<aab> a() {
        return zy.m;
    }

    @Override
    public void a(zz $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aab.class, "payload", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aab.class, "payload", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aab.class, "payload", "b"}, this, $$0);
    }
}

