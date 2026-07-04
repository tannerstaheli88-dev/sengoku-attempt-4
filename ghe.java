/*
 * Decompiled with CFR 0.152.
 */
public class ghe
implements ggz<dqn> {
    private static final float a = 0.375f;
    private final glh b;

    public ghe(gha.a $$0) {
        this.b = $$0.d();
    }

    @Override
    public void a(dqn $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        ji $$6 = $$0.n().c(dgm.f);
        jv<cuq> $$7 = $$0.b();
        int $$8 = (int)$$0.aD_().a();
        for (int $$9 = 0; $$9 < $$7.size(); ++$$9) {
            cuq $$10 = $$7.get($$9);
            if ($$10 == cuq.l) continue;
            $$2.a();
            $$2.a(0.5f, 0.44921875f, 0.5f);
            ji $$11 = ji.b(($$9 + $$6.e()) % 4);
            float $$12 = -$$11.p();
            $$2.a(a.d.rotationDegrees($$12));
            $$2.a(a.b.rotationDegrees(90.0f));
            $$2.a(-0.3125f, -0.3125f, 0.0f);
            $$2.b(0.375f, 0.375f, 0.375f);
            this.b.a($$10, cun.i, $$4, $$5, $$2, $$3, $$0.i(), $$8 + $$9);
            $$2.b();
        }
    }
}

