/*
 * Decompiled with CFR 0.152.
 */
public class gnk
extends glp<ciu, fya<ciu>> {
    private static final akr a = akr.b("textures/entity/wither/wither_invulnerable.png");
    private static final akr i = akr.b("textures/entity/wither/wither.png");

    public gnk(gkj.a $$0) {
        super($$0, new fya($$0.a(fyj.bW)), 1.0f);
        this.a(new gpj(this, $$0.f()));
    }

    @Override
    protected int a(ciu $$0, jd $$1) {
        return 15;
    }

    @Override
    public akr a(ciu $$0) {
        int $$1 = $$0.x();
        if ($$1 <= 0 || $$1 <= 80 && $$1 / 5 % 2 == 1) {
            return i;
        }
        return a;
    }

    @Override
    protected void a(ciu $$0, fbi $$1, float $$2) {
        float $$3 = 2.0f;
        int $$4 = $$0.x();
        if ($$4 > 0) {
            $$3 -= ((float)$$4 - $$2) / 220.0f * 0.5f;
        }
        $$1.b($$3, $$3, $$3);
    }
}

