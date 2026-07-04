/*
 * Decompiled with CFR 0.152.
 */
public final class fyi {
    private final akr a;
    private final String b;

    public fyi(akr $$0, String $$1) {
        this.a = $$0;
        this.b = $$1;
    }

    public akr a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 instanceof fyi) {
            fyi $$1 = (fyi)$$0;
            return this.a.equals($$1.a) && this.b.equals($$1.b);
        }
        return false;
    }

    public int hashCode() {
        int $$0 = this.a.hashCode();
        $$0 = 31 * $$0 + this.b.hashCode();
        return $$0;
    }

    public String toString() {
        return String.valueOf(this.a) + "#" + this.b;
    }
}

