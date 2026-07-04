/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class ghg
implements ggz<dqt> {
    public static final gsq a = new gsq(gqk.e, akr.b("entity/conduit/base"));
    public static final gsq b = new gsq(gqk.e, akr.b("entity/conduit/cage"));
    public static final gsq c = new gsq(gqk.e, akr.b("entity/conduit/wind"));
    public static final gsq d = new gsq(gqk.e, akr.b("entity/conduit/wind_vertical"));
    public static final gsq e = new gsq(gqk.e, akr.b("entity/conduit/open_eye"));
    public static final gsq f = new gsq(gqk.e, akr.b("entity/conduit/closed_eye"));
    private final fyk g;
    private final fyk h;
    private final fyk i;
    private final fyk j;
    private final ggy k;

    public ghg(gha.a $$0) {
        this.k = $$0.a();
        this.g = $$0.a(fyj.E);
        this.h = $$0.a(fyj.G);
        this.i = $$0.a(fyj.F);
        this.j = $$0.a(fyj.D);
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("eye", fyp.c().a(0, 0).a(-4.0f, -4.0f, 0.0f, 8.0f, 8.0f, 0.0f, new fyo(0.01f)), fym.a);
        return fyq.a($$0, 16, 16);
    }

    public static fyq c() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("wind", fyp.c().a(0, 0).a(-8.0f, -8.0f, -8.0f, 16.0f, 16.0f, 16.0f), fym.a);
        return fyq.a($$0, 64, 32);
    }

    public static fyq d() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("shell", fyp.c().a(0, 0).a(-3.0f, -3.0f, -3.0f, 6.0f, 6.0f, 6.0f), fym.a);
        return fyq.a($$0, 32, 16);
    }

    public static fyq e() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("shell", fyp.c().a(0, 0).a(-4.0f, -4.0f, -4.0f, 8.0f, 8.0f, 8.0f), fym.a);
        return fyq.a($$0, 32, 16);
    }

    @Override
    public void a(dqt $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        float $$6 = (float)$$0.a + $$1;
        if (!$$0.c()) {
            float $$7 = $$0.a(0.0f);
            fbm $$8 = a.a($$3, gfh::c);
            $$2.a();
            $$2.a(0.5f, 0.5f, 0.5f);
            $$2.a(new Quaternionf().rotationY($$7 * ((float)Math.PI / 180)));
            this.i.a($$2, $$8, $$4, $$5);
            $$2.b();
            return;
        }
        float $$9 = $$0.a($$1) * 57.295776f;
        float $$10 = ayo.a($$6 * 0.1f) / 2.0f + 0.5f;
        $$10 = $$10 * $$10 + $$10;
        $$2.a();
        $$2.a(0.5f, 0.3f + $$10 * 0.2f, 0.5f);
        Vector3f $$11 = new Vector3f(0.5f, 1.0f, 0.5f).normalize();
        $$2.a(new Quaternionf().rotationAxis($$9 * ((float)Math.PI / 180), (Vector3fc)$$11));
        this.j.a($$2, b.a($$3, gfh::e), $$4, $$5);
        $$2.b();
        int $$12 = $$0.a / 66 % 3;
        $$2.a();
        $$2.a(0.5f, 0.5f, 0.5f);
        if ($$12 == 1) {
            $$2.a(new Quaternionf().rotationX(1.5707964f));
        } else if ($$12 == 2) {
            $$2.a(new Quaternionf().rotationZ(1.5707964f));
        }
        fbm $$13 = ($$12 == 1 ? d : c).a($$3, gfh::e);
        this.h.a($$2, $$13, $$4, $$5);
        $$2.b();
        $$2.a();
        $$2.a(0.5f, 0.5f, 0.5f);
        $$2.b(0.875f, 0.875f, 0.875f);
        $$2.a(new Quaternionf().rotationXYZ((float)Math.PI, 0.0f, (float)Math.PI));
        this.h.a($$2, $$13, $$4, $$5);
        $$2.b();
        ffy $$14 = this.k.b;
        $$2.a();
        $$2.a(0.5f, 0.3f + $$10 * 0.2f, 0.5f);
        $$2.b(0.5f, 0.5f, 0.5f);
        float $$15 = -$$14.e();
        $$2.a(new Quaternionf().rotationYXZ($$15 * ((float)Math.PI / 180), $$14.d() * ((float)Math.PI / 180), (float)Math.PI));
        float $$16 = 1.3333334f;
        $$2.b(1.3333334f, 1.3333334f, 1.3333334f);
        this.g.a($$2, ($$0.d() ? e : f).a($$3, gfh::e), $$4, $$5);
        $$2.b();
    }
}

