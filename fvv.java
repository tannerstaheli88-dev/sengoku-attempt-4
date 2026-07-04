/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;

public class fvv<T extends chi>
extends fuf<T> {
    private static final float g = 2.1816616f;
    private static final float h = 1.0471976f;
    private static final float i = 0.7853982f;
    private static final float j = 0.5235988f;
    private static final float k = 0.2617994f;
    protected static final String a = "head_parts";
    private static final String l = "left_hind_baby_leg";
    private static final String m = "right_hind_baby_leg";
    private static final String n = "left_front_baby_leg";
    private static final String o = "right_front_baby_leg";
    private static final String p = "saddle";
    private static final String q = "left_saddle_mouth";
    private static final String r = "left_saddle_line";
    private static final String s = "right_saddle_mouth";
    private static final String t = "right_saddle_line";
    private static final String u = "head_saddle";
    private static final String w = "mouth_saddle_wrap";
    protected final fyk b;
    protected final fyk f;
    private final fyk x;
    private final fyk y;
    private final fyk z;
    private final fyk A;
    private final fyk B;
    private final fyk C;
    private final fyk D;
    private final fyk E;
    private final fyk F;
    private final fyk[] G;
    private final fyk[] H;

    public fvv(fyk $$0) {
        super(true, 16.2f, 1.36f, 2.7272f, 2.0f, 20.0f);
        this.b = $$0.b("body");
        this.f = $$0.b(a);
        this.x = $$0.b("right_hind_leg");
        this.y = $$0.b("left_hind_leg");
        this.z = $$0.b("right_front_leg");
        this.A = $$0.b("left_front_leg");
        this.B = $$0.b(m);
        this.C = $$0.b(l);
        this.D = $$0.b(o);
        this.E = $$0.b(n);
        this.F = this.b.b("tail");
        fyk $$1 = this.b.b(p);
        fyk $$2 = this.f.b(q);
        fyk $$3 = this.f.b(s);
        fyk $$4 = this.f.b(r);
        fyk $$5 = this.f.b(t);
        fyk $$6 = this.f.b(u);
        fyk $$7 = this.f.b(w);
        this.G = new fyk[]{$$1, $$2, $$3, $$6, $$7};
        this.H = new fyk[]{$$4, $$5};
    }

    public static fys a(fyo $$0) {
        fys $$1 = new fys();
        fyt $$2 = $$1.a();
        fyt $$3 = $$2.a("body", fyp.c().a(0, 32).a(-5.0f, -8.0f, -17.0f, 10.0f, 10.0f, 22.0f, new fyo(0.05f)), fym.a(0.0f, 11.0f, 5.0f));
        fyt $$4 = $$2.a(a, fyp.c().a(0, 35).a(-2.05f, -6.0f, -2.0f, 4.0f, 12.0f, 7.0f), fym.a(0.0f, 4.0f, -12.0f, 0.5235988f, 0.0f, 0.0f));
        fyt $$5 = $$4.a("head", fyp.c().a(0, 13).a(-3.0f, -11.0f, -2.0f, 6.0f, 5.0f, 7.0f, $$0), fym.a);
        $$4.a("mane", fyp.c().a(56, 36).a(-1.0f, -11.0f, 5.01f, 2.0f, 16.0f, 2.0f, $$0), fym.a);
        $$4.a("upper_mouth", fyp.c().a(0, 25).a(-2.0f, -11.0f, -7.0f, 4.0f, 5.0f, 5.0f, $$0), fym.a);
        $$2.a("left_hind_leg", fyp.c().a(48, 21).a().a(-3.0f, -1.01f, -1.0f, 4.0f, 11.0f, 4.0f, $$0), fym.a(4.0f, 14.0f, 7.0f));
        $$2.a("right_hind_leg", fyp.c().a(48, 21).a(-1.0f, -1.01f, -1.0f, 4.0f, 11.0f, 4.0f, $$0), fym.a(-4.0f, 14.0f, 7.0f));
        $$2.a("left_front_leg", fyp.c().a(48, 21).a().a(-3.0f, -1.01f, -1.9f, 4.0f, 11.0f, 4.0f, $$0), fym.a(4.0f, 14.0f, -12.0f));
        $$2.a("right_front_leg", fyp.c().a(48, 21).a(-1.0f, -1.01f, -1.9f, 4.0f, 11.0f, 4.0f, $$0), fym.a(-4.0f, 14.0f, -12.0f));
        fyo $$6 = $$0.a(0.0f, 5.5f, 0.0f);
        $$2.a(l, fyp.c().a(48, 21).a().a(-3.0f, -1.01f, -1.0f, 4.0f, 11.0f, 4.0f, $$6), fym.a(4.0f, 14.0f, 7.0f));
        $$2.a(m, fyp.c().a(48, 21).a(-1.0f, -1.01f, -1.0f, 4.0f, 11.0f, 4.0f, $$6), fym.a(-4.0f, 14.0f, 7.0f));
        $$2.a(n, fyp.c().a(48, 21).a().a(-3.0f, -1.01f, -1.9f, 4.0f, 11.0f, 4.0f, $$6), fym.a(4.0f, 14.0f, -12.0f));
        $$2.a(o, fyp.c().a(48, 21).a(-1.0f, -1.01f, -1.9f, 4.0f, 11.0f, 4.0f, $$6), fym.a(-4.0f, 14.0f, -12.0f));
        $$3.a("tail", fyp.c().a(42, 36).a(-1.5f, 0.0f, 0.0f, 3.0f, 14.0f, 4.0f, $$0), fym.a(0.0f, -5.0f, 2.0f, 0.5235988f, 0.0f, 0.0f));
        $$3.a(p, fyp.c().a(26, 0).a(-5.0f, -8.0f, -9.0f, 10.0f, 9.0f, 9.0f, new fyo(0.5f)), fym.a);
        $$4.a(q, fyp.c().a(29, 5).a(2.0f, -9.0f, -6.0f, 1.0f, 2.0f, 2.0f, $$0), fym.a);
        $$4.a(s, fyp.c().a(29, 5).a(-3.0f, -9.0f, -6.0f, 1.0f, 2.0f, 2.0f, $$0), fym.a);
        $$4.a(r, fyp.c().a(32, 2).a(3.1f, -6.0f, -8.0f, 0.0f, 3.0f, 16.0f), fym.b(-0.5235988f, 0.0f, 0.0f));
        $$4.a(t, fyp.c().a(32, 2).a(-3.1f, -6.0f, -8.0f, 0.0f, 3.0f, 16.0f), fym.b(-0.5235988f, 0.0f, 0.0f));
        $$4.a(u, fyp.c().a(1, 1).a(-3.0f, -11.0f, -1.9f, 6.0f, 5.0f, 6.0f, new fyo(0.22f)), fym.a);
        $$4.a(w, fyp.c().a(19, 0).a(-2.0f, -11.0f, -4.0f, 4.0f, 5.0f, 2.0f, new fyo(0.2f)), fym.a);
        $$5.a("left_ear", fyp.c().a(19, 16).a(0.55f, -13.0f, 4.0f, 2.0f, 3.0f, 1.0f, new fyo(-0.001f)), fym.a);
        $$5.a("right_ear", fyp.c().a(19, 16).a(-2.55f, -13.0f, 4.0f, 2.0f, 3.0f, 1.0f, new fyo(-0.001f)), fym.a);
        return $$1;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        boolean $$6 = ((chi)$$0).i();
        boolean $$7 = ((bsr)$$0).bT();
        for (fyk $$8 : this.G) {
            $$8.k = $$6;
        }
        for (fyk $$9 : this.H) {
            $$9.k = $$7 && $$6;
        }
        this.b.c = 11.0f;
    }

    @Override
    public Iterable<fyk> a() {
        return ImmutableList.of((Object)this.f);
    }

    @Override
    protected Iterable<fyk> b() {
        return ImmutableList.of((Object)this.b, (Object)this.x, (Object)this.y, (Object)this.z, (Object)this.A, (Object)this.B, (Object)this.C, (Object)this.D, (Object)this.E);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        float $$4 = ayo.j($$3, ((chi)$$0).aZ, ((chi)$$0).aY);
        float $$5 = ayo.j($$3, ((chi)$$0).bb, ((chi)$$0).ba);
        float $$6 = ayo.i($$3, ((chi)$$0).P, ((bsr)$$0).dG());
        float $$7 = $$5 - $$4;
        float $$8 = $$6 * ((float)Math.PI / 180);
        if ($$7 > 20.0f) {
            $$7 = 20.0f;
        }
        if ($$7 < -20.0f) {
            $$7 = -20.0f;
        }
        if ($$2 > 0.2f) {
            $$8 += ayo.b($$1 * 0.8f) * 0.15f * $$2;
        }
        float $$9 = ((chi)$$0).H($$3);
        float $$10 = ((chi)$$0).I($$3);
        float $$11 = 1.0f - $$10;
        float $$12 = ((chi)$$0).J($$3);
        boolean $$13 = ((chi)$$0).ct != 0;
        float $$14 = (float)((chi)$$0).ai + $$3;
        this.f.c = 4.0f;
        this.f.d = -12.0f;
        this.b.e = 0.0f;
        this.f.e = 0.5235988f + $$8;
        this.f.f = $$7 * ((float)Math.PI / 180);
        float $$15 = ((bsr)$$0).bf() ? 0.2f : 1.0f;
        float $$16 = ayo.b($$15 * $$1 * 0.6662f + (float)Math.PI);
        float $$17 = $$16 * 0.8f * $$2;
        float $$18 = (1.0f - Math.max($$10, $$9)) * (0.5235988f + $$8 + $$12 * ayo.a($$14) * 0.05f);
        this.f.e = $$10 * (0.2617994f + $$8) + $$9 * (2.1816616f + ayo.a($$14) * 0.05f) + $$18;
        this.f.f = $$10 * $$7 * ((float)Math.PI / 180) + (1.0f - Math.max($$10, $$9)) * this.f.f;
        this.f.c = $$10 * -4.0f + $$9 * 11.0f + (1.0f - Math.max($$10, $$9)) * this.f.c;
        this.f.d = $$10 * -4.0f + $$9 * -12.0f + (1.0f - Math.max($$10, $$9)) * this.f.d;
        this.b.e = $$10 * -0.7853982f + $$11 * this.b.e;
        float $$19 = 0.2617994f * $$10;
        float $$20 = ayo.b($$14 * 0.6f + (float)Math.PI);
        this.A.c = 2.0f * $$10 + 14.0f * $$11;
        this.A.d = -6.0f * $$10 - 10.0f * $$11;
        this.z.c = this.A.c;
        this.z.d = this.A.d;
        float $$21 = (-1.0471976f + $$20) * $$10 + $$17 * $$11;
        float $$22 = (-1.0471976f - $$20) * $$10 - $$17 * $$11;
        this.y.e = $$19 - $$16 * 0.5f * $$2 * $$11;
        this.x.e = $$19 + $$16 * 0.5f * $$2 * $$11;
        this.A.e = $$21;
        this.z.e = $$22;
        this.F.e = 0.5235988f + $$2 * 0.75f;
        this.F.c = -5.0f + $$2;
        this.F.d = 2.0f + $$2 * 2.0f;
        this.F.f = $$13 ? ayo.b($$14 * 0.7f) : 0.0f;
        this.B.c = this.x.c;
        this.B.d = this.x.d;
        this.B.e = this.x.e;
        this.C.c = this.y.c;
        this.C.d = this.y.d;
        this.C.e = this.y.e;
        this.D.c = this.z.c;
        this.D.d = this.z.d;
        this.D.e = this.z.e;
        this.E.c = this.A.c;
        this.E.d = this.A.d;
        this.E.e = this.A.e;
        boolean $$23 = ((bsl)$$0).o_();
        this.x.k = !$$23;
        this.y.k = !$$23;
        this.z.k = !$$23;
        this.A.k = !$$23;
        this.B.k = $$23;
        this.C.k = $$23;
        this.D.k = $$23;
        this.E.k = $$23;
        this.b.c = $$23 ? 10.8f : 0.0f;
    }
}

