/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class cfi
extends Record {
    private final akr m;
    public static final yx<wk, jm<cfi>> a = yv.b(lu.l);
    public static final akq<cfi> b = cfi.a("tabby");
    public static final akq<cfi> c = cfi.a("black");
    public static final akq<cfi> d = cfi.a("red");
    public static final akq<cfi> e = cfi.a("siamese");
    public static final akq<cfi> f = cfi.a("british_shorthair");
    public static final akq<cfi> g = cfi.a("calico");
    public static final akq<cfi> h = cfi.a("persian");
    public static final akq<cfi> i = cfi.a("ragdoll");
    public static final akq<cfi> j = cfi.a("white");
    public static final akq<cfi> k = cfi.a("jellie");
    public static final akq<cfi> l = cfi.a("all_black");

    public cfi(akr $$0) {
        this.m = $$0;
    }

    private static akq<cfi> a(String $$0) {
        return akq.a(lu.l, akr.b($$0));
    }

    public static cfi a(jz<cfi> $$0) {
        cfi.a($$0, b, "textures/entity/cat/tabby.png");
        cfi.a($$0, c, "textures/entity/cat/black.png");
        cfi.a($$0, d, "textures/entity/cat/red.png");
        cfi.a($$0, e, "textures/entity/cat/siamese.png");
        cfi.a($$0, f, "textures/entity/cat/british_shorthair.png");
        cfi.a($$0, g, "textures/entity/cat/calico.png");
        cfi.a($$0, h, "textures/entity/cat/persian.png");
        cfi.a($$0, i, "textures/entity/cat/ragdoll.png");
        cfi.a($$0, j, "textures/entity/cat/white.png");
        cfi.a($$0, k, "textures/entity/cat/jellie.png");
        return cfi.a($$0, l, "textures/entity/cat/all_black.png");
    }

    private static cfi a(jz<cfi> $$0, akq<cfi> $$1, String $$2) {
        return jz.a($$0, $$1, new cfi(akr.b($$2)));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cfi.class, "texture", "m"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cfi.class, "texture", "m"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cfi.class, "texture", "m"}, this, $$0);
    }

    public akr a() {
        return this.m;
    }
}

