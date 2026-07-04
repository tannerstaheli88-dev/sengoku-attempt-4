/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class cax
extends cbj {
    private static final int i = 10;
    private static final int j = 7;

    public cax(btw $$0, double $$1, boolean $$2) {
        super($$0, $$1, 10, $$2);
    }

    @Override
    public boolean b() {
        jd $$1;
        aqu $$0 = (aqu)this.b.dO();
        if ($$0.c($$1 = this.b.do())) {
            return false;
        }
        return super.b();
    }

    @Override
    @Nullable
    protected exc h() {
        jd $$1;
        kf $$2;
        aqu $$0 = (aqu)this.b.dO();
        kf $$3 = bvj.a($$0, $$2 = kf.a($$1 = this.b.do()), 2);
        if ($$3 != $$2) {
            return cej.a(this.b, 10, 7, exc.c($$3.k()), 1.5707963705062866);
        }
        return null;
    }
}

