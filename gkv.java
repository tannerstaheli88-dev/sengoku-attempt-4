/*
 * Decompiled with CFR 0.152.
 */
public class gkv
extends gmr<bte> {
    private static final akr a = akr.b("textures/entity/squid/glow_squid.png");

    public gkv(gkj.a $$0, fxm<bte> $$1) {
        super($$0, $$1);
    }

    @Override
    public akr a(bte $$0) {
        return a;
    }

    @Override
    protected int a(bte $$0, jd $$1) {
        int $$2 = (int)ayo.b(0.0f, 15.0f, 1.0f - (float)$$0.x() / 10.0f);
        if ($$2 == 15) {
            return 15;
        }
        return Math.max($$2, super.a($$0, $$1));
    }
}

