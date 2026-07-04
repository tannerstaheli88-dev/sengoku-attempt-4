/*
 * Decompiled with CFR 0.152.
 */
public class guc
implements gtk {
    public static final float a = 0.01f;
    public static final float b = 0.001f;
    public static final float c = 1.0E-4f;
    private static final int d = 0;
    private final geb e;
    private final gvf f;
    private int g = 0;

    public guc(geb $$0, gvf $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    @Override
    public void a() {
        --this.g;
        if (this.g <= 0 && this.e.bk()) {
            float $$0 = this.e.dO().z.i();
            if ($$0 < 1.0E-4f) {
                this.g = 0;
                this.f.a((gua)new gud.a(this.e, avp.C));
            } else if ($$0 < 0.001f) {
                this.g = 0;
                this.f.a((gua)new gud.a(this.e, avp.B));
            } else if ($$0 < 0.01f) {
                this.g = 0;
                this.f.a((gua)new gud.a(this.e, avp.A));
            }
        }
    }
}

