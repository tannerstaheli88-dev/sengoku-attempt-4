/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class cfp
extends Record {
    private final akr e;
    public static final yx<wk, jm<cfp>> a = yv.b(lu.F);
    public static final akq<cfp> b = cfp.a("temperate");
    public static final akq<cfp> c = cfp.a("warm");
    public static final akq<cfp> d = cfp.a("cold");

    public cfp(akr $$0) {
        this.e = $$0;
    }

    private static akq<cfp> a(String $$0) {
        return akq.a(lu.F, akr.b($$0));
    }

    public static cfp a(jz<cfp> $$0) {
        cfp.a($$0, b, "textures/entity/frog/temperate_frog.png");
        cfp.a($$0, c, "textures/entity/frog/warm_frog.png");
        return cfp.a($$0, d, "textures/entity/frog/cold_frog.png");
    }

    private static cfp a(jz<cfp> $$0, akq<cfp> $$1, String $$2) {
        return jz.a($$0, $$1, new cfp(akr.b($$2)));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cfp.class, "texture", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cfp.class, "texture", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cfp.class, "texture", "e"}, this, $$0);
    }

    public akr a() {
        return this.e;
    }
}

