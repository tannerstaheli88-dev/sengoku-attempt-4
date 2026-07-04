/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record bsu(float a, float b, float c, bst d, boolean e) {
    private bsu(float $$0, float $$1, boolean $$2) {
        this($$0, $$1, bsu.c($$1), bst.a($$0, $$1), $$2);
    }

    private static float c(float $$0) {
        return $$0 * 0.85f;
    }

    public ewx a(exc $$0) {
        return this.a($$0.c, $$0.d, $$0.e);
    }

    public ewx a(double $$0, double $$1, double $$2) {
        float $$3 = this.a / 2.0f;
        float $$4 = this.b;
        return new ewx($$0 - (double)$$3, $$1, $$2 - (double)$$3, $$0 + (double)$$3, $$1 + (double)$$4, $$2 + (double)$$3);
    }

    public bsu a(float $$0) {
        return this.a($$0, $$0);
    }

    public bsu a(float $$0, float $$1) {
        if (this.e || $$0 == 1.0f && $$1 == 1.0f) {
            return this;
        }
        return new bsu(this.a * $$0, this.b * $$1, this.c * $$1, this.d.a($$0, $$1, $$0), false);
    }

    public static bsu b(float $$0, float $$1) {
        return new bsu($$0, $$1, false);
    }

    public static bsu c(float $$0, float $$1) {
        return new bsu($$0, $$1, true);
    }

    public bsu b(float $$0) {
        return new bsu(this.a, this.b, $$0, this.d, this.e);
    }

    public bsu a(bst.a $$0) {
        return new bsu(this.a, this.b, this.c, $$0.a(this.a, this.b), this.e);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bsu.class, "width;height;eyeHeight;attachments;fixed", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bsu.class, "width;height;eyeHeight;attachments;fixed", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bsu.class, "width;height;eyeHeight;attachments;fixed", "a", "b", "c", "d", "e"}, this, $$0);
    }
}

