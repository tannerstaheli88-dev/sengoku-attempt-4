/*
 * Decompiled with CFR 0.152.
 */
public record ajw<T>(int a, ajx<T> b) {
    @Override
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 == null || this.getClass() != $$0.getClass()) {
            return false;
        }
        ajw $$1 = (ajw)$$0;
        return this.a == $$1.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        return "<entity data: " + this.a + ">";
    }
}

