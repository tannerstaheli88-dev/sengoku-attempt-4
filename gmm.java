/*
 * Decompiled with CFR 0.152.
 */
public class gmm
extends glp<ckm, fxi<ckm>> {
    private static final akr a = akr.b("textures/entity/slime/slime.png");

    public gmm(gkj.a $$0) {
        super($$0, new fxi($$0.a(fyj.bt)), 0.25f);
        this.a(new gpa<ckm>(this, $$0.f()));
    }

    @Override
    public void a(ckm $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        this.e = 0.25f * (float)$$0.gl();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected void a(ckm $$0, fbi $$1, float $$2) {
        float $$3 = 0.999f;
        $$1.b(0.999f, 0.999f, 0.999f);
        $$1.a(0.0f, 0.001f, 0.0f);
        float $$4 = $$0.gl();
        float $$5 = ayo.i($$2, $$0.cc, $$0.cb) / ($$4 * 0.5f + 1.0f);
        float $$6 = 1.0f / ($$5 + 1.0f);
        $$1.b($$6 * $$4, 1.0f / $$6 * $$4, $$6 * $$4);
    }

    @Override
    public akr a(ckm $$0) {
        return a;
    }
}

