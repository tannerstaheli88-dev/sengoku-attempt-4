/*
 * Decompiled with CFR 0.152.
 */
public class fvn<T extends cgy>
extends fvt<T> {
    private static final float a = 1.5f;
    private static final float b = 1.0f;
    private static final float f = 2.5f;
    private final fyk g;
    private final fyk h;
    private final fyk i;
    private final fyk j;
    private final fyk k;
    private final fyk l;
    private final fyk m;
    private final fyk n;
    private final fyk o;
    private final fyk p;

    public fvn(fyk $$0) {
        this.g = $$0.b("root");
        this.h = this.g.b("body");
        this.i = this.h.b("head");
        this.j = this.i.b("eyes");
        this.k = this.h.b("tongue");
        this.l = this.h.b("left_arm");
        this.m = this.h.b("right_arm");
        this.n = this.g.b("left_leg");
        this.o = this.g.b("right_leg");
        this.p = this.h.b("croaking_body");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyt $$2 = $$1.a("root", fyp.c(), fym.a(0.0f, 24.0f, 0.0f));
        fyt $$3 = $$2.a("body", fyp.c().a(3, 1).a(-3.5f, -2.0f, -8.0f, 7.0f, 3.0f, 9.0f).a(23, 22).a(-3.5f, -1.0f, -8.0f, 7.0f, 0.0f, 9.0f), fym.a(0.0f, -2.0f, 4.0f));
        fyt $$4 = $$3.a("head", fyp.c().a(23, 13).a(-3.5f, -1.0f, -7.0f, 7.0f, 0.0f, 9.0f).a(0, 13).a(-3.5f, -2.0f, -7.0f, 7.0f, 3.0f, 9.0f), fym.a(0.0f, -2.0f, -1.0f));
        fyt $$5 = $$4.a("eyes", fyp.c(), fym.a(-0.5f, 0.0f, 2.0f));
        $$5.a("right_eye", fyp.c().a(0, 0).a(-1.5f, -1.0f, -1.5f, 3.0f, 2.0f, 3.0f), fym.a(-1.5f, -3.0f, -6.5f));
        $$5.a("left_eye", fyp.c().a(0, 5).a(-1.5f, -1.0f, -1.5f, 3.0f, 2.0f, 3.0f), fym.a(2.5f, -3.0f, -6.5f));
        $$3.a("croaking_body", fyp.c().a(26, 5).a(-3.5f, -0.1f, -2.9f, 7.0f, 2.0f, 3.0f, new fyo(-0.1f)), fym.a(0.0f, -1.0f, -5.0f));
        fyt $$6 = $$3.a("tongue", fyp.c().a(17, 13).a(-2.0f, 0.0f, -7.1f, 4.0f, 0.0f, 7.0f), fym.a(0.0f, -1.01f, 1.0f));
        fyt $$7 = $$3.a("left_arm", fyp.c().a(0, 32).a(-1.0f, 0.0f, -1.0f, 2.0f, 3.0f, 3.0f), fym.a(4.0f, -1.0f, -6.5f));
        $$7.a("left_hand", fyp.c().a(18, 40).a(-4.0f, 0.01f, -4.0f, 8.0f, 0.0f, 8.0f), fym.a(0.0f, 3.0f, -1.0f));
        fyt $$8 = $$3.a("right_arm", fyp.c().a(0, 38).a(-1.0f, 0.0f, -1.0f, 2.0f, 3.0f, 3.0f), fym.a(-4.0f, -1.0f, -6.5f));
        $$8.a("right_hand", fyp.c().a(2, 40).a(-4.0f, 0.01f, -5.0f, 8.0f, 0.0f, 8.0f), fym.a(0.0f, 3.0f, 0.0f));
        fyt $$9 = $$2.a("left_leg", fyp.c().a(14, 25).a(-1.0f, 0.0f, -2.0f, 3.0f, 3.0f, 4.0f), fym.a(3.5f, -3.0f, 4.0f));
        $$9.a("left_foot", fyp.c().a(2, 32).a(-4.0f, 0.01f, -4.0f, 8.0f, 0.0f, 8.0f), fym.a(2.0f, 3.0f, 0.0f));
        fyt $$10 = $$2.a("right_leg", fyp.c().a(0, 25).a(-2.0f, 0.0f, -2.0f, 3.0f, 3.0f, 4.0f), fym.a(-3.5f, -3.0f, 4.0f));
        $$10.a("right_foot", fyp.c().a(18, 32).a(-4.0f, 0.01f, -4.0f, 8.0f, 0.0f, 8.0f), fym.a(-2.0f, 3.0f, 0.0f));
        return fyq.a($$0, 48, 48);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.a().e().forEach(fyk::c);
        this.a(((cgy)$$0).cg, fhk.c, $$3);
        this.a(((cgy)$$0).ch, fhk.a, $$3);
        this.a(((cgy)$$0).ci, fhk.d, $$3);
        if (((bsr)$$0).bi()) {
            this.a(fhk.e, $$1, $$2, 1.0f, 2.5f);
        } else {
            this.a(fhk.b, $$1, $$2, 1.5f, 2.5f);
        }
        this.a(((cgy)$$0).cj, fhk.f, $$3);
        this.p.k = ((cgy)$$0).ch.c();
    }

    @Override
    public fyk a() {
        return this.g;
    }
}

