/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aan
extends Record
implements aaj {
    private final jd c;
    private final int d;
    private final String e;
    private final int f;
    public static final yx<vw, aan> a = aaj.a(aan::a, aan::new);
    public static final aaj.b<aan> b = aaj.a("debug/game_test_add_marker");

    private aan(vw $$0) {
        this($$0.e(), $$0.readInt(), $$0.p(), $$0.readInt());
    }

    public aan(jd $$0, int $$1, String $$2, int $$3) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
    }

    private void a(vw $$0) {
        $$0.a(this.c);
        $$0.p(this.d);
        $$0.a(this.e);
        $$0.p(this.f);
    }

    public aaj.b<aan> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aan.class, "pos;color;text;durationMs", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aan.class, "pos;color;text;durationMs", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aan.class, "pos;color;text;durationMs", "c", "d", "e", "f"}, this, $$0);
    }

    public jd b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public String d() {
        return this.e;
    }

    public int e() {
        return this.f;
    }
}

