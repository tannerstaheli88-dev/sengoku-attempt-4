/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
import java.util.Arrays;
import java.util.List;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class ffy {
    private static final float b = 4.0f;
    private static final Vector3f c = new Vector3f(0.0f, 0.0f, -1.0f);
    private static final Vector3f d = new Vector3f(0.0f, 1.0f, 0.0f);
    private static final Vector3f e = new Vector3f(-1.0f, 0.0f, 0.0f);
    private boolean f;
    private dcc g;
    private bsr h;
    private exc i = exc.b;
    private final jd.a j = new jd.a();
    private final Vector3f k = new Vector3f((Vector3fc)c);
    private final Vector3f l = new Vector3f((Vector3fc)d);
    private final Vector3f m = new Vector3f((Vector3fc)e);
    private float n;
    private float o;
    private final Quaternionf p = new Quaternionf();
    private boolean q;
    private float r;
    private float s;
    private float t;
    public static final float a = 0.083333336f;

    public void a(dcc $$0, bsr $$1, boolean $$2, boolean $$3, float $$4) {
        this.f = true;
        this.g = $$0;
        this.h = $$1;
        this.q = $$2;
        this.t = $$4;
        this.a($$1.i($$4), $$1.h($$4));
        this.a(ayo.d((double)$$4, $$1.L, $$1.dt()), ayo.d((double)$$4, $$1.M, $$1.dv()) + (double)ayo.i($$4, this.s, this.r), ayo.d((double)$$4, $$1.N, $$1.dz()));
        if ($$2) {
            float f2;
            if ($$3) {
                this.a(this.o + 180.0f, -this.n);
            }
            if ($$1 instanceof btn) {
                btn $$5 = (btn)$$1;
                f2 = $$5.eb();
            } else {
                f2 = 1.0f;
            }
            float $$6 = f2;
            this.a(-this.a(4.0f * $$6), 0.0f, 0.0f);
        } else if ($$1 instanceof btn && ((btn)$$1).fH()) {
            ji $$7 = ((btn)$$1).fJ();
            this.a($$7 != null ? $$7.p() - 180.0f : 0.0f, 0.0f);
            this.a(0.0f, 0.3f, 0.0f);
        }
    }

    public void a() {
        if (this.h != null) {
            this.s = this.r;
            this.r += (this.h.cL() - this.r) * 0.5f;
        }
    }

    private float a(float $$0) {
        float $$1 = 0.1f;
        for (int $$2 = 0; $$2 < 8; ++$$2) {
            float $$9;
            exc $$7;
            float $$3 = ($$2 & 1) * 2 - 1;
            float $$4 = ($$2 >> 1 & 1) * 2 - 1;
            float $$5 = ($$2 >> 2 & 1) * 2 - 1;
            exc $$6 = this.i.b($$3 * 0.1f, $$4 * 0.1f, $$5 * 0.1f);
            ewy $$8 = this.g.a(new dcf($$6, $$7 = $$6.e(new exc(this.k).a((double)(-$$0))), dcf.a.c, dcf.b.a, this.h));
            if (((exa)$$8).c() == exa.a.a || !(($$9 = (float)$$8.e().g(this.i)) < ayo.k($$0))) continue;
            $$0 = ayo.c($$9);
        }
        return $$0;
    }

    protected void a(float $$0, float $$1, float $$2) {
        Vector3f $$3 = new Vector3f($$2, $$1, -$$0).rotate((Quaternionfc)this.p);
        this.a(new exc(this.i.c + (double)$$3.x, this.i.d + (double)$$3.y, this.i.e + (double)$$3.z));
    }

    protected void a(float $$0, float $$1) {
        this.n = $$1;
        this.o = $$0;
        this.p.rotationYXZ((float)Math.PI - $$0 * ((float)Math.PI / 180), -$$1 * ((float)Math.PI / 180), 0.0f);
        c.rotate((Quaternionfc)this.p, this.k);
        d.rotate((Quaternionfc)this.p, this.l);
        e.rotate((Quaternionfc)this.p, this.m);
    }

    protected void a(double $$0, double $$1, double $$2) {
        this.a(new exc($$0, $$1, $$2));
    }

    protected void a(exc $$0) {
        this.i = $$0;
        this.j.b($$0.c, $$0.d, $$0.e);
    }

    public exc b() {
        return this.i;
    }

    public jd c() {
        return this.j;
    }

    public float d() {
        return this.n;
    }

    public float e() {
        return this.o;
    }

    public Quaternionf f() {
        return this.p;
    }

    public bsr g() {
        return this.h;
    }

    public boolean h() {
        return this.f;
    }

    public boolean i() {
        return this.q;
    }

    public a j() {
        fgo $$0 = fgo.Q();
        double $$1 = (double)$$0.aM().l() / (double)$$0.aM().m();
        double $$2 = Math.tan((double)((float)$$0.m.ah().c().intValue() * ((float)Math.PI / 180)) / 2.0) * (double)0.05f;
        double $$3 = $$2 * $$1;
        exc $$4 = new exc(this.k).a((double)0.05f);
        exc $$5 = new exc(this.m).a($$3);
        exc $$6 = new exc(this.l).a($$2);
        return new a($$4, $$5, $$6);
    }

    public epg k() {
        if (!this.f) {
            return epg.d;
        }
        epe $$0 = this.g.b_(this.j);
        if ($$0.a(awk.a) && this.i.d < (double)((float)this.j.v() + $$0.a(this.g, (jd)this.j))) {
            return epg.b;
        }
        a $$1 = this.j();
        List<exc> $$2 = Arrays.asList($$1.a, $$1.a(), $$1.b(), $$1.c(), $$1.d());
        for (exc $$3 : $$2) {
            exc $$4 = this.i.e($$3);
            jd $$5 = jd.a($$4);
            epe $$6 = this.g.b_($$5);
            if ($$6.a(awk.b)) {
                if (!($$4.d <= (double)($$6.a(this.g, $$5) + (float)$$5.v()))) continue;
                return epg.a;
            }
            dtc $$7 = this.g.a_($$5);
            if (!$$7.a(dga.qP)) continue;
            return epg.c;
        }
        return epg.d;
    }

    public final Vector3f l() {
        return this.k;
    }

    public final Vector3f m() {
        return this.l;
    }

    public final Vector3f n() {
        return this.m;
    }

    public void o() {
        this.g = null;
        this.h = null;
        this.f = false;
    }

    public float p() {
        return this.t;
    }

    public static class a {
        final exc a;
        private final exc b;
        private final exc c;

        a(exc $$0, exc $$1, exc $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public exc a() {
            return this.a.e(this.c).e(this.b);
        }

        public exc b() {
            return this.a.e(this.c).d(this.b);
        }

        public exc c() {
            return this.a.d(this.c).e(this.b);
        }

        public exc d() {
            return this.a.d(this.c).d(this.b);
        }

        public exc a(float $$0, float $$1) {
            return this.a.e(this.c.a((double)$$1)).d(this.b.a((double)$$0));
        }
    }
}

