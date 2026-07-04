/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;

public class cbm<T extends ckd>
extends cam {
    private final T a;
    private final double b;
    private int c;
    private final float d;
    private int e = -1;
    private int f;
    private boolean g;
    private boolean h;
    private int i = -1;

    public cbm(T $$0, double $$1, int $$2, float $$3) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
        this.d = $$3 * $$3;
        this.a(EnumSet.of(cam.a.a, cam.a.b));
    }

    public void c(int $$0) {
        this.c = $$0;
    }

    @Override
    public boolean b() {
        if (((btp)this.a).p() == null) {
            return false;
        }
        return this.h();
    }

    protected boolean h() {
        return ((btn)this.a).b(cut.ov);
    }

    @Override
    public boolean c() {
        return (this.b() || !((btp)this.a).N().l()) && this.h();
    }

    @Override
    public void d() {
        super.d();
        ((btp)this.a).w(true);
    }

    @Override
    public void e() {
        super.e();
        ((btp)this.a).w(false);
        this.f = 0;
        this.e = -1;
        ((btn)this.a).fx();
    }

    @Override
    public boolean V_() {
        return true;
    }

    @Override
    public void a() {
        boolean $$3;
        btn $$0 = ((btp)this.a).p();
        if ($$0 == null) {
            return;
        }
        double $$1 = ((bsr)this.a).i($$0.dt(), $$0.dv(), $$0.dz());
        boolean $$2 = ((btp)this.a).O().a($$0);
        boolean bl2 = $$3 = this.f > 0;
        if ($$2 != $$3) {
            this.f = 0;
        }
        this.f = $$2 ? ++this.f : --this.f;
        if ($$1 > (double)this.d || this.f < 20) {
            ((btp)this.a).N().a((bsr)$$0, this.b);
            this.i = -1;
        } else {
            ((btp)this.a).N().n();
            ++this.i;
        }
        if (this.i >= 20) {
            if ((double)((bsr)this.a).dR().i() < 0.3) {
                boolean bl3 = this.g = !this.g;
            }
            if ((double)((bsr)this.a).dR().i() < 0.3) {
                this.h = !this.h;
            }
            this.i = 0;
        }
        if (this.i > -1) {
            if ($$1 > (double)(this.d * 0.75f)) {
                this.h = false;
            } else if ($$1 < (double)(this.d * 0.25f)) {
                this.h = true;
            }
            ((btp)this.a).J().a(this.h ? -0.5f : 0.5f, this.g ? 0.5f : -0.5f);
            bsr bsr2 = ((bsr)this.a).dd();
            if (bsr2 instanceof btp) {
                btp $$4 = (btp)bsr2;
                $$4.a((bsr)$$0, 30.0f, 30.0f);
            }
            ((btp)this.a).a((bsr)$$0, 30.0f, 30.0f);
        } else {
            ((btp)this.a).I().a($$0, 30.0f, 30.0f);
        }
        if (((btn)this.a).fr()) {
            int $$5;
            if (!$$2 && this.f < -60) {
                ((btn)this.a).fx();
            } else if ($$2 && ($$5 = ((btn)this.a).fv()) >= 20) {
                ((btn)this.a).fx();
                ((ckh)this.a).a($$0, cst.a($$5));
                this.e = this.c;
            }
        } else if (--this.e <= 0 && this.f >= -60) {
            ((btn)this.a).c(cnr.a(this.a, cut.ov));
        }
    }
}

