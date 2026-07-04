/*
 * Decompiled with CFR 0.152.
 */
public class ghk
implements ggz<drk> {
    private final fus a;

    public ghk(gha.a $$0) {
        this.a = new fus($$0.a(fyj.r));
    }

    @Override
    public void a(drk $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        dtc $$6 = $$0.n();
        if (!$$6.c(dkj.d).booleanValue()) {
            return;
        }
        $$2.a();
        $$2.a(0.5f, 1.0625f, 0.5f);
        float $$7 = $$6.c(dkj.b).h().p();
        $$2.a(a.d.rotationDegrees(-$$7));
        $$2.a(a.f.rotationDegrees(67.5f));
        $$2.a(0.0f, -0.125f, 0.0f);
        this.a.a(0.0f, 0.1f, 0.9f, 1.2f);
        fbm $$8 = ghi.a.a($$3, gfh::c);
        this.a.b($$2, $$8, $$4, $$5, -1);
        $$2.b();
    }
}

