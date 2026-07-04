/*
 * Decompiled with CFR 0.152.
 */
public class fwn
extends fxh {
    private final fyk a;
    private final fyk b;
    private final fyk c;

    public fwn(fyk $$0) {
        this.a = $$0.b("head");
        this.b = this.a.b("left_ear");
        this.c = this.a.b("right_ear");
    }

    public static fys a() {
        fys $$0 = new fys();
        fwo.a(fyo.a, $$0);
        return $$0;
    }

    @Override
    public void a(float $$0, float $$1, float $$2) {
        this.a.f = $$1 * ((float)Math.PI / 180);
        this.a.e = $$2 * ((float)Math.PI / 180);
        float $$3 = 1.2f;
        this.b.g = (float)(-(Math.cos($$0 * (float)Math.PI * 0.2f * 1.2f) + 2.5)) * 0.2f;
        this.c.g = (float)(Math.cos($$0 * (float)Math.PI * 0.2f) + 2.5) * 0.2f;
    }

    @Override
    public void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4) {
        this.a.a($$0, $$1, $$2, $$3, $$4);
    }
}

