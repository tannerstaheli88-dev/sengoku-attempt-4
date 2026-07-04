/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public abstract class ccm
extends cam {
    private static final int a = 0;
    private static final int b = 1;
    private static final int c = 2;
    protected final btp e;
    protected final boolean f;
    private final boolean d;
    private int i;
    private int j;
    private int k;
    @Nullable
    protected btn g;
    protected int h = 60;

    public ccm(btp $$0, boolean $$1) {
        this($$0, $$1, false);
    }

    public ccm(btp $$0, boolean $$1, boolean $$2) {
        this.e = $$0;
        this.f = $$1;
        this.d = $$2;
    }

    @Override
    public boolean c() {
        btn $$0 = this.e.p();
        if ($$0 == null) {
            $$0 = this.g;
        }
        if ($$0 == null) {
            return false;
        }
        if (!this.e.c($$0)) {
            return false;
        }
        eyb $$1 = this.e.ck();
        eyb $$2 = $$0.ck();
        if ($$1 != null && $$2 == $$1) {
            return false;
        }
        double $$3 = this.l();
        if (this.e.g((bsr)$$0) > $$3 * $$3) {
            return false;
        }
        if (this.f) {
            if (this.e.O().a($$0)) {
                this.k = 0;
            } else if (++this.k > ccm.b(this.h)) {
                return false;
            }
        }
        this.e.h($$0);
        return true;
    }

    protected double l() {
        return this.e.g(buw.m);
    }

    @Override
    public void d() {
        this.i = 0;
        this.j = 0;
        this.k = 0;
    }

    @Override
    public void e() {
        this.e.h((btn)null);
        this.g = null;
    }

    protected boolean a(@Nullable btn $$0, cef $$1) {
        if ($$0 == null) {
            return false;
        }
        if (!$$1.a(this.e, $$0)) {
            return false;
        }
        if (!this.e.a($$0.do())) {
            return false;
        }
        if (this.d) {
            if (--this.j <= 0) {
                this.i = 0;
            }
            if (this.i == 0) {
                int n2 = this.i = this.a($$0) ? 1 : 2;
            }
            if (this.i == 2) {
                return false;
            }
        }
        return true;
    }

    private boolean a(btn $$0) {
        int $$4;
        this.j = ccm.b(10 + this.e.dR().a(5));
        eps $$1 = this.e.N().a((bsr)$$0, 0);
        if ($$1 == null) {
            return false;
        }
        epq $$2 = $$1.d();
        if ($$2 == null) {
            return false;
        }
        int $$3 = $$2.a - $$0.ds();
        return (double)($$3 * $$3 + ($$4 = $$2.c - $$0.dy()) * $$4) <= 2.25;
    }

    public ccm c(int $$0) {
        this.h = $$0;
        return this;
    }
}

