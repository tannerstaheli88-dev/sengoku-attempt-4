/*
 * Decompiled with CFR 0.152.
 */
public class fuu<T extends cgv>
extends fvt<T> {
    private static final float a = 2.0f;
    private static final float b = 2.5f;
    private static final float f = 0.45f;
    private static final float g = 29.35f;
    private static final String h = "saddle";
    private static final String i = "bridle";
    private static final String j = "reins";
    private final fyk k;
    private final fyk l;
    private final fyk[] m;
    private final fyk[] n;

    public fuu(fyk $$0) {
        this.k = $$0;
        fyk $$1 = $$0.b("body");
        this.l = $$1.b("head");
        this.m = new fyk[]{$$1.b(h), this.l.b(i)};
        this.n = new fyk[]{this.l.b(j)};
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyo $$2 = new fyo(0.05f);
        fyt $$3 = $$1.a("body", fyp.c().a(0, 25).a(-7.5f, -12.0f, -23.5f, 15.0f, 12.0f, 27.0f), fym.a(0.0f, 4.0f, 9.5f));
        $$3.a("hump", fyp.c().a(74, 0).a(-4.5f, -5.0f, -5.5f, 9.0f, 5.0f, 11.0f), fym.a(0.0f, -12.0f, -10.0f));
        $$3.a("tail", fyp.c().a(122, 0).a(-1.5f, 0.0f, 0.0f, 3.0f, 14.0f, 0.0f), fym.a(0.0f, -9.0f, 3.5f));
        fyt $$4 = $$3.a("head", fyp.c().a(60, 24).a(-3.5f, -7.0f, -15.0f, 7.0f, 8.0f, 19.0f).a(21, 0).a(-3.5f, -21.0f, -15.0f, 7.0f, 14.0f, 7.0f).a(50, 0).a(-2.5f, -21.0f, -21.0f, 5.0f, 5.0f, 6.0f), fym.a(0.0f, -3.0f, -19.5f));
        $$4.a("left_ear", fyp.c().a(45, 0).a(-0.5f, 0.5f, -1.0f, 3.0f, 1.0f, 2.0f), fym.a(2.5f, -21.0f, -9.5f));
        $$4.a("right_ear", fyp.c().a(67, 0).a(-2.5f, 0.5f, -1.0f, 3.0f, 1.0f, 2.0f), fym.a(-2.5f, -21.0f, -9.5f));
        $$1.a("left_hind_leg", fyp.c().a(58, 16).a(-2.5f, 2.0f, -2.5f, 5.0f, 21.0f, 5.0f), fym.a(4.9f, 1.0f, 9.5f));
        $$1.a("right_hind_leg", fyp.c().a(94, 16).a(-2.5f, 2.0f, -2.5f, 5.0f, 21.0f, 5.0f), fym.a(-4.9f, 1.0f, 9.5f));
        $$1.a("left_front_leg", fyp.c().a(0, 0).a(-2.5f, 2.0f, -2.5f, 5.0f, 21.0f, 5.0f), fym.a(4.9f, 1.0f, -10.5f));
        $$1.a("right_front_leg", fyp.c().a(0, 26).a(-2.5f, 2.0f, -2.5f, 5.0f, 21.0f, 5.0f), fym.a(-4.9f, 1.0f, -10.5f));
        $$3.a(h, fyp.c().a(74, 64).a(-4.5f, -17.0f, -15.5f, 9.0f, 5.0f, 11.0f, $$2).a(92, 114).a(-3.5f, -20.0f, -15.5f, 7.0f, 3.0f, 11.0f, $$2).a(0, 89).a(-7.5f, -12.0f, -23.5f, 15.0f, 12.0f, 27.0f, $$2), fym.a(0.0f, 0.0f, 0.0f));
        $$4.a(j, fyp.c().a(98, 42).a(3.51f, -18.0f, -17.0f, 0.0f, 7.0f, 15.0f).a(84, 57).a(-3.5f, -18.0f, -2.0f, 7.0f, 7.0f, 0.0f).a(98, 42).a(-3.51f, -18.0f, -17.0f, 0.0f, 7.0f, 15.0f), fym.a(0.0f, 0.0f, 0.0f));
        $$4.a(i, fyp.c().a(60, 87).a(-3.5f, -7.0f, -15.0f, 7.0f, 8.0f, 19.0f, $$2).a(21, 64).a(-3.5f, -21.0f, -15.0f, 7.0f, 14.0f, 7.0f, $$2).a(50, 64).a(-2.5f, -21.0f, -21.0f, 5.0f, 5.0f, 6.0f, $$2).a(74, 70).a(2.5f, -19.0f, -18.0f, 1.0f, 2.0f, 2.0f).a(74, 70).a().a(-3.5f, -19.0f, -18.0f, 1.0f, 2.0f, 2.0f), fym.a(0.0f, 0.0f, 0.0f));
        return fyq.a($$0, 128, 128);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.a().e().forEach(fyk::c);
        this.a($$0, $$4, $$5, $$3);
        this.a($$0);
        this.a(fhj.a, $$1, $$2, 2.0f, 2.5f);
        this.a(((cgv)$$0).ci, fhj.b, $$3, 1.0f);
        this.a(((cgv)$$0).cj, fhj.c, $$3, 1.0f);
        this.a(((cgv)$$0).ck, fhj.d, $$3, 1.0f);
        this.a(((cgv)$$0).cl, fhj.f, $$3, 1.0f);
        this.a(((cgv)$$0).cm, fhj.e, $$3, 1.0f);
    }

    @Override
    private void a(T $$0, float $$1, float $$2, float $$3) {
        $$1 = ayo.a($$1, -30.0f, 30.0f);
        $$2 = ayo.a($$2, -25.0f, 45.0f);
        if (((cgv)$$0).c() > 0) {
            float $$4 = $$3 - (float)((cgv)$$0).ai;
            float $$5 = 45.0f * ((float)((cgv)$$0).c() - $$4) / 55.0f;
            $$2 = ayo.a($$2 + $$5, -25.0f, 70.0f);
        }
        this.l.f = $$1 * ((float)Math.PI / 180);
        this.l.e = $$2 * ((float)Math.PI / 180);
    }

    private void a(T $$0) {
        boolean $$1 = ((chi)$$0).i();
        boolean $$2 = ((bsr)$$0).bT();
        for (fyk $$3 : this.m) {
            $$3.k = $$1;
        }
        for (fyk $$4 : this.n) {
            $$4.k = $$2 && $$1;
        }
    }

    @Override
    public void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4) {
        if (this.e) {
            $$0.a();
            $$0.b(0.45f, 0.45f, 0.45f);
            $$0.a(0.0f, 1.834375f, 0.0f);
            this.a().a($$0, $$1, $$2, $$3, $$4);
            $$0.b();
        } else {
            this.a().a($$0, $$1, $$2, $$3, $$4);
        }
    }

    @Override
    public fyk a() {
        return this.k;
    }
}

