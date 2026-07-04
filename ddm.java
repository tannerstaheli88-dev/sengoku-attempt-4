/*
 * Decompiled with CFR 0.152.
 */
public interface ddm
extends dcc {
    public static final ji[] C = ji.values();

    default public int a(jd $$0, ji $$1) {
        return this.a_($$0).c((dcc)this, $$0, $$1);
    }

    default public int e_(jd $$0) {
        int $$1 = 0;
        if (($$1 = Math.max($$1, this.a($$0.e(), ji.a))) >= 15) {
            return $$1;
        }
        if (($$1 = Math.max($$1, this.a($$0.d(), ji.b))) >= 15) {
            return $$1;
        }
        if (($$1 = Math.max($$1, this.a($$0.f(), ji.c))) >= 15) {
            return $$1;
        }
        if (($$1 = Math.max($$1, this.a($$0.g(), ji.d))) >= 15) {
            return $$1;
        }
        if (($$1 = Math.max($$1, this.a($$0.h(), ji.e))) >= 15) {
            return $$1;
        }
        if (($$1 = Math.max($$1, this.a($$0.i(), ji.f))) >= 15) {
            return $$1;
        }
        return $$1;
    }

    default public int a(jd $$0, ji $$1, boolean $$2) {
        dtc $$3 = this.a_($$0);
        if ($$2) {
            return dia.m($$3) ? this.a($$0, $$1) : 0;
        }
        if ($$3.a(dga.ha)) {
            return 15;
        }
        if ($$3.a(dga.cw)) {
            return $$3.c(dmb.f);
        }
        if ($$3.m()) {
            return this.a($$0, $$1);
        }
        return 0;
    }

    default public boolean b(jd $$0, ji $$1) {
        return this.c($$0, $$1) > 0;
    }

    default public int c(jd $$0, ji $$1) {
        dtc $$2 = this.a_($$0);
        int $$3 = $$2.b((dcc)this, $$0, $$1);
        if ($$2.g(this, $$0)) {
            return Math.max($$3, this.e_($$0));
        }
        return $$3;
    }

    default public boolean C(jd $$0) {
        if (this.c($$0.e(), ji.a) > 0) {
            return true;
        }
        if (this.c($$0.d(), ji.b) > 0) {
            return true;
        }
        if (this.c($$0.f(), ji.c) > 0) {
            return true;
        }
        if (this.c($$0.g(), ji.d) > 0) {
            return true;
        }
        if (this.c($$0.h(), ji.e) > 0) {
            return true;
        }
        return this.c($$0.i(), ji.f) > 0;
    }

    default public int D(jd $$0) {
        int $$1 = 0;
        for (ji $$2 : C) {
            int $$3 = this.c($$0.a($$2), $$2);
            if ($$3 >= 15) {
                return 15;
            }
            if ($$3 <= $$1) continue;
            $$1 = $$3;
        }
        return $$1;
    }
}

