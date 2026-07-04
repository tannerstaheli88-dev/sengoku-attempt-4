/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Optional;
import javax.annotation.Nullable;

public class dqn
extends dqh
implements bqi {
    private static final int a = 2;
    private static final int b = 4;
    private final jv<cuq> c = jv.a(4, cuq.l);
    private final int[] d = new int[4];
    private final int[] e = new int[4];
    private final czd.a<czp, cym> f = czd.b(czf.e);

    public dqn(jd $$0, dtc $$1) {
        super(dqj.G, $$0, $$1);
    }

    public static void a(dcw $$0, jd $$1, dtc $$22, dqn $$3) {
        boolean $$4 = false;
        for (int $$5 = 0; $$5 < $$3.c.size(); ++$$5) {
            czp $$7;
            cuq $$8;
            cuq $$6 = $$3.c.get($$5);
            if ($$6.e()) continue;
            $$4 = true;
            int n2 = $$5;
            $$3.d[n2] = $$3.d[n2] + 1;
            if ($$3.d[$$5] < $$3.e[$$5] || !($$8 = $$3.f.a($$7 = new czp($$6), $$0).map($$2 -> ((cym)$$2.b()).a($$7, (jo.a)$$0.H_())).orElse($$6)).a($$0.J())) continue;
            bqn.a($$0, (double)$$1.u(), (double)$$1.v(), (double)$$1.w(), $$8);
            $$3.c.set($$5, cuq.l);
            $$0.a($$1, $$22, $$22, 3);
            $$0.a(dxz.c, $$1, dxz.a.a($$22));
        }
        if ($$4) {
            dqn.a($$0, $$1, $$22);
        }
    }

    public static void b(dcw $$0, jd $$1, dtc $$2, dqn $$3) {
        boolean $$4 = false;
        for (int $$5 = 0; $$5 < $$3.c.size(); ++$$5) {
            if ($$3.d[$$5] <= 0) continue;
            $$4 = true;
            $$3.d[$$5] = ayo.a($$3.d[$$5] - 2, 0, $$3.e[$$5]);
        }
        if ($$4) {
            dqn.a($$0, $$1, $$2);
        }
    }

    public static void c(dcw $$0, jd $$1, dtc $$2, dqn $$3) {
        ayw $$4 = $$0.z;
        if ($$4.i() < 0.11f) {
            for (int $$5 = 0; $$5 < $$4.a(2) + 2; ++$$5) {
                dgm.a($$0, $$1, $$2.c(dgm.d), false);
            }
        }
        int $$6 = $$2.c(dgm.f).e();
        for (int $$7 = 0; $$7 < $$3.c.size(); ++$$7) {
            if ($$3.c.get($$7).e() || !($$4.i() < 0.2f)) continue;
            ji $$8 = ji.b(Math.floorMod($$7 + $$6, 4));
            float $$9 = 0.3125f;
            double $$10 = (double)$$1.u() + 0.5 - (double)((float)$$8.j() * 0.3125f) + (double)((float)$$8.h().j() * 0.3125f);
            double $$11 = (double)$$1.v() + 0.5;
            double $$12 = (double)$$1.w() + 0.5 - (double)((float)$$8.l() * 0.3125f) + (double)((float)$$8.h().l() * 0.3125f);
            for (int $$13 = 0; $$13 < 4; ++$$13) {
                $$0.a(lm.ae, $$10, $$11, $$12, 0.0, 5.0E-4, 0.0);
            }
        }
    }

    public jv<cuq> b() {
        return this.c;
    }

    @Override
    protected void a(ub $$0, jo.a $$1) {
        super.a($$0, $$1);
        this.c.clear();
        bql.b($$0, this.c, $$1);
        if ($$0.b("CookingTimes", 11)) {
            int[] $$2 = $$0.n("CookingTimes");
            System.arraycopy($$2, 0, this.d, 0, Math.min(this.e.length, $$2.length));
        }
        if ($$0.b("CookingTotalTimes", 11)) {
            int[] $$3 = $$0.n("CookingTotalTimes");
            System.arraycopy($$3, 0, this.e, 0, Math.min(this.e.length, $$3.length));
        }
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        bql.a($$0, this.c, true, $$1);
        $$0.a("CookingTimes", this.d);
        $$0.a("CookingTotalTimes", this.e);
    }

    public acb c() {
        return acb.a(this);
    }

    @Override
    public ub a(jo.a $$0) {
        ub $$1 = new ub();
        bql.a($$1, this.c, true, $$0);
        return $$1;
    }

    public Optional<czb<cym>> b(cuq $$0) {
        if (this.c.stream().noneMatch(cuq::e)) {
            return Optional.empty();
        }
        return this.f.a(new czp($$0), this.n);
    }

    public boolean a(@Nullable btn $$0, cuq $$1, int $$2) {
        for (int $$3 = 0; $$3 < this.c.size(); ++$$3) {
            cuq $$4 = this.c.get($$3);
            if (!$$4.e()) continue;
            this.e[$$3] = $$2;
            this.d[$$3] = 0;
            this.c.set($$3, $$1.b(1, $$0));
            this.n.a(dxz.c, this.aD_(), dxz.a.a($$0, this.n()));
            this.f();
            return true;
        }
        return false;
    }

    private void f() {
        this.e();
        this.i().a(this.aD_(), this.n(), this.n(), 3);
    }

    @Override
    public void a() {
        this.c.clear();
    }

    public void d() {
        if (this.n != null) {
            this.f();
        }
    }

    @Override
    protected void a(dqh.b $$0) {
        super.a($$0);
        $$0.a(kq.ab, cxo.a).a(this.b());
    }

    @Override
    protected void a(km.a $$0) {
        super.a($$0);
        $$0.a(kq.ab, cxo.a(this.b()));
    }

    @Override
    public void a(ub $$0) {
        $$0.r("Items");
    }

    public /* synthetic */ zg az_() {
        return this.c();
    }
}

