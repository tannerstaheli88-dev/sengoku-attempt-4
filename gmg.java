/*
 * Decompiled with CFR 0.152.
 */
public class gmg
extends glp<cfz, fwy<cfz>> {
    private static final akr a = akr.b("textures/entity/fish/salmon.png");

    public gmg(gkj.a $$0) {
        super($$0, new fwy($$0.a(fyj.bh)), 0.4f);
    }

    @Override
    public akr a(cfz $$0) {
        return a;
    }

    @Override
    protected void a(cfz $$0, fbi $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        float $$6 = 1.0f;
        float $$7 = 1.0f;
        if (!$$0.bf()) {
            $$6 = 1.3f;
            $$7 = 1.7f;
        }
        float $$8 = $$6 * 4.3f * ayo.a($$7 * 0.6f * $$2);
        $$1.a(a.d.rotationDegrees($$8));
        $$1.a(0.0f, 0.0f, -0.4f);
        if (!$$0.bf()) {
            $$1.a(0.2f, 0.1f, 0.0f);
            $$1.a(a.f.rotationDegrees(90.0f));
        }
    }
}

