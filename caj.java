/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class caj
extends cam {
    private final btp a;
    private final Predicate<btp> b;
    @Nullable
    private btp c;
    private final double d;
    private final cda e;
    private int f;
    private final float g;
    private float h;
    private final float i;

    public caj(btp $$0, double $$12, float $$2, float $$3) {
        this.a = $$0;
        this.b = $$1 -> $$1 != null && $$0.getClass() != $$1.getClass();
        this.d = $$12;
        this.e = $$0.N();
        this.g = $$2;
        this.i = $$3;
        this.a(EnumSet.of(cam.a.a, cam.a.b));
        if (!($$0.N() instanceof ccz) && !($$0.N() instanceof ccy)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowMobGoal");
        }
    }

    @Override
    public boolean b() {
        List<btp> $$0 = this.a.dO().a(btp.class, this.a.cK().g(this.i), this.b);
        if (!$$0.isEmpty()) {
            for (btp $$1 : $$0) {
                if ($$1.ci()) continue;
                this.c = $$1;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean c() {
        return this.c != null && !this.e.l() && this.a.g((bsr)this.c) > (double)(this.g * this.g);
    }

    @Override
    public void d() {
        this.f = 0;
        this.h = this.a.a(epv.j);
        this.a.a(epv.j, 0.0f);
    }

    @Override
    public void e() {
        this.c = null;
        this.e.n();
        this.a.a(epv.j, this.h);
    }

    @Override
    public void a() {
        double $$2;
        double $$1;
        if (this.c == null || this.a.N_()) {
            return;
        }
        this.a.I().a(this.c, 10.0f, (float)this.a.ac());
        if (--this.f > 0) {
            return;
        }
        this.f = this.a(10);
        double $$0 = this.a.dt() - this.c.dt();
        double $$3 = $$0 * $$0 + ($$1 = this.a.dv() - this.c.dv()) * $$1 + ($$2 = this.a.dz() - this.c.dz()) * $$2;
        if ($$3 <= (double)(this.g * this.g)) {
            this.e.n();
            bzo $$4 = this.c.I();
            if ($$3 <= (double)this.g || $$4.e() == this.a.dt() && $$4.f() == this.a.dv() && $$4.g() == this.a.dz()) {
                double $$5 = this.c.dt() - this.a.dt();
                double $$6 = this.c.dz() - this.a.dz();
                this.e.a(this.a.dt() - $$5, this.a.dv(), this.a.dz() - $$6, this.d);
            }
            return;
        }
        this.e.a((bsr)this.c, this.d);
    }
}

