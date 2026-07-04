/*
 * Decompiled with CFR 0.152.
 */
public class gjx
extends glp<cjp, fve<cjp>> {
    private static final akr a = akr.b("textures/entity/creeper/creeper.png");

    public gjx(gkj.a $$0) {
        super($$0, new fve($$0.a(fyj.I)), 0.5f);
        this.a(new gny(this, $$0.f()));
    }

    @Override
    protected void a(cjp $$0, fbi $$1, float $$2) {
        float $$3 = $$0.H($$2);
        float $$4 = 1.0f + ayo.a($$3 * 100.0f) * $$3 * 0.01f;
        $$3 = ayo.a($$3, 0.0f, 1.0f);
        $$3 *= $$3;
        $$3 *= $$3;
        float $$5 = (1.0f + $$3 * 0.4f) * $$4;
        float $$6 = (1.0f + $$3 * 0.1f) / $$4;
        $$1.b($$5, $$6, $$5);
    }

    @Override
    protected float a(cjp $$0, float $$1) {
        float $$2 = $$0.H($$1);
        if ((int)($$2 * 10.0f) % 2 == 0) {
            return 0.0f;
        }
        return ayo.a($$2, 0.5f, 1.0f);
    }

    @Override
    public akr a(cjp $$0) {
        return a;
    }

    @Override
    protected /* synthetic */ float b(btn btn2, float f2) {
        return this.a((cjp)btn2, f2);
    }
}

