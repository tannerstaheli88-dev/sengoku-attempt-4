/*
 * Decompiled with CFR 0.152.
 */
public class gtp
implements gtk {
    private final geb a;
    private boolean b;
    private boolean c = true;

    public gtp(geb $$0) {
        this.a = $$0;
    }

    @Override
    public void a() {
        dcw $$02 = this.a.dO();
        dtc $$1 = $$02.c(this.a.cK().c(0.0, -0.4f, 0.0).h(1.0E-6)).filter($$0 -> $$0.a(dga.nd)).findFirst().orElse(null);
        if ($$1 != null) {
            if (!this.b && !this.c && $$1.a(dga.nd) && !this.a.R_()) {
                boolean $$2 = $$1.c(dge.b);
                if ($$2) {
                    this.a.a(avp.db, 1.0f, 1.0f);
                } else {
                    this.a.a(avp.cZ, 1.0f, 1.0f);
                }
            }
            this.b = true;
        } else {
            this.b = false;
        }
        this.c = false;
    }
}

