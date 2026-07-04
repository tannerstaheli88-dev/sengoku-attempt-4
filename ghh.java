/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.Optional;

public class ghh
implements ggz<dqx> {
    private static final String a = "neck";
    private static final String b = "front";
    private static final String c = "back";
    private static final String d = "left";
    private static final String e = "right";
    private static final String f = "top";
    private static final String g = "bottom";
    private final fyk h;
    private final fyk i;
    private final fyk j;
    private final fyk k;
    private final fyk l;
    private final fyk m;
    private final fyk n;
    private static final float o = 0.125f;

    public ghh(gha.a $$0) {
        fyk $$1 = $$0.a(fyj.L);
        this.h = $$1.b(a);
        this.m = $$1.b(f);
        this.n = $$1.b(g);
        fyk $$2 = $$0.a(fyj.M);
        this.i = $$2.b(b);
        this.j = $$2.b(c);
        this.k = $$2.b(d);
        this.l = $$2.b(e);
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyo $$2 = new fyo(0.2f);
        fyo $$3 = new fyo(-0.1f);
        $$1.a(a, fyp.c().a(0, 0).a(4.0f, 17.0f, 4.0f, 8.0f, 3.0f, 8.0f, $$3).a(0, 5).a(5.0f, 20.0f, 5.0f, 6.0f, 1.0f, 6.0f, $$2), fym.a(0.0f, 37.0f, 16.0f, (float)Math.PI, 0.0f, 0.0f));
        fyp $$4 = fyp.c().a(-14, 13).a(0.0f, 0.0f, 0.0f, 14.0f, 0.0f, 14.0f);
        $$1.a(f, $$4, fym.a(1.0f, 16.0f, 1.0f, 0.0f, 0.0f, 0.0f));
        $$1.a(g, $$4, fym.a(1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f));
        return fyq.a($$0, 32, 32);
    }

    public static fyq c() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyp $$2 = fyp.c().a(1, 0).a(0.0f, 0.0f, 0.0f, 14.0f, 16.0f, 0.0f, EnumSet.of(ji.c));
        $$1.a(c, $$2, fym.a(15.0f, 16.0f, 1.0f, 0.0f, 0.0f, (float)Math.PI));
        $$1.a(d, $$2, fym.a(1.0f, 16.0f, 1.0f, 0.0f, -1.5707964f, (float)Math.PI));
        $$1.a(e, $$2, fym.a(15.0f, 16.0f, 15.0f, 0.0f, 1.5707964f, (float)Math.PI));
        $$1.a(b, $$2, fym.a(1.0f, 16.0f, 15.0f, (float)Math.PI, 0.0f, 0.0f));
        return fyq.a($$0, 16, 16);
    }

    private static gsq a(Optional<cul> $$0) {
        gsq $$1;
        if ($$0.isPresent() && ($$1 = gfo.a(dqz.a($$0.get()))) != null) {
            return $$1;
        }
        return gfo.q;
    }

    @Override
    public void a(dqx $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        float $$8;
        $$2.a();
        ji $$6 = $$0.k();
        $$2.a(0.5, 0.0, 0.5);
        $$2.a(a.d.rotationDegrees(180.0f - $$6.p()));
        $$2.a(-0.5, 0.0, -0.5);
        dqx.a $$7 = $$0.h;
        if ($$7 != null && $$0.i() != null && ($$8 = ((float)($$0.i().Z() - $$0.g) + $$1) / (float)$$7.c) >= 0.0f && $$8 <= 1.0f) {
            if ($$7 == dqx.a.a) {
                float $$9 = 0.015625f;
                float $$10 = $$8 * ((float)Math.PI * 2);
                float $$11 = -1.5f * (ayo.b($$10) + 0.5f) * ayo.a($$10 / 2.0f);
                $$2.a(a.b.rotation($$11 * 0.015625f), 0.5f, 0.0f, 0.5f);
                float $$12 = ayo.a($$10);
                $$2.a(a.f.rotation($$12 * 0.015625f), 0.5f, 0.0f, 0.5f);
            } else {
                float $$13 = ayo.a(-$$8 * 3.0f * (float)Math.PI) * 0.125f;
                float $$14 = 1.0f - $$8;
                $$2.a(a.d.rotation($$13 * $$14), 0.5f, 0.0f, 0.5f);
            }
        }
        fbm $$15 = gfo.p.a($$3, gfh::c);
        this.h.a($$2, $$15, $$4, $$5);
        this.m.a($$2, $$15, $$4, $$5);
        this.n.a($$2, $$15, $$4, $$5);
        drm $$16 = $$0.l();
        this.a(this.i, $$2, $$3, $$4, $$5, ghh.a($$16.e()));
        this.a(this.j, $$2, $$3, $$4, $$5, ghh.a($$16.b()));
        this.a(this.k, $$2, $$3, $$4, $$5, ghh.a($$16.c()));
        this.a(this.l, $$2, $$3, $$4, $$5, ghh.a($$16.d()));
        $$2.b();
    }

    private void a(fyk $$0, fbi $$1, gez $$2, int $$3, int $$4, gsq $$5) {
        $$0.a($$1, $$5.a($$2, gfh::c), $$3, $$4);
    }
}

