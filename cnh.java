/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;

public class cnh
extends bsr
implements bun {
    public static final int b = 20;
    public static final int c = 2;
    public static final int d = 14;
    private int e;
    private boolean f;
    private int g = 22;
    private boolean h;
    @Nullable
    private btn i;
    @Nullable
    private UUID j;

    public cnh(bsx<? extends cnh> $$0, dcw $$1) {
        super($$0, $$1);
    }

    public cnh(dcw $$0, double $$1, double $$2, double $$3, float $$4, int $$5, btn $$6) {
        this((bsx<? extends cnh>)bsx.K, $$0);
        this.e = $$5;
        this.a($$6);
        this.t($$4 * 57.295776f);
        this.a_($$1, $$2, $$3);
    }

    @Override
    protected void a(aka.a $$0) {
    }

    public void a(@Nullable btn $$0) {
        this.i = $$0;
        this.j = $$0 == null ? null : $$0.cz();
    }

    @Nullable
    public btn p() {
        bsr $$0;
        if (this.i == null && this.j != null && this.dO() instanceof aqu && ($$0 = ((aqu)this.dO()).a(this.j)) instanceof btn) {
            this.i = (btn)$$0;
        }
        return this.i;
    }

    @Override
    protected void a(ub $$0) {
        this.e = $$0.h("Warmup");
        if ($$0.b("Owner")) {
            this.j = $$0.a("Owner");
        }
    }

    @Override
    protected void b(ub $$0) {
        $$0.a("Warmup", this.e);
        if (this.j != null) {
            $$0.a("Owner", this.j);
        }
    }

    @Override
    public void l() {
        super.l();
        if (this.dO().B) {
            if (this.h) {
                --this.g;
                if (this.g == 14) {
                    for (int $$0 = 0; $$0 < 12; ++$$0) {
                        double $$1 = this.dt() + (this.ah.j() * 2.0 - 1.0) * (double)this.dj() * 0.5;
                        double $$2 = this.dv() + 0.05 + this.ah.j();
                        double $$3 = this.dz() + (this.ah.j() * 2.0 - 1.0) * (double)this.dj() * 0.5;
                        double $$4 = (this.ah.j() * 2.0 - 1.0) * 0.3;
                        double $$5 = 0.3 + this.ah.j() * 0.3;
                        double $$6 = (this.ah.j() * 2.0 - 1.0) * 0.3;
                        this.dO().a(lm.f, $$1, $$2 + 1.0, $$3, $$4, $$5, $$6);
                    }
                }
            }
        } else if (--this.e < 0) {
            if (this.e == -8) {
                List<btn> $$7 = this.dO().a(btn.class, this.cK().c(0.2, 0.0, 0.2));
                for (btn $$8 : $$7) {
                    this.c($$8);
                }
            }
            if (!this.f) {
                this.dO().a((bsr)this, (byte)4);
                this.f = true;
            }
            if (--this.g < 0) {
                this.aq();
            }
        }
    }

    private void c(btn $$0) {
        btn $$1 = this.p();
        if (!$$0.bE() || $$0.cv() || $$0 == $$1) {
            return;
        }
        if ($$1 == null) {
            $$0.a(this.dP().p(), 6.0f);
        } else {
            dcw dcw2;
            if ($$1.s($$0)) {
                return;
            }
            brk $$2 = this.dP().c((bsr)this, (bsr)$$1);
            if ($$0.a($$2, 6.0f) && (dcw2 = this.dO()) instanceof aqu) {
                aqu $$3 = (aqu)dcw2;
                dae.a($$3, (bsr)$$0, $$2);
            }
        }
    }

    @Override
    public void b(byte $$0) {
        super.b($$0);
        if ($$0 == 4) {
            this.h = true;
            if (!this.aX()) {
                this.dO().a(this.dt(), this.dv(), this.dz(), avp.iB, this.de(), 1.0f, this.ah.i() * 0.2f + 0.85f, false);
            }
        }
    }

    public float a(float $$0) {
        if (!this.h) {
            return 0.0f;
        }
        int $$1 = this.g - 2;
        if ($$1 <= 0) {
            return 1.0f;
        }
        return 1.0f - ((float)$$1 - $$0) / 20.0f;
    }

    @Override
    @Nullable
    public /* synthetic */ bsr s() {
        return this.p();
    }
}

