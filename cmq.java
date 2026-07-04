/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.tuple.Pair
 */
import java.util.EnumSet;
import javax.annotation.Nullable;
import org.apache.commons.lang3.tuple.Pair;

public class cmq
extends cmf {
    private static final int ce = 5;
    @Nullable
    private jd cf;
    private int cg;

    public cmq(bsx<? extends cmq> $$0, dcw $$1) {
        super((bsx<? extends cmf>)$$0, $$1);
    }

    @Override
    protected void B() {
        this.bW.a(0, new cag(this));
        this.bW.a(0, new cbx<cmq>(this, cwu.a(cut.sk, cwv.g), avp.By, $$0 -> this.dO().S() && !$$0.ci()));
        this.bW.a(0, new cbx<cmq>(this, new cuq(cut.qE), avp.BD, $$0 -> this.dO().R() && $$0.ci()));
        this.bW.a(1, new cbv(this));
        this.bW.a(1, new bzt<ckw>(this, ckw.class, 8.0f, 0.5, 0.5));
        this.bW.a(1, new bzt<cjw>(this, cjw.class, 12.0f, 0.5, 0.5));
        this.bW.a(1, new bzt<cks>(this, cks.class, 8.0f, 0.5, 0.5));
        this.bW.a(1, new bzt<ckr>(this, ckr.class, 8.0f, 0.5, 0.5));
        this.bW.a(1, new bzt<ckg>(this, ckg.class, 15.0f, 0.5, 0.5));
        this.bW.a(1, new bzt<ckb>(this, ckb.class, 12.0f, 0.5, 0.5));
        this.bW.a(1, new bzt<ckv>(this, ckv.class, 10.0f, 0.5, 0.5));
        this.bW.a(1, new cbf(this, 0.5));
        this.bW.a(1, new cav(this));
        this.bW.a(2, new a(this, 2.0, 0.35));
        this.bW.a(4, new cba(this, 0.35));
        this.bW.a(8, new cbz(this, 0.35));
        this.bW.a(9, new cap(this, cmx.class, 3.0f, 1.0f));
        this.bW.a(10, new cau(this, btp.class, 8.0f));
    }

    @Override
    @Nullable
    public bsl a(aqu $$0, bsl $$1) {
        return null;
    }

    @Override
    public boolean gn() {
        return false;
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        cuq $$2 = $$0.b($$1);
        if (!$$2.a(cut.tJ) && this.bE() && !this.gl() && !this.o_()) {
            if ($$1 == bqq.a) {
                $$0.a(avz.S);
            }
            if (!this.dO().B) {
                if (this.gm().isEmpty()) {
                    return bqr.c;
                }
                this.a($$0);
                this.a($$0, this.S_(), 1);
            }
            return bqr.a(this.dO().B);
        }
        return super.b($$0, $$1);
    }

    @Override
    protected void gr() {
        if (this.dO().J().b(cpn.c)) {
            this.gu();
            return;
        }
        cmo.g[] $$0 = (cmo.g[])cmo.b.get(1);
        cmo.g[] $$1 = (cmo.g[])cmo.b.get(2);
        if ($$0 == null || $$1 == null) {
            return;
        }
        dbv $$2 = this.gm();
        this.a($$2, $$0, 5);
        int $$3 = this.ah.a($$1.length);
        cmo.g $$4 = $$1[$$3];
        dbu $$5 = $$4.a(this, this.ah);
        if ($$5 != null) {
            $$2.add($$5);
        }
    }

    private void gu() {
        dbv $$0 = this.gm();
        for (Pair<cmo.g[], Integer> $$1 : cmo.d) {
            cmo.g[] $$2 = (cmo.g[])$$1.getLeft();
            this.a($$0, $$2, (int)((Integer)$$1.getRight()));
        }
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("DespawnDelay", this.cg);
        if (this.cf != null) {
            $$0.a("wander_target", uq.a(this.cf));
        }
    }

    @Override
    public void a(ub $$02) {
        super.a($$02);
        if ($$02.b("DespawnDelay", 99)) {
            this.cg = $$02.h("DespawnDelay");
        }
        uq.a($$02, "wander_target").ifPresent($$0 -> {
            this.cf = $$0;
        });
        this.c_(Math.max(0, this.g()));
    }

    @Override
    public boolean h(double $$0) {
        return false;
    }

    @Override
    protected void b(dbu $$0) {
        if ($$0.u()) {
            int $$1 = 3 + this.ah.a(4);
            this.dO().b(new btc(this.dO(), this.dt(), this.dv() + 0.5, this.dz(), $$1));
        }
    }

    @Override
    protected avo v() {
        if (this.gl()) {
            return avp.BE;
        }
        return avp.Bw;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.BB;
    }

    @Override
    protected avo n_() {
        return avp.Bx;
    }

    @Override
    protected avo c(cuq $$0) {
        if ($$0.a(cut.qE)) {
            return avp.Bz;
        }
        return avp.BA;
    }

    @Override
    protected avo x(boolean $$0) {
        return $$0 ? avp.BF : avp.BC;
    }

    @Override
    public avo go() {
        return avp.BF;
    }

    public void u(int $$0) {
        this.cg = $$0;
    }

    public int gt() {
        return this.cg;
    }

    @Override
    public void m_() {
        super.m_();
        if (!this.dO().B) {
            this.gv();
        }
    }

    private void gv() {
        if (this.cg > 0 && !this.gl() && --this.cg == 0) {
            this.aq();
        }
    }

    public void h(@Nullable jd $$0) {
        this.cf = $$0;
    }

    @Nullable
    jd gx() {
        return this.cf;
    }

    class a
    extends cam {
        final cmq a;
        final double b;
        final double c;

        a(cmq $$0, double $$1, double $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.a(EnumSet.of(cam.a.a));
        }

        @Override
        public void e() {
            this.a.h((jd)null);
            cmq.this.bV.n();
        }

        @Override
        public boolean b() {
            jd $$0 = this.a.gx();
            return $$0 != null && this.a($$0, this.b);
        }

        @Override
        public void a() {
            jd $$0 = this.a.gx();
            if ($$0 != null && cmq.this.bV.l()) {
                if (this.a($$0, 10.0)) {
                    exc $$1 = new exc((double)$$0.u() - this.a.dt(), (double)$$0.v() - this.a.dv(), (double)$$0.w() - this.a.dz()).d();
                    exc $$2 = $$1.a(10.0).b(this.a.dt(), this.a.dv(), this.a.dz());
                    cmq.this.bV.a($$2.c, $$2.d, $$2.e, this.c);
                } else {
                    cmq.this.bV.a((double)$$0.u(), (double)$$0.v(), (double)$$0.w(), this.c);
                }
            }
        }

        private boolean a(jd $$0, double $$1) {
            return !$$0.a(this.a.dm(), $$1);
        }
    }
}

