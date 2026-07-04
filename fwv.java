/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;

public class fwv<T extends cfy>
extends fvk<T> {
    private static final float a = 50.0f;
    private static final float b = -40.0f;
    private static final String f = "left_haunch";
    private static final String g = "right_haunch";
    private final fyk h;
    private final fyk i;
    private final fyk j;
    private final fyk k;
    private final fyk l;
    private final fyk m;
    private final fyk n;
    private final fyk o;
    private final fyk p;
    private final fyk q;
    private final fyk r;
    private final fyk s;
    private float t;
    private static final float u = 0.6f;

    public fwv(fyk $$0) {
        this.h = $$0.b("left_hind_foot");
        this.i = $$0.b("right_hind_foot");
        this.j = $$0.b(f);
        this.k = $$0.b(g);
        this.l = $$0.b("body");
        this.m = $$0.b("left_front_leg");
        this.n = $$0.b("right_front_leg");
        this.o = $$0.b("head");
        this.p = $$0.b("right_ear");
        this.q = $$0.b("left_ear");
        this.r = $$0.b("tail");
        this.s = $$0.b("nose");
    }

    public static fyq a() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("left_hind_foot", fyp.c().a(26, 24).a(-1.0f, 5.5f, -3.7f, 2.0f, 1.0f, 7.0f), fym.a(3.0f, 17.5f, 3.7f));
        $$1.a("right_hind_foot", fyp.c().a(8, 24).a(-1.0f, 5.5f, -3.7f, 2.0f, 1.0f, 7.0f), fym.a(-3.0f, 17.5f, 3.7f));
        $$1.a(f, fyp.c().a(30, 15).a(-1.0f, 0.0f, 0.0f, 2.0f, 4.0f, 5.0f), fym.a(3.0f, 17.5f, 3.7f, -0.34906584f, 0.0f, 0.0f));
        $$1.a(g, fyp.c().a(16, 15).a(-1.0f, 0.0f, 0.0f, 2.0f, 4.0f, 5.0f), fym.a(-3.0f, 17.5f, 3.7f, -0.34906584f, 0.0f, 0.0f));
        $$1.a("body", fyp.c().a(0, 0).a(-3.0f, -2.0f, -10.0f, 6.0f, 5.0f, 10.0f), fym.a(0.0f, 19.0f, 8.0f, -0.34906584f, 0.0f, 0.0f));
        $$1.a("left_front_leg", fyp.c().a(8, 15).a(-1.0f, 0.0f, -1.0f, 2.0f, 7.0f, 2.0f), fym.a(3.0f, 17.0f, -1.0f, -0.17453292f, 0.0f, 0.0f));
        $$1.a("right_front_leg", fyp.c().a(0, 15).a(-1.0f, 0.0f, -1.0f, 2.0f, 7.0f, 2.0f), fym.a(-3.0f, 17.0f, -1.0f, -0.17453292f, 0.0f, 0.0f));
        $$1.a("head", fyp.c().a(32, 0).a(-2.5f, -4.0f, -5.0f, 5.0f, 4.0f, 5.0f), fym.a(0.0f, 16.0f, -1.0f));
        $$1.a("right_ear", fyp.c().a(52, 0).a(-2.5f, -9.0f, -1.0f, 2.0f, 5.0f, 1.0f), fym.a(0.0f, 16.0f, -1.0f, 0.0f, -0.2617994f, 0.0f));
        $$1.a("left_ear", fyp.c().a(58, 0).a(0.5f, -9.0f, -1.0f, 2.0f, 5.0f, 1.0f), fym.a(0.0f, 16.0f, -1.0f, 0.0f, 0.2617994f, 0.0f));
        $$1.a("tail", fyp.c().a(52, 6).a(-1.5f, -1.5f, 0.0f, 3.0f, 3.0f, 2.0f), fym.a(0.0f, 20.0f, 7.0f, -0.3490659f, 0.0f, 0.0f));
        $$1.a("nose", fyp.c().a(32, 9).a(-0.5f, -2.5f, -5.5f, 1.0f, 1.0f, 1.0f), fym.a(0.0f, 16.0f, -1.0f));
        return fyq.a($$0, 64, 32);
    }

    @Override
    public void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4) {
        if (this.e) {
            float $$52 = 1.5f;
            $$0.a();
            $$0.b(0.56666666f, 0.56666666f, 0.56666666f);
            $$0.a(0.0f, 1.375f, 0.125f);
            ImmutableList.of((Object)this.o, (Object)this.q, (Object)this.p, (Object)this.s).forEach($$5 -> $$5.a($$0, $$1, $$2, $$3, $$4));
            $$0.b();
            $$0.a();
            $$0.b(0.4f, 0.4f, 0.4f);
            $$0.a(0.0f, 2.25f, 0.0f);
            ImmutableList.of((Object)this.h, (Object)this.i, (Object)this.j, (Object)this.k, (Object)this.l, (Object)this.m, (Object)this.n, (Object)this.r).forEach($$5 -> $$5.a($$0, $$1, $$2, $$3, $$4));
            $$0.b();
        } else {
            $$0.a();
            $$0.b(0.6f, 0.6f, 0.6f);
            $$0.a(0.0f, 1.0f, 0.0f);
            ImmutableList.of((Object)this.h, (Object)this.i, (Object)this.j, (Object)this.k, (Object)this.l, (Object)this.m, (Object)this.n, (Object)this.o, (Object)this.p, (Object)this.q, (Object)this.r, (Object)this.s, (Object[])new fyk[0]).forEach($$5 -> $$5.a($$0, $$1, $$2, $$3, $$4));
            $$0.b();
        }
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$6 = $$3 - (float)((cfy)$$0).ai;
        this.s.e = $$5 * ((float)Math.PI / 180);
        this.o.e = $$5 * ((float)Math.PI / 180);
        this.p.e = $$5 * ((float)Math.PI / 180);
        this.q.e = $$5 * ((float)Math.PI / 180);
        this.s.f = $$4 * ((float)Math.PI / 180);
        this.o.f = $$4 * ((float)Math.PI / 180);
        this.p.f = this.s.f - 0.2617994f;
        this.q.f = this.s.f + 0.2617994f;
        this.t = ayo.a(((cfy)$$0).H($$6) * (float)Math.PI);
        this.j.e = (this.t * 50.0f - 21.0f) * ((float)Math.PI / 180);
        this.k.e = (this.t * 50.0f - 21.0f) * ((float)Math.PI / 180);
        this.h.e = this.t * 50.0f * ((float)Math.PI / 180);
        this.i.e = this.t * 50.0f * ((float)Math.PI / 180);
        this.m.e = (this.t * -40.0f - 11.0f) * ((float)Math.PI / 180);
        this.n.e = (this.t * -40.0f - 11.0f) * ((float)Math.PI / 180);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        this.t = ayo.a(((cfy)$$0).H($$3) * (float)Math.PI);
    }
}

