/*
 * Decompiled with CFR 0.152.
 */
public class gmr<T extends cgd>
extends glp<T, fxm<T>> {
    private static final akr a = akr.b("textures/entity/squid/squid.png");

    public gmr(gkj.a $$0, fxm<T> $$1) {
        super($$0, $$1, 0.7f);
    }

    @Override
    public akr a(T $$0) {
        return a;
    }

    @Override
    protected void a(T $$0, fbi $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$6 = ayo.i($$4, ((cgd)$$0).c, ((cgd)$$0).b);
        float $$7 = ayo.i($$4, ((cgd)$$0).e, ((cgd)$$0).d);
        $$1.a(0.0f, 0.5f, 0.0f);
        $$1.a(a.d.rotationDegrees(180.0f - $$3));
        $$1.a(a.b.rotationDegrees($$6));
        $$1.a(a.d.rotationDegrees($$7));
        $$1.a(0.0f, -1.2f, 0.0f);
    }

    @Override
    protected float a(T $$0, float $$1) {
        return ayo.i($$1, ((cgd)$$0).cf, ((cgd)$$0).ce);
    }
}

