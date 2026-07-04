/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2IntFunction
 */
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.Calendar;

public class ghf<T extends dqh>
implements ggz<T> {
    private static final String a = "bottom";
    private static final String b = "lid";
    private static final String c = "lock";
    private final fyk d;
    private final fyk e;
    private final fyk f;
    private final fyk g;
    private final fyk h;
    private final fyk i;
    private final fyk j;
    private final fyk k;
    private final fyk l;
    private boolean m;

    public ghf(gha.a $$0) {
        Calendar $$1 = Calendar.getInstance();
        if ($$1.get(2) + 1 == 12 && $$1.get(5) >= 24 && $$1.get(5) <= 26) {
            this.m = true;
        }
        fyk $$2 = $$0.a(fyj.y);
        this.e = $$2.b(a);
        this.d = $$2.b(b);
        this.f = $$2.b(c);
        fyk $$3 = $$0.a(fyj.P);
        this.h = $$3.b(a);
        this.g = $$3.b(b);
        this.i = $$3.b(c);
        fyk $$4 = $$0.a(fyj.Q);
        this.k = $$4.b(a);
        this.j = $$4.b(b);
        this.l = $$4.b(c);
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a(a, fyp.c().a(0, 19).a(1.0f, 0.0f, 1.0f, 14.0f, 10.0f, 14.0f), fym.a);
        $$1.a(b, fyp.c().a(0, 0).a(1.0f, 0.0f, 0.0f, 14.0f, 5.0f, 14.0f), fym.a(0.0f, 9.0f, 1.0f));
        $$1.a(c, fyp.c().a(0, 0).a(7.0f, -2.0f, 14.0f, 2.0f, 4.0f, 1.0f), fym.a(0.0f, 9.0f, 1.0f));
        return fyq.a($$0, 64, 64);
    }

    public static fyq c() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a(a, fyp.c().a(0, 19).a(1.0f, 0.0f, 1.0f, 15.0f, 10.0f, 14.0f), fym.a);
        $$1.a(b, fyp.c().a(0, 0).a(1.0f, 0.0f, 0.0f, 15.0f, 5.0f, 14.0f), fym.a(0.0f, 9.0f, 1.0f));
        $$1.a(c, fyp.c().a(0, 0).a(15.0f, -2.0f, 14.0f, 1.0f, 4.0f, 1.0f), fym.a(0.0f, 9.0f, 1.0f));
        return fyq.a($$0, 64, 64);
    }

    public static fyq d() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a(a, fyp.c().a(0, 19).a(0.0f, 0.0f, 1.0f, 15.0f, 10.0f, 14.0f), fym.a);
        $$1.a(b, fyp.c().a(0, 0).a(0.0f, 0.0f, 0.0f, 15.0f, 5.0f, 14.0f), fym.a(0.0f, 9.0f, 1.0f));
        $$1.a(c, fyp.c().a(0, 0).a(0.0f, -2.0f, 14.0f, 1.0f, 4.0f, 1.0f), fym.a(0.0f, 9.0f, 1.0f));
        return fyq.a($$0, 64, 64);
    }

    @Override
    public void a(T $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        dif.c<dqo> $$15;
        dcw $$6 = ((dqh)$$0).i();
        boolean $$7 = $$6 != null;
        dtc $$8 = $$7 ? ((dqh)$$0).n() : (dtc)dga.cv.o().a(dhb.c, ji.d);
        dtu $$9 = $$8.b(dhb.d) ? $$8.c(dhb.d) : dtu.a;
        dfy $$10 = $$8.b();
        if (!($$10 instanceof des)) {
            return;
        }
        des $$11 = (des)$$10;
        boolean $$12 = $$9 != dtu.a;
        $$2.a();
        float $$13 = $$8.c(dhb.c).p();
        $$2.a(0.5f, 0.5f, 0.5f);
        $$2.a(a.d.rotationDegrees(-$$13));
        $$2.a(-0.5f, -0.5f, -0.5f);
        if ($$7) {
            dif.c<dqo> $$14 = $$11.a($$8, $$6, ((dqh)$$0).aD_(), true);
        } else {
            $$15 = dif.b::b;
        }
        float $$16 = $$15.apply(dhb.a((drl)$$0)).get($$1);
        $$16 = 1.0f - $$16;
        $$16 = 1.0f - $$16 * $$16 * $$16;
        int $$17 = ((Int2IntFunction)$$15.apply(new ghc())).applyAsInt($$4);
        gsq $$18 = gfo.a($$0, $$9, this.m);
        fbm $$19 = $$18.a($$3, gfh::d);
        if ($$12) {
            if ($$9 == dtu.b) {
                this.a($$2, $$19, this.g, this.i, this.h, $$16, $$17, $$5);
            } else {
                this.a($$2, $$19, this.j, this.l, this.k, $$16, $$17, $$5);
            }
        } else {
            this.a($$2, $$19, this.d, this.f, this.e, $$16, $$17, $$5);
        }
        $$2.b();
    }

    private void a(fbi $$0, fbm $$1, fyk $$2, fyk $$3, fyk $$4, float $$5, int $$6, int $$7) {
        $$3.e = $$2.e = -($$5 * 1.5707964f);
        $$2.a($$0, $$1, $$6, $$7);
        $$3.a($$0, $$1, $$6, $$7);
        $$4.a($$0, $$1, $$6, $$7);
    }
}

