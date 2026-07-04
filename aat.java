/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aat
extends Record
implements aaj {
    private final jd c;
    private final String d;
    private final int e;
    public static final yx<vw, aat> a = aaj.a(aat::a, aat::new);
    public static final aaj.b<aat> b = aaj.a("debug/poi_added");

    private aat(vw $$0) {
        this($$0.e(), $$0.p(), $$0.readInt());
    }

    public aat(jd $$0, String $$1, int $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    private void a(vw $$0) {
        $$0.a(this.c);
        $$0.a(this.d);
        $$0.p(this.e);
    }

    public aaj.b<aat> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aat.class, "pos;poiType;freeTicketCount", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aat.class, "pos;poiType;freeTicketCount", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aat.class, "pos;poiType;freeTicketCount", "c", "d", "e"}, this, $$0);
    }

    public jd b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }
}

