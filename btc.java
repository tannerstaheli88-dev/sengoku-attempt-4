/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Optional;

public class btc
extends bsr {
    private static final int b = 6000;
    private static final int c = 20;
    private static final int d = 8;
    private static final int e = 40;
    private static final double f = 0.5;
    private int g;
    private int h = 5;
    private int i;
    private int j = 1;
    private cmx k;

    public btc(dcw $$0, double $$1, double $$2, double $$3, int $$4) {
        this((bsx<? extends btc>)bsx.M, $$0);
        this.a_($$1, $$2, $$3);
        this.t((float)(this.ah.j() * 360.0));
        this.n((this.ah.j() * (double)0.2f - (double)0.1f) * 2.0, this.ah.j() * 0.2 * 2.0, (this.ah.j() * (double)0.2f - (double)0.1f) * 2.0);
        this.i = $$4;
    }

    public btc(bsx<? extends btc> $$0, dcw $$1) {
        super($$0, $$1);
    }

    @Override
    protected bsr.b bc() {
        return bsr.b.a;
    }

    @Override
    protected void a(aka.a $$0) {
    }

    @Override
    protected double aZ() {
        return 0.03;
    }

    @Override
    public void l() {
        exc $$0;
        double $$1;
        super.l();
        this.L = this.dt();
        this.M = this.dv();
        this.N = this.dz();
        if (this.a(awk.a)) {
            this.v();
        } else {
            this.bb();
        }
        if (this.dO().b_(this.do()).a(awk.b)) {
            this.n((this.ah.i() - this.ah.i()) * 0.2f, 0.2f, (this.ah.i() - this.ah.i()) * 0.2f);
        }
        if (!this.dO().b(this.cK())) {
            this.m(this.dt(), (this.cK().b + this.cK().e) / 2.0, this.dz());
        }
        if (this.ai % 20 == 1) {
            this.t();
        }
        if (this.k != null && (this.k.R_() || this.k.ex())) {
            this.k = null;
        }
        if (this.k != null && ($$1 = ($$0 = new exc(this.k.dt() - this.dt(), this.k.dv() + (double)this.k.cL() / 2.0 - this.dv(), this.k.dz() - this.dz())).g()) < 64.0) {
            double $$2 = 1.0 - Math.sqrt($$1) / 8.0;
            this.i(this.dr().e($$0.d().a($$2 * $$2 * 0.1)));
        }
        this.a(bts.a, this.dr());
        float $$3 = 0.98f;
        if (this.aF()) {
            $$3 = this.dO().a_(this.aL()).b().h() * 0.98f;
        }
        this.i(this.dr().d($$3, 0.98, $$3));
        if (this.aF()) {
            this.i(this.dr().d(1.0, -0.9, 1.0));
        }
        ++this.g;
        if (this.g >= 6000) {
            this.aq();
        }
    }

    @Override
    public jd aL() {
        return this.e(0.999999f);
    }

    private void t() {
        if (this.k == null || this.k.g(this) > 64.0) {
            this.k = this.dO().a((bsr)this, 8.0);
        }
        if (this.dO() instanceof aqu) {
            List<btc> $$0 = this.dO().a(dxn.a(btc.class), this.cK().g(0.5), this::a);
            for (btc $$1 : $$0) {
                this.b($$1);
            }
        }
    }

    public static void a(aqu $$0, exc $$1, int $$2) {
        while ($$2 > 0) {
            int $$3 = btc.b($$2);
            $$2 -= $$3;
            if (btc.b($$0, $$1, $$3)) continue;
            $$0.b(new btc($$0, $$1.a(), $$1.b(), $$1.c(), $$3));
        }
    }

    private static boolean b(aqu $$0, exc $$1, int $$22) {
        ewx $$3 = ewx.a($$1, 1.0, 1.0, 1.0);
        int $$4 = $$0.E_().a(40);
        List<btc> $$5 = $$0.a(dxn.a(btc.class), $$3, (? super T $$2) -> btc.a($$2, $$4, $$22));
        if (!$$5.isEmpty()) {
            btc $$6 = $$5.get(0);
            ++$$6.j;
            $$6.g = 0;
            return true;
        }
        return false;
    }

    private boolean a(btc $$0) {
        return $$0 != this && btc.a($$0, this.an(), this.i);
    }

    private static boolean a(btc $$0, int $$1, int $$2) {
        return !$$0.dJ() && ($$0.an() - $$1) % 40 == 0 && $$0.i == $$2;
    }

    private void b(btc $$0) {
        this.j += $$0.j;
        this.g = Math.min(this.g, $$0.g);
        $$0.aq();
    }

    private void v() {
        exc $$0 = this.dr();
        this.n($$0.c * (double)0.99f, Math.min($$0.d + (double)5.0E-4f, (double)0.06f), $$0.e * (double)0.99f);
    }

    @Override
    protected void bo() {
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        if (this.b($$0)) {
            return false;
        }
        if (this.dO().B) {
            return true;
        }
        this.bw();
        this.h = (int)((float)this.h - $$1);
        if (this.h <= 0) {
            this.aq();
        }
        return true;
    }

    @Override
    public void b(ub $$0) {
        $$0.a("Health", (short)this.h);
        $$0.a("Age", (short)this.g);
        $$0.a("Value", (short)this.i);
        $$0.a("Count", this.j);
    }

    @Override
    public void a(ub $$0) {
        this.h = $$0.g("Health");
        this.g = $$0.g("Age");
        this.i = $$0.g("Value");
        this.j = Math.max($$0.h("Count"), 1);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void b_(cmx $$0) {
        if (!($$0 instanceof aqv)) {
            return;
        }
        aqv $$1 = (aqv)$$0;
        if ($$0.ci == 0) {
            void $$2;
            $$0.ci = 2;
            $$0.a((bsr)this, 1);
            int $$3 = this.a((aqv)$$2, this.i);
            if ($$3 > 0) {
                $$0.d($$3);
            }
            --this.j;
            if (this.j == 0) {
                this.aq();
            }
        }
    }

    private int a(aqv $$0, int $$1) {
        Optional<dab> $$2 = dae.a(dad.z, (btn)$$0, cuq::m);
        if ($$2.isPresent()) {
            int $$6;
            cuq $$3 = $$2.get().a();
            int $$4 = dae.c($$0.A(), $$3, $$1);
            int $$5 = Math.min($$4, $$3.n());
            $$3.b($$3.n() - $$5);
            if ($$5 > 0 && ($$6 = $$1 - $$5 * $$1 / $$4) > 0) {
                return this.a($$0, $$6);
            }
            return 0;
        }
        return $$1;
    }

    public int p() {
        return this.i;
    }

    public int s() {
        if (this.i >= 2477) {
            return 10;
        }
        if (this.i >= 1237) {
            return 9;
        }
        if (this.i >= 617) {
            return 8;
        }
        if (this.i >= 307) {
            return 7;
        }
        if (this.i >= 149) {
            return 6;
        }
        if (this.i >= 73) {
            return 5;
        }
        if (this.i >= 37) {
            return 4;
        }
        if (this.i >= 17) {
            return 3;
        }
        if (this.i >= 7) {
            return 2;
        }
        if (this.i >= 3) {
            return 1;
        }
        return 0;
    }

    public static int b(int $$0) {
        if ($$0 >= 2477) {
            return 2477;
        }
        if ($$0 >= 1237) {
            return 1237;
        }
        if ($$0 >= 617) {
            return 617;
        }
        if ($$0 >= 307) {
            return 307;
        }
        if ($$0 >= 149) {
            return 149;
        }
        if ($$0 >= 73) {
            return 73;
        }
        if ($$0 >= 37) {
            return 37;
        }
        if ($$0 >= 17) {
            return 17;
        }
        if ($$0 >= 7) {
            return 7;
        }
        if ($$0 >= 3) {
            return 3;
        }
        return 1;
    }

    @Override
    public boolean cu() {
        return false;
    }

    @Override
    public zg<abu> a(aqt $$0) {
        return new abw(this, $$0);
    }

    @Override
    public avq de() {
        return avq.i;
    }
}

