/*
 * Decompiled with CFR 0.152.
 */
public class fxp
extends fwg {
    public static final akr a = akr.b("textures/entity/trident.png");
    private final fyk b;

    public fxp(fyk $$0) {
        super(gfh::c);
        this.b = $$0;
    }

    public static fyq a() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyt $$2 = $$1.a("pole", fyp.c().a(0, 6).a(-0.5f, 2.0f, -0.5f, 1.0f, 25.0f, 1.0f), fym.a);
        $$2.a("base", fyp.c().a(4, 0).a(-1.5f, 0.0f, -0.5f, 3.0f, 2.0f, 1.0f), fym.a);
        $$2.a("left_spike", fyp.c().a(4, 3).a(-2.5f, -3.0f, -0.5f, 1.0f, 4.0f, 1.0f), fym.a);
        $$2.a("middle_spike", fyp.c().a(0, 0).a(-0.5f, -4.0f, -0.5f, 1.0f, 4.0f, 1.0f), fym.a);
        $$2.a("right_spike", fyp.c().a(4, 3).a().a(1.5f, -3.0f, -0.5f, 1.0f, 4.0f, 1.0f), fym.a);
        return fyq.a($$0, 32, 32);
    }

    @Override
    public void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4) {
        this.b.a($$0, $$1, $$2, $$3, $$4);
    }
}

