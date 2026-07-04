/*
 * Decompiled with CFR 0.152.
 */
public interface dbz
extends dcc {
    public float a(ji var1, boolean var2);

    public eot y_();

    public int a(jd var1, dch var2);

    default public int a(ddf $$0, jd $$1) {
        return this.y_().a($$0).b($$1);
    }

    default public int b(jd $$0, int $$1) {
        return this.y_().a($$0, $$1);
    }

    default public boolean h(jd $$0) {
        return this.a(ddf.a, $$0) >= this.Q();
    }
}

