/*
 * Decompiled with CFR 0.152.
 */
public class fui
extends fue<cgn> {
    private static final float a = 16.02f;
    private static final float b = 25.0f;
    private static final float f = 22.5f;
    private static final float g = 16.5f;
    private static final float h = 2.5f;
    private static final String i = "head_cube";
    private static final String j = "right_ear_cube";
    private static final String k = "left_ear_cube";
    private final fyk l;
    private final fyk m;
    private final fyk n;
    private final fyk o;
    private final fyk p;
    private final fyk q;
    private final fyk r;

    public fui(fyk $$0) {
        super(0.6f, 16.02f);
        this.l = $$0;
        this.m = $$0.b("body");
        this.n = $$0.b("right_hind_leg");
        this.o = $$0.b("left_hind_leg");
        this.q = this.m.b("head");
        this.r = this.m.b("tail");
        this.p = $$0.b("cube");
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyt $$2 = $$1.a("body", fyp.c().a(0, 20).a(-4.0f, -7.0f, -10.0f, 8.0f, 8.0f, 12.0f, new fyo(0.3f)).a(0, 40).a(-4.0f, -7.0f, -10.0f, 8.0f, 8.0f, 12.0f, new fyo(0.0f)), fym.a(0.0f, 21.0f, 4.0f));
        $$2.a("tail", fyp.c().a(44, 53).a(-0.5f, -0.0865f, 0.0933f, 1.0f, 6.0f, 1.0f, new fyo(0.0f)), fym.a(0.0f, -3.0f, 1.0f, 0.5061f, 0.0f, 0.0f));
        fyt $$3 = $$2.a("head", fyp.c(), fym.a(0.0f, -2.0f, -11.0f));
        $$3.a(i, fyp.c().a(43, 15).a(-1.5f, -1.0f, -1.0f, 3.0f, 5.0f, 2.0f, new fyo(0.0f)), fym.a(0.0f, 0.0f, 0.0f, -0.3927f, 0.0f, 0.0f));
        fyt $$4 = $$3.a("right_ear", fyp.c(), fym.a(-1.0f, -1.0f, 0.0f));
        $$4.a(j, fyp.c().a(43, 10).a(-2.0f, -3.0f, 0.0f, 2.0f, 5.0f, 0.0f, new fyo(0.0f)), fym.a(-0.5f, 0.0f, -0.6f, 0.1886f, -0.3864f, -0.0718f));
        fyt $$5 = $$3.a("left_ear", fyp.c(), fym.a(1.0f, -2.0f, 0.0f));
        $$5.a(k, fyp.c().a(47, 10).a(0.0f, -3.0f, 0.0f, 2.0f, 5.0f, 0.0f, new fyo(0.0f)), fym.a(0.5f, 1.0f, -0.6f, 0.1886f, 0.3864f, 0.0718f));
        $$1.a("right_hind_leg", fyp.c().a(51, 31).a(-1.0f, 0.0f, -1.0f, 2.0f, 3.0f, 2.0f, new fyo(0.0f)), fym.a(-2.0f, 21.0f, 4.0f));
        $$1.a("left_hind_leg", fyp.c().a(42, 31).a(-1.0f, 0.0f, -1.0f, 2.0f, 3.0f, 2.0f, new fyo(0.0f)), fym.a(2.0f, 21.0f, 4.0f));
        $$1.a("right_front_leg", fyp.c().a(51, 43).a(-1.0f, 0.0f, -1.0f, 2.0f, 3.0f, 2.0f, new fyo(0.0f)), fym.a(-2.0f, 21.0f, -4.0f));
        $$1.a("left_front_leg", fyp.c().a(42, 43).a(-1.0f, 0.0f, -1.0f, 2.0f, 3.0f, 2.0f, new fyo(0.0f)), fym.a(2.0f, 21.0f, -4.0f));
        $$1.a("cube", fyp.c().a(0, 0).a(-5.0f, -10.0f, -6.0f, 10.0f, 10.0f, 10.0f, new fyo(0.0f)), fym.a(0.0f, 24.0f, 0.0f));
        return fyq.a($$0, 64, 64);
    }

    @Override
    public fyk a() {
        return this.l;
    }

    @Override
    public void a(cgn $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.a().e().forEach(fyk::c);
        if ($$0.x()) {
            this.m.l = true;
            this.o.k = false;
            this.n.k = false;
            this.r.k = false;
            this.p.k = true;
        } else {
            this.m.l = false;
            this.o.k = true;
            this.n.k = true;
            this.r.k = true;
            this.p.k = false;
            this.q.e = ayo.a($$5, -22.5f, 25.0f) * ((float)Math.PI / 180);
            this.q.f = ayo.a($$4, -32.5f, 32.5f) * ((float)Math.PI / 180);
        }
        this.a(fhg.b, $$1, $$2, 16.5f, 2.5f);
        this.a($$0.cg, fhg.d, $$3, 1.0f);
        this.a($$0.ch, fhg.a, $$3, 1.0f);
        this.a($$0.ci, fhg.c, $$3, 1.0f);
    }
}

