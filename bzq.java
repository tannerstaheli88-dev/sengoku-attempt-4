/*
 * Decompiled with CFR 0.152.
 */
public class bzq
extends bzo {
    private final int h;
    private static final int i = 10;
    private static final int j = 20;

    public bzq(btp $$0, int $$1) {
        super($$0);
        this.h = $$1;
    }

    @Override
    public void a() {
        if (this.d > 0) {
            --this.d;
            this.i().ifPresent($$0 -> {
                this.a.ba = this.a(this.a.ba, $$0.floatValue() + 20.0f, this.b);
            });
            this.h().ifPresent($$0 -> this.a.u(this.a(this.a.dG(), $$0.floatValue() + 10.0f, this.c)));
        } else {
            if (this.a.N().l()) {
                this.a.u(this.a(this.a.dG(), 0.0f, 5.0f));
            }
            this.a.ba = this.a(this.a.ba, this.a.aY, this.b);
        }
        float $$02 = ayo.g(this.a.ba - this.a.aY);
        if ($$02 < (float)(-this.h)) {
            this.a.aY -= 4.0f;
        } else if ($$02 > (float)this.h) {
            this.a.aY += 4.0f;
        }
    }
}

