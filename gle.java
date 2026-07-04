/*
 * Decompiled with CFR 0.152.
 */
public class gle
extends glp<cfq, fvz<cfq>> {
    private static final akr a = akr.b("textures/entity/iron_golem/iron_golem.png");

    public gle(gkj.a $$0) {
        super($$0, new fvz($$0.a(fyj.aw)), 0.7f);
        this.a(new gom(this));
        this.a(new gon(this, $$0.c()));
    }

    @Override
    public akr a(cfq $$0) {
        return a;
    }

    @Override
    protected void a(cfq $$0, fbi $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        if ((double)$$0.aU.a() < 0.01) {
            return;
        }
        float $$6 = 13.0f;
        float $$7 = $$0.aU.c($$4) + 6.0f;
        float $$8 = (Math.abs($$7 % 13.0f - 6.5f) - 3.25f) / 3.25f;
        $$1.a(a.f.rotationDegrees(6.5f * $$8));
    }
}

