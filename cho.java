/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class cho
extends chi {
    private final chp cc = new chp(this);
    private static final int cd = 18000;
    private static final bsu ce = bsx.aO.n().a(bst.a().a(bss.a, 0.0f, bsx.aO.m() - 0.03125f, 0.0f)).a(0.5f);
    private boolean cg;
    private int ch;

    public cho(bsx<? extends cho> $$0, dcw $$1) {
        super((bsx<? extends chi>)$$0, $$1);
    }

    public static buv.a s() {
        return cho.gK().a(buw.s, 15.0).a(buw.v, 0.2f);
    }

    public static boolean c(bsx<? extends cfe> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        if (btr.a($$2)) {
            return btr.b($$2) || cho.a($$1, $$3);
        }
        return cfe.b($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    protected void a(ayw $$0) {
        this.f(buw.o).a(cho.a($$0::j));
    }

    @Override
    protected void gA() {
    }

    @Override
    protected avo v() {
        if (((bsr)this).a(awk.a)) {
            return avp.xi;
        }
        return avp.xe;
    }

    @Override
    protected avo n_() {
        return avp.xf;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.xg;
    }

    @Override
    protected avo aQ() {
        if (this.aF()) {
            if (this.bT()) {
                ++this.cB;
                if (this.cB > 5 && this.cB % 3 == 0) {
                    return avp.xj;
                }
                if (this.cB <= 5) {
                    return avp.xl;
                }
            } else {
                return avp.xl;
            }
        }
        return avp.xh;
    }

    @Override
    protected void f(float $$0) {
        if (this.aF()) {
            super.f(0.3f);
        } else {
            super.f(Math.min(0.1f, $$0 * 25.0f));
        }
    }

    @Override
    protected void gR() {
        if (this.bf()) {
            this.a(avp.xk, 0.4f, 1.0f);
        } else {
            super.gR();
        }
    }

    @Override
    public bsu e(bua $$0) {
        return this.o_() ? ce : super.e($$0);
    }

    @Override
    public void m_() {
        super.m_();
        if (this.t() && this.ch++ >= 18000) {
            this.aq();
        }
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("SkeletonTrap", this.t());
        $$0.a("SkeletonTrapTime", this.ch);
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.x($$0.q("SkeletonTrap"));
        this.ch = $$0.h("SkeletonTrapTime");
    }

    @Override
    protected float fh() {
        return 0.96f;
    }

    public boolean t() {
        return this.cg;
    }

    public void x(boolean $$0) {
        if ($$0 == this.cg) {
            return;
        }
        this.cg = $$0;
        if ($$0) {
            this.bW.a(1, this.cc);
        } else {
            this.bW.a(this.cc);
        }
    }

    @Override
    @Nullable
    public bsl a(aqu $$0, bsl $$1) {
        return bsx.aO.a($$0);
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        if (!this.gz()) {
            return bqr.e;
        }
        return super.b($$0, $$1);
    }
}

