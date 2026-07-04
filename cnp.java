/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.MoreObjects
 *  it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair
 *  javax.annotation.Nullable
 */
import com.google.common.base.MoreObjects;
import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
import java.util.UUID;
import javax.annotation.Nullable;

public abstract class cnp
extends bsr
implements bun {
    @Nullable
    private UUID b;
    @Nullable
    private bsr c;
    private boolean d;
    private boolean e;
    @Nullable
    private bsr f;

    cnp(bsx<? extends cnp> $$0, dcw $$1) {
        super($$0, $$1);
    }

    public void c(@Nullable bsr $$0) {
        if ($$0 != null) {
            this.b = $$0.cz();
            this.c = $$0;
        }
    }

    @Override
    @Nullable
    public bsr s() {
        dcw dcw2;
        if (this.c != null && !this.c.dJ()) {
            return this.c;
        }
        if (this.b != null && (dcw2 = this.dO()) instanceof aqu) {
            aqu $$0 = (aqu)dcw2;
            this.c = $$0.a(this.b);
            return this.c;
        }
        return null;
    }

    public bsr H() {
        return (bsr)MoreObjects.firstNonNull((Object)this.s(), (Object)this);
    }

    @Override
    protected void b(ub $$0) {
        if (this.b != null) {
            $$0.a("Owner", this.b);
        }
        if (this.d) {
            $$0.a("LeftOwner", true);
        }
        $$0.a("HasBeenShot", this.e);
    }

    protected boolean e(bsr $$0) {
        return $$0.cz().equals(this.b);
    }

    @Override
    protected void a(ub $$0) {
        if ($$0.b("Owner")) {
            this.b = $$0.a("Owner");
            this.c = null;
        }
        this.d = $$0.q("LeftOwner");
        this.e = $$0.q("HasBeenShot");
    }

    @Override
    public void w(bsr $$0) {
        super.w($$0);
        if ($$0 instanceof cnp) {
            cnp $$1 = (cnp)$$0;
            this.c = $$1.c;
        }
    }

    @Override
    public void l() {
        if (!this.e) {
            this.a(dxz.K, this.s());
            this.e = true;
        }
        if (!this.d) {
            this.d = this.t();
        }
        super.l();
    }

    private boolean t() {
        bsr $$02 = this.s();
        if ($$02 != null) {
            for (bsr $$1 : this.dO().a((bsr)this, this.cK().b(this.dr()).g(1.0), (? super bsr $$0) -> !$$0.R_() && $$0.bA())) {
                if ($$1.cZ() != $$02.cZ()) continue;
                return false;
            }
        }
        return true;
    }

    public exc d(double $$0, double $$1, double $$2, float $$3, float $$4) {
        return new exc($$0, $$1, $$2).d().b(this.ah.a(0.0, 0.0172275 * (double)$$4), this.ah.a(0.0, 0.0172275 * (double)$$4), this.ah.a(0.0, 0.0172275 * (double)$$4)).a((double)$$3);
    }

    public void c(double $$0, double $$1, double $$2, float $$3, float $$4) {
        exc $$5 = this.d($$0, $$1, $$2, $$3, $$4);
        this.i($$5);
        this.av = true;
        double $$6 = $$5.h();
        this.t((float)(ayo.d($$5.c, $$5.e) * 57.2957763671875));
        this.u((float)(ayo.d($$5.d, $$6) * 57.2957763671875));
        this.O = this.dE();
        this.P = this.dG();
    }

    public void a(bsr $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$6 = -ayo.a($$2 * ((float)Math.PI / 180)) * ayo.b($$1 * ((float)Math.PI / 180));
        float $$7 = -ayo.a(($$1 + $$3) * ((float)Math.PI / 180));
        float $$8 = ayo.b($$2 * ((float)Math.PI / 180)) * ayo.b($$1 * ((float)Math.PI / 180));
        this.c($$6, $$7, $$8, $$4, $$5);
        exc $$9 = $$0.ag();
        this.i(this.dr().b($$9.c, $$0.aF() ? 0.0 : $$9.d, $$9.e));
    }

    protected cnq b(exa $$0) {
        ewz $$1;
        bsr $$2;
        cnq $$3;
        if ($$0.c() == exa.a.c && ($$3 = ($$2 = ($$1 = (ewz)$$0).a()).a(this)) != cnq.a) {
            if ($$2 != this.f && this.a($$3, $$2, this.s(), false)) {
                this.f = $$2;
            }
            return $$3;
        }
        this.a($$0);
        return cnq.a;
    }

    public boolean a(cnq $$0, @Nullable bsr $$1, @Nullable bsr $$2, boolean $$3) {
        if (!this.dO().B) {
            $$0.deflect(this, $$1, this.ah);
            this.c($$2);
            this.b($$1, $$3);
        }
        return true;
    }

    protected void b(@Nullable bsr $$0, boolean $$1) {
    }

    protected void a(exa $$0) {
        exa.a $$1 = $$0.c();
        if ($$1 == exa.a.c) {
            ewz $$2 = (ewz)$$0;
            bsr $$3 = $$2.a();
            if ($$3.am().a(awi.H) && $$3 instanceof cnp) {
                cnp $$4 = (cnp)$$3;
                $$4.a(cnq.c, this.s(), this.s(), true);
            }
            this.a($$2);
            this.dO().a(dxz.J, $$0.e(), dxz.a.a(this, null));
        } else if ($$1 == exa.a.b) {
            ewy $$5 = (ewy)$$0;
            this.a($$5);
            jd $$6 = $$5.a();
            this.dO().a(dxz.J, $$6, dxz.a.a(this, this.dO().a_($$6)));
        }
    }

    protected void a(ewz $$0) {
    }

    protected void a(ewy $$0) {
        dtc $$1 = this.dO().a_($$0.a());
        $$1.a(this.dO(), $$1, $$0, this);
    }

    @Override
    public void l(double $$0, double $$1, double $$2) {
        this.n($$0, $$1, $$2);
        if (this.P == 0.0f && this.O == 0.0f) {
            double $$3 = Math.sqrt($$0 * $$0 + $$2 * $$2);
            this.u((float)(ayo.d($$1, $$3) * 57.2957763671875));
            this.t((float)(ayo.d($$0, $$2) * 57.2957763671875));
            this.P = this.dG();
            this.O = this.dE();
            this.b(this.dt(), this.dv(), this.dz(), this.dE(), this.dG());
        }
    }

    protected boolean b(bsr $$0) {
        if (!$$0.bz()) {
            return false;
        }
        bsr $$1 = this.s();
        return $$1 == null || this.d || !$$1.y($$0);
    }

    protected void I() {
        exc $$0 = this.dr();
        double $$1 = $$0.h();
        this.u(cnp.e(this.P, (float)(ayo.d($$0.d, $$1) * 57.2957763671875)));
        this.t(cnp.e(this.O, (float)(ayo.d($$0.c, $$0.e) * 57.2957763671875)));
    }

    protected static float e(float $$0, float $$1) {
        while ($$1 - $$0 < -180.0f) {
            $$0 -= 360.0f;
        }
        while ($$1 - $$0 >= 180.0f) {
            $$0 += 360.0f;
        }
        return ayo.i(0.2f, $$0, $$1);
    }

    @Override
    public zg<abu> a(aqt $$0) {
        bsr $$1 = this.s();
        return new abv((bsr)this, $$0, $$1 == null ? 0 : $$1.an());
    }

    @Override
    public void a(abv $$0) {
        super.a($$0);
        bsr $$1 = this.dO().a($$0.p());
        if ($$1 != null) {
            this.c($$1);
        }
    }

    @Override
    public boolean a(dcw $$0, jd $$1) {
        bsr $$2 = this.s();
        if ($$2 instanceof cmx) {
            return $$2.a($$0, $$1);
        }
        return $$2 == null || $$0.ab().b(dcs.c);
    }

    public boolean b(dcw $$0) {
        return this.am().a(awi.g) && $$0.ab().b(dcs.g);
    }

    @Override
    public boolean bA() {
        return this.am().a(awi.H);
    }

    @Override
    public float bL() {
        return this.bA() ? 1.0f : 0.0f;
    }

    public DoubleDoubleImmutablePair a_(btn $$0, brk $$1) {
        double $$2 = this.dr().c;
        double $$3 = this.dr().e;
        return DoubleDoubleImmutablePair.of((double)$$2, (double)$$3);
    }
}

