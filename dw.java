/*
 * Decompiled with CFR 0.152.
 */
public interface dw<T>
extends ct {
    @Override
    default public boolean a(cuq $$0) {
        T $$1 = $$0.a(this.a());
        return $$1 != null && this.a($$0, $$1);
    }

    public kp<T> a();

    public boolean a(cuq var1, T var2);
}

