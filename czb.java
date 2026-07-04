/*
 * Decompiled with CFR 0.152.
 */
public final class czb<T extends cyz<?>>
extends Record {
    private final akr b;
    private final T c;
    public static final yx<wk, czb<?>> a = yx.a(akr.b, czb::a, cyz.i, czb::b, czb::new);

    public czb(akr $$0, T $$1) {
        this.b = $$0;
        this.c = $$1;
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
        if (!($$0 instanceof czb)) return false;
        czb $$1 = (czb)$$0;
        if (!this.b.equals($$1.b)) return false;
        return true;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return this.b.toString();
    }

    public akr a() {
        return this.b;
    }

    public T b() {
        return this.c;
    }
}

