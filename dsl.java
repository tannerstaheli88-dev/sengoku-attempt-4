/*
 * Decompiled with CFR 0.152.
 */
public class dsl {
    public static final float a = 10.0f;
    private float b;
    private float c;

    dsl() {
    }

    public float a() {
        return this.b;
    }

    public float b() {
        return this.c;
    }

    void c() {
        this.c = this.b;
        this.b = ayo.g(this.b + 10.0f);
    }
}

