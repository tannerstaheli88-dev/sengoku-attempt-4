/*
 * Decompiled with CFR 0.152.
 */
public class fur
extends fxf<cjn> {
    private final fyk a;

    public fur(fyk $$0) {
        super($$0);
        this.a = $$0.b("head").b("mushrooms");
    }

    public static fyq c() {
        fys $$0 = fvx.a(fyo.a, 0.0f);
        fyt $$1 = $$0.a();
        fxf.a($$1);
        fyt $$2 = $$1.a("head").a("mushrooms", fyp.c(), fym.a);
        $$2.a("red_mushroom_1", fyp.c().a(50, 16).a(-3.0f, -3.0f, 0.0f, 6.0f, 4.0f, 0.0f), fym.a(3.0f, -8.0f, 3.0f, 0.0f, 0.7853982f, 0.0f));
        $$2.a("red_mushroom_2", fyp.c().a(50, 16).a(-3.0f, -3.0f, 0.0f, 6.0f, 4.0f, 0.0f), fym.a(3.0f, -8.0f, 3.0f, 0.0f, 2.3561945f, 0.0f));
        $$2.a("brown_mushroom_1", fyp.c().a(50, 22).a(-3.0f, -3.0f, 0.0f, 6.0f, 4.0f, 0.0f), fym.a(-3.0f, -8.0f, -3.0f, 0.0f, 0.7853982f, 0.0f));
        $$2.a("brown_mushroom_2", fyp.c().a(50, 22).a(-3.0f, -3.0f, 0.0f, 6.0f, 4.0f, 0.0f), fym.a(-3.0f, -8.0f, -3.0f, 0.0f, 2.3561945f, 0.0f));
        $$2.a("brown_mushroom_3", fyp.c().a(50, 28).a(-3.0f, -4.0f, 0.0f, 6.0f, 4.0f, 0.0f), fym.a(-2.0f, -1.0f, 4.0f, -1.5707964f, 0.0f, 0.7853982f));
        $$2.a("brown_mushroom_4", fyp.c().a(50, 28).a(-3.0f, -4.0f, 0.0f, 6.0f, 4.0f, 0.0f), fym.a(-2.0f, -1.0f, 4.0f, -1.5707964f, 0.0f, 2.3561945f));
        return fyq.a($$0, 64, 32);
    }

    @Override
    public void a(cjn $$0, float $$1, float $$2, float $$3) {
        this.a.k = !$$0.go();
        super.a($$0, $$1, $$2, $$3);
    }
}

