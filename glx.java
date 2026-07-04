/*
 * Decompiled with CFR 0.152.
 */
public class glx
extends glp<ckf, fwl<ckf>> {
    private static final akr a = akr.b("textures/entity/phantom.png");

    public glx(gkj.a $$0) {
        super($$0, new fwl($$0.a(fyj.aI)), 0.75f);
        this.a(new got<ckf>(this));
    }

    @Override
    public akr a(ckf $$0) {
        return a;
    }

    @Override
    protected void a(ckf $$0, fbi $$1, float $$2) {
        int $$3 = $$0.s();
        float $$4 = 1.0f + 0.15f * (float)$$3;
        $$1.b($$4, $$4, $$4);
        $$1.a(0.0f, 1.3125f, 0.1875f);
    }

    @Override
    protected void a(ckf $$0, fbi $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        $$1.a(a.b.rotationDegrees($$0.dG()));
    }
}

