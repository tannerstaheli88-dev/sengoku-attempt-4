/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.List;

public class cat
extends cam {
    public final chl a;
    private double b;
    private static final int c = 8;
    private int d;

    public cat(chl $$0, double $$1) {
        this.a = $$0;
        this.b = $$1;
        this.a(EnumSet.of(cam.a.a));
    }

    @Override
    public boolean b() {
        if (this.a.N_() || this.a.gW()) {
            return false;
        }
        List<bsr> $$02 = this.a.dO().a((bsr)this.a, this.a.cK().c(9.0, 4.0, 9.0), $$0 -> {
            bsx<?> $$1 = $$0.am();
            return $$1 == bsx.an || $$1 == bsx.be;
        });
        btk $$1 = null;
        double $$2 = Double.MAX_VALUE;
        for (bsr $$3 : $$02) {
            double $$5;
            chl $$4 = (chl)$$3;
            if (!$$4.gW() || $$4.gV() || ($$5 = this.a.g((bsr)$$4)) > $$2) continue;
            $$2 = $$5;
            $$1 = $$4;
        }
        if ($$1 == null) {
            for (bsr $$6 : $$02) {
                double $$8;
                chl $$7 = (chl)$$6;
                if (!$$7.N_() || $$7.gV() || ($$8 = this.a.g((bsr)$$7)) > $$2) continue;
                $$2 = $$8;
                $$1 = $$7;
            }
        }
        if ($$1 == null) {
            return false;
        }
        if ($$2 < 4.0) {
            return false;
        }
        if (!$$1.N_() && !this.a((chl)$$1, 1)) {
            return false;
        }
        this.a.a((chl)$$1);
        return true;
    }

    @Override
    public boolean c() {
        if (!(this.a.gW() && this.a.gX().bE() && this.a(this.a, 0))) {
            return false;
        }
        double $$0 = this.a.g((bsr)this.a.gX());
        if ($$0 > 676.0) {
            if (this.b <= 3.0) {
                this.b *= 1.2;
                this.d = cat.b(40);
                return true;
            }
            if (this.d == 0) {
                return false;
            }
        }
        if (this.d > 0) {
            --this.d;
        }
        return true;
    }

    @Override
    public void e() {
        this.a.gy();
        this.b = 2.1;
    }

    @Override
    public void a() {
        if (!this.a.gW()) {
            return;
        }
        if (this.a.A() instanceof cjb) {
            return;
        }
        chl $$0 = this.a.gX();
        double $$1 = this.a.f((bsr)$$0);
        float $$2 = 2.0f;
        exc $$3 = new exc($$0.dt() - this.a.dt(), $$0.dv() - this.a.dv(), $$0.dz() - this.a.dz()).d().a(Math.max($$1 - 2.0, 0.0));
        this.a.N().a(this.a.dt() + $$3.c, this.a.dv() + $$3.d, this.a.dz() + $$3.e, this.b);
    }

    private boolean a(chl $$0, int $$1) {
        if ($$1 > 8) {
            return false;
        }
        if ($$0.gW()) {
            if ($$0.gX().N_()) {
                return true;
            }
            return this.a($$0.gX(), ++$$1);
        }
        return false;
    }
}

