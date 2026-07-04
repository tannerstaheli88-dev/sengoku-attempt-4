/*
 * Decompiled with CFR 0.152.
 */
public class gjv
extends glp<cfk, fva<cfk>> {
    private static final akr a = akr.b("textures/entity/fish/cod.png");

    public gjv(gkj.a $$0) {
        super($$0, new fva($$0.a(fyj.B)), 0.3f);
    }

    @Override
    public akr a(cfk $$0) {
        return a;
    }

    @Override
    protected void a(cfk $$0, fbi $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        float $$6 = 4.3f * ayo.a(0.6f * $$2);
        $$1.a(a.d.rotationDegrees($$6));
        if (!$$0.bf()) {
            $$1.a(0.1f, 0.1f, -0.1f);
            $$1.a(a.f.rotationDegrees(90.0f));
        }
    }
}

