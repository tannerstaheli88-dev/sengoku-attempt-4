/*
 * Decompiled with CFR 0.152.
 */
public class gea
extends gdz {
    private final fgs i;

    public gea(fgs $$0) {
        this.i = $$0;
    }

    private static float a(boolean $$0, boolean $$1) {
        if ($$0 == $$1) {
            return 0.0f;
        }
        return $$0 ? 1.0f : -1.0f;
    }

    @Override
    public void a(boolean $$0, float $$1) {
        this.c = this.i.w.e();
        this.d = this.i.y.e();
        this.e = this.i.x.e();
        this.f = this.i.z.e();
        this.b = gea.a(this.c, this.d);
        this.a = gea.a(this.e, this.f);
        this.g = this.i.A.e();
        this.h = this.i.B.e();
        if ($$0) {
            this.a *= $$1;
            this.b *= $$1;
        }
    }
}

