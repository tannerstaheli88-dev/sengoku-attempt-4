/*
 * Decompiled with CFR 0.152.
 */
public class gng
extends glp<cmq, fxv<cmq>> {
    private static final akr a = akr.b("textures/entity/wandering_trader.png");

    public gng(gkj.a $$0) {
        super($$0, new fxv($$0.a(fyj.bT)), 0.5f);
        this.a(new goa<cmq, fxv<cmq>>(this, $$0.f(), $$0.d()));
        this.a(new gnz<cmq, fxv<cmq>>(this, $$0.d()));
    }

    @Override
    public akr a(cmq $$0) {
        return a;
    }

    @Override
    protected void a(cmq $$0, fbi $$1, float $$2) {
        float $$3 = 0.9375f;
        $$1.b(0.9375f, 0.9375f, 0.9375f);
    }
}

