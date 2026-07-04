/*
 * Decompiled with CFR 0.152.
 */
public class cac
extends caq {
    private static final int[] a = new int[]{0, 1, 4, 5, 6, 7};
    private final cfm b;
    private final int c;
    private boolean d;

    public cac(cfm $$0, int $$1) {
        this.b = $$0;
        this.c = cac.b($$1);
    }

    @Override
    public boolean b() {
        if (this.b.dR().a(this.c) != 0) {
            return false;
        }
        ji $$0 = this.b.cI();
        int $$1 = $$0.j();
        int $$2 = $$0.l();
        jd $$3 = this.b.do();
        for (int $$4 : a) {
            if (this.a($$3, $$1, $$2, $$4) && this.b($$3, $$1, $$2, $$4)) continue;
            return false;
        }
        return true;
    }

    private boolean a(jd $$0, int $$1, int $$2, int $$3) {
        jd $$4 = $$0.b($$1 * $$3, 0, $$2 * $$3);
        return this.b.dO().b_($$4).a(awk.a) && !this.b.dO().a_($$4).d();
    }

    private boolean b(jd $$0, int $$1, int $$2, int $$3) {
        return this.b.dO().a_($$0.b($$1 * $$3, 1, $$2 * $$3)).i() && this.b.dO().a_($$0.b($$1 * $$3, 2, $$2 * $$3)).i();
    }

    @Override
    public boolean c() {
        double $$0 = this.b.dr().d;
        return !($$0 * $$0 < (double)0.03f && this.b.dG() != 0.0f && Math.abs(this.b.dG()) < 10.0f && this.b.bf() || this.b.aF());
    }

    @Override
    public boolean U_() {
        return false;
    }

    @Override
    public void d() {
        ji $$0 = this.b.cI();
        this.b.i(this.b.dr().b((double)$$0.j() * 0.6, 0.7, (double)$$0.l() * 0.6));
        this.b.N().n();
    }

    @Override
    public void e() {
        this.b.u(0.0f);
    }

    @Override
    public void a() {
        boolean $$0 = this.d;
        if (!$$0) {
            epe $$1 = this.b.dO().b_(this.b.do());
            this.d = $$1.a(awk.a);
        }
        if (this.d && !$$0) {
            this.b.a(avp.hb, 1.0f, 1.0f);
        }
        exc $$2 = this.b.dr();
        if ($$2.d * $$2.d < (double)0.03f && this.b.dG() != 0.0f) {
            this.b.u(ayo.j(0.2f, this.b.dG(), 0.0f));
        } else if ($$2.f() > (double)1.0E-5f) {
            double $$3 = $$2.h();
            double $$4 = Math.atan2(-$$2.d, $$3) * 57.2957763671875;
            this.b.u((float)$$4);
        }
    }
}

