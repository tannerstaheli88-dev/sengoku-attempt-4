/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aal
extends Record
implements aaj {
    private final akq<dxz> c;
    private final exc d;
    public static final yx<vw, aal> a = aaj.a(aal::a, aal::new);
    public static final aaj.b<aal> b = aaj.a("debug/game_event");

    private aal(vw $$0) {
        this($$0.a(lu.G), $$0.k());
    }

    public aal(akq<dxz> $$0, exc $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    private void a(vw $$0) {
        $$0.b(this.c);
        $$0.a(this.d);
    }

    public aaj.b<aal> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aal.class, "gameEventType;pos", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aal.class, "gameEventType;pos", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aal.class, "gameEventType;pos", "c", "d"}, this, $$0);
    }

    public akq<dxz> b() {
        return this.c;
    }

    public exc c() {
        return this.d;
    }
}

