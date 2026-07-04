/*
 * Decompiled with CFR 0.152.
 */
public class gnh
extends glp<cmb, fxw<cmb>> {
    private static final akr a = akr.b("textures/entity/warden/warden.png");
    private static final akr i = akr.b("textures/entity/warden/warden_bioluminescent_layer.png");
    private static final akr j = akr.b("textures/entity/warden/warden_heart.png");
    private static final akr k = akr.b("textures/entity/warden/warden_pulsating_spots_1.png");
    private static final akr l = akr.b("textures/entity/warden/warden_pulsating_spots_2.png");

    public gnh(gkj.a $$02) {
        super($$02, new fxw($$02.a(fyj.bS)), 0.9f);
        this.a(new gph<cmb, fxw>(this, i, ($$0, $$1, $$2) -> 1.0f, fxw::e));
        this.a(new gph<cmb, fxw>(this, k, ($$0, $$1, $$2) -> Math.max(0.0f, ayo.b($$2 * 0.045f) * 0.25f), fxw::f));
        this.a(new gph<cmb, fxw>(this, l, ($$0, $$1, $$2) -> Math.max(0.0f, ayo.b($$2 * 0.045f + (float)Math.PI) * 0.25f), fxw::f));
        this.a(new gph<cmb, fxw>(this, a, ($$0, $$1, $$2) -> $$0.H($$1), fxw::c));
        this.a(new gph<cmb, fxw>(this, j, ($$0, $$1, $$2) -> $$0.I($$1), fxw::d));
    }

    @Override
    public akr a(cmb $$0) {
        return a;
    }
}

