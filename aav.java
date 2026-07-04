/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aav
extends Record
implements aaj {
    private final jd c;
    private final int d;
    public static final yx<vw, aav> a = aaj.a(aav::a, aav::new);
    public static final aaj.b<aav> b = aaj.a("debug/poi_ticket_count");

    private aav(vw $$0) {
        this($$0.e(), $$0.readInt());
    }

    public aav(jd $$0, int $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    private void a(vw $$0) {
        $$0.a(this.c);
        $$0.p(this.d);
    }

    public aaj.b<aav> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aav.class, "pos;freeTicketCount", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aav.class, "pos;freeTicketCount", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aav.class, "pos;freeTicketCount", "c", "d"}, this, $$0);
    }

    public jd b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }
}

