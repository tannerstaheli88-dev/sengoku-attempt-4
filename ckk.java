/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.EnumSet;
import javax.annotation.Nullable;

public class ckk
extends ckd {
    @Nullable
    private b b;

    public ckk(bsx<? extends ckk> $$0, dcw $$1) {
        super((bsx<? extends ckd>)$$0, $$1);
    }

    @Override
    protected void B() {
        this.b = new b(this);
        this.bW.a(1, new cag(this));
        this.bW.a(1, new cab(this, this.dO()));
        this.bW.a(3, this.b);
        this.bW.a(4, new caw(this, 1.0, false));
        this.bW.a(5, new a(this));
        this.bX.a(1, new cce(this, new Class[0]).a(new Class[0]));
        this.bX.a(2, new ccf<cmx>((btp)this, cmx.class, true));
    }

    public static buv.a s() {
        return ckd.gq().a(buw.s, 8.0).a(buw.v, 0.25).a(buw.c, 1.0);
    }

    @Override
    protected bsr.b bc() {
        return bsr.b.c;
    }

    @Override
    protected avo v() {
        return avp.wX;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.wZ;
    }

    @Override
    protected avo n_() {
        return avp.wY;
    }

    @Override
    protected void b(jd $$0, dtc $$1) {
        this.a(avp.xa, 0.15f, 1.0f);
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        if (this.b($$0)) {
            return false;
        }
        if (($$0.d() != null || $$0.a(awg.x)) && this.b != null) {
            this.b.h();
        }
        return super.a($$0, $$1);
    }

    @Override
    public void l() {
        this.aY = this.dE();
        super.l();
    }

    @Override
    public void p(float $$0) {
        this.t($$0);
        super.p($$0);
    }

    @Override
    public float a(jd $$0, dcz $$1) {
        if (djx.m($$1.a_($$0.e()))) {
            return 10.0f;
        }
        return super.a($$0, $$1);
    }

    public static boolean b(bsx<ckk> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        if (ckk.c($$0, $$1, $$2, $$3, $$4)) {
            cmx $$5 = $$1.a((double)$$3.u() + 0.5, (double)$$3.v() + 0.5, (double)$$3.w() + 0.5, 5.0, true);
            return $$5 == null;
        }
        return false;
    }

    static class b
    extends cam {
        private final ckk a;
        private int b;

        public b(ckk $$0) {
            this.a = $$0;
        }

        public void h() {
            if (this.b == 0) {
                this.b = this.a(20);
            }
        }

        @Override
        public boolean b() {
            return this.b > 0;
        }

        @Override
        public void a() {
            --this.b;
            if (this.b <= 0) {
                dcw $$0 = this.a.dO();
                ayw $$1 = this.a.dR();
                jd $$2 = this.a.do();
                int $$3 = 0;
                block0: while ($$3 <= 5 && $$3 >= -5) {
                    int $$4 = 0;
                    while ($$4 <= 10 && $$4 >= -10) {
                        int $$5 = 0;
                        while ($$5 <= 10 && $$5 >= -10) {
                            jd $$6 = $$2.b($$4, $$3, $$5);
                            dtc $$7 = $$0.a_($$6);
                            dfy $$8 = $$7.b();
                            if ($$8 instanceof djx) {
                                if ($$0.ab().b(dcs.c)) {
                                    $$0.a($$6, true, this.a);
                                } else {
                                    $$0.a($$6, ((djx)$$8).o($$0.a_($$6)), 3);
                                }
                                if ($$1.h()) break block0;
                            }
                            $$5 = ($$5 <= 0 ? 1 : 0) - $$5;
                        }
                        $$4 = ($$4 <= 0 ? 1 : 0) - $$4;
                    }
                    $$3 = ($$3 <= 0 ? 1 : 0) - $$3;
                }
            }
        }
    }

    static class a
    extends cbj {
        @Nullable
        private ji i;
        private boolean j;

        public a(ckk $$0) {
            super($$0, 1.0, 10);
            this.a(EnumSet.of(cam.a.a));
        }

        @Override
        public boolean b() {
            if (this.b.p() != null) {
                return false;
            }
            if (!this.b.N().l()) {
                return false;
            }
            ayw $$0 = this.b.dR();
            if (this.b.dO().ab().b(dcs.c) && $$0.a(a.b(10)) == 0) {
                this.i = ji.b($$0);
                jd $$1 = jd.a(this.b.dt(), this.b.dv() + 0.5, this.b.dz()).a(this.i);
                dtc $$2 = this.b.dO().a_($$1);
                if (djx.m($$2)) {
                    this.j = true;
                    return true;
                }
            }
            this.j = false;
            return super.b();
        }

        @Override
        public boolean c() {
            if (this.j) {
                return false;
            }
            return super.c();
        }

        @Override
        public void d() {
            jd $$1;
            if (!this.j) {
                super.d();
                return;
            }
            dcw $$0 = this.b.dO();
            dtc $$2 = $$0.a_($$1 = jd.a(this.b.dt(), this.b.dv() + 0.5, this.b.dz()).a(this.i));
            if (djx.m($$2)) {
                $$0.a($$1, djx.n($$2), 3);
                this.b.T();
                this.b.aq();
            }
        }
    }
}

