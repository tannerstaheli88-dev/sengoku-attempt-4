/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public final class ag
extends Record {
    private final akr c;
    private final af d;
    public static final yx<wk, ag> a = yx.a(akr.b, ag::a, af.b, ag::b, ag::new);
    public static final yx<wk, List<ag>> b = a.a(yv.a());

    public ag(akr $$0, af $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof ag)) return false;
        ag $$1 = (ag)$$0;
        if (!this.c.equals($$1.c)) return false;
        return true;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override
    public String toString() {
        return this.c.toString();
    }

    public akr a() {
        return this.c;
    }

    public af b() {
        return this.d;
    }
}

