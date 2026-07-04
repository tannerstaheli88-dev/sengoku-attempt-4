/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aaz
extends Record
implements aaj {
    private final jd c;
    private final float d;
    private final float e;
    private final float f;
    private final float g;
    private final float h;
    public static final yx<vw, aaz> a = aaj.a(aaz::a, aaz::new);
    public static final aaj.b<aaz> b = aaj.a("debug/worldgen_attempt");

    private aaz(vw $$0) {
        this($$0.e(), $$0.readFloat(), $$0.readFloat(), $$0.readFloat(), $$0.readFloat(), $$0.readFloat());
    }

    public aaz(jd $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
        this.h = $$5;
    }

    private void a(vw $$0) {
        $$0.a(this.c);
        $$0.a(this.d);
        $$0.a(this.e);
        $$0.a(this.f);
        $$0.a(this.g);
        $$0.a(this.h);
    }

    public aaj.b<aaz> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aaz.class, "pos;scale;red;green;blue;alpha", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aaz.class, "pos;scale;red;green;blue;alpha", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aaz.class, "pos;scale;red;green;blue;alpha", "c", "d", "e", "f", "g", "h"}, this, $$0);
    }

    public jd b() {
        return this.c;
    }

    public float c() {
        return this.d;
    }

    public float d() {
        return this.e;
    }

    public float e() {
        return this.f;
    }

    public float f() {
        return this.g;
    }

    public float g() {
        return this.h;
    }
}

